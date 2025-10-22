package com.zeroone.star.supportinfo.controller;

import com.zeroone.star.project.dto.ExtendPageDTO;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.codemanage.CodeDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.codemanage.CodeDetailDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.codemanage.CodeListDTO;

import com.zeroone.star.project.j7.sysargs.supportinfo.codemanage.CodeApis;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.codemanage.CodeDetailQuery;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.codemanage.CodeFormQuery;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.codemanage.CodeImgQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.ResultStatus;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.*;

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
    /**
     *
     * @param codeTO
     * @return
     */
    @ApiOperation("新增条码")
    @PostMapping("/add")
    public JsonVO<String> add(@RequestBody CodeDTO codeTO) {
        return null;
    }

    /**
     *
     * @param codeTO
     * @return
     */
    @ApiOperation(("更改条码"))
    @PutMapping ("/update")
    public JsonVO<String> update(@RequestBody CodeDTO codeTO) {
        return null;
    }

    /**
     *
     * @param ids
     * @return
     */
    @ApiOperation("删除条码")
    @DeleteMapping ("/delete")
    public JsonVO<String> delete(@ApiParam (value = "条码id", required = true,example = "1,2,3") @RequestParam List<Integer> ids) {
        return null;
    }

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
        String base64ImageExample = "mock-base64-image-data-for-code-" + query.getId();
        return JsonVO.success(base64ImageExample);
    }

}
