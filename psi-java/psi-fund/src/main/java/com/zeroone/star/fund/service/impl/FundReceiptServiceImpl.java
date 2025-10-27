package com.zeroone.star.fund.service.impl;

import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.zeroone.star.common.exception.BusinessException;
import com.zeroone.star.fund.entity.Receipt;
import com.zeroone.star.fund.entity.ReceiptDetail;
import com.zeroone.star.fund.mapper.ReceiptDetailMapper;
import com.zeroone.star.fund.mapper.ReceiptMapper;
import com.zeroone.star.fund.service.FundReceiptService;
import com.zeroone.star.project.dto.j4.fund.ReceiptAddDTO;
import com.zeroone.star.project.dto.j4.fund.ReceiptAuditDTO;
import com.zeroone.star.project.dto.j4.fund.ReceiptDeleteDTO;
import com.zeroone.star.project.dto.j4.fund.ReceiptSettlementDetailDTO;
import com.zeroone.star.project.dto.j4.fund.ReceiptUpdateDTO;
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
    
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void addReceipt(ReceiptAddDTO receiptAddDTO) {
        // 1. 保存收款单主表信息
        Receipt receipt = new Receipt();
        // 手动拷贝属性
        receipt.setCustomer(receiptAddDTO.getCustomer());
        receipt.setTime(receiptAddDTO.getTime());
        receipt.setNumber(receiptAddDTO.getNumber());
        receipt.setTotal(receiptAddDTO.getTotal());
        receipt.setPeople(receiptAddDTO.getPeople());
        receipt.setFile(receiptAddDTO.getFile());
        receipt.setData(receiptAddDTO.getData());
        receipt.setUser(receiptAddDTO.getUser());
        receipt.setFrame(receiptAddDTO.getFrame());

        try {
            if (receiptAddDTO.getInfo() != null) {
                String moreJson = objectMapper.writeValueAsString(receiptAddDTO.getInfo());
                receipt.setMore(moreJson);
            }
        } catch (JsonProcessingException e) {
            // 处理序列化异常
            e.printStackTrace();
        }

        // 生成主键ID
        String id = String.valueOf(IdWorker.getId());
        receipt.setId(id);
        
        // 设置默认值
        receipt.setExamine(0); // 未审核
        receipt.setNucleus(0); // 未核销
        
        // 2. 保存主表数据
        receiptMapper.insert(receipt);
        
        // 3. 保存收款单详情信息
        List<ReceiptSettlementDetailDTO> details = receiptAddDTO.getInfo();
        if (details != null && !details.isEmpty()) {
            for (ReceiptSettlementDetailDTO detail : details) {
                ReceiptDetail receiptDetail = new ReceiptDetail();
                // 拷贝属性
                receiptDetail.setAccount(detail.getAccount());
                receiptDetail.setMoney(detail.getAmount());
                receiptDetail.setSettle(detail.getSettle());
                receiptDetail.setData(detail.getData());
                
                // 生成主键ID
                receiptDetail.setId(String.valueOf(IdWorker.getId()));
                receiptDetail.setPid(id); // 关联主表ID

                receiptDetailMapper.insert(receiptDetail);
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateReceipt(ReceiptUpdateDTO receiptUpdateDTO) {
        // 1. 查询原收款单，检查审核状态
        Receipt oldReceipt = receiptMapper.selectById(receiptUpdateDTO.getId());
        if (oldReceipt != null && oldReceipt.getExamine() == 1) {
            throw new BusinessException("收款单已审核，不能直接修改，请先反审核");
        }

        // 2. 构建新的收款单实体
        Receipt receipt = new Receipt();
        receipt.setId(receiptUpdateDTO.getId());
        receipt.setCustomer(receiptUpdateDTO.getCustomer());
        receipt.setTime(receiptUpdateDTO.getTime());
        receipt.setNumber(receiptUpdateDTO.getNumber());
        receipt.setTotal(receiptUpdateDTO.getTotal());
        receipt.setPeople(receiptUpdateDTO.getPeople());
        receipt.setFile(receiptUpdateDTO.getFile());
        receipt.setData(receiptUpdateDTO.getData());
        receipt.setUser(receiptUpdateDTO.getUser());
        receipt.setFrame(receiptUpdateDTO.getFrame());

        try {
            if (receiptUpdateDTO.getInfo() != null) {
                String moreJson = objectMapper.writeValueAsString(receiptUpdateDTO.getInfo());
                receipt.setMore(moreJson);
            }
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        // 3. 更新主表数据
        receiptMapper.updateById(receipt);

        // 4. 删除原有明细
        receiptDetailMapper.deleteByPid(receiptUpdateDTO.getId());

        // 5. 插入新明细
        List<ReceiptSettlementDetailDTO> details = receiptUpdateDTO.getInfo();
        if (details != null && !details.isEmpty()) {
            for (ReceiptSettlementDetailDTO detail : details) {
                ReceiptDetail receiptDetail = new ReceiptDetail();
                receiptDetail.setAccount(detail.getAccount());
                receiptDetail.setMoney(detail.getAmount());
                receiptDetail.setSettle(detail.getSettle());
                receiptDetail.setData(detail.getData());
                receiptDetail.setId(String.valueOf(IdWorker.getId()));
                receiptDetail.setPid(receiptUpdateDTO.getId());

                receiptDetailMapper.insert(receiptDetail);
            }
        }
    }

    @Override
    public void auditReceipt(ReceiptAuditDTO receiptAuditDTO) {
        List<String> ids = receiptAuditDTO.getIds();

        if (ids == null || ids.isEmpty()) {
            throw new BusinessException("审核单号不能为空");
        }

        for (String id : ids) {
            // 根据ID查询收款单
            Receipt receipt = receiptMapper.selectById(id);
            if (receipt == null) {
                throw new BusinessException("收款单不存在: " + id);
            }

            // 判断当前审核状态并进行切换
            if (receipt.getExamine() == 0) {
                // 未审核状态(0) -> 审核状态(1)
                receipt.setExamine(1);
            } else {
                // 已审核状态(1) -> 未审核状态(0)
                receipt.setExamine(0);
            }

            receiptMapper.updateById(receipt);
        }
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteReceipt(ReceiptDeleteDTO receiptDeleteDTO) {
        List<String> receiptIds = receiptDeleteDTO.getReceiptIds();
        
        if (receiptIds == null || receiptIds.isEmpty()) {
            throw new BusinessException("收款单ID列表不能为空");
        }
        
        for (String id : receiptIds) {
            // 检查收款单是否存在
            Receipt receipt = receiptMapper.selectById(id);
            if (receipt == null) {
                throw new BusinessException("收款单不存在: " + id);
            }
            
            // 检查收款单是否已审核
            if (receipt.getExamine() == 1) {
                throw new BusinessException("收款单已审核，不能直接删除，请先反审核");
            }
            
            // 删除主表记录
            receiptMapper.deleteById(id);
            
            // 删除明细记录
            receiptDetailMapper.deleteByPid(id);
        }
    }
}