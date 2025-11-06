package com.zeroone.star.purchase.service.impl;

import com.zeroone.star.project.dto.j3.purchase.PurchaseReturnDetailReportDTO;
import com.zeroone.star.purchase.DO.BreDO;
import com.zeroone.star.purchase.mapper.BreMapper;
import com.zeroone.star.purchase.service.IBreService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.purchase.utils.PurchaseDetailExcelExportUtil;
import com.zeroone.star.purchase.utils.PurchaseExcelExportDetailUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * <p>
 * 采购退货单 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Service
@Slf4j
public class BreServiceImpl extends ServiceImpl<BreMapper, BreDO> implements IBreService {

    @Resource
    private BreMapper breMapper;

    @Resource
    private PurchaseExcelExportDetailUtil exportDetailUtil;


    /**
     * 批量导出采购退货单详细报表
     * @param ids 采购退货单id列表
     * @return 响应实体
     * @author 简单点
     * @since 2025/10/27
     */
    @Override
    public ResponseEntity<byte[]> exportBreInfo(List<String> ids) {
        // 1. 检查采购退货单id列表是否为空
        if (ids == null || ids.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        // 2. 封装查询结果
        List<PurchaseReturnDetailReportDTO> reportDTOList = breMapper.exportBreInfo(ids);
        // 3. 判断查询结果是否为空
        if (reportDTOList == null || reportDTOList.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        log.info("查询到 {} 条记录", reportDTOList.size());
        try {
            // 4. 创建ZIP文件
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ZipOutputStream zos = new ZipOutputStream(baos);
            // 5. 按单据分组（同一个单据编号可能有多个商品）
            Map<String, List<PurchaseReturnDetailReportDTO>> groupedByNumber = reportDTOList.stream()
                    .collect(Collectors.groupingBy(dto ->
                            dto.getNumber() != null ? dto.getNumber() : "unknown"));
            // 6. 为每个单据创建Excel文件
            for (Map.Entry<String, List<PurchaseReturnDetailReportDTO>> entry : groupedByNumber.entrySet()) {
                String number = entry.getKey();
                List<PurchaseReturnDetailReportDTO> items = entry.getValue();
                if (!items.isEmpty()) {
                    PurchaseReturnDetailReportDTO firstItem = items.get(0);
                    String fileName = String.format("采购退货单_%s_%s.xlsx",
                            getSafeString(firstItem.getSupplier()),
                            number);
                    // 使用EasyExcel生成Excel文件
                    byte[] excelBytes = exportDetailUtil.createExcelForBre(
                            firstItem,
                            getSafeString(firstItem.getSupplier()),
                            getSafeString(firstItem.getTime()),
                            number
                    );
                    // 将Excel文件写入ZIP
                    ZipEntry zipEntry = new ZipEntry(fileName);
                    zos.putNextEntry(zipEntry);
                    zos.write(excelBytes);
                    zos.closeEntry();
                    log.info("生成Excel文件: {}", fileName);
                }
            }
            zos.finish();
            zos.close();
            // 7. 构建响应
            byte[] zipBytes = baos.toByteArray();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            String timestamp = String.valueOf(System.currentTimeMillis());
            String originalFileName = "采购退货单详细报表_" + timestamp + ".zip";
            String zipFileName = URLEncoder.encode(originalFileName, StandardCharsets.UTF_8.toString());
            headers.setContentDispositionFormData("attachment", zipFileName);
            headers.setContentLength(zipBytes.length);
            log.info("ZIP文件生成成功，大小: {} bytes", zipBytes.length);
            return new ResponseEntity<>(zipBytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            log.error("导出Excel失败", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(("导出失败: " + e.getMessage()).getBytes());
        }

    }


    /**
     * 获取安全的字符串
     * @param value 待处理的字符串
     * @return 安全的字符串
     * @author 简单点
     * @since 2025/10/27
     */
    private String getSafeString(String value) {
        return value == null ? "" : value;
    }
}
