package com.zeroone.star.reportmanagement.mapper.salesreport;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.dto.j5.salesreport.SalesOrderTrackingFormDTO;
import com.zeroone.star.project.query.j5.salesreport.SalesOrderTrackingFormQuery;
import org.apache.ibatis.annotations.Mapper;

/**
 * 销售订单跟踪表Mapper
 *
 * @author 123
 * @date 2025-10-23
 */

@Mapper
public interface SalesOrderTrackingFormMapper {

    Page<SalesOrderTrackingFormDTO> selectSalesOrderTracking(Page<SalesOrderTrackingFormDTO> page, SalesOrderTrackingFormQuery query);
}
