package com.zeroone.star.fund.controller;

import com.zeroone.star.fund.service.FundReceiptService;
import com.zeroone.star.project.dto.j4.fund.ReceiptAddDTO;
import com.zeroone.star.project.dto.j4.fund.ReceiptAuditDTO;
import com.zeroone.star.project.dto.j4.fund.ReceiptDeleteDTO;
import com.zeroone.star.project.dto.j4.fund.ReceiptUpdateDTO;
import com.zeroone.star.project.j4.FundReceiptFormApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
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
    @Autowired
    private FundReceiptService fundReceiptService;



    @PostMapping()
    @ApiOperation(value = "新增收款单")
    @Override
    public JsonVO<String> addReceipt(@RequestBody ReceiptAddDTO receiptAddDTO) {
        if(receiptAddDTO== null){
            return JsonVO.fail("请求参数不能为空");
        }
        try {
            fundReceiptService.addReceipt(receiptAddDTO);
            // 3. 返回成功结果
            return JsonVO.success("收款单创建成功");
        }catch (Exception e){
            // 拼接异常信息（保留原始提示 + 具体异常原因）
            String errorMsg = "创建收款单失败：" + (e.getMessage() != null ? e.getMessage() : "未知错误");
            return JsonVO.fail(errorMsg);
        }
    }

    @PutMapping("/{id}")
    @ApiOperation(value = "修改收款单")
    @Override
    public JsonVO<String> updateReceipt(@PathVariable("id") Integer id, @RequestBody ReceiptUpdateDTO receiptUpdateDTO) {
        if(!id.equals(receiptUpdateDTO.getId())){
            return JsonVO.fail("参数错误");
        }
        return null;
    }

    @PatchMapping("/audit")
    @ApiOperation(value = "审核收款单")
    @Override
    public JsonVO<List<String>> auditReceipt(@RequestBody ReceiptAuditDTO receiptAuditDTO) {
        return null;
    }

    @DeleteMapping()
    @ApiOperation(value = "删除收款单")
    @Override
    public JsonVO<List<String>> deleteReceipt(@RequestBody ReceiptDeleteDTO receiptDeleteDTO) {
        return null;
    }
}
