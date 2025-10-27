package com.zeroone.star.fund.controller;

import com.zeroone.star.project.dto.j4.fund.ReceiptAddDTO;
import com.zeroone.star.project.dto.j4.fund.ReceiptAuditDTO;
import com.zeroone.star.project.dto.j4.fund.ReceiptDeleteDTO;
import com.zeroone.star.project.dto.j4.fund.ReceiptUpdateDTO;
import com.zeroone.star.fund.service.FundReceiptService;
import com.zeroone.star.project.j4.FundReceiptFormApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 描述：资金管理-收款单控制器
 * </p>
 * <p>版权：&copy;01星球</p>
 * <p>地址：01星球总部</p>
 * @author ikun
 * @version 1.0.0
 */
@RestController
@RequestMapping("/fund/receipt")
@Api(tags = "收款单")
public class FundReceiptController implements FundReceiptFormApis {

    @Autowired
    private FundReceiptService fundReceiptService;

    /**
     * 新增收款单
     * @param receiptAddDTO 收款单数据
     * @return 结果
     */
    @PostMapping()
    @ApiOperation("新增收款单")
    public JsonVO<String> addReceipt(@RequestBody ReceiptAddDTO receiptAddDTO) {
        if(receiptAddDTO == null){
            return JsonVO.fail("请求参数不能为空");
        }
        try {
            fundReceiptService.addReceipt(receiptAddDTO);
            return JsonVO.success("收款单创建成功");
        } catch (Exception e) {
            String errorMsg = "创建收款单失败：" + (e.getMessage() != null ? e.getMessage() : "未知错误");
            return JsonVO.fail(errorMsg);
        }
    }

    /**
     * 修改收款单
     * @param id 收款单ID
     * @param dto 收款单更新数据
     * @return 结果
     */
    @PutMapping("/{id}")
    @ApiOperation("修改收款单")
    @Override
    public JsonVO<String> updateReceipt(@PathVariable("id") String id, @RequestBody ReceiptUpdateDTO dto) {
        // 将路径中的ID设置到DTO中
        dto.setId(id);
        
        try {
            fundReceiptService.updateReceipt(dto);
            return JsonVO.success("收款单更新成功");
        } catch (Exception e) {
            String errorMsg = "更新收款单失败：" + (e.getMessage() != null ? e.getMessage() : "未知错误");
            return JsonVO.fail(errorMsg);
        }
    }

    /**
     * 审核收款单
     * @param receiptAuditDTO 审核数据
     * @return 结果
     */
    @PatchMapping("/audit")
    @ApiOperation("审核收款单")
    public JsonVO<String> auditReceipt(@RequestBody ReceiptAuditDTO receiptAuditDTO) {
        if (receiptAuditDTO == null) {
            return JsonVO.fail("请求参数不能为空");
        }
        try {
            fundReceiptService.auditReceipt(receiptAuditDTO);
            return JsonVO.success("审核成功");
        } catch (Exception e) {
            String errorMsg = "审核收款单失败：" + (e.getMessage() != null ? e.getMessage() : "未知错误");
            return JsonVO.fail(errorMsg);
        }
    }

    /**
     * 删除收款单
     * @param receiptDeleteDTO 删除数据
     * @return 结果
     */
    @DeleteMapping()
    @ApiOperation("删除收款单")
    public JsonVO<String> deleteReceipt(@RequestBody ReceiptDeleteDTO receiptDeleteDTO) {
        if (receiptDeleteDTO == null) {
            return JsonVO.fail("请求参数不能为空");
        }
        try {
            fundReceiptService.deleteReceipt(receiptDeleteDTO);
            return JsonVO.success("收款单删除成功");
        } catch (Exception e) {
            String errorMsg = "删除收款单失败：" + (e.getMessage() != null ? e.getMessage() : "未知错误");
            return JsonVO.fail(errorMsg);
        }
    }
}