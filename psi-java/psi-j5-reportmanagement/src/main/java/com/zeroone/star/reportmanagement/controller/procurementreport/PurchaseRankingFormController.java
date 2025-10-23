package com.zeroone.star.reportmanagement.controller.procurementreport;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.procurementreport.PurchaseRankingFormDTO;
import com.zeroone.star.project.j5.procurementreport.PurchaseRankingFormApi;
import com.zeroone.star.project.query.j5.procurementreport.PurchaseRankingFormQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 采购订单排行表控制器类
 * @author impovo123
 * @date 2025/10/20
 */
@RestController
@RequestMapping("/j5-reportmanagement/purchase-ranking-form")
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
@Api(tags = "采购订单排行")
=======
@Api(tags = "采购订单排行表")
>>>>>>> j5
=======
@Api(tags = "采购订单排行表")
>>>>>>> j5
=======
@Api(tags = "采购排行表")
>>>>>>> j5
=======
@Api(tags = "采购排行表")
>>>>>>> j5
=======
@Api(tags = "采购排行表")
>>>>>>> j5
=======
@Api(tags = "采购排行表")
>>>>>>> j5
=======
@Api(tags = "采购排行表")
>>>>>>> j5
public class PurchaseRankingFormController implements PurchaseRankingFormApi {
    @GetMapping()
    @ApiOperation(value = "查询采购排行表")
    @Override
    public JsonVO<PageDTO<PurchaseRankingFormDTO>> listPurchaseRankingForm(PurchaseRankingFormQuery query) {
        return null;
    }

    @GetMapping(value = "/export", produces = "application/octet-stream")
    @ApiOperation(value = "导出采购排行表为Excel")
    @Override
    public ResponseEntity<byte[]> exportPurchaseRankingFormToExcel(PurchaseRankingFormQuery query) {
        return null;
    }
}
