package com.zeroone.star.sale.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j4.sale.SaleReturnDTO;
import com.zeroone.star.project.dto.j4.sale.SaleReturnInfoDTO;
import com.zeroone.star.project.query.j4.sale.SaleReturnQuery;
import com.zeroone.star.sale.mapper.SaleReturnMapper;
import com.zeroone.star.sale.service.SaleReturnFormService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.zeroone.star.project.dto.j4.sale.SalesReturnOrderDTO;
import com.zeroone.star.project.dto.j4.sale.info.SalesReturnOrderInfo;
import com.zeroone.star.sale.entity.IsSre;
import com.zeroone.star.sale.entity.IsSreInfo;
import com.zeroone.star.sale.mapper.IsSreInfoMapper;
import com.zeroone.star.sale.mapper.IsSreMapper;
import com.zeroone.star.sale.service.SaleReturnFormService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

@Slf4j
@Service
public class SaleReturnFormServiceImpl implements SaleReturnFormService {

    @Resource
    SaleReturnMapper saleReturnMapper;

    @Resource
    private SaleReturnFormMapper mapper;

    @Resource
    private IsSreMapper isSreMapper;

    @Resource
    private IsSreInfoMapper isSreInfoMapper;

    @Override
    public PageDTO<SaleReturnDTO> pageSaleReturn(SaleReturnQuery saleReturnQuery) {

        Long pageSize = saleReturnQuery.getPageSize() < 1 ? 10 : saleReturnQuery.getPageSize();
        Long pageIndex = saleReturnQuery.getPageIndex() < 1 ? 1 : saleReturnQuery.getPageIndex();

        Page<SaleReturnDTO> page = new Page<>(pageIndex, pageSize);
        Page<SaleReturnDTO> resultPage = saleReturnMapper.selectSaleReturnPage(page, saleReturnQuery);

        PageDTO<SaleReturnDTO> pageDTO = PageDTO.create(resultPage);

        return pageDTO;
    }

    @Override
    public List<SaleReturnInfoDTO> listSaleReturnInfo(String id) {
        List<SaleReturnInfoDTO> list = saleReturnMapper.selectSaleRReturnInfo(id);
        return Collections.emptyList();
    }

    @Override
    @Transactional
    public boolean addSalesReturnOrder(SalesReturnOrderDTO dto) {
        //将dto转换成isSre
        IsSre isSre = mapper.toIsSre(dto);
        //插入isSre
        isSre.setId(null);
        int insert = isSreMapper.insert(isSre);

        if(insert<=0){
            return false;
        }
        //获取isSre的id
        String mainId = isSre.getId();
        //将dto转换成isSreInfo
        SalesReturnOrderInfo[] salesReturnOrderInfos = dto.getSalesReturnOrderInfos();
        //批量插入isSreInfo,给pid赋值
        for(int i = 0;i<salesReturnOrderInfos.length;i++){
            IsSreInfo isSreInfo = mapper.toIsSreInfo(salesReturnOrderInfos[i]);
            isSreInfo.setId(null);
            isSreInfo.setPid(mainId);
            int inserted = isSreInfoMapper.insert(isSreInfo);
            if(inserted<=0){
                return false;
            }
        }
        return true;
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
        if(update<=0){
            return false;
        }
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteSalesReturnOrder(String id) {
        //查找要删除isSre所关联的isSreInfo
        IsSre isSre = isSreMapper.selectById(id);
        System.out.println(0);
        //如果没有该对象则返回false
        if(isSre==null){
            return false;
        }
        System.out.println(1);
        LambdaQueryWrapper<IsSreInfo> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(IsSreInfo::getPid,isSre.getId());
        //批量删除isSreInfo
        int deleted = isSreInfoMapper.delete(wrapper);
        System.out.println(2);
        //删除isSre
        int delete = isSreMapper.deleteById(isSre.getId());
        if(delete<=0){
            return false;
        }
        return true;
    }
}
