package com.zeroone.star.sale.controller;

import com.zeroone.star.project.j4.SaleReturnFormApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.SneakyThrows;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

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
@RequestMapping("/sale/return")
@Api(tags = "销售退货单")
@Validated
public class SaleReturnFormController implements SaleReturnFormApis {

    @GetMapping(value = "/exportSimpleFund",produces = "application/json")
    @SneakyThrows
    @ApiOperation("导出简单销售退货单")
    public JsonVO<String> exportSimpleFund() {
        return null;
    }

    @PostMapping("/importFund")
    @SneakyThrows
    @ApiOperation("导入销售退货单")
    public ResponseEntity<String> importFund(@ApiParam("导入退货单文件") MultipartFile file) {
        return null;
    }

    @GetMapping(value = "/exportDetailFund",produces = "application/json")
    @SneakyThrows
    @ApiOperation("导出销售详细退货单")
    public JsonVO<String> exportDetailFund() {
        return null;
    }
}
