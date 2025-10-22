package com.zeroone.star.fund.controller;

import com.zeroone.star.project.dto.j4.fund.ReceiptAddDTO;
import com.zeroone.star.project.dto.j4.fund.ReceiptAuditDTO;
import com.zeroone.star.project.dto.j4.fund.ReceiptDeleteDTO;
import com.zeroone.star.project.dto.j4.fund.ReceiptUpdateDTO;
import com.zeroone.star.project.j4.FundReceiptFormApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 描述：资金管理-收款单控制器类
 * </p>
 * <p>版权：&copy;01星球</p>
 * <p>地址：01星球总部</p>
 * @author 阿伟学长
 * @version 1.0.0
 */
@RestController
@RequestMapping("/fund/receipt")
@Api(tags = "收款单")
public class FundReceiptFormController implements FundReceiptFormApis {
    @PutMapping("/receipts")
    @ApiOperation(value = "新增收款单")
    @Override
    public JsonVO<String> addReceipt(@RequestBody ReceiptAddDTO receiptAddDTO) {
        return null;
    }

    @PutMapping("/receipts/{id}")
    @ApiOperation(value = "修改收款单")
    @Override
    public JsonVO<String> updateReceipt(@PathVariable("id") Integer id, @RequestBody ReceiptUpdateDTO receiptUpdateDTO) {
        if(!id.equals(receiptUpdateDTO.getId())){
            return JsonVO.fail("参数错误");
        }
        return null;
    }


    @PatchMapping("/receipts/audit")
    @ApiOperation(value = "审核收款单")
    @Override
    public JsonVO<List<String>> auditReceipt(ReceiptAuditDTO receiptAuditDTO) {
        return null;
    }

    @DeleteMapping("/receipts")
    @ApiOperation(value = "删除收款单")
    @Override
    public JsonVO<List<String>> deleteReceipt(ReceiptDeleteDTO receiptDeleteDTO) {
        return null;
    }
}
