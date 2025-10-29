package com.zeroone.star.reportmanagement.mapper.procurementreport;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.dto.j5.procurementreport.PurchaseOrderTrackingFormDTO;
import com.zeroone.star.project.query.j5.procurementreport.PurchaseOrderTrackingFormQuery;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author yu
 * @date 2025/10/23
 */
public interface PurchaseOrderTrackingFormMapper {

    /**
     * 分页查询采购订单跟踪表
     * @param page  MyBatis-Plus 分页对象
     * @param query 查询条件
     * @return 分页结果
     */
    Page<PurchaseOrderTrackingFormDTO> selectPurchaseOrderTrackingForm(
            Page<PurchaseOrderTrackingFormDTO> page,
            @Param("query") PurchaseOrderTrackingFormQuery query
    );

    /**
     * 用于导出的方法，返回 List
     * @param query 查询条件
     * @return
     */
    List<PurchaseOrderTrackingFormDTO> selectAllForExport(
            @Param("query") PurchaseOrderTrackingFormQuery query
    );
}
