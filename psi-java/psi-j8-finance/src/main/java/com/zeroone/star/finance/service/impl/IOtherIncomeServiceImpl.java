package com.zeroone.star.finance.service.impl;

import com.zeroone.star.finance.entity.Otherincomeexportdetailreportview;
import com.zeroone.star.finance.service.IOtherIncomeService;
import com.zeroone.star.finance.service.IOtherincomeexportdetailreportviewService;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.j8.finance.otherincome.OtherIncomeExportDetailedReportDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

@Service
@Slf4j
public class IOtherIncomeServiceImpl implements IOtherIncomeService {

    @Resource
    private IOtherincomeexportdetailreportviewService iOtherincomeexportdetailreportviewService;

    //用于导出excel
    @Resource
    private EasyExcelComponent excel;

    @Override
    public ResponseEntity<byte[]> exportDetailedReportExcel(List<String> iceIds, HttpServletRequest request) throws IOException {
        // 执行查询
        List<Otherincomeexportdetailreportview> viewList = iOtherincomeexportdetailreportviewService.list(iceIds);

        // 如果查询结果为空，返回404错误
        if (viewList == null || viewList.isEmpty()) {
            log.warn("export/detail: 未找到对应的单据数据, iceIds={}", iceIds);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        log.info("export/detail: 查询到{}条原始数据", viewList.size());

        // 按iceId分组，并对bill_money和money进行求和
        Map<String, List<Otherincomeexportdetailreportview>> groupedByIceId = viewList.stream()
                .collect(Collectors.groupingBy(Otherincomeexportdetailreportview::getIceId));

        log.info("export/detail: 分组后共{}个不同的iceId", groupedByIceId.size());

        // 创建ZIP输出流
        ByteArrayOutputStream zipOut = new ByteArrayOutputStream();
        ZipOutputStream zos = new ZipOutputStream(zipOut);

        // 遍历每个iceId分组，生成对应的Excel文件
        int fileIndex = 1;
        for (Map.Entry<String, List<Otherincomeexportdetailreportview>> entry : groupedByIceId.entrySet()) {
            String iceId = entry.getKey();
            List<Otherincomeexportdetailreportview> groupList = entry.getValue();

            if (groupList.isEmpty()) {
                continue;
            }

            log.info("export/detail: 处理iceId={}, 原始{}条记录", iceId, groupList.size());

            // 对每个分组进行聚合：bill_money和money求和，其他字段取第一行
            List<Otherincomeexportdetailreportview> aggregatedList = new ArrayList<>();
            Otherincomeexportdetailreportview first = groupList.get(0);

            // 创建聚合后的对象
            Otherincomeexportdetailreportview aggregated = new Otherincomeexportdetailreportview();
            aggregated.setIceId(first.getIceId());
            aggregated.setCustomer(first.getCustomer());
            aggregated.setTime(first.getTime());
            aggregated.setNumber(first.getNumber());
            aggregated.setData(first.getData());
            aggregated.setTotal(first.getTotal());
            aggregated.setAccount(first.getAccount());
            aggregated.setPeople(first.getPeople());
            aggregated.setIceInfoId(first.getIceInfoId());
            aggregated.setIceBillId(first.getIceBillId());

            // 对money和bill_money进行求和
            BigDecimal sumMoney = groupList.stream()
                    .map(view -> view.getMoney() != null ? view.getMoney() : BigDecimal.ZERO)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            aggregated.setMoney(sumMoney);

            BigDecimal sumBillMoney = groupList.stream()
                    .map(view -> view.getBillMoney() != null ? view.getBillMoney() : BigDecimal.ZERO)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            aggregated.setBillMoney(sumBillMoney);

            aggregatedList.add(aggregated);

            log.debug("export/detail: iceId={}, money求和={}, bill_money求和={}",
                    iceId, sumMoney, sumBillMoney);

            // 转换为DTO对象
            List<OtherIncomeExportDetailedReportDTO> dtoList = convertToDetailDTO(aggregatedList);

            // 生成Excel文件到内存
            ByteArrayOutputStream excelOut = new ByteArrayOutputStream();
            excel.export("其他收入单详细报表", excelOut, OtherIncomeExportDetailedReportDTO.class, dtoList);

            // 生成Excel文件名
            String excelFileName = String.format("其他收入单详细报表-%s-%s.xlsx",
                    iceId,
                    java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMddHHmmss")));

            // 将Excel文件添加到ZIP中
            ZipEntry zipEntry = new ZipEntry(excelFileName);
            zos.putNextEntry(zipEntry);
            zos.write(excelOut.toByteArray());
            zos.closeEntry();
            excelOut.close();

            fileIndex++;
        }

        // 关闭ZIP输出流
        zos.close();

        log.info("export/detail: 成功生成ZIP文件，包含{}个Excel文件", groupedByIceId.size());

        // 设置响应头
        HttpHeaders headers = new HttpHeaders();
        String filename = "其他收入单详细报表-批量(" + groupedByIceId.size() + "组)-"
                + java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) + ".zip";

        // 使用UTF-8编码处理中文文件名
        try {
            String encodedFilename = java.net.URLEncoder.encode(filename, "UTF-8").replaceAll("\\+", "%20");
            String contentDisposition = String.format("attachment; filename=\"%s\"; filename*=UTF-8''%s",
                    encodedFilename, encodedFilename);
            headers.set("Content-Disposition", contentDisposition);
        } catch (java.io.UnsupportedEncodingException e) {
            headers.setContentDispositionFormData("attachment", filename);
        }
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);

        // 返回响应
        return new ResponseEntity<>(zipOut.toByteArray(), headers, HttpStatus.OK);
    }

    /**
     * 将详细报表视图对象转换为DTO对象
     *
     * @param viewList 详细报表视图对象列表
     * @return DTO对象列表
     */
    private List<OtherIncomeExportDetailedReportDTO> convertToDetailDTO(List<Otherincomeexportdetailreportview> viewList) {
        return viewList.stream().map(view -> {
            OtherIncomeExportDetailedReportDTO dto = new OtherIncomeExportDetailedReportDTO();
            dto.setCustomer(view.getCustomer());
            dto.setTime(view.getTime());
            dto.setNumber(view.getNumber());
            // 注意：实体类中没有 iet 字段（收入类别），设置为null
            // 如果需要从其他数据源获取，可以在这里添加相应的逻辑
            dto.setIet(null);
            dto.setMoney(view.getMoney());
            dto.setData(view.getData());
            dto.setTotal(view.getTotal());
            dto.setAccount(view.getAccount());
            // DTO中的字段名是 bill_money，实体类中是 billMoney
            dto.setBill_money(view.getBillMoney());
            dto.setPeople(view.getPeople());
            return dto;
        }).collect(Collectors.toList());
    }
}
