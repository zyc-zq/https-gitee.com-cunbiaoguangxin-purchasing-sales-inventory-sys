package com.zeroone.star.basic_information.controller;


import com.zeroone.star.basic_information.service.ISupplierService;
import com.zeroone.star.basic_information.service.impl.MsSupplierMapper;
import com.zeroone.star.project.dto.j6.basic_information.supplier_management.SupplierAddDTO;
import com.zeroone.star.project.dto.j6.basic_information.supplier_management.SupplierDTO;
import com.zeroone.star.project.j6.basic_information.SupplierApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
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
@Api("供应商接口文档")
public class SupplierController implements SupplierApis {

    @Resource
    ISupplierService supplierService;

    @Resource
    MsSupplierMapper ms;

    @GetMapping("/query-one")
    @ApiOperation("查询指定供应商信息")
    @Override
    public JsonVO<SupplierDTO> querySupplierById(Integer id) {
        return null;
    }

    @PostMapping("/add")
    @ApiOperation("添加供应商")
    @Override
    public JsonVO<String> addSupplier(SupplierAddDTO supplierAddDTO) {
        return null;
    }

    @PutMapping("/update")
    @ApiOperation("修改供应商信息")
    @Override
    public JsonVO<String> updateSupplier(SupplierDTO supplierDTO) {
        return null;
    }

    @DeleteMapping("/delete")
    @ApiOperation("删除供应商")
    @Override
    public JsonVO<String> deleteSupplier(List<Integer> ids) {
        return null;
    }
}

