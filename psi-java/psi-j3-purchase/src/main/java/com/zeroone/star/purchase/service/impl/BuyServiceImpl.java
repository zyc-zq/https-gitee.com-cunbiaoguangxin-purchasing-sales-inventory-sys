package com.zeroone.star.purchase.service.impl;

import com.alibaba.excel.EasyExcel;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.purchase.excel.CombinedRowExcel;
import com.zeroone.star.purchase.DO.BuyDO;
import com.zeroone.star.purchase.DO.BuyInfoDO;
import com.zeroone.star.purchase.excel.BuySimpleExcel;
import com.zeroone.star.purchase.excel.BuyInfoSimpleExcel;
import com.zeroone.star.purchase.mapper.BuyInfoMapper;
import com.zeroone.star.purchase.mapper.BuyMapper;
import com.zeroone.star.purchase.service.IBuyInfoService;
import com.zeroone.star.purchase.service.IBuyService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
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
    private EasyExcelComponent excelComponent;
    @Resource
    private BuyInfoMapper buyInfoMapper;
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
        // 2. 用 EasyExcel 先写到临时内存流
        try (ByteArrayOutputStream tmpBaos = new ByteArrayOutputStream()) {
            // 使用 EasyExcel 写模型（注解、converter 会生效）
            EasyExcel.write(tmpBaos, BuySimpleExcel.class)
                    .sheet("采购单")
                    .doWrite(buySimpleExcels);

            // 3. 把内存流内容装成 POI 的 Workbook，方便精细化处理
            try (InputStream is = new ByteArrayInputStream(tmpBaos.toByteArray());
                 Workbook workbook = new XSSFWorkbook(is)) {

                Sheet sheet = workbook.getSheetAt(0);

                // 4. 计算表头的列数（原始 header 在第 0 行）
                Row origHeaderRow = sheet.getRow(0);
                int lastCellNum = (origHeaderRow == null) ? 0 : origHeaderRow.getLastCellNum(); // 注意 getLastCellNum 返回 short，可能为 -1

                if (lastCellNum <= 0) {
                    // 空表，直接写回
                    workbook.write(finalOutputStream);
                    finalOutputStream.flush();
                    return;
                }

                // 5. 将现有行下移 1 行（把 header+数据整体下移，给 title 留出第0行）
                int lastRowIndex = sheet.getLastRowNum();
                sheet.shiftRows(0, lastRowIndex, 1, true, false);

                // 6. 创建 title 行（第 0 行），合并到最后一列
                Row titleRow = sheet.createRow(0);
                Cell titleCell = titleRow.createCell(0);
                titleCell.setCellValue("采购单列表");

                // 7. 合并单元格（0,0, 0, lastCellNum-1）
                sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, lastCellNum - 1));
                // 设置 title 行高度（可选）
                titleRow.setHeightInPoints(24);

                // 8. 创建样式：title 12 号居中
                CellStyle titleStyle = workbook.createCellStyle();
                Font titleFont = workbook.createFont();
                titleFont.setFontHeightInPoints((short) 12);
                titleFont.setBold(true);
                // 水平、垂直居中
                titleStyle.setAlignment(HorizontalAlignment.CENTER);
                titleStyle.setVerticalAlignment(VerticalAlignment.CENTER);
                titleStyle.setFont(titleFont);
                titleCell.setCellStyle(titleStyle);

                // 9. 创建通用数据样式（含表头），字体大小 11
                CellStyle dataStyle = workbook.createCellStyle();
                Font dataFont = workbook.createFont();
                dataFont.setFontHeightInPoints((short) 11);
                dataStyle.setFont(dataFont);
                // 可选：包裹文本
                dataStyle.setWrapText(true);
                // 对齐（根据需要）
                dataStyle.setVerticalAlignment(VerticalAlignment.CENTER);
                dataStyle.setAlignment(HorizontalAlignment.LEFT);

                // 10. 对表头（现在位于第 1 行）与数据行（第 2 行起）统一应用 dataStyle
                int newLastRow = sheet.getLastRowNum();
                for (int r = 1; r <= newLastRow; r++) {
                    Row row = sheet.getRow(r);
                    if (row == null) continue;
                    for (int c = 0; c < lastCellNum; c++) {
                        Cell cell = row.getCell(c);
                        if (cell == null) {
                            cell = row.createCell(c);
                        }
                        cell.setCellStyle(dataStyle);
                        // 如果需要对数字/日期进行特殊格式化，可以在这里根据 cell 类型或字段名设置 DataFormat
                    }
                }

                // 11. 把每一列的宽度加倍（使用当前宽度 * 2）
                for (int c = 0; c < lastCellNum; c++) {
                    int curWidth = sheet.getColumnWidth(c);
                    // 避免宽度为 0 的列造成无变化，设置最小宽度
                    if (curWidth <= 0) {
                        // 设置一个合理的默认宽度（例如 16 字符）
                        sheet.setColumnWidth(c, 16 * 256);
                    } else {
                        long newWidth = (long) curWidth * 2;
                        // POI 方法参数是 int，确保范围不溢出
                        if (newWidth > Integer.MAX_VALUE) {
                            newWidth = Integer.MAX_VALUE;
                        }
                        sheet.setColumnWidth(c, (int) newWidth);
                    }
                }

                // 12. 最后把 workbook 写到最终输出流
                workbook.write(finalOutputStream);
                finalOutputStream.flush();
            }

        } catch (IOException ex) {
            // 你可以换成自定义异常并在 ControllerAdvice 中处理
            throw new RuntimeException("导出采购单报表失败", ex);
        }

    }

    /**
     * 导出采购单detail报表
     * author: 小阳
     */
    public void exportPurchaseNoteDetailStreaming(List<String> ids, ByteArrayOutputStream baos) {
        // 1. 查数据库获取DO数据
        List<BuyInfoDO> buyInfoDOS = buyInfoMapper.selectBatchIds(ids);
        // 2. 把DO转为Excel数据
        List<BuyInfoSimpleExcel> buyInfoSimpleExcels = msPurchaseMapper.buyInfosToBuyInfoExcels(buyInfoDOS);
        // 3. TODO 远程调用good服务查询商品名称，补充到excel数据中
        // 4. 调用组件把数据写到输出流中
        try (ZipOutputStream zos = new ZipOutputStream(baos)) {
            int idx = 1;
            for (BuyInfoSimpleExcel excelItem : buyInfoSimpleExcels) {
                // 构造每个 entry 的名字（可按需改为采购单号或 id）
                String pid = excelItem.getPid();
                String entryName = String.format("采购单-%s-%02d.xlsx",
                        pid == null ? String.valueOf(idx) : pid,
                        idx);

                // 把单个 Excel 写到内存流
                try (ByteArrayOutputStream singleExcelBaos = new ByteArrayOutputStream()) {
                    EasyExcel.write(singleExcelBaos, BuyInfoSimpleExcel.class)
                            .sheet("采购单"+ pid +"详情")
                            .doWrite(Collections.singletonList(excelItem));
                    byte[] excelBytes = singleExcelBaos.toByteArray();

                    // 写入 zip entry
                    ZipEntry zipEntry = new ZipEntry(entryName);
                    zos.putNextEntry(zipEntry);
                    zos.write(excelBytes);
                    zos.closeEntry();
                }

                idx++;
            }
            // finish 不一定必须，但显式调用更清晰
            zos.finish();
        } catch (IOException e) {
            throw new RuntimeException("导出 detail zip 失败", e);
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
