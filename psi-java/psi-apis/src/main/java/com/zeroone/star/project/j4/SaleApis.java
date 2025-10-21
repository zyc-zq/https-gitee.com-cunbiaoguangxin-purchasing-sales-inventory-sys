package com.zeroone.star.project.j4;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderExportDetailDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderExportSimpleDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderImportDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderListDTO;
import com.zeroone.star.project.query.j4.sale.SaleOrderQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 描述：销售管理接口
 * </p>
 * <p>版权：&copy;01星球</p>
 * <p>地址：01星球总部</p>
 * @author 阿伟学长
 * @version 1.0.0
 */
public interface SaleApis {

    /**
     * 获取销售订单列表（条件+分页）
     */
    JsonVO<PageDTO<SaleOrderListDTO>> saleOrdersList(SaleOrderQuery query);

    /**
     * 获取指定销售订单详情
     */
    JsonVO<SaleOrderListDTO> saleOrderDetail(String id);

    JsonVO<SaleOrderImportDTO> saleOrderImport(MultipartFile file);

    ResponseEntity<byte[]> saleOrderExportSimple(List<SaleOrderExportSimpleDTO> saleOrderExportSimpleList);

    ResponseEntity<byte[]>  saleOrderExportDetail(List<SaleOrderExportDetailDTO> saleOrderExportDetailList);
}
