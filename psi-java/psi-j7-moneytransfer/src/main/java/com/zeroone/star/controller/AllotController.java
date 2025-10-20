package com.zeroone.star.controller;
import com.zeroone.star.project.j7.money.transfer.AllotApis;

import com.zeroone.star.project.vo.JsonVO;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.PostConstruct;
import java.util.*;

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
    /**
     *
     * @param file excel表
     * @return
     */
    @PostMapping("/import")
    @ApiOperation(value = "导入转账报表")
    public JsonVO<Object> importAllot(@ApiParam(value = "上传的文件", required = true) @RequestPart("file") MultipartFile  file) {

        return JsonVO.success("导入成功");
    }


    @PostConstruct
    public void init() {

    }
    /**
     *
     * @param ids
     * @return
     */
    @GetMapping("/export/detail")
    @ApiOperation(value = "导出转账单详情报表")
    public ResponseEntity<byte[]> exportAllotDetail( @ApiParam(value = "转账单ID列表", required = true, example = "1,2,3")@RequestParam List<Integer> ids) {


        return new ResponseEntity<>(null,HttpStatus.OK);
    }

    /**
     * 导出简略转账单
     * @param ids
     * @return
     */
    @GetMapping("/export")
    @ApiOperation(value = "导出简略转账单报表")
    public ResponseEntity<byte[]> exportAllot(@ApiParam(value = "转账单ID列表", required = true, example = "1,2,3")@RequestParam List<Integer> ids) {

        return new ResponseEntity<>(null,HttpStatus.OK);
    }

}
