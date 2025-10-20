package com.zeroone.star.project.j3.purchase;

import com.zeroone.star.project.dto.j3.purchase.BreDTO;
import com.zeroone.star.project.dto.j3.purchase.BuyDTO;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * @author TWTW
 * @version 1.0
 * 描述：采购单相关接口定义
 * @date 2025/10/20 16:34
 */
public interface BuyApis {

    /**
     * 获取生成采购退货单数据
     *
     * @param buyId 采购单id
     * @return BreDTO 返回生成采购退货单数据
     */
    JsonVO<BreDTO> getBuildBre(String buyId);
    /**
     *新增采购单
     *
     * @param buyDTO 采购单参数
     * @return String
     */
    JsonVO<String> addPurchase(@RequestBody BuyDTO buyDTO);

    /**
     * 删除采购单（支持批量）
     *
     * @param ids 采购单id
     * @return Strign
     */
    JsonVO<String> deletePurchase(List<String> ids);
}
