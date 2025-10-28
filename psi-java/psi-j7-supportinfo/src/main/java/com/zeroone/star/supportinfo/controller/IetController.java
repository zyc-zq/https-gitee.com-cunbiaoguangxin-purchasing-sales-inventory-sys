package com.zeroone.star.supportinfo.controller;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.inandexpend.IetAddDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.inandexpend.IetDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.inandexpend.IetDetailDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.inandexpend.IetListDTO;
import com.zeroone.star.project.j7.sysargs.supportinfo.inandexpend.InandExApis;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.inandexpend.IetQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.supportinfo.service.IIetService;
import com.zeroone.star.supportinfo.service.impl.MsIetMapper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import  java.util.List;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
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
public class IetController implements InandExApis {
    @Resource
    private IIetService iIetService;

    @Resource
    private MsIetMapper msIetMapper;

    /**
     * 按收支类别查询收支名称
     * @param type 查询参数——收支类型
     * @return
     */
    @GetMapping("/queryByType")
    @ApiOperation(value = "获取指定类别名称列表（条件）")
    @Override
    public JsonVO<List<String>> listInandexName(
            @Pattern(regexp = "0|1", message = "状态只能是收入或支出")
            @RequestParam(required = true)
            Integer type) {
        List<String> names = iIetService.selectIetName(type);
        return JsonVO.success(names);
    }


    /**
     * 查询收支类别列表
     * @param query 查询参数
     * @return
     */
    @GetMapping("/queryList")
    @ApiOperation(value = "获取收支类别列表（条件+分页）")
    @Override
    public JsonVO<PageDTO<IetListDTO>> listInandex(@Valid IetQuery query) {
        PageDTO<IetListDTO> listDTOPageDTO = iIetService.listAll(query);
        return JsonVO.success(listDTOPageDTO);
    }


    /**
     * 获取收支类别详情
     * @param id
     * @return
     */
    @GetMapping("/queryDetail")
    @ApiOperation(value = "获取指定类别详情")
    @ApiImplicitParam(name = "id", value = "编号", required = true, example = "b9d12ede0de378b0c0d9da3a8bdd22e8")
    @Override
    public JsonVO<IetDetailDTO> getInandexDetail( String id) {
        IetDetailDTO ietDetailDTO = iIetService.getInandexDetail(id);
        return JsonVO.success(ietDetailDTO);
    }

    /**
     * 新增收支类别
     *
     * @param ietAddDTO 查询参数——收支类型
     * @return 类别名称列表
     */
    @PostMapping
    @ApiOperation("新增收支类别")
    @Override
    public JsonVO<String> addInandex(@RequestBody IetAddDTO ietAddDTO) {
        return null;
    }

    /**
     * 修改指定类别
     *
     * @param ietDTO 查询参数
     * @return
     */
    @PutMapping
    @ApiOperation("更新收支类别")
    @Override
    public JsonVO<String> updateInandex(@RequestBody IetDTO ietDTO) {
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
