package com.zeroone.star.reportmanagement.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.salesreport.SalesOrderTrackingFormDTO;
import com.zeroone.star.project.query.j5.salesreport.SalesOrderTrackingFormQuery;
import com.zeroone.star.reportmanagement.mapper.salesreport.SalesOrderTrackingFormMapper;
import com.zeroone.star.reportmanagement.service.SalesOrderTrackingFormService;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.List;

/**
 * 销售订单跟踪表服务实现
 *
 * @author leyu
 * @date 2025-10-23
 */

@Service
public class SalesOrderTrackingFormServiceImpl implements SalesOrderTrackingFormService {

    @Autowired
    private SalesOrderTrackingFormMapper mapper;

    @Autowired
    private EasyExcelComponent excel;

    /**
     * 带条件的分页查询
     * @param query 查询条件
     * @return PageDTO
     */
    @Override
    public PageDTO<SalesOrderTrackingFormDTO> listAllPage(SalesOrderTrackingFormQuery query) {
        Page<SalesOrderTrackingFormDTO> page = new Page<>(query.getPageIndex(), query.getPageSize());
        Page<SalesOrderTrackingFormDTO> result = mapper.selectSalesOrderTracking(page, query);

        return PageDTO.create(result);
    }

    /**
     * 将所有查询内容输出为excel的byte array
     * @param query 查询条件
     * @return excel数据的byte array
     */
    @SneakyThrows
    @Override
    public byte[] exportExcel(SalesOrderTrackingFormQuery query) {
        List<SalesOrderTrackingFormDTO> list = mapper.selectAllWithCondition(query);

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        excel.export("销售订单跟踪表", out, SalesOrderTrackingFormDTO.class, list);

        byte[] excel = out.toByteArray();
        out.close();
        return excel;

    }


}
