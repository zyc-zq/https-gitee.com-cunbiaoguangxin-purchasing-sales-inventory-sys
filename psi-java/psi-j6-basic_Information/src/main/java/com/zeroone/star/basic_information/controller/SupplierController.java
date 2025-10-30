package com.zeroone.star.basic_information.controller;


import com.zeroone.star.basic_information.entity.Supplier;
import com.zeroone.star.basic_information.service.ISupplierService;
import com.zeroone.star.basic_information.service.impl.MsSupplierMapper;
import com.zeroone.star.project.dto.j6.basic_information.supplier_management.SupplierAddDTO;
import com.zeroone.star.project.dto.j6.basic_information.supplier_management.SupplierDTO;
import com.zeroone.star.project.j6.basic_information.customer_management.SupplierApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 供应商 前端控制器
 * </p>
 *
 * @author 趣味生煎
 * @since 2025-10-21
 */
@RestController
@RequestMapping("/basic_information/supplier")
@Api(tags = "供应商管理")
public class SupplierController implements SupplierApis {

    @Resource
    ISupplierService supplierService;

    @Resource
    MsSupplierMapper ms;

    @GetMapping("/query-one")
    @ApiOperation("查询指定供应商信息")
    @ApiImplicitParam(name = "id", value = "供应商ID", required = true)
    @Override
    public JsonVO<SupplierDTO> querySupplierById(Integer id) {
        return JsonVO.success(supplierService.getById(id));
    }

    @PostMapping("/add")
    @ApiOperation("添加供应商")
    @Override
    public JsonVO<String> addSupplier(@Validated @RequestBody SupplierAddDTO supplierAddDTO) {
        Supplier supplier = ms.addDtoToSupplier(supplierAddDTO);
        if (supplierService.save(supplier)) {
            return JsonVO.success(supplier.getId().toString());
        }
        return JsonVO.fail(null);
    }

    @PutMapping("/update")
    @ApiOperation("修改供应商信息")
    @Override
    public JsonVO<String> updateSupplier(@Validated @RequestBody SupplierDTO supplierDTO) {
        if (supplierService.updateById(ms.supplierDtoToSupplier(supplierDTO))) {
            return JsonVO.success(supplierDTO.getId().toString());
        }
        return JsonVO.fail(null);
    }

    @DeleteMapping("/delete")
    @ApiOperation("删除供应商")
    @Override
    public JsonVO<String> deleteSupplier(
            @ApiParam(value = "供应商ID列表", required = true, example = "[\"1\", \"2\"]")
            @RequestBody List<Integer> ids) {
        if (supplierService.removeByIds(ids)) {
            return JsonVO.success(ids.toString());
        }
        return JsonVO.fail(null);
    }
}

