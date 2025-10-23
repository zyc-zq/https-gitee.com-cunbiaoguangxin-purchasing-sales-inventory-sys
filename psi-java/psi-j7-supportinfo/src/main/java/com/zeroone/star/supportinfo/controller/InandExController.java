package com.zeroone.star.supportinfo.controller;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.inandexpend.InandexAddDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.inandexpend.InandexDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.inandexpend.InandexDetailDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.inandexpend.InandexListDTO;
import com.zeroone.star.project.j7.sysargs.supportinfo.inandexpend.InandExApis;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.inandexpend.InandexQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import  java.util.List;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.Pattern;

/**
 * 类名：InandExController
 * 包名：com.zeroone.star
 * 描述：
 * 作者：l,map
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
@RestController
@RequestMapping("/iet")
@Api(tags="收支类别")
public class InandExController implements InandExApis {
    @GetMapping("/query-by-type")
    @ApiOperation(value = "获取收支类别名称列表")
    @Override
    public JsonVO<List<String>> listInandexName(
            @Pattern(regexp = "0|1", message = "状态只能是收入或支出")
            @RequestParam(required = true)
            String type) {
        return null;
    }
    @GetMapping("/query-list")
    @ApiOperation(value = "获取收支类别列表")
    @ApiImplicitParam(name = "id", value = "编号", required = true, example = "b9d12ede0de378b0c0d9da3a8bdd22e8")
    @Override
    public JsonVO<PageDTO<InandexListDTO>> listInandex(InandexQuery query) {
        return null;
    }

    @GetMapping("/query-detail")
    @ApiOperation(value = "获取收支类别详情")
    @Override
    public JsonVO<InandexDetailDTO> getInandexDetail( String id) {
        return null;
    }

    /**
     * 新增收支类别
     *
     * @param inandexAddDTO 查询参数——收支类型
     * @return 类别名称列表
     */
    @PostMapping
    @ApiOperation("新增收支类别")
    @Override
    public JsonVO<String> addInandex(@RequestBody InandexAddDTO inandexAddDTO) {
        return null;
    }

    /**
     * 修改指定类别
     *
     * @param inandexDTO 查询参数
     * @return
     */
    @PutMapping
    @ApiOperation("更新收支类别")
    @Override
    public JsonVO<String> updateInandex(@RequestBody InandexDTO inandexDTO) {
        return null;
    }

    /**
     * 删除指定类别
     *
     * @param id 删除的收支类别id
     * @return
     */
    @DeleteMapping
    @ApiOperation("删除收支类别")
    @Override
    public JsonVO<String> deleteInandex(String id) {
        return null;
    }
}
