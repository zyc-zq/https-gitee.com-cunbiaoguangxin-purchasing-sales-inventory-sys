package com.zeroone.star.supportinfo.controller;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.supportattri.SupportAttriDetailDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.supportattri.SupportAttriDTO;
import com.zeroone.star.project.j7.sysargs.supportinfo.supportattri.SupAttriApis;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.supportattri.SupportAttriQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 类名：SupAttriController
 * 包名：com.zeroone.star
 * 描述：
 * 作者：hh
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
@RestController
@RequestMapping("/attribute")
@Api(tags="辅助属性")
public class SupAttriController implements SupAttriApis {

    @PostMapping("/record")
    @ApiOperation("获取辅助属性列表")
    @Override
    public JsonVO<PageDTO<SupportAttriDTO>> querySupportAttri(SupportAttriQuery query) {
        return null;
    }

    @PostMapping("/get")
    @ApiOperation("获取指定属性详情")
    @ApiImplicitParam(name = "id", value = "属性ID", required = true, example = "1")
    @Override
    public JsonVO<SupportAttriDetailDTO> querySupportAttriDetail(String id) {
        return null;
    }

    @PostMapping("/select")
    @ApiOperation("获取属性名与属性内容列表")
    @Override
    public JsonVO<PageDTO<SupportAttriDetailDTO>> querySupportAttriList() {
        return null;
    }
}
