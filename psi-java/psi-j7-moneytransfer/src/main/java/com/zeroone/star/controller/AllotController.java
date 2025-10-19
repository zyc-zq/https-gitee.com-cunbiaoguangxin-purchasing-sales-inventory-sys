package com.zeroone.star.controller;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j7.money.transfer.AddAllotDTO;
import com.zeroone.star.project.dto.j7.money.transfer.AllotDetailDTO;
import com.zeroone.star.project.dto.j7.money.transfer.AllotListDTO;
import com.zeroone.star.project.j7.money.transfer.AllotApis;
import com.zeroone.star.project.query.j7.money.transfer.AllotQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * 类名：AllotController
 * 包名：com.zeroone.star.controller
 * 描述：
 * 作者：hh
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
@RestController
@RequestMapping("/allot")
@Api(tags = "转账单")
public class AllotController implements AllotApis {
    @GetMapping
    @ApiOperation("转账单列表")
    @Override
    public JsonVO<PageDTO<AllotListDTO>> allotList(AllotQuery query) {
        return null;
    }

    @PostMapping
    @ApiOperation("新增操作")
    @Override
    public JsonVO<String> add(@Valid @RequestBody AddAllotDTO allotDTO) {
        return null;
    }

    @GetMapping("/detail")
    @ApiOperation(("获取转账单详情"))
    @Override
    public JsonVO<AllotDetailDTO> detail(String id) {
        return null;
    }

}
