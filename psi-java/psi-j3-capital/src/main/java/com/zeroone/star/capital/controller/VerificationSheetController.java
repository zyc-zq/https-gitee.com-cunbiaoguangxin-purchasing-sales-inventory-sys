package com.zeroone.star.capital.controller;

import com.alibaba.excel.EasyExcel;
import com.zeroone.star.capital.service.IBillService;
import com.zeroone.star.project.dto.j3.capital.*;
import com.zeroone.star.project.dto.j3.purchase.PurchaseReturnDetailReportDTO;
import com.zeroone.star.project.j3.capital.VerificationSheetApis;
import com.zeroone.star.project.query.j3.capital.VerificationBillWrittenQuery;
import com.zeroone.star.project.query.j3.capital.VerificationPendingBillQuery;
import com.zeroone.star.project.query.j3.capital.VerificationImportQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j3.capital.BatchOperateResultVO;
import com.zeroone.star.project.vo.j3.capital.ImportResultVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.zeroone.star.project.vo.j3.capital.VerificationSheetAddVO;
import com.zeroone.star.project.vo.j3.capital.VerificationSheetModifyVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import com.zeroone.star.project.dto.PageDTO;

import java.io.ByteArrayOutputStream;
import java.util.List;

/**
 * @Author: 小夏
 * @CreateTime: 2025-10-18
 * @Description: 核销单接口功能
 * @Version: 1.0
 */
@RestController
@RequestMapping("/verification-sheet")
@Api(tags = "资金管理-核销单")
@Slf4j
@Validated
public class VerificationSheetController implements VerificationSheetApis {

    @Autowired
    private IBillService billService;

    /**
     * 批量审核与反审核核销单
     *
     * @param dto 审核参数
     * @return 批量操作结果
     * @author: 俊杰
     * @date: 2025/10/25
     */
    @ApiOperation(value = "批量审核与反审核核销单")
    @PostMapping("approve")
    @Override
    public JsonVO<BatchOperateResultVO> approve(@Validated @RequestBody VerificationAuditDTO dto) {
        return null;
    }

    /**
     * 批量删除核销单
     *
     * @param dto 批量删除参数
     * @return 批量操作结果
     * @author: 俊杰
     * @date: 2025/10/25
     */
    @ApiOperation(value = "批量删除核销单")
    @DeleteMapping("delete-batch")
    @Override
    public JsonVO<BatchOperateResultVO> deleteBatch(@Validated @RequestBody VerificationBatchDeleteDTO dto) {
        return null;
    }

    /**
     * 导入核销单数据
     *
     * @param file 上传的Excel文件
     * @param query 导入查询参数
     * @return 导入结果
     * @author: 俊杰
     * @date: 2025/10/25
     */
    @ApiOperation(value = "导入核销单数据")
    @PostMapping("import")
    @Override
    public JsonVO<ImportResultVO> importData(
            @RequestParam("file") MultipartFile file,
            VerificationImportQuery query) {
        return null;
    }

    /**
     * 获取指定核销单详情
     * @param id 核销单id
     * @return JsonVO<VerificationSheetDTO>
     */
    @PostMapping("/bill/get")
    @ApiOperation(value = "获取核销单详情")
    @Override
    public JsonVO<VerificationSheetDTO> getVerificationSheetDetail(String id) {
        return null;
    }

    /**
     * 新增核销单
     * @param verificationSheetAddDTO 添加核销单数据
     * @return JsonVO<VerificationSheetAddVO>
     */
    @PostMapping("/bill/save")
    @ApiOperation(value = "新增核销单")
    @Override
    public JsonVO<VerificationSheetAddVO> addVerificationSheet(@RequestBody VerificationSheetAddDTO verificationSheetAddDTO) {
        return null;
    }

    /**
     * 修改核销单
     * @param verificationSheetModifyDTO 修改核销单数据
     * @return JsonVO<VerificationSheetModifyVO>
     */
    @PostMapping("/bill/update")
    @ApiOperation(value = "修改核销单")
    @Override
    public JsonVO<VerificationSheetModifyVO> updateVerificationSheet(@RequestBody VerificationSheetModifyDTO verificationSheetModifyDTO) {
        return null;
    }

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
    public JsonVO<PageDTO<VerificationSheetPendingBillOffDTO>> listPendingWriteOff(@ModelAttribute VerificationPendingBillQuery query) {
        log.info("查询核销单参数：{}", query);
        return billService.listPendingWriteOff(query);
    }

    @PostMapping("/export-billInfo")
    @ApiOperation("导出详细报表")
    @Override
    public ResponseEntity<byte[]> exportBillInfo(@RequestBody List<String> ids) {
        if(ids==null||ids.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        //1 查询核销单列表
        List<PurchaseReturnDetailReportDTO> reportDTOList=billService.exportBillInfo(ids);
        //2 判断是否为空
        if(reportDTOList==null||reportDTOList.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        //3 使用EasyExcel生成字节数组
        EasyExcel.write(outputStream, PurchaseReturnDetailReportDTO.class)
                //.registerConverter(new LocalDateConverter())
                .sheet("核销单详细报表")
                .doWrite(reportDTOList);
        byte[] byteArray = outputStream.toByteArray();
        //4 返回文件流
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setContentDispositionFormData(
                "attachment",
                System.currentTimeMillis()+".xlsx"
        );
        httpHeaders.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        return ResponseEntity.ok()
                .headers(httpHeaders)
                .body(byteArray);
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
    public JsonVO<PageDTO<VerificationSheetBillWrittenDTO>> listWrittenOff(@ModelAttribute VerificationBillWrittenQuery query) {
        return billService.listWrittenOff(query);
    }

    @PostMapping("/export-bill")
    @ApiOperation("导出简单报表")
    @Override
    public ResponseEntity<byte[]> exportBill(@RequestBody List<String> ids) {
        return null;
    }
}
