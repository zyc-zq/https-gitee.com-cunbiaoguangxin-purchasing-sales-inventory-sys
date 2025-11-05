package com.zeroone.star.purchase.service.impl;

import com.alibaba.excel.EasyExcel;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.purchase.excel.*;
import com.zeroone.star.purchase.DO.BuyDO;
import com.zeroone.star.purchase.DO.BuyInfoDO;
import com.zeroone.star.purchase.mapper.BuyInfoMapper;
import com.zeroone.star.purchase.mapper.BuyMapper;
import com.zeroone.star.purchase.service.IBuyInfoService;
import com.zeroone.star.purchase.service.IBuyService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.DefaultIndexedColorMap;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import javax.annotation.Resource;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * <p>
 * 采购单 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Service
@Slf4j
public class BuyServiceImpl extends ServiceImpl<BuyMapper, BuyDO> implements IBuyService {

    @Resource
    private BuyMapper buyMapper;
    @Resource
    private MsPurchaseMapper msPurchaseMapper;
    @Resource
    private IBuyInfoService buyInfoService;

    /**
     * 导出采购单simple报表
     * author: 小阳
     */
    public void exportPurchaseNoteStreaming(List<String> ids, ByteArrayOutputStream finalOutputStream) {
        // 1. 查数据库获取DO数据,并转为excel数据
        List<BuyDO> buyDOS = buyMapper.selectBatchIds(ids);
        List<BuySimpleExcel> buySimpleExcels = msPurchaseMapper.buysToBuyExcels(buyDOS);
        //  TODO 远程调用bill服务查询核销金额，补充到excel数据中
        /// 计算合计（避免再从表格读取）
        // 调用通用方法计算各字段合计
        BigDecimal totalActual = sumField(buySimpleExcels, BuySimpleExcel::getActual);
        BigDecimal totalMoney = sumField(buySimpleExcels, BuySimpleExcel::getMoney);
        BigDecimal totalWriteOff = sumField(buySimpleExcels, BuySimpleExcel::getWriteOff);
        BigDecimal totalCost = sumField(buySimpleExcels, BuySimpleExcel::getCost);

        // 2. 用 EasyExcel 先写到临时内存流
        try (ByteArrayOutputStream tmpBaos = new ByteArrayOutputStream()) {
            EasyExcel.write(tmpBaos, BuySimpleExcel.class)
                    .sheet("采购单")
                    .doWrite(buySimpleExcels);

            // 3. 把内存流内容装成 POI 的 Workbook，方便精细化处理
            try (InputStream is = new ByteArrayInputStream(tmpBaos.toByteArray());
                 Workbook workbook = new XSSFWorkbook(is)) {

                Sheet sheet = workbook.getSheetAt(0);

                // 4. 计算表头的列数（原始 header 在第 0 行）
                Row origHeaderRow = sheet.getRow(0);
                int lastCellNum = (origHeaderRow == null) ? 0 : origHeaderRow.getLastCellNum();
                if (lastCellNum <= 0) {
                    workbook.write(finalOutputStream);
                    finalOutputStream.flush();
                    return;
                }

                // 5. 将现有行下移 1 行（给 title 留出第0行）
                int lastRowIndex = sheet.getLastRowNum();
                sheet.shiftRows(0, lastRowIndex, 1, true, false);

                // 6. 创建 title 行（第 0 行），合并到最后一列
                Row titleRow = sheet.createRow(0);
                Cell titleCell = titleRow.createCell(0);
                titleCell.setCellValue("采购单列表");
                sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, lastCellNum - 1));
                titleRow.setHeightInPoints(24);

                // 7. title 样式：12号，粗体，居中
                CellStyle titleStyle = workbook.createCellStyle();
                Font titleFont = workbook.createFont();
                titleFont.setFontHeightInPoints((short) 12);
                titleFont.setBold(true);
                titleStyle.setFont(titleFont);
                titleStyle.setAlignment(HorizontalAlignment.CENTER);
                titleStyle.setVerticalAlignment(VerticalAlignment.CENTER);
                titleCell.setCellStyle(titleStyle);

                // 8. header 样式：11号，粗体，细实线边框
                CellStyle headerStyle = workbook.createCellStyle();
                Font headerFont = workbook.createFont();
                headerFont.setFontHeightInPoints((short) 11);
                headerFont.setBold(true);
                headerStyle.setFont(headerFont);
                headerStyle.setAlignment(HorizontalAlignment.CENTER);
                headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
                headerStyle.setBorderTop(BorderStyle.THIN);
                headerStyle.setBorderBottom(BorderStyle.THIN);
                headerStyle.setBorderLeft(BorderStyle.THIN);
                headerStyle.setBorderRight(BorderStyle.THIN);

                // 9. 数据单元格样式：11号，常规，细实线边框，自动换行
                CellStyle dataCellStyle = workbook.createCellStyle();
                Font dataFont = workbook.createFont();
                dataFont.setFontHeightInPoints((short) 11);
                dataFont.setBold(false);
                dataCellStyle.setFont(dataFont);
                dataCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
                dataCellStyle.setAlignment(HorizontalAlignment.LEFT);
                dataCellStyle.setWrapText(true);
                dataCellStyle.setBorderTop(BorderStyle.THIN);
                dataCellStyle.setBorderBottom(BorderStyle.THIN);
                dataCellStyle.setBorderLeft(BorderStyle.THIN);
                dataCellStyle.setBorderRight(BorderStyle.THIN);

                // 10. summary 行样式：灰色背景、11号、居中、细边框
                XSSFCellStyle summaryStyle =
                        (XSSFCellStyle) workbook.createCellStyle();
                Font summaryFont = workbook.createFont();
                summaryFont.setFontHeightInPoints((short) 11);
                summaryFont.setBold(false);
                summaryStyle.setFont(summaryFont);
                summaryStyle.setAlignment(HorizontalAlignment.CENTER);
                summaryStyle.setVerticalAlignment(VerticalAlignment.CENTER);
                summaryStyle.setBorderTop(BorderStyle.THIN);
                summaryStyle.setBorderBottom(BorderStyle.THIN);
                summaryStyle.setBorderLeft(BorderStyle.THIN);
                summaryStyle.setBorderRight(BorderStyle.THIN);
                // 灰色背景
                XSSFColor lightGray =
                        new XSSFColor(new java.awt.Color(242, 242, 242), new DefaultIndexedColorMap());
                summaryStyle.setFillForegroundColor(lightGray);
                summaryStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

                // 11. 应用 headerStyle（header 行现在在 index 1）
                Row headerRow = sheet.getRow(1);
                if (headerRow != null) {
                    for (int c = 0; c < lastCellNum; c++) {
                        Cell cell = headerRow.getCell(c);
                        if (cell == null) {
                            cell = headerRow.createCell(c);
                        }
                        cell.setCellStyle(headerStyle);
                    }
                }

                // 12. 对数据行（从第 2 行开始）仅对有数据的格子应用 dataCellStyle
                int newLastRow = sheet.getLastRowNum();
                for (int r = 2; r <= newLastRow; r++) {
                    Row row = sheet.getRow(r);
                    if (row == null) continue;
                    for (int c = 0; c < lastCellNum; c++) {
                        Cell cell = row.getCell(c);
                        cell.setCellStyle(dataCellStyle);
                    }
                }

                // 13. 在数据之后增加合计行（灰色背景），把合计以 "标签：值" 的形式放到四个单元格里
                // ---------- 替换：写入合计行并给「所有列」上样式（第 13 步） ----------
                int summaryRowIndex = sheet.getLastRowNum() + 1;
                Row summaryRow = sheet.createRow(summaryRowIndex);

// 准备合计文本
                java.util.function.Function<java.math.BigDecimal, String> fmt = bd -> {
                    if (bd == null) return "0";
                    java.math.BigDecimal v = bd.stripTrailingZeros();
                    return v.toPlainString();
                };
                String sActual = "总实际金额：" + fmt.apply(totalActual);
                String sMoney = "总单据付款：" + fmt.apply(totalMoney);
                String sWriteOff = "总核销金额：" + fmt.apply(totalWriteOff);
                String sCost = "总单据费用：" + fmt.apply(totalCost);

// 这里把样式应用到 0 .. lastCellNum-1 所有列
                for (int c = 0; c < lastCellNum; c++) {
                    Cell cell = summaryRow.getCell(c);
                    if (cell == null) {
                        cell = summaryRow.createCell(c);
                    }

                    // 仅前四列写入文本，其余列保持空但也要设置背景样式
                    switch (c) {
                        case 0:
                            cell.setCellValue(sActual);
                            break;
                        case 1:
                            cell.setCellValue(sMoney);
                            break;
                        case 2:
                            cell.setCellValue(sWriteOff);
                            break;
                        case 3:
                            cell.setCellValue(sCost);
                            break;
                        default:
                            // 保持为空，或者写 "" 保证单元格存在
                            cell.setCellValue("");
                            break;
                    }

                    // 应用浅灰背景样式到每个单元格（保证整行都有背景）
                    cell.setCellStyle(summaryStyle);
                }

                // 如果你希望合计行跨列显示（例如把四个合计合并到前 4 列的某个单元格），可以用 addMergedRegion

                // 14. 把每一列的宽度加倍（使用当前宽度 * 3），并处理宽度为0的列
                for (int c = 0; c < lastCellNum; c++) {
                    int curWidth = sheet.getColumnWidth(c);
                    if (curWidth <= 0) {
                        sheet.setColumnWidth(c, 16 * 256);
                    } else {
                        long newWidth = (long) curWidth * 3;
                        if (newWidth > Integer.MAX_VALUE) newWidth = Integer.MAX_VALUE;
                        sheet.setColumnWidth(c, (int) newWidth);
                    }
                }

                // 15. 最后把 workbook 写到最终输出流
                workbook.write(finalOutputStream);
                finalOutputStream.flush();

            }

        } catch (IOException ex) {
            throw new RuntimeException("导出采购单报表失败", ex);
        }

    }

    // 通用字段求和方法
    private BigDecimal sumField(List<BuySimpleExcel> list, Function<BuySimpleExcel, BigDecimal> fieldExtractor) {
        return list.stream()
                .map(fieldExtractor)       // 提取目标字段
                .filter(Objects::nonNull)  // 过滤null值
                .reduce(BigDecimal.ZERO, BigDecimal::add);  // 累加求和
    }

    /**
     * 导出采购单detail报表
     * author: 小阳
     */
    public void exportPurchaseNoteDetailStreaming(List<String> ids, ByteArrayOutputStream baos) {
        // 1. 查数据库获取DO数据
        List<BuyDO> buyDOS = buyMapper.selectBatchIds(ids);
        List<BuyInfoDO> buyInfoDOS = buyInfoService.selectBatchByPids(ids);
        // 2. 把DO转为Excel数据
//        List<BuyDetailExcel> buyDetailExcels = msPurchaseMapper.buysToBuyDetailExcels(buyDOS);
        List<BuyInfoDetailExcel> buyInfoDetailExcels = msPurchaseMapper.buyInfosToBuyInfoDetailExcels(buyInfoDOS);
        // 3. TODO 远程调用good服务查询商品名称，补充到excel数据中

        // 1. 分组
        Map<String, List<BuyInfoDetailExcel>> infoByPid = new LinkedHashMap<>();
        if (buyInfoDOS != null && buyInfoDetailExcels != null) {
            int n = Math.min(buyInfoDOS.size(), buyInfoDetailExcels.size());
            for (int i = 0; i < n; i++) {
                BuyInfoDO infoDo = buyInfoDOS.get(i);
                BuyInfoDetailExcel infoExcel = buyInfoDetailExcels.get(i);
                String pid = infoDo == null ? null : infoDo.getPid();
                if (pid == null) pid = ""; // 防 NPE，若 pid 为空则放到 "" 分组（一般不推荐）
                // 按pid分组
                infoByPid.computeIfAbsent(pid, k -> new ArrayList<>()).add(infoExcel);
            }
        }
        // 4. 调用组件把数据写到输出流中
        // buyInfoDetailExcels 按 pid 分组，然后为每个 buy 输出一个 xlsx 文件
        // 5. 为每个 buy 生成单独的 excel（使用 EasyExcel 写结构，再用 POI 设置样式）
        // 4. 为每个 buy 生成单独的 excel -> zip
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        try (ZipOutputStream zos = new ZipOutputStream(baos)) {
            int idx = 1;
            for (BuyDO buy : buyDOS) {
                if (buy == null) continue;
                String pid = buy.getId();
                List<BuyInfoDetailExcel> details = infoByPid.getOrDefault(pid, Collections.emptyList());

                // 文件名优先用单据编号，否则用 id / 序号
                String baseName = buy.getNumber();
                if (baseName == null || baseName.trim().isEmpty()) baseName = pid;
                if (baseName == null || baseName.trim().isEmpty()) baseName = String.valueOf(idx);
                String safeBaseName = baseName.replaceAll("[\\\\/:*?\"<>|]", "_").trim();
                String entryName = safeBaseName + ".xlsx";

                // 先用 EasyExcel 写结构与数据到内存流
                try (ByteArrayOutputStream tmpBaos = new ByteArrayOutputStream()) {
                    String sheetName = "采购单-" + (safeBaseName.length() > 20 ? safeBaseName.substring(0, 20) : safeBaseName);
                    EasyExcel.write(tmpBaos, BuyInfoDetailExcel.class)
                            .sheet(sheetName)
                            .doWrite(details);

                    // 用 POI 打开并做样式和行/列调整
                    try (InputStream tmpIs = new ByteArrayInputStream(tmpBaos.toByteArray());
                         Workbook workbook = new XSSFWorkbook(tmpIs);
                         ByteArrayOutputStream finalExcelBaos = new ByteArrayOutputStream()) {

                        Sheet sheet = workbook.getSheetAt(0);

                        // 原始 header 在 row 0，数据从 row1 开始
                        Row origHeaderRow = sheet.getRow(0);
                        int lastCellNum = (origHeaderRow == null) ? 0 : origHeaderRow.getLastCellNum();
                        if (lastCellNum <= 0) {
                            // 若没有列，直接写入空 workbook
                            workbook.write(finalExcelBaos);
                            byte[] excelBytes = finalExcelBaos.toByteArray();
                            ZipEntry zipEntry = new ZipEntry(entryName);
                            zos.putNextEntry(zipEntry);
                            zos.write(excelBytes);
                            zos.closeEntry();
                            idx++;
                            continue;
                        }

                        // 将所有现有行下移 2 行：保留第0行为 title，第1行为 buy info，第2为 header，数据从第3行开始
                        int lastRowIndex = sheet.getLastRowNum();
                        sheet.shiftRows(0, lastRowIndex, 2, true, false);

                        // ---- 样式定义 ----
                        // title style (12, bold, center)
                        Font titleFont = workbook.createFont();
                        titleFont.setFontHeightInPoints((short) 12);
                        titleFont.setBold(true);
                        CellStyle titleStyle = workbook.createCellStyle();
                        titleStyle.setFont(titleFont);
                        titleStyle.setAlignment(HorizontalAlignment.CENTER);
                        titleStyle.setVerticalAlignment(VerticalAlignment.CENTER);

                        // header style (11, bold, thin border, center)
                        Font headerFont = workbook.createFont();
                        headerFont.setFontHeightInPoints((short) 11);
                        headerFont.setBold(true);
                        CellStyle headerStyle = workbook.createCellStyle();
                        headerStyle.setFont(headerFont);
                        headerStyle.setAlignment(HorizontalAlignment.CENTER);
                        headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
                        headerStyle.setBorderTop(BorderStyle.THIN);
                        headerStyle.setBorderBottom(BorderStyle.THIN);
                        headerStyle.setBorderLeft(BorderStyle.THIN);
                        headerStyle.setBorderRight(BorderStyle.THIN);

                        // data style (11, normal, thin border, wrap)
                        Font dataFont = workbook.createFont();
                        dataFont.setFontHeightInPoints((short) 11);
                        dataFont.setBold(false);
                        CellStyle dataStyle = workbook.createCellStyle();
                        dataStyle.setFont(dataFont);
                        dataStyle.setAlignment(HorizontalAlignment.LEFT);
                        dataStyle.setVerticalAlignment(VerticalAlignment.CENTER);
                        dataStyle.setWrapText(true);
                        dataStyle.setBorderTop(BorderStyle.THIN);
                        dataStyle.setBorderBottom(BorderStyle.THIN);
                        dataStyle.setBorderLeft(BorderStyle.THIN);
                        dataStyle.setBorderRight(BorderStyle.THIN);

                        // bottom info style (same as data but not wrapped / centered)
                        // ----------------- 替换为浅灰背景的 infoStyle -----------------
                        XSSFCellStyle infoStyle =
                                (XSSFCellStyle) workbook.createCellStyle();
                        Font infoFont = workbook.createFont();
                        infoFont.setFontHeightInPoints((short) 11);
                        infoStyle.setFont(infoFont);
                        infoStyle.setAlignment(HorizontalAlignment.LEFT);
                        infoStyle.setVerticalAlignment(VerticalAlignment.CENTER);
                        infoStyle.setBorderTop(BorderStyle.THIN);
                        infoStyle.setBorderBottom(BorderStyle.THIN);
                        infoStyle.setBorderLeft(BorderStyle.THIN);
                        infoStyle.setBorderRight(BorderStyle.THIN);

// 使用近白色浅灰（相当于“加深 5% 的白”）
                        XSSFColor lightGray =
                                new XSSFColor(new java.awt.Color(242, 242, 242), new DefaultIndexedColorMap());
                        infoStyle.setFillForegroundColor(lightGray);
                        infoStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

                        // ---- 写标题行 (row 0) ----
                        Row titleRow = sheet.createRow(0);
                        titleRow.setHeightInPoints(24);
                        Cell titleCell = titleRow.createCell(0);
                        titleCell.setCellValue("采购单");
                        titleCell.setCellStyle(titleStyle);
                        sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, lastCellNum - 1));

                        // ---- 写 buy 信息行 (row 1) ----
                        Row buyInfoRow = sheet.createRow(1);
                        // 列 0: 供应商
                        Cell supCell = buyInfoRow.createCell(0);
                        supCell.setCellValue("供应商：" + Optional.ofNullable(buy.getSupplier()).orElse(""));
                        supCell.setCellStyle(infoStyle);
                        // 列 1: 单据日期（格式化）
                        String dateStr = "";
                        if (buy.getTime() != null) {
                            try {
                                dateStr = buy.getTime().format(dtf);
                            } catch (Exception ignored) {
                                dateStr = buy.getTime().toString();
                            }
                        }
                        Cell dateCell = buyInfoRow.createCell(1);
                        dateCell.setCellValue("单据日期：" + dateStr);
                        dateCell.setCellStyle(infoStyle);

                        // 列 2~3 合并：单据编号
                        int mergeStart = 2;
                        int mergeEnd = Math.min(3, lastCellNum - 1);
                        Cell billNoCell = buyInfoRow.createCell(mergeStart);
                        billNoCell.setCellValue("单据编号：" + Optional.ofNullable(buy.getNumber()).orElse(""));
                        billNoCell.setCellStyle(infoStyle);
                        if (mergeEnd >= mergeStart) {
                            sheet.addMergedRegion(new CellRangeAddress(1, 1, mergeStart, mergeEnd));
                        }
                        // 给buyInfoRow添加背景色
                        for (int c = 0; c < lastCellNum; c++) {
                            Cell cell = buyInfoRow.getCell(c, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                            cell.setCellStyle(infoStyle);
                        }

                        // 如需在 buy 行显示更多字段，可继续在后面列设置（这里仅按你要求放前几列）

                        // ---- 应用 headerStyle 到 header 行（现在在 row 2） ----
                        Row headerRow = sheet.getRow(2);
                        if (headerRow == null) headerRow = sheet.createRow(2);
                        for (int c = 0; c < lastCellNum; c++) {
                            Cell cell = headerRow.getCell(c, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                            cell.setCellStyle(headerStyle);
                        }

                        // ---- 对每个数据行应用 dataStyle（若行有有效数据） ----
                        int newLastRow = sheet.getLastRowNum();
                        for (int r = 3; r <= newLastRow; r++) { // 数据从 row 3 开始
                            Row row = sheet.getRow(r);
                            if (row == null) continue;
                            boolean hasData = false;
                            for (int c = 0; c < lastCellNum; c++) {
                                Cell ck = row.getCell(c, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                                String text = readCellAsString(ck);
                                if (text != null && !text.trim().isEmpty()) {
                                    hasData = true;
                                    break;
                                }
                            }
                            if (!hasData) continue;
                            for (int c = 0; c < lastCellNum; c++) {
                                Cell cell = row.getCell(c, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                                cell.setCellStyle(dataStyle);
                            }
                        }

                        // ---- 在数据最后一行的下一行写入 buy 的额外信息（labels -> values） ----
                        int afterDataRowIndex = sheet.getLastRowNum() + 1;
                        Row extraRow = sheet.createRow(afterDataRowIndex);

                        // 准备字段及其对应值（根据 BuyDO 替换）
                        List<String> labels = Arrays.asList(
                                "单据金额", "单据费用", "实际金额", "核销金额",
                                "结算账户", "发票信息", "关联人员", "物流信息", "备注信息"
                        );
                        List<String> values = Arrays.asList(
                                Optional.ofNullable(buy.getTotal()).map(BigDecimal::toPlainString).orElse("0"),
                                Optional.ofNullable(buy.getCost()).map(BigDecimal::toPlainString).orElse("0"),
                                Optional.ofNullable(buy.getActual()).map(BigDecimal::toPlainString).orElse("0"),
                                // NOTE: 这里用 buy.getMoney() 作为“核销金额”的占位字段，如需替换请改这里
                                Optional.ofNullable(buy.getMoney()).map(BigDecimal::toPlainString).orElse("0"),
                                Optional.ofNullable(buy.getAccount()).orElse(""),
                                Optional.ofNullable(buy.getFile()).orElse(""),
                                Optional.ofNullable(buy.getPeople()).orElse(""),
                                Optional.ofNullable(buy.getLogistics()).orElse(""),
                                Optional.ofNullable(buy.getData()).orElse("")
                        );

                        // 把每个 label:value 写到前 9 列（超出的列保持空，但也设置样式）
                        for (int c = 0; c < lastCellNum; c++) {
                            Cell cell = extraRow.getCell(c, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                            if (cell == null) cell = extraRow.createCell(c);
                            if (c < labels.size()) {
                                String text = labels.get(c) + "：" + values.get(c);
                                cell.setCellValue(text);
                            } else {
                                cell.setCellValue("");
                            }
                            cell.setCellStyle(infoStyle);
                        }
                        // 给buyInfoRow添加背景色
                        for (int c = 0; c < lastCellNum; c++) {
                            Cell cell = buyInfoRow.getCell(c, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                            cell.setCellStyle(infoStyle);
                        }

/*
                        // ---- 在 info 行之后添加合计行（如果你还需要合计行） ----
                        int summaryRowIndex = sheet.getLastRowNum() + 1;
                        Row summaryRow = sheet.createRow(summaryRowIndex);

                        // 这里示例合计仍使用之前传入的 total 计算逻辑（如果没有合计则跳过）
                        // 你可以把计算的合计值在进入方法前计算并传入，或复用之前的 sumField
                        // 下面的例子先写空合计（占位），若你已有 totalActual 等变量请替换
                        String sActual = ""; // 替换为实际计算值，如果有
                        String sMoney = "";
                        String sWriteOff = "";
                        String sCost = "";

                        for (int c = 0; c < lastCellNum; c++) {
                            Cell cell = summaryRow.getCell(c, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                            if (cell == null) cell = summaryRow.createCell(c);
                            switch (c) {
                                case 0: cell.setCellValue(sActual); break;
                                case 1: cell.setCellValue(sMoney); break;
                                case 2: cell.setCellValue(sWriteOff); break;
                                case 3: cell.setCellValue(sCost); break;
                                default: cell.setCellValue("");
                            }
                            cell.setCellStyle(summaryStyle);
                        }
*/
                        // ---- 列宽变为原来的 3 倍（若原宽为0则设为默认 16*3） ----
                        for (int c = 0; c < lastCellNum; c++) {
                            int curWidth = sheet.getColumnWidth(c);
                            if (curWidth <= 0) {
                                sheet.setColumnWidth(c, 16 * 256 * 3);
                            } else {
                                long newWidth = (long) curWidth * 3L;
                                int max = 255 * 256;
                                if (newWidth > max) newWidth = max;
                                sheet.setColumnWidth(c, (int) newWidth);
                            }
                        }

                        // ---- 写出该 workbook 到字节流并打包进 zip ----
                        workbook.write(finalExcelBaos);
                        byte[] excelBytes = finalExcelBaos.toByteArray();
                        ZipEntry zipEntry = new ZipEntry(entryName);
                        zos.putNextEntry(zipEntry);
                        zos.write(excelBytes);
                        zos.closeEntry();

                    } // try workbook
                } catch (IOException e) {
                    throw new RuntimeException("生成单个 Excel 失败: " + entryName, e);
                }

                idx++;
            } // for buy

            zos.finish();
        } catch (IOException e) {
            throw new RuntimeException("导出 detail zip 失败", e);
        }
    }

    // 辅助：把单元格读为字符串（保留日期 / 数字）
    private static String readCellAsString(Cell cell) {
        if (cell == null) return "";
        try {
            switch (cell.getCellType()) {
                case STRING: return cell.getStringCellValue();
                case NUMERIC:
                    if (DateUtil.isCellDateFormatted(cell)) {
                        return cell.getLocalDateTimeCellValue().toString();
                    } else {
                        double d = cell.getNumericCellValue();
                        // 避科学计数法显示
                        java.math.BigDecimal bd = java.math.BigDecimal.valueOf(d);
                        return bd.stripTrailingZeros().toPlainString();
                    }
                case BOOLEAN: return String.valueOf(cell.getBooleanCellValue());
                case FORMULA:
                    try { return cell.getStringCellValue(); } catch (Exception ex) {
                        try { return String.valueOf(cell.getNumericCellValue()); } catch (Exception ex2) { return ""; }
                    }
                default: return "";
            }
        } catch (Exception ex) {
            return "";
        }
    }
    /**
     * 导入采购单
     * @param excelFile
     * author: 小阳
     */

    // 批量写入阈值（可调）
    private static final int BATCH_SAVE_SIZE = 500;

    /**
     * 主入口：接收 MultipartFile（前端上传），直接用 InputStream 读取
     *
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    public JsonVO<String> importPurchaseNote(MultipartFile file) throws IOException {
        try (InputStream in = file.getInputStream()) {
            final int HEAD_ROW_NUMBER = 2;

            // head(CombinedRowDTO.class) 表示按注解映射列；headRowNumber(1) 指第一行为表头（被跳过）
            List<CombinedRowExcel> rows = EasyExcel.read(in)
                    .head(CombinedRowExcel.class)
                    .sheet()
                    .headRowNumber(HEAD_ROW_NUMBER)
                    .doReadSync();

            if (rows == null || rows.isEmpty()) {
                throw new RuntimeException("Excel 中无数据行");
            }

            // 第 3 行对应 rows.get(0)。第一行为数据的行号。
            CombinedRowExcel firstDataRow = rows.get(0);
            // 检验单据必填数据
            List<String> buyLevelErrors = validateBuyLevel(firstDataRow);
            if (!buyLevelErrors.isEmpty()) {
                // 返回简短错误信息，不保存任何数据
                String msg = "单据级字段缺失或格式错误: " + String.join(", ", buyLevelErrors);
                return JsonVO.fail(msg);
            }

            // 1) 构建 BuyDO（左侧单据字段）
            BuyDO buy = buildBuyFromCombined(firstDataRow);
            // 将 BuyDO 保存到数据库（使用你现有的 buyMapper）
            buyMapper.insert(buy);

            // 2) 将所有行的右侧商品列解析为 BuyInfoDO，并关联 pid = buy.id

            // 商品部分
            List<BuyInfoDO> saveList = new ArrayList<>();
            for (CombinedRowExcel r : rows) {

                // 检验商品必填数据
                List<String> prodErr = validateProductLevel(r);
                if (!prodErr.isEmpty()) {
                    log.error("跳过商品: {}，原因：{}", r.getProductName(), String.join(";", prodErr));
                    continue;
                }

                BuyInfoDO info = buildBuyInfoFromCombined(r);
                if (info != null) {
                    info.setPid(buy.getId());
                    info.setId(UUID.randomUUID().toString().replaceAll("-", ""));
                }
                saveList.add(info);

                // 批量分批保存，避免一次性太多
                // 数量达到500保存并清理
                if (saveList.size() >= BATCH_SAVE_SIZE) {
                    buyInfoService.saveBatch(saveList);
                    saveList.clear();
                }
            }
            // 2次保存
            if (!saveList.isEmpty()) {
                buyInfoService.saveBatch(saveList);
            }
        }
        return JsonVO.success("ok");
    }


    // -------------------- DTO -> DO 映射方法 --------------------

    private BuyDO buildBuyFromCombined(CombinedRowExcel r) {
        BuyDO buy = new BuyDO();
        // 仅示例字段：你可以按需填充其他字段（cost、file、more 等）
        buy.setSupplier(trimToNull(r.getSupplier()));
        buy.setNumber(trimToNull(r.getBillNumber()));

        if (StringUtils.hasText(r.getBillDate())) {
            buy.setTime(parseToLocalDateTime(r.getBillDate()));
        }

        // 金额字段，做好容错
        buy.setTotal(parseToBigDecimalSafe(r.getBillTotal()));
        buy.setActual(parseToBigDecimalSafe(r.getActualAmount()));
        buy.setMoney(parseToBigDecimalSafe(r.getPaidAmount()));

        buy.setAccount(trimToNull(r.getAccount()));
        buy.setPeople(trimToNull(r.getRelatedPeople()));
        buy.setLogistics(trimToNull(r.getLogistics()));
        // 把左侧备注放到 data 字段
        buy.setData(trimToNull(r.getHeaderRemark()));

// 1. id：非空主键，若为空则生成32位UUID（测试用）
        if (buy.getId() == null || buy.getId().trim().isEmpty()) {
            buy.setId(UUID.randomUUID().toString().replaceAll("-", ""));
        }

// 2. frame：非空，若为空则默认'0'（所属组织，测试用默认值）
        if (buy.getFrame() == null || buy.getFrame().trim().isEmpty()) {
            buy.setFrame("0");
        }

// 3. cost：非空，若为空则默认0.0000（单据费用，测试用默认值）
        if (buy.getCost() == null) {
            buy.setCost(new BigDecimal("0.0000"));
        }

// 4. examine：非空，若为空则默认0（审核状态[0:未审核]，测试用）
        if (buy.getExamine() == null) {
            buy.setExamine(0);
        }

// 5. nucleus：非空，若为空则默认0（核销状态[0:未核销]，测试用）
        if (buy.getNucleus() == null) {
            buy.setNucleus(0);
        }

// 6. cse：非空，若为空则默认0（费用状态[0:未结算]，测试用）
        if (buy.getCse() == null) {
            buy.setCse(0);
        }

// 7. invoice：非空，若为空则默认0（发票状态[0:未开票]，测试用）
        if (buy.getInvoice() == null) {
            buy.setInvoice(0);
        }

// 8. check：非空，若为空则默认0（核对状态[0:未核对]，测试用）
// 若属性名为checkStatus则替换为getCheckStatus()/setCheckStatus()
        if (buy.getCheck() == null) { // 或 if (buy.getCheckStatus() == null)
            buy.setCheck(0); // 或 buy.setCheckStatus(0)
        }

// 9. user：非空，若为空则设置固定前缀+随机数（测试用制单人）
        if (buy.getUser() == null || buy.getUser().trim().isEmpty()) {
            buy.setUser("test_creator_" + System.currentTimeMillis());
        }

        // 其他字段可按需设置默认/空值
        return buy;
    }

    /**
     * 构建 BuyInfoDO（右侧商品字段）
     * @param r
     * @return
     */
    private BuyInfoDO buildBuyInfoFromCombined(CombinedRowExcel r) {
        String goods = trimToNull(r.getProductName());
        if (!StringUtils.hasText(goods)) return null; // 没有商品名则认为该行不是商品行

        BuyInfoDO info = new BuyInfoDO();
        info.setGoods(truncate(goods, 32));
        info.setAttr(truncate(trimToNull(r.getAttr()), 64));
        info.setUnit(truncate(trimToNull(r.getUnit()), 32));
        info.setWarehouse(trimToNull(r.getWarehouse()));
        info.setBatch(trimToNull(r.getBatchNo()));

        if (StringUtils.hasText(r.getProductionDate())) {
            info.setMfd(parseToLocalDateTime(r.getProductionDate()));
        }

        info.setPrice(parseToBigDecimalSafe(r.getUnitPrice()));
        info.setNums(parseToBigDecimalSafe(r.getQuantity()));
        info.setSerial(trimToNull(r.getSerialNo()));

        // 折扣率(%), 折扣额, 金额, 税率(%), 税额, 价税合计
        info.setDiscount(parsePercentOrNumber(r.getDiscountRate())); // 折扣率：保留原值（例如 5 表示 5%）
        info.setDsc(parseToBigDecimalSafe(r.getDiscountAmount()));  // 折扣额
        info.setTotal(parseToBigDecimalSafe(r.getItemTotal()));     // 行金额
        info.setTax(parsePercentOrNumber(r.getTaxRate()));         // 税率
        info.setTat(parseToBigDecimalSafe(r.getTaxAmount()));     // 税额
        info.setTpt(parseToBigDecimalSafe(r.getTotalWithTax()));  // 价税合计

        info.setData(trimToNull(r.getProductRemark())); // 商品备注

        // retreat 等默认 0
        info.setRetreat(info.getRetreat() == null ? BigDecimal.ZERO : info.getRetreat());

        // 以下为补充的非空字段（测试用例值）
        // 1. id：非空主键，生成32位UUID（测试用，保证唯一性）
        info.setId(UUID.randomUUID().toString().replaceAll("-", ""));

        // 2. pid：非空，所属ID（关联采购单ID，测试用固定前缀+随机数）
        info.setPid("test_buy_id_" + System.currentTimeMillis()); // 实际应关联对应的buy表id

        // 补默认非空值（与你原实现保持一致）
        if (info.getDiscount() == null) info.setDiscount(new BigDecimal("0.00"));
        if (info.getDsc() == null) info.setDsc(new BigDecimal("0.0000"));
        if (info.getTax() == null) info.setTax(new BigDecimal("0.00"));
        if (info.getTat() == null) info.setTat(new BigDecimal("0.0000"));
        if (info.getPrice() == null) info.setPrice(new BigDecimal("0.0000"));
        if (info.getNums() == null) info.setNums(new BigDecimal("1.0000"));
        if (info.getTotal() == null) info.setTotal(new BigDecimal("0.0000"));
        if (info.getTpt() == null) info.setTpt(new BigDecimal("0.0000"));


        return info;
    }

    // -------------------- 辅助解析方法 --------------------

    private static String trimToNull(String s) {
        if (s == null) return null;
        String t = s.trim();
        return t.isEmpty() ? null : t;
    }

    private static String truncate(String s, int max) {
        if (s == null) return null;
        return s.length() <= max ? s : s.substring(0, max);
    }

    /**
     * 将常见带格式数字字符串（"1,234.56", "￥1,234.56", "5%"）解析为 BigDecimal（对带百分号的，去掉%并返回数值）
     * 若为空或解析失败返回 BigDecimal.ZERO（或按需返回 null）
     */
    private static BigDecimal parseToBigDecimalSafe(String s) {
        if (!StringUtils.hasText(s)) return BigDecimal.ZERO;
        try {
            String t = s.replace(",", "").replace("￥", "").replace("¥", "").trim();
            // 如果形如 "5%"，去掉 %
            if (t.endsWith("%")) t = t.substring(0, t.length() - 1).trim();
            if (t.isEmpty()) return BigDecimal.ZERO;
            return new BigDecimal(t);
        } catch (Exception e) {
            // 解析失败返回 0（如需抛出异常改这里）
            return BigDecimal.ZERO;
        }
    }

    /**
     * 对百分比字段（"5%" 或 "5"）保留数值（不除以100）
     * 若想保存为小数（0.05），请除以 100
     */
    private static BigDecimal parsePercentOrNumber(String s) {
        return parseToBigDecimalSafe(s);
    }

    /**
     * 接受多种日期格式：yyyy-MM-dd, yyyy/MM/dd, yyyy-MM-dd HH:mm:ss 等；若为空或失败返回 null
     */
    private static LocalDateTime parseToLocalDateTime(String s) {
        if (!StringUtils.hasText(s)) return null;
        String t = s.trim();
        try {
            // 常见：yyyy-MM-dd 或 yyyy/MM/dd
            if (t.matches("^\\d{4}[-/]\\d{1,2}[-/]\\d{1,2}$")) {
                String normalized = t.replace("/", "-");
                LocalDate d = LocalDate.parse(normalized, DateTimeFormatter.ofPattern("yyyy-M-d"));
                return d.atStartOfDay();
            }
            // 带时间
            if (t.matches("^\\d{4}-\\d{1,2}-\\d{1,2}\\s+\\d{1,2}:\\d{2}(:\\d{2})?$")) {
                DateTimeFormatter f = DateTimeFormatter.ofPattern(t.length() > 16 ? "yyyy-M-d H:mm:ss" : "yyyy-M-d H:mm");
                return LocalDateTime.parse(t, f);
            }
            // 如果是数字（Excel 日期序列号）示例： "44197.0" —— 不处理此情况，若需要可扩展
            // ISO fallback
            return LocalDateTime.parse(t);
        } catch (Exception ex) {
            // 兜底：尝试解析为 LocalDate
            try {
                LocalDate d = LocalDate.parse(t, DateTimeFormatter.ISO_LOCAL_DATE);
                return d.atStartOfDay();
            } catch (Exception ex2) {
                return null;
            }
        }
    }

    /**
     * 检验单据必填字段
     */
    private List<String> validateBuyLevel(CombinedRowExcel r) {
        List<String> errs = new ArrayList<>();
        if (isBlank(r.getSupplier())) errs.add("供应商");
        if (isBlank(r.getBillDate())) errs.add("单据日期");
        if (isBlank(r.getBillNumber())) errs.add("单据编号");
        if (isBlank(r.getActualAmount())) errs.add("实际金额");
        if (isBlank(r.getPaidAmount())) errs.add("实付金额");
        if (isBlank(r.getAccount())) errs.add("结算账户");
        return errs;
    }
    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    /**
     * 检验商品必填字段
     */
    private List<String> validateProductLevel(CombinedRowExcel r) {
        List<String> errs = new ArrayList<>();
        if (isBlank(r.getProductName())) errs.add("商品名称");
        if (isBlank(r.getWarehouse())) errs.add("仓库");
        if (isBlank(r.getUnitPrice())) errs.add("单价");
        if (isBlank(r.getQuantity())) errs.add("数量");
        if (isBlank(r.getDiscountRate())) errs.add("折扣率(%)");
        if (isBlank(r.getTaxRate())) errs.add("税率(%)");
        return errs;
    }
}
