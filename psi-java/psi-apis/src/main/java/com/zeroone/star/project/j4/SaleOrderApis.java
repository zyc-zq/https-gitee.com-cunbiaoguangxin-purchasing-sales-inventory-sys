package com.zeroone.star.project.j4;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderListDTO;
import com.zeroone.star.project.query.j4.sale.SaleOrderQuery;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.List;

/**
 * <p>
 * 描述：销售管理-销售订单接口
 * </p>
 * <p>版权：&copy;01星球</p>
 * <p>地址：01星球总部</p>
 * @author 阿伟学长
 * @version 1.0.0
 */
public interface SaleOrderApis {

    /**
     * 获取销售订单列表（条件+分页）
     */
    JsonVO<PageDTO<SaleOrderListDTO>> saleOrdersList(SaleOrderQuery query);

    /**
     * 获取指定销售订单详情
     */
    JsonVO<SaleOrderListDTO> saleOrderDetail(String id);

    /**
     * 导出销售订单简单报表
     */
    ResponseEntity<byte[]> exportSimpleSaleOrders(List<String> ids);
    /**
     * 导出销售订单详情报表
     */
    ResponseEntity<byte[]> exportDetailSaleOrders(List<String> ids);

    /**
     * 导入销售订单
     */
    JsonVO<String> exportDetailSaleOrders(MultipartFile file);
}
