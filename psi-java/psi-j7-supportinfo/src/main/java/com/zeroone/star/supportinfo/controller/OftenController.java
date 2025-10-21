package com.zeroone.star.supportinfo.controller;

import com.zeroone.star.project.dto.j7.sysargs.supportinfo.often.MenuDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.often.SaveOftenReqDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.often.SaveOftenRespDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.often.UserOftenDTO;
import com.zeroone.star.project.j7.sysargs.supportinfo.often.OftenApis;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.often.UserOftenQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 类名：OftenController
 * 包名：com.zeroone.star
 * 描述：
 * 作者：hh
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
@RestController
@RequestMapping("/often")
@Api(tags = "常用功能")
public class OftenController implements OftenApis {
    //@Resource
    //private OftenFunctionService oftenFunctionService; // 后续需实现 OftenFunctionService

    @ApiOperation("获取可设置的常用功能")
    @GetMapping("/often/available")
    @Override
    public JsonVO<List<MenuDTO>> listAvailableOftenMenus(@RequestParam String userId) {
        return JsonVO.success(null);
    }

    @ApiOperation("获取已设置的常用功能")
    @PostMapping("/often/configured")
    @Override
    public JsonVO<UserOftenDTO> getConfiguredOftenMenus(@RequestBody UserOftenQuery query) {
        return JsonVO.success(null);
    }

    @ApiOperation("保存设置")
    @PostMapping("/often/save")
    @Override
    public JsonVO<SaveOftenRespDTO> saveOftenMenus(@RequestBody SaveOftenReqDTO reqDTO) {
        SaveOftenRespDTO respDTO = new SaveOftenRespDTO();
        respDTO.setSuccess(true);
        respDTO.setMessage("模拟：保存成功（后续补充真实逻辑）");
        return JsonVO.success(respDTO);
    }
}
