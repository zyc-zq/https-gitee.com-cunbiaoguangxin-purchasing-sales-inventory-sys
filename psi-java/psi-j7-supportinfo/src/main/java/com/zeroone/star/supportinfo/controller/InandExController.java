package com.zeroone.star.supportinfo.controller;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.inandexpend.InandexDetailDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.inandexpend.InandexListDTO;
import com.zeroone.star.project.j7.sysargs.supportinfo.inandexpend.InandExApis;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.inandexpend.InandexQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.Pattern;
import java.util.List;

/**
 * 类名：InandExController
 * 包名：com.zeroone.star
 * 描述：
 * 作者：hh
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
@RestController
@RequestMapping("/iet")
@Api(tags="收支类别")
@Validated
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
    public JsonVO<InandexDetailDTO> getInandexDetail(String id) {
        return null;
    }
}
