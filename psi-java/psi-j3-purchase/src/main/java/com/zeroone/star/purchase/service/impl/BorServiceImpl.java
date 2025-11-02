package com.zeroone.star.purchase.service.impl;

import cn.hutool.core.date.DateTime;
import com.alibaba.excel.EasyExcel;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetDTO;
import com.zeroone.star.project.dto.j3.purchase.GoodsDataDTO;
import com.zeroone.star.purchase.DO.BorDO;
import com.zeroone.star.purchase.DO.GoodsDO;
import com.zeroone.star.purchase.mapper.BorMapper;
import com.zeroone.star.purchase.mapper.GoodsMapper;
import com.zeroone.star.purchase.service.IBorService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.SneakyThrows;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

/**
 * <p>
 * 采购订单 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Service
public class BorServiceImpl extends ServiceImpl<BorMapper, BorDO> implements IBorService {

    @Resource
    EasyExcelComponent excel;

    @Resource
    BorMapper borMapper;

    @Resource
    GoodsMapper goodsMapper;

    /**
     * 导出简单报表
     * @author 小王
     * @param ids
     * @return
     */
    @SneakyThrows
    @Override
    public ResponseEntity<byte[]> exportBor(List<String> ids) {
        //TODO:准备数据dataList
        // 1. 准备数据
        List<BorDO> borDOS = borMapper.selectBatchIds(ids);
        if (borDOS == null || borDOS.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        // 2. 定义输出流
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("核销单简单报表");

        // 3. 定义表头（按需求调整列，去掉ID，调整顺序）
        String[] headers = {
                "所属组织", "供应商", "单据时间", "单据编号", "单据金额", "实际金额", "到货日期",
                "审核状态", "入库状态", "关联人员", "制单人", "备注信息"
        };

        // 4. 创建表头行并设置样式
        Row headerRow = sheet.createRow(0);
        CellStyle headerStyle = workbook.createCellStyle();
        Font headerFont = workbook.createFont();
        headerFont.setBold(true);
        headerStyle.setFont(headerFont);
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }

        // 5. 填充数据行
        int rowNum = 1;
        for (BorDO bor : borDOS) {
            Row dataRow = sheet.createRow(rowNum++);
            // 按表头顺序赋值
            dataRow.createCell(0).setCellValue(bor.getFrame() != null ? bor.getFrame() : "");
            dataRow.createCell(1).setCellValue(bor.getSupplier() != null ? bor.getSupplier() : "");
            LocalDateTime time = bor.getTime();
            dataRow.createCell(2).setCellValue(time != null ? time.toString() : "");
            dataRow.createCell(3).setCellValue(bor.getNumber() != null ? bor.getNumber() : "");
            if (bor.getTotal() != null) {
                dataRow.createCell(4).setCellValue(bor.getTotal().doubleValue());
            } else {
                dataRow.createCell(4).setCellValue("");
            }
            if (bor.getActual() != null) {
                dataRow.createCell(5).setCellValue(bor.getActual().doubleValue());
            } else {
                dataRow.createCell(5).setCellValue("");
            }
            LocalDateTime arrival = bor.getArrival();
            dataRow.createCell(6).setCellValue(arrival != null ? arrival.toString() : "");
            // 审核状态转换
            Boolean examine = bor.getExamine();
            dataRow.createCell(7).setCellValue(examine == null ? "" : (examine ? "已审核" : "未审核"));
            // 入库状态转换（假设为Integer类型，如注释的0-3）
            Object state = bor.getState();
            String stateDesc = "";
            if (state instanceof Integer) {
                switch ((Integer) state) {
                    case 0: stateDesc = "未入库"; break;
                    case 1: stateDesc = "部分入库"; break;
                    case 2: stateDesc = "已入库"; break;
                    case 3: stateDesc = "关闭"; break;
                    default: stateDesc = "未知";
                }
            }
            dataRow.createCell(8).setCellValue(stateDesc);
            dataRow.createCell(9).setCellValue(bor.getPeople() != null ? bor.getPeople() : "");
            dataRow.createCell(10).setCellValue(bor.getUser() != null ? bor.getUser() : "");
            dataRow.createCell(11).setCellValue(bor.getData() != null ? bor.getData() : "");
        }

        // 6. 计算统计信息
        int totalCount = borDOS.size();
        BigDecimal totalAmount = borDOS.stream().map(BorDO::getTotal).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal totalActual = borDOS.stream().map(BorDO::getActual).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);

        // 7. 添加统计行
        Row statsRow = sheet.createRow(rowNum);
        CellStyle statsStyle = workbook.createCellStyle();
        Font statsFont = workbook.createFont();
        statsFont.setBold(true);
        statsStyle.setFont(statsFont);
        // 合并单元格并赋值
        sheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, 0, 1));
        statsRow.createCell(0).setCellValue("总数:" + totalCount);
        statsRow.getCell(0).setCellStyle(statsStyle);

        sheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, 2, 3));
        statsRow.createCell(2).setCellValue("总单据金额:" + totalAmount);
        statsRow.getCell(2).setCellStyle(statsStyle);

        sheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, 4, 5));
        statsRow.createCell(4).setCellValue("总实际金额:" + totalActual);
        statsRow.getCell(4).setCellStyle(statsStyle);

        // 8. 调整列宽
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }

        // 9. 写入并关闭资源
        workbook.write(out);
        workbook.close();
        out.close();
        //响应给前端
        HttpHeaders Headers = new HttpHeaders();
        String filename = "bill-" + DateTime.now().toString("yyyyMMddHHmmss") + ".xlsx";
        Headers.setContentDispositionFormData("attachment", filename);
        Headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        ResponseEntity<byte[]> res = new ResponseEntity<>(out.toByteArray(), Headers, HttpStatus.CREATED);
        return res;
    }

    /**
     * 导入数据
     * @author 小王
     * @param file
     */
    @Override
    public Boolean importBor(MultipartFile file) {
        try {
            // 1. 用 EasyExcel 一次性读取所有行
            List<Map<Integer, String>> rows = EasyExcel.read(file.getInputStream())
                    .sheet(0)
                    .doReadSync();

            // 2. 准备一个 Map，用单号分组（主表信息只保留一条）
            Map<String, Map<String, Object>> orderMap = new LinkedHashMap<>();
            // 这个 List 保存所有商品行
            List<Map<String, Object>> itemList = new ArrayList<>();

            for (Map<Integer, String> row : rows) {
                // ⚠️ 这里根据 Excel 实际列顺序取值 TODO:按照顺序修改字段
                String supplier = row.get(0);
                String orderDate = row.get(1);
                String orderNo = row.get(2);
                String orderAmount = row.get(3);
                String actualAmount = row.get(4);
                String relatedUser = row.get(5);
                String logistics = row.get(6);
                String remark = row.get(7);

                String productName = row.get(8);
                String unit = row.get(9);
                String warehouse = row.get(10);
                String price = row.get(11);
                String quantity = row.get(12);
                String amount = row.get(13);
                String taxRate = row.get(14);
                String taxAmount = row.get(15);
                String totalAmount = row.get(16);

                // 主表去重：按“单号”保存一条
                if (!orderMap.containsKey(orderNo)) {
                    Map<String, Object> order = new HashMap<>();
                    order.put("supplier", supplier);
                    order.put("orderDate", orderDate);
                    order.put("orderNo", orderNo);
                    order.put("orderAmount", orderAmount);
                    order.put("actualAmount", actualAmount);
                    order.put("relatedUser", relatedUser);
                    order.put("logistics", logistics);
                    order.put("remark", remark);
                    orderMap.put(orderNo, order);
                }

                // 构造子表数据
                Map<String, Object> item = new HashMap<>();
                item.put("orderNo", orderNo);
                item.put("productName", productName);
                item.put("unit", unit);
                item.put("warehouse", warehouse);
                item.put("price", price);
                item.put("quantity", quantity);
                item.put("amount", amount);
                item.put("taxRate", taxRate);
                item.put("taxAmount", taxAmount);
                item.put("totalAmount", totalAmount);
                itemList.add(item);
            }

            // 3. TODO:插入数据库（这里只展示伪代码，你替换成实际 mapper 调用）

            // TODO插入主表
            for (Map<String, Object> order : orderMap.values()) {
                // 例：purchaseOrderMapper.insert(order);
                borMapper.insert((BorDO) order);
                System.out.println("插入主表：" + order);
            }

            // TODO插入子表
            for (Map<String, Object> item : itemList) {
                // 例：purchaseItemMapper.insert(item);
                goodsMapper.insert((GoodsDO) item);
                System.out.println("插入子表：" + item);
            }

        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }
}
