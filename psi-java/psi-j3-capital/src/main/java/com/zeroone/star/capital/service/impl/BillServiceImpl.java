package com.zeroone.star.capital.service.impl;

import cn.hutool.core.date.DateTime;
import com.alibaba.excel.EasyExcel;
import com.zeroone.star.capital.DO.BillDO;
import com.zeroone.star.capital.mapper.BillMapper;

import com.zeroone.star.capital.service.IBillService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * <p>
 * 核销单 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Service
@Slf4j
public class BillServiceImpl extends ServiceImpl<BillMapper, BillDO> implements IBillService {

    @Resource
    BillMapper billMapper;

    @Resource
    EasyExcelComponent excel;


    /**
     * 导出简单报表
     * @author 小王
     * @param ids 核销单ID列表
     * @return
     */
    @Override
    public ResponseEntity<byte[]> exportBill(List<String> ids) {
        try {
            // 1. 准备数据
            List<BillDO> billDOS = billMapper.selectBatchIds(ids);
            if (billDOS == null || billDOS.isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("未找到对应的核销单数据".getBytes());
            }

            // 2. 定义表头
            List<List<String>> headList = Arrays.asList(
                    Collections.singletonList("所属组织"),
                    Collections.singletonList("客户"),
                    Collections.singletonList("供应商"),
                    Collections.singletonList("单据时间"),
                    Collections.singletonList("单据编号"),
                    Collections.singletonList("核销类型"),
                    Collections.singletonList("核销金额"),
                    Collections.singletonList("关联人员"),
                    Collections.singletonList("审核状态"),
                    Collections.singletonList("制单人"),
                    Collections.singletonList("备注信息")
            );

            // 3. 创建日期格式化器
            SimpleDateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd");

            // 4. 转换为二维行数据
            List<List<Object>> rowList = new ArrayList<>();
            for (BillDO bill : billDOS) {
                // 核销类型转换（Integer类型：0-4）
                Integer type = bill.getType();
                String typeDesc = "";
                if (type != null) {
                    switch (type) {
                        case 0: typeDesc = "预收冲应收"; break;
                        case 1: typeDesc = "预付冲应付"; break;
                        case 2: typeDesc = "应收冲应付"; break;
                        case 3: typeDesc = "销退冲销售"; break;
                        case 4: typeDesc = "购退冲采购"; break;
                        default: typeDesc = "未知";
                    }
                }

                // 审核状态转换（Integer类型：0-1）
                String examineDesc = "";
                if (bill.getExamine() != null) {
                    examineDesc = bill.getExamine() == 1 ? "已审核" : "未审核";
                }

                // 日期格式化
                String timeStr = "";
                if (bill.getTime() != null) {
                    timeStr = dateFormatter.format(bill.getTime());
                }

                rowList.add(Arrays.asList(
                        bill.getFrame() != null ? bill.getFrame() : "",
                        bill.getCustomer() != null ? bill.getCustomer() : "",
                        bill.getSupplier() != null ? bill.getSupplier() : "",
                        timeStr,
                        bill.getNumber() != null ? bill.getNumber() : "",
                        typeDesc,
                        bill.getPmy() != null ? bill.getPmy().setScale(2, BigDecimal.ROUND_HALF_UP).toPlainString() : "",
                        bill.getPeople() != null ? bill.getPeople() : "",
                        examineDesc,
                        bill.getUser() != null ? bill.getUser() : "",
                        bill.getData() != null ? bill.getData() : ""
                ));
            }

            // 5. 计算统计信息
            int totalCount = billDOS.size();
            BigDecimal totalAmount = billDOS.stream()
                    .map(BillDO::getPmy)
                    .filter(Objects::nonNull)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            // 6. 添加统计行
            List<Object> statsRow = new ArrayList<>();
            statsRow.add("总数:" + totalCount);
            statsRow.add("总核销金额:" + totalAmount.setScale(2, BigDecimal.ROUND_HALF_UP).toPlainString());
            // 第3-11列：空字符串
            for (int i = 2; i < headList.size(); i++) {
                statsRow.add("");
            }
            rowList.add(statsRow);

            // 7. 导出为 Excel
            try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
                EasyExcel.write(out)
                        .head(headList)
                        .sheet("核销单列表")
                        .doWrite(rowList);

                byte[] bytes = out.toByteArray();

                String filename = "核销单列表-" + DateTime.now().toString("yyyyMMddHHmmss") + ".xlsx";

                HttpHeaders headers = new HttpHeaders();
                headers.setContentDisposition(ContentDisposition.builder("attachment")
                        .filename(filename, StandardCharsets.UTF_8)
                        .build());
                headers.setContentType(MediaType.parseMediaType(
                        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
                headers.setContentLength(bytes.length);
                headers.setCacheControl("no-cache, no-store, must-revalidate");

                return new ResponseEntity<>(bytes, headers, HttpStatus.OK);
            }
        } catch (Exception e) {
            log.error("导出核销单简易报表失败", e);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(("导出失败：" + e.getMessage()).getBytes());
        }
    }
}
