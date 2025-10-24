package com.zeroone.star.fund.service.impl;

import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.zeroone.star.fund.entity.Receipt;
import com.zeroone.star.fund.entity.ReceiptDetail;
import com.zeroone.star.fund.mapper.ReceiptDetailMapper;
import com.zeroone.star.fund.mapper.ReceiptMapper;
import com.zeroone.star.fund.service.FundReceiptService;
import com.zeroone.star.project.dto.j4.fund.ReceiptAddDTO;
import com.zeroone.star.project.dto.j4.fund.ReceiptSettlementDetailDTO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 描述：资金管理-收款单服务实现类
 * </p>
 * <p>版权：&copy;01星球</p>
 * <p>地址：01星球总部</p>
 * @author ikun
 * @version 1.0.0
 */
@Service
public class FundReceiptServiceImpl implements FundReceiptService {
    @Resource
    private ReceiptMapper receiptMapper;

    @Resource
    private ReceiptDetailMapper receiptDetailMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void addReceipt(ReceiptAddDTO receiptAddDTO) {
        // 1. 保存收款单主表信息
        Receipt receipt = new Receipt();
        BeanUtils.copyProperties(receiptAddDTO, receipt);
        
        // 生成主键ID
        String id = String.valueOf(IdWorker.getId());
        receipt.setId(id);
        
        // 设置默认值
        receipt.setExamine(0); // 未审核
        receipt.setNucleus(0); // 未核销
        
        // 2. 保存主表数据
        receiptMapper.insert(receipt);
        
        // 3. 保存收款单详情信息
        List<ReceiptSettlementDetailDTO> details = receiptAddDTO.getMore();
        if (details != null && !details.isEmpty()) {
            for (ReceiptSettlementDetailDTO detail : details) {
                ReceiptDetail receiptDetail = new ReceiptDetail();
                BeanUtils.copyProperties(detail, receiptDetail);
                
                // 生成主键ID
                receiptDetail.setId(String.valueOf(IdWorker.getId()));
                receiptDetail.setPid(id); // 关联主表ID

                receiptDetail.setMoney(detail.getAmount());
                
                receiptDetailMapper.insert(receiptDetail);
            }
        }
    }
}