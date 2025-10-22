package com.zeroone.star.project.j4;

import com.zeroone.star.project.dto.j4.fund.ReceiptAddDTO;
import com.zeroone.star.project.dto.j4.fund.ReceiptAuditDTO;
import com.zeroone.star.project.dto.j4.fund.ReceiptDeleteDTO;
import com.zeroone.star.project.dto.j4.fund.ReceiptUpdateDTO;
import com.zeroone.star.project.vo.JsonVO;

import java.util.List;

/**
 * <p>
 * 描述：资金管理-收款单接口
 * </p>
 * <p>版权：&copy;01星球</p>
 * <p>地址：01星球总部</p>
 * @author 阿伟学长
 * @version 1.0.0
 */
public interface FundReceiptFormApis {
    /**
     * 新增收款单
     */
    JsonVO<String> addReceipt(ReceiptAddDTO receiptAddDTO);

    /**
     * 修改收款单
     */
    JsonVO<String> updateReceipt(Integer id, ReceiptUpdateDTO receiptUpdateDTO);

    /**
     * 审核收款单
     */
    JsonVO<List<String>> auditReceipt(ReceiptAuditDTO receiptAuditDTO);

    /**
     * 删除收款单
     */
    JsonVO<List<String>> deleteReceipt(ReceiptDeleteDTO receiptDeleteDTO);
}
