package com.zeroone.star.sale.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.zeroone.star.project.dto.j4.sale.SalesReturnOrderDTO;
import com.zeroone.star.project.dto.j4.sale.info.SalesReturnOrderInfo;
import com.zeroone.star.sale.entity.IsSre;
import com.zeroone.star.sale.entity.IsSreInfo;
import com.zeroone.star.sale.mapper.IsSreInfoMapper;
import com.zeroone.star.sale.mapper.IsSreMapper;
import com.zeroone.star.sale.service.SaleReturnFormService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

@Service
public class SaleReturnFormServiceImpl implements SaleReturnFormService {

    @Resource
    private SaleReturnFormMapper mapper;

    @Resource
    private IsSreMapper isSreMapper;

    @Resource
    private IsSreInfoMapper isSreInfoMapper;
    @Override
    @Transactional
    public boolean addSalesReturnOrder(SalesReturnOrderDTO dto) {
        //将dto转换成isSre
        IsSre isSre = mapper.toIsSre(dto);
        //将dto转换成isSreInfo
        SalesReturnOrderInfo[] salesReturnOrderInfos = dto.getSalesReturnOrderInfos();
        //批量插入isSreInfo
        for(int i = 0;i<salesReturnOrderInfos.length;i++){
            IsSreInfo isSreInfo = mapper.toIsSreInfo(salesReturnOrderInfos[i]);
            int insert = isSreInfoMapper.insert(isSreInfo);
            if(insert<=0){
                return false;
            }
        }
        //插入isSre
        int insert = isSreMapper.insert(isSre);
        if(insert>0){
            return true;
        }
        return false;
    }

    @Override
    @Transactional
    public boolean updateSalesReturnOrder(SalesReturnOrderDTO dto) {
        //将dto转换成isSre
        IsSre isSre = mapper.toIsSre(dto);
        //将dto转换成isSreInfo
        SalesReturnOrderInfo[] salesReturnOrderInfos = dto.getSalesReturnOrderInfos();
        //批量修改isSreInfo
        for(int i = 0;i<salesReturnOrderInfos.length;i++){
            IsSreInfo isSreInfo = mapper.toIsSreInfo(salesReturnOrderInfos[i]);
            int update = isSreInfoMapper.updateById(isSreInfo);
            if(update<=0){
                return false;
            }
        }
        //修改isSre
        int update = isSreMapper.updateById(isSre);
        if(update>0){
            return true;
        }
        return false;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteSalesReturnOrder(String id) {
        // 2. 转换ID类型（假设主键是Integer）
        Integer sid;
        try {
            sid = Integer.parseInt(id);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("ID格式错误，必须是数字");
        }
        //查找要删除isSre所关联的isSreInfo
        IsSre isSre = isSreMapper.selectById(sid);
        //如果没有该对象则返回false
        if(isSre==null){
            return false;
        }
        LambdaQueryWrapper<IsSreInfo> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(IsSreInfo::getPid,isSre.getId());
        //批量删除isSreInfo
        isSreInfoMapper.delete(wrapper);
        //删除isSre
        int delete = isSreMapper.deleteById(isSre.getId());
        if(delete>0){
            return true;
        }
        return false;
    }
}
