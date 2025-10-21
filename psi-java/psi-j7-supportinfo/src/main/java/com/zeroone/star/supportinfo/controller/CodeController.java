package com.zeroone.star.supportinfo.controller;

import com.zeroone.star.project.dto.j7.sysargs.supportinfo.codemanage.CodeTO;
import com.zeroone.star.project.j7.sysargs.supportinfo.codemanage.CodeApis;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.ResultStatus;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.*;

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
    public JsonVO<String> add(@RequestBody CodeTO codeTO) {
        return null;
    }

    /**
     *
     * @param codeTO
     * @return
     */
    @ApiOperation(("更改条码"))
    @PutMapping ("/update")
    public JsonVO<String> update(@RequestBody CodeTO codeTO) {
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
}
