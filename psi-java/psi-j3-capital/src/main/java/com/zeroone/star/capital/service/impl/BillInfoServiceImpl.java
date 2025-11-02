package com.zeroone.star.capital.service.impl;

import cn.hutool.core.date.DateTime;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.zeroone.star.capital.DO.BillInfoDO;
import com.zeroone.star.capital.DO.BuyDO;
import com.zeroone.star.capital.DO.OmyDO;
import com.zeroone.star.capital.mapper.BillInfoMapper;

import com.zeroone.star.capital.mapper.BuyMapper;
import com.zeroone.star.capital.mapper.OmyMapper;
import com.zeroone.star.capital.service.IBillInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetDTO;
import com.zeroone.star.purchase.DO.BreDO;
import com.zeroone.star.purchase.DO.SellDO;
import com.zeroone.star.purchase.DO.SreDO;
import com.zeroone.star.purchase.DO.imyDO;
import com.zeroone.star.purchase.mapper.BreMapper;
import com.zeroone.star.purchase.mapper.ImyMapper;
import com.zeroone.star.purchase.mapper.SellMapper;
import com.zeroone.star.purchase.mapper.SreMapper;
import lombok.SneakyThrows;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * <p>
 * 核销单详情 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Service
public class BillInfoServiceImpl extends ServiceImpl<BillInfoMapper, BillInfoDO> implements IBillInfoService {

    @Resource
    EasyExcelComponent excel;

    @Resource
    BillInfoMapper billInfoMapper;

    @Resource
    BreMapper breMapper;

    @Resource
    BuyMapper buyMapper;

    @Resource
    ImyMapper imyMapper;

    @Resource
    OmyMapper omyMapper;

    @Resource
    SellMapper sellMapper;

    @Resource
    SreMapper sreMapper;

