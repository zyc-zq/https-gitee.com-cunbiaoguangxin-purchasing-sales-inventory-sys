package com.zeroone.star.purchase.service.impl;

import com.alibaba.excel.EasyExcel;
import com.zeroone.star.project.dto.j3.purchase.PurchaseOrderExcelInfoDTO;
import com.zeroone.star.purchase.mapper.PurchaseOrderReportMapper;
import com.zeroone.star.purchase.service.IPurchaseOrderReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.List;

/**
 * 采购订单报表服务实现类
 * @author: 加减法
 */
@Slf4j
@Service
public class PurchaseOrderReportServiceImpl implements IPurchaseOrderReportService {

    @Autowired
    private PurchaseOrderReportMapper purchaseOrderReportMapper;

    @Override
    public void exportPurchaseOrderReport(HttpServletResponse response) {
        try {
            //设置HTTP响应头
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");

            //设置文件名进行URL编码
            String fileName = URLEncoder.encode("采购订单详细报表", "UTF-8").replaceAll("\\+", "%20");
            response.setHeader("Content-disposition", "attachment;filename*=UTF-8''" + fileName + ".xlsx");

            //从数据库查询数据
            List<PurchaseOrderExcelInfoDTO> dataList = purchaseOrderReportMapper.selectPurchaseOrderReportData();

            //使用EasyExcel写入数据到response的输出流
            EasyExcel.write(response.getOutputStream(), PurchaseOrderExcelInfoDTO.class)
                    .sheet("采购订单详情") // 设置 Excel 中 sheet 的名称
                    .doWrite(dataList); // 写入数据

        } catch (IOException e) {
            log.error("导出采购订单报表失败:", e);
            throw new RuntimeException("导出Excel失败", e);
        }
    }
}
