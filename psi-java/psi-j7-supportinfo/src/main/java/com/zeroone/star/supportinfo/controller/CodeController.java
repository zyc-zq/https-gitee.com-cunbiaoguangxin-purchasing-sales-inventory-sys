package com.zeroone.star.supportinfo.controller;

import com.zeroone.star.project.dto.ExtendPageDTO;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.codemanage.CodeDetailDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.codemanage.CodeListDTO;
import com.zeroone.star.project.j7.sysargs.supportinfo.codemanage.CodeApis;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.codemanage.CodeDetailQuery;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.codemanage.CodeFormQuery;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.codemanage.CodeImgQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;

import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;

/**
 * 类名：CodeController
 * 包名：com.zeroone.star
 * 描述：
 * 作者：hh
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
@RestController
@RequestMapping("/code")
@Api(tags = "条码管理")
public class CodeController implements CodeApis {
    @GetMapping("/get-code-list")
    @ApiOperation(value = "获取条码列表")
    @Override
    public JsonVO<PageDTO<CodeListDTO>> getCodeList(CodeFormQuery query) {
        // 创建空的分页数据，不包含具体业务数据
        List<CodeListDTO> emptyList = new ArrayList<>();
        ExtendPageDTO<CodeListDTO> pageDTO = new ExtendPageDTO<>(emptyList, query.getPageIndex(), query.getPageSize(), 0);
        return JsonVO.success(pageDTO);

    }

    @GetMapping("/get-code-detail")
    @ApiOperation(value = "获取指定条码详情")
    @Override
    public JsonVO<CodeDetailDTO> getCodeDetail(CodeDetailQuery query) {
        // 返回成功响应，不包含具体业务数据
        return JsonVO.success(null);

    }

    @GetMapping("/get-code-image")
    @ApiOperation(value = "获取指定条码图片")
    @Override
    public JsonVO<String> getCodeImage(CodeImgQuery query) {
        // 示例：返回真实的base64编码图片数据格式
        // 这里提供的是一个简化的base64字符串示例，实际项目中应生成真实图片
        String base64ImageExample = "mock-base64-image-data-for-code-" + query.getId();
        return JsonVO.success(base64ImageExample);
    }

}
