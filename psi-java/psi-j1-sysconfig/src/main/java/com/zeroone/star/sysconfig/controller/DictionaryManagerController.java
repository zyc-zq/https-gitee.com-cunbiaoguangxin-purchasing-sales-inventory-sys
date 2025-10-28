package com.zeroone.star.sysconfig.controller;


import com.zeroone.star.project.dto.j1.sysconfig.DictAddDTO;

import com.zeroone.star.project.dto.j1.sysconfig.DictDTO;
import com.zeroone.star.project.dto.j1.sysconfig.DictNamesDTO;
import com.zeroone.star.project.dto.j1.sysconfig.DictUpdateDTO;
import com.zeroone.star.project.j1.sysconfig.DictionaryManagerApis;
import com.zeroone.star.project.query.j1.sysconfig.DictQuery;
import com.zeroone.star.project.query.j1.sysconfig.DictTypeNameQuery;
import com.zeroone.star.project.query.j1.sysconfig.DictTypeQury;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.sysconfig.service.IDictTypeService;
import io.swagger.annotations.Api;

import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.zeroone.star.project.dto.j1.sysconfig.DictTypeDTO;
import com.zeroone.star.project.dto.j1.sysconfig.DictTypeDeleteDTO;
import com.zeroone.star.project.dto.j1.sysconfig.DictTypeUpdateDTO;

import javax.annotation.Resource;
import javax.validation.Valid;

@RestController
@RequestMapping("/dictionary-manager")
@Api(tags="字典管理")
@Validated
public class DictionaryManagerController implements DictionaryManagerApis {

    @Resource
    private IDictTypeService dictTypeService;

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



    /**
     * 新增字典类型
     * 创建一个新的字典类型，用于管理系统中的字典分类
     * @param dictTypeDTO 字典类型数据
     * @return 新增结果
     */
    @PostMapping("/add-dict-type")
    @ApiOperation(value = "新增字典类型", notes = "创建一个新的字典类型，用于管理系统中的字典分类")
    @Override
    public JsonVO<String> addDictType(@RequestBody  @Valid DictTypeDTO dictTypeDTO) {
        return dictTypeService.addDictType(dictTypeDTO);
    }

    /**
     *修改字典类型
     * @param updateDTO 字典类型修改数据
     * @return
     */
    @PutMapping("/{id}")
    @ApiOperation(value = "修改字典类型", notes = "根据ID修改字典类型的名称和备注信息（编码不可修改）")
    @Override
    public JsonVO<String> updateDictType(
            @PathVariable String id,
            @RequestBody DictTypeUpdateDTO updateDTO) {
        return dictTypeService.updateDictType(id, updateDTO);
    }

    /**
     * 删除字典类型
     * 根据ID删除字典类型，如果存在关联字典项
     * @param id 字典类型删除数据
     * @return
     */
    @DeleteMapping("/remove-dict-type{id}")
    @ApiOperation(value = "删除字典类型", notes = "根据ID删除字典类型，如果存在关联字典项删除失败")
    @Override
    public JsonVO<String> deleteDictType(@PathVariable String id) {

        return dictTypeService.deleteDictType(id);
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

    @GetMapping("/dict-getNames-type")
    @Override
    @ApiOperation(value = "获取字典类型名称列表")
    public JsonVO<List<DictTypeNameQuery>> getDictTypeNameList() {
        return null;
    }

    @GetMapping("//dict-queryList-type")
    @ApiOperation(value = "获取字典类型列表")
    @Override
    public JsonVO<List<DictTypeQury>> getDictTypeList() {
        return null;
    }
}
