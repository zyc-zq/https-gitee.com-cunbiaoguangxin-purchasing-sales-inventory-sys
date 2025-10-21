package com.zeroone.star.supportinfo.controller;

import com.zeroone.star.project.dto.j7.sysargs.supportinfo.codemanage.Code;
import com.zeroone.star.project.j7.sysargs.supportinfo.codemanage.CodeApis;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.ResultStatus;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.*;
import springfox.documentation.spring.web.json.Json;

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
@Api("条码管理")
public class CodeController implements CodeApis {
    /**
     *
     * @param code
     * @return
     */
    @PostMapping("/add")
    public JsonVO<Object> add(@RequestBody Code code) {
        return JsonVO.create(null, ResultStatus.SUCCESS);
    }

    /**
     *
     * @param code
     * @return
     */
    @PutMapping ("/update")
    public JsonVO<Object> update(@RequestBody Code code) {
        return JsonVO.create(null, ResultStatus.SUCCESS);
    }

    /**
     *
     * @param ids
     * @return
     */
    @DeleteMapping ("/delete")
    public JsonVO<Object> delete(@ApiParam (value = "条码id", required = true,example = "1,2,3") @RequestParam List<Integer> ids) {
        return JsonVO.create(null, ResultStatus.SUCCESS);
    }
}