    /**
     * 导出详细报表
     * @author 小王
     * @param ids
     * @return
     */
    @SneakyThrows
    @Override
    public ResponseEntity<byte[]> exportBillInfo(List<String> ids) {
        //TODO:准备数据dataList
        // 1. 查询核销单数据
        List<BillInfoDO> billInfoDOS = billInfoMapper.selectBatchIds(ids);

        // 2. 按核销单ID分组
        Map<String, List<BillInfoDO>> grouped = billInfoDOS.stream()
                .collect(Collectors.groupingBy(BillInfoDO::getId));

        // 3. 定义ZIP输出流
        ByteArrayOutputStream zipOutStream = new ByteArrayOutputStream();
        ZipOutputStream zipOutputStream = new ZipOutputStream(zipOutStream);

        // 4. 遍历每个核销单
        for (String billId : grouped.keySet()) {
            List<BillInfoDO> billGroup = grouped.get(billId);
            BillInfoDO billInfo = billGroup.get(0); // 主表信息（假设同id数据一致）

            // === Excel内存输出流 ===
            ByteArrayOutputStream excelOut = new ByteArrayOutputStream();
            ExcelWriter writer = EasyExcel.write(excelOut).build();
            WriteSheet sheet = EasyExcel.writerSheet("核销单-" + billId).build();

            // ================== 一、主表信息行 ==================
            List<List<String>> mainInfoRow = new ArrayList<>();
            mainInfoRow.add(Arrays.asList(
                    "客户:" + (billInfo.getPid() != null ? billInfo.getPid() : "理想"),
                    "供应商:",
                    "单据日期:" + LocalDate.now(),
                    "单据编号:" + (billInfo.getSource() != null ? billInfo.getSource() : "未知")
            ));
            writer.write(mainInfoRow, sheet);

            // 空行
            writer.write(Collections.singletonList(Collections.singletonList("")), sheet);

            // ================== 二、表头 ==================
            List<List<String>> header = new ArrayList<>();
            header.add(Arrays.asList("核销类型", "单据类型", "单据日期", "单据编号", "单据金额", "已核销", "未核销", "核销金额"));
            writer.write(header, sheet);

            // ================== 三、明细行 ==================
            List<List<String>> rows = new ArrayList<>();

            for (BillInfoDO detail : billGroup) {
                String hxType = detail.getBill();   // 核销类型，比如“预收冲应收”
                String sourceId = detail.getSource(); // 关联单据号
                BigDecimal amount = detail.getMoney() != null ? detail.getMoney() : BigDecimal.ZERO;

                // ====== 1. 动态查询不同表数据 ======
                LocalDate docDate = null;
                BigDecimal docMoney = BigDecimal.ZERO;
                String docType = "";
                Object related = null;

                switch (hxType) {
                    case "预收冲应收":
                        if (sourceId.startsWith("SKD")) { // 收款单
                            related = imyMapper.selectOne(
                                    new LambdaQueryWrapper<imyDO>().eq(imyDO::getNumber, sourceId)
                            );
                            docType = "收款单";
                        } else if (sourceId.startsWith("XSD")) { // 销售单
                            related = sellMapper.selectOne(
                                    new LambdaQueryWrapper<SellDO>().eq(SellDO::getNumber, sourceId)
                            );
                            docType = "销售单";
                        }
                        break;

                    case "预付冲应付":
                        if (sourceId.startsWith("FKD")) { // 付款单
                            related = omyMapper.selectOne(
                                    new LambdaQueryWrapper<OmyDO>().eq(OmyDO::getNumber, sourceId)
                            );
                            docType = "付款单";
                        } else if (sourceId.startsWith("CGD")) { // 采购单
                            related = buyMapper.selectOne(
                                    new LambdaQueryWrapper<BuyDO>().eq(BuyDO::getNumber, sourceId)
                            );
                            docType = "采购单";
                        }
                        break;

                    case "应收冲应付":
                        if (sourceId.startsWith("XSD")) {
                            related = sellMapper.selectOne(
                                    new LambdaQueryWrapper<SellDO>().eq(SellDO::getNumber, sourceId)
                            );
                            docType = "销售单";
                        } else if (sourceId.startsWith("CGD")) {
                            related = buyMapper.selectOne(
                                    new LambdaQueryWrapper<BuyDO>().eq(BuyDO::getNumber, sourceId)
                            );
                            docType = "采购单";
                        }
                        break;

                    case "销退冲销售":
                        if (sourceId.startsWith("XTD")) {
                            related = sreMapper.selectOne(
                                    new LambdaQueryWrapper<SreDO>().eq(SreDO::getNumber, sourceId)
                            );
                            docType = "销退单";
                        } else if (sourceId.startsWith("XSD")) {
                            related = sellMapper.selectOne(
                                    new LambdaQueryWrapper<SellDO>().eq(SellDO::getNumber, sourceId)
                            );
                            docType = "销售单";
                        }
                        break;

                    case "购退冲采购":
                        if (sourceId.startsWith("CGT")) {
                            related = breMapper.selectOne(
                                    new LambdaQueryWrapper<BreDO>().eq(BreDO::getNumber, sourceId)
                            );
                            docType = "购退单";
                        } else if (sourceId.startsWith("CGD")) {
                            related = buyMapper.selectOne(
                                    new LambdaQueryWrapper<BuyDO>().eq(BuyDO::getNumber, sourceId)
                            );
                            docType = "采购单";
                        }
                        break;

                    default:
                        docType = "未知单据";
                }

                // ====== 2. 提取字段（若查不到则兜底） ======
                if (related != null) {
                    try {
                        // 获取字段值
                        Method timeMethod = related.getClass().getMethod("getTime");
                        Method totalMethod = related.getClass().getMethod("getTotal");
                        Method nucleusMethod = related.getClass().getMethod("getNucleus");

                        // 读取字段值
                        LocalDateTime timeValue = (LocalDateTime) timeMethod.invoke(related);
                        docDate = timeValue != null ? timeValue.toLocalDate() : LocalDate.now();

                        BigDecimal totalValue = (BigDecimal) totalMethod.invoke(related);
                        docMoney = totalValue != null ? totalValue : BigDecimal.ZERO;

                        Integer nucleusValue = (Integer) nucleusMethod.invoke(related);

                        // ====== 计算核销状态金额 ======
                        BigDecimal hxMoney = BigDecimal.ZERO;        // 已核销金额
                        BigDecimal unHxMoney = docMoney;             // 未核销金额

                        if (nucleusValue != null) {
                            switch (nucleusValue) {
                                case 1: // 部分核销
                                    // 这里如果系统中没有核销明细表，只能估算为：已核销 = 本次核销金额
                                    hxMoney = amount;
                                    unHxMoney = docMoney.subtract(hxMoney);
                                    break;
                                case 2: // 已核销
                                    hxMoney = docMoney;
                                    unHxMoney = BigDecimal.ZERO;
                                    break;
                                case 0: // 未核销
                                default:
                                    hxMoney = BigDecimal.ZERO;
                                    unHxMoney = docMoney;
                            }
                        }

                        // ====== 3. 组装 Excel 明细行 ======
                        rows.add(Arrays.asList(
                                hxType,                           // 核销类型
                                docType,                          // 单据类型
                                docDate.toString(),               // 单据日期
                                sourceId,                         // 单据编号
                                docMoney.toPlainString(),         // 单据金额
                                hxMoney.toPlainString(),          // ✅ 已核销
                                unHxMoney.toPlainString(),        // ✅ 未核销
                                amount.toPlainString()            // 本次核销金额
                        ));

                    } catch (Exception e) {
                        log.warn("反射提取单据信息失败: {}");
                        // ====== 出错兜底 ======
                        docDate = LocalDate.now();
                        docMoney = amount;

                        rows.add(Arrays.asList(
                                hxType,
                                docType,
                                docDate.toString(),
                                sourceId,
                                docMoney.toPlainString(),
                                "0",
                                docMoney.toPlainString(),
                                amount.toPlainString()
                        ));
                    }
                } else {
                    // ====== 查不到关联单据兜底 ======
                    docDate = LocalDate.now();
                    docMoney = amount;
                    rows.add(Arrays.asList(
                            hxType,
                            docType,
                            docDate.toString(),
                            sourceId,
                            docMoney.toPlainString(),
                            "0",
                            docMoney.toPlainString(),
                            amount.toPlainString()
                    ));
                }

            }

            writer.write(rows, sheet);


            // ================== 四、汇总信息 ==================
            // 模拟查询汇总信息（真实情况可从其他表查询）
            String hxType = billInfo.getBill();
            String hxMoney = billInfo.getMoney() != null ? billInfo.getMoney().toPlainString() : "0";
            String relatedPerson = "jack"; // 这里你可以再查表获取
            String remark = "无";

            writer.write(Collections.singletonList(Collections.singletonList("")), sheet); // 空行
            List<List<String>> summary = new ArrayList<>();
            summary.add(Arrays.asList(
                    "核销类型:" + hxType,
                    "核销金额:" + hxMoney,
                    "关联人员:" + relatedPerson,
                    "备注信息:" + remark
            ));
            writer.write(summary, sheet);

            writer.finish();

            // ================== 写入ZIP ==================
            String fileName = "核销单-" + billId + ".xlsx";
            ZipEntry entry = new ZipEntry(fileName);
            zipOutputStream.putNextEntry(entry);
            zipOutputStream.write(excelOut.toByteArray());
            zipOutputStream.closeEntry();

            excelOut.close();
        }

        zipOutputStream.close();

        //响应给前端
        HttpHeaders headers = new HttpHeaders();
        String filename = "billInfo-" + DateTime.now().toString("yyyyMMddHHmmss") + ".xlsx";
        headers.setContentDispositionFormData("attachment", filename);
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        ResponseEntity<byte[]> res = new ResponseEntity<>(zipOutStream.toByteArray(), headers, HttpStatus.CREATED);
        return res;
    }
}
