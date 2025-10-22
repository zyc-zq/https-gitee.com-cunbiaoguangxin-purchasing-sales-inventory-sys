package com.zeroone.star.project.j4;

import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.PostMapping;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j4.sale.SaleReturnDTO;
import com.zeroone.star.project.dto.j4.sale.SaleReturnInfoDTO;
import com.zeroone.star.project.query.j4.sale.SaleReutrnQuery;
import com.zeroone.star.project.vo.JsonVO;

import java.util.List;

import com.zeroone.star.project.dto.j4.sale.SalesReturnOrderDTO;
import com.zeroone.star.project.vo.JsonVO;

import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.SneakyThrows;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.multipart.MultipartFile;

import com.zeroone.star.project.dto.j4.sale.SaleReturnIdsDTO;
import com.zeroone.star.project.vo.JsonVO;

/**
 * <p>
 * 描述：销售管理-销售退货单接口
 * </p>
 * <p>版权：&copy;01星球</p>
 * <p>地址：01星球总部</p>
 * @author 阿伟学长
 * @version 1.0.0
 */
public interface SaleReturnFormApis {
    /**
     * 新增销售退货单
     */
    JsonVO<String> addSalesReturnOrder(SalesReturnOrderDTO dto);

    /**
     * 修改销售退货单
     */
    JsonVO<String> updateSalesReturnOrder(SalesReturnOrderDTO dto);

    /**
     * 删除销售退货单
     */
    JsonVO<String> deleteSalesReturnOrder(String id);

    /**
     * 查询退货订单
     * @param saleReutrnQuery
     * @return
     */
    JsonVO<PageDTO<SaleReturnDTO>> querySaleReturnList(SaleReutrnQuery saleReutrnQuery);

    /**
     * 查询退货订单详情
     * @param id
     * @return
     */
    JsonVO<List<SaleReturnInfoDTO>> querySaleReturnInfoList(Long id);

    public JsonVO<String> exportSimpleFund();

    public ResponseEntity<String> importFund(@ApiParam("导入退货单文件") MultipartFile file) ;

    public JsonVO<String> exportDetailFund();
    /**
     * 核对/反核对销售退货单
     */
    JsonVO salereturncheck(SaleReturnIdsDTO saleReturnIdsDTO);
    /**
     * 审核/反审核销售退货单
     */
    JsonVO examine(SaleReturnIdsDTO saleReturnIdsDTO);
}
