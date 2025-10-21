package com.zeroone.star.capital.controller;

import com.zeroone.star.capital.service.VerificationSheetService;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetBillWrittenDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetPendingBillOffDTO;
import com.zeroone.star.project.j3.capital.VerificationSheetApis;
import com.zeroone.star.project.query.j3.capital.PendingBillQuery;
import com.zeroone.star.project.query.j3.capital.BillWrittenQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * @Author: 小夏
 * @CreateTime: 2025-10-18
 * @Description: 核销单接口功能
 * @Version: 1.0
 */
@RestController
@RequestMapping("verification-sheet")
@Api(tags = "资金管理-核销单")
public class VerificationSheetController implements VerificationSheetApis {
    @Resource
    private VerificationSheetService vss;

    /**
     * 获取待核销单列表
     *
     * @param query 查询参数
     * @return 待核销单列表
     * @author: 简单点
     * @date: 2025/10/19
     */
    @Override
    @GetMapping("/list/pending-bills")
    @ApiOperation("获取需要核销的单列表")
    public JsonVO<PageDTO<VerificationSheetPendingBillOffDTO>> listPendingWriteOff(@ModelAttribute PendingBillQuery query) {
        VerificationSheetPendingBillOffDTO pbo= VerificationSheetPendingBillOffDTO.builder()
                .frame("暂无")
                .time(LocalDate.now())
                .number("SKD2509231616598")
                .type("预收冲应收")
                .money(new BigDecimal("1000.00"))
                .build();
        List<VerificationSheetPendingBillOffDTO> list=new ArrayList<>();
        list.add(pbo);


        return vss.listPendingWriteOff(query);
    }



    /**
     * 获取核销单列表
     *
     * @param query 查询参数
     * @return 核销单列表
     * @author: 简单点
     * @date: 2025/10/19
     */
    @Override
    @GetMapping("/list/bill-written")
    @ApiOperation("获取核销单据列表")
    public JsonVO<PageDTO<VerificationSheetBillWrittenDTO>> listWrittenOff(@ModelAttribute BillWrittenQuery query) {
        return vss.listWrittenOff(query);
    }



    /**
     * 获取核销单报表
     *
     * @param query 核销单查询参数
     * @return 核销单报表
     * @author: 简单点
     * @date: 2025/10/19
     */
    @Override
    @GetMapping("/report/detail-bills")
    @ApiOperation("导出详细报表")
    public ResponseEntity<byte[]> listWrittenOffReport(@ModelAttribute BillWrittenQuery query) {
        //1 调用service层查询数据
        //2 调用util工具类查询到的数据转换成字节数组
        //3 返回文件流
        return null;
    }
}

