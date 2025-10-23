package com.zeroone.star.sale.controller;

import com.zeroone.star.project.j4.SaleFormApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 描述：销售管理-销售单控制器类
 * </p>
 * <p>版权：&copy;01星球</p>
 * <p>地址：01星球总部</p>
 * @author 阿伟学长
 * @version 1.0.0
 */
@RestController
@RequestMapping("/sale/form")
@Api(tags = "销售单")
@Validated
public class SaleFormController implements SaleFormApis {

    @GetMapping(value = "/export-simple",produces = "application/octet-stream")
    @ApiOperation(value = "导出销售单简单报表")
    @Override
    public ResponseEntity<byte[]> exportSimpleSaleForm(
            @ApiParam(value = "销售单ID列表",required = true,example = "1,2,3") List<String> ids) {
        return null;
    }

    @GetMapping(value = "/export-detail", produces = "application/octet-stream")
    @ApiOperation(value = "导出销售单详情报表")
    @Override
    public ResponseEntity<byte[]> exportDetailSaleForm(
            @ApiParam(value = "销售单ID列表",required = true,example = "1,2,3") List<String> ids) {
        return null;
    }

    @Override
    @PostMapping(value = "/import" , consumes = "multipart/form-data")
    @ApiOperation(value = "导入销售单简单报表")
    public JsonVO<String> exportDetailSaleForm(
            @ApiParam(value = "导入文件excel",required = true) MultipartFile file) {
        return null;
    }


}
