package com.zeroone.star.sysconfig.controller;

import com.zeroone.star.project.dto.j1.sysconfig.DictTypeDTO;
import com.zeroone.star.project.dto.j1.sysconfig.DictTypeDeleteDTO;
import com.zeroone.star.project.dto.j1.sysconfig.DictTypeUpdateDTO;
import com.zeroone.star.project.j1.sysconfig.DictionaryManagerApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dictionary-manager")
@Api("字典管理")
public class DictionaryManagerController implements DictionaryManagerApis {


    /**
     * 新增字典类型
     * 创建一个新的字典类型，用于管理系统中的字典分类
     * @param dictTypeDTO 字典类型数据
     * @return 新增结果
     */
    @PostMapping("/add-dict-type")
    @ApiOperation(value = "新增字典类型", notes = "创建一个新的字典类型，用于管理系统中的字典分类")
    @Override
    public JsonVO<String> addDictType(DictTypeDTO dictTypeDTO) {
        return null;
    }

    /**
     *修改字典类型
     * @param updateDTO 字典类型修改数据
     * @return
     */
    @PutMapping("/update-dict-type")
    @ApiOperation(value = "修改字典类型", notes = "根据ID修改字典类型的名称和备注信息（编码不可修改）")
    @Override
    public JsonVO<String> updateDictType(DictTypeUpdateDTO updateDTO) {
        return null;
    }

    /**
     * 删除字典类型
     * 根据ID删除字典类型，如果存在关联字典项
     * @param deleteDTO 字典类型删除数据
     * @return
     */
    @DeleteMapping("/remove-dict-type")
    @ApiOperation(value = "删除字典类型", notes = "根据ID删除字典类型，如果存在关联字典项删除失败")
    @Override
    public JsonVO<String> deleteDictType(DictTypeDeleteDTO deleteDTO) {
        return null;
    }
}
