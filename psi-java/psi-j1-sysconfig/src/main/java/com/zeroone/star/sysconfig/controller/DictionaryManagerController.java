package com.zeroone.star.sysconfig.controller;

import com.zeroone.star.project.dto.j1.sysconfig.DictAddDTO;
import com.zeroone.star.project.dto.j1.sysconfig.DictDTO;
import com.zeroone.star.project.dto.j1.sysconfig.DictNamesDTO;
import com.zeroone.star.project.dto.j1.sysconfig.DictUpdateDTO;
import com.zeroone.star.project.j1.sysconfig.DictionaryManagerApis;
import com.zeroone.star.project.query.j1.sysconfig.DictQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import java.util.List;

@RestController
@RequestMapping("/dictionary-manager")
@Api("字典管理")
@Validated
public class DictionaryManagerController implements DictionaryManagerApis {

    @GetMapping("/dict-getNames")
    @ApiOperation(value = "获取字典名称列表")
    @Override
    public JsonVO<List<DictNamesDTO>> getDictNameList(
            @ApiParam(value = "字典类型名称", required = true, example = "文件存储类型")
            String type_name) {
        return null;
    }

    @GetMapping("/dict-queryList")
    @ApiOperation(value = "获取字典列表")
    @Override
    public JsonVO<DictDTO> queryList(@Validated @RequestBody DictQuery condition) {
        return null;
    }

    @GetMapping("/dict-add")
    @ApiOperation(value = "增加字典")
    @Override
    public JsonVO<String> addDict(DictAddDTO dict) {
        return null;
    }

    @GetMapping("/dict-update")
    @ApiOperation(value = "修改字典")
    @Override
    public JsonVO<String> updateDict(DictUpdateDTO dict) {
        return null;
    }

    @GetMapping("/dict-delete")
    @ApiOperation(value = "删除字典")
    @Override
    public JsonVO<String> deleteDict(String id) {
        return null;
    }
}
