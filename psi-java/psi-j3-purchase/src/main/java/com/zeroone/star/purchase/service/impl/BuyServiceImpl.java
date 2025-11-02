package com.zeroone.star.purchase.service.impl;

import com.alibaba.druid.util.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseNoteListDTO;
import com.zeroone.star.project.query.j3.purchase.PurchaseNoteQuery;
import com.zeroone.star.purchase.DO.BuyDO;
import com.zeroone.star.purchase.mapper.BuyMapper;
import com.zeroone.star.purchase.service.IBuyService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import static com.alibaba.druid.util.StringUtils.*;

/**
 * <p>
 * 采购单 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Service
public class BuyServiceImpl extends ServiceImpl<BuyMapper, BuyDO> implements IBuyService {


    /**
     * 获取采购单列表实现类
     * @param query 查询条件
     * @return
     * @author 加减法
     */
    @Override
    public PageDTO<PurchaseNoteListDTO> listPurchaseNote(PurchaseNoteQuery query){
        //创建分页对象
        Page<BuyDO> page = new Page<>(query.getPageIndex(), query.getPageSize());

        //构建查询条件
        LambdaQueryWrapper<BuyDO> queryWrapper = new LambdaQueryWrapper<>();

        //查询条件
        if (query.getNumber() != null && !query.getNumber().trim().isEmpty()) {
            queryWrapper.like(BuyDO::getNumber, query.getNumber());
        }

        if (query.getSupplier() != null && !query.getSupplier().trim().isEmpty()) {
            queryWrapper.eq(BuyDO::getSupplier, query.getSupplier());
        }

        if (query.getNoteUser() != null && !query.getNoteUser().trim().isEmpty()) {
            queryWrapper.eq(BuyDO::getNoteUser, query.getNoteUser());
        }

        //执行分页查询
        Page<BuyDO> resultPage = this.page(page, queryWrapper);

        //转化你为PageDTO返回
        return PageDTO.create(resultPage, PurchaseNoteListDTO.class);
    }

}
