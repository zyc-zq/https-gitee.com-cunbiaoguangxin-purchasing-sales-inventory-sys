package com.zeroone.star.purchase.service.impl;

import com.alibaba.druid.util.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseNoteListDTO;
import com.zeroone.star.project.query.j3.purchase.PurchaseNoteQuery;
import com.zeroone.star.purchase.DO.BuyDO;
import com.zeroone.star.purchase.DO.GoodsDO;
import com.zeroone.star.purchase.VO.BuyVO;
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
        Page<BuyVO> page = new Page<>(query.getPageIndex(), query.getPageSize());

        //构建查询条件
        LambdaQueryWrapper<BuyDO> queryWrapper = new LambdaQueryWrapper<>();

        //查询条件
        //商品名称留空（已经在xml文件中处理）
        //单据编号
        if(query.getNumber() != null && !query.getNumber().isEmpty()) {
            queryWrapper.like(BuyDO::getNumber, query.getNumber());
        }
        //备注信息
        if (query.getData() != null && !query.getData().isEmpty()){
            queryWrapper.like(BuyDO::getData, query.getData());
        }
        //供应商名称
        if (query.getSupplier() != null && !query.getSupplier().isEmpty()){
            queryWrapper.like(BuyDO::getSupplier, query.getSupplier());
        }
        //制单人
        if (query.getNoteUser() != null && !query.getNoteUser().isEmpty()){
            queryWrapper.like(BuyDO::getNoteUser, query.getNoteUser());
        }
        //关联人员
        if (query.getPeople() != null && !query.getPeople().isEmpty()){
            queryWrapper.like(BuyDO::getPeople, query.getPeople());
        }

        //审核状态
        if (query.getExamine() != null){
            queryWrapper.eq(BuyDO::getExamine, query.getExamine());
        }
        //核销状态
        if (query.getNucleus() != null){
            queryWrapper.eq(BuyDO::getNucleus, query.getNucleus());
        }
        //费用状态
        if (query.getCse() != null){
            queryWrapper.eq(BuyDO::getCse, query.getCse());
        }
        //发票状态
        if (query.getInvoice() != null){
            queryWrapper.eq(BuyDO::getInvoice, query.getInvoice());
        }
        //核销状态
        if (query.getCheckStatus() != null){
            queryWrapper.eq(BuyDO::getCheckStatus, query.getCheckStatus());
        }

        //开始时间
        if (query.getStartTime() != null && !query.getStartTime().isEmpty()){
            //YYYY-MM-DD
            queryWrapper.ge(BuyDO::getTime, query.getStartTime());
        }
        //结束时间
        if (query.getEndTime() != null && !query.getEndTime().isEmpty()){
            queryWrapper.le(BuyDO::getTime, query.getEndTime());
        }

        //执行分页查询
        Page<BuyVO> resultPage = this.baseMapper.selectPageWithProduct(page, queryWrapper, query);

        //转化你为PageDTO返回
        return PageDTO.create(resultPage, PurchaseNoteListDTO.class);
    }

}
