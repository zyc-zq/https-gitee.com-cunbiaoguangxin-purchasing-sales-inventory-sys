package com.zeroone.star.reportmanagement.mapper.salesreport;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.dto.j5.salesreport.SalesOrderTrackingFormDTO;
import com.zeroone.star.project.query.j5.salesreport.SalesOrderTrackingFormQuery;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 销售订单跟踪表Mapper
 *
 * @author leyu
 * @date 2025-10-23
 */

@Mapper
public interface SalesOrderTrackingFormMapper {

    /**
     * 带分页的条件查询
     * @param page 分页信息
     * @param query 查询条件
     * @return 返回分页后的销售订单跟踪 DTO 列表，封装在 Page 对象中
     */
    Page<SalesOrderTrackingFormDTO> selectSalesOrderTracking(Page<SalesOrderTrackingFormDTO> page, SalesOrderTrackingFormQuery query);

    /**
     * 不带分页的条件查询
     * @param query 查询条件
     * @return 返回符合条件的销售订单跟踪 DTO 列表
     */
    List<SalesOrderTrackingFormDTO> selectAllWithCondition(SalesOrderTrackingFormQuery query);
}
