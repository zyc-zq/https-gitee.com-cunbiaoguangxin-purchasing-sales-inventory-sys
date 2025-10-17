package com.zeroone.star.sysconfig.controller;

import com.zeroone.star.project.dto.j1.sysconfig.DictDTO;
import com.zeroone.star.project.j1.sysconfig.DictionaryManagerApis;
import com.zeroone.star.project.query.j1.sysconfig.DictQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/dictionary-manager")
@Api("字典管理")
@Validated
public class DictionaryManagerController implements DictionaryManagerApis {

    @GetMapping("/dict-getNames")
    @ApiOperation(value = "获取字典名称列表")
    @ApiImplicitParam(name = " ", value = "字典类型", required = true, example = " ")
    @Override
    public JsonVO<List<String>> getDictNameList(/**/) {
        return null;
    }

    @GetMapping("/dict-queryList")
    @ApiOperation(value = "获取字典列表")
    @Override
    public JsonVO<DictDTO> queryList(DictQuery condition) {
        return null;
    }
}
