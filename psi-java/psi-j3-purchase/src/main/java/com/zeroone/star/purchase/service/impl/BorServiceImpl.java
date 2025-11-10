package com.zeroone.star.purchase.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zeroone.star.project.components.user.UserHolder;
import com.zeroone.star.project.dto.j3.purchase.PurchaseOrderAddDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseOrderInfoDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseOrderUpdateDTO;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.purchase.DO.BorDO;
import com.zeroone.star.purchase.DO.BorInfoDO;
import com.zeroone.star.purchase.mapper.BorMapper;
import com.zeroone.star.purchase.service.IBorInfoService;
import com.alibaba.cloud.commons.lang.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j3.purchase.*;
import com.zeroone.star.project.query.j3.purchase.PurchaseOrderQuery;
import com.zeroone.star.purchase.DO.BorDO;
import com.zeroone.star.purchase.DO.BorInfoDO;
import com.zeroone.star.purchase.DO.BuyDO;
import com.zeroone.star.purchase.DO.GoodsDO;
import com.zeroone.star.purchase.mapper.BorInfoMapper;
import com.zeroone.star.purchase.mapper.BorMapper;
import com.zeroone.star.purchase.mapper.BuyMapper;
import com.zeroone.star.purchase.mapper.GoodsMapper;
import com.zeroone.star.purchase.service.IBorService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 采购订单 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Service
public class BorServiceImpl extends ServiceImpl<BorMapper, BorDO> implements IBorService {
    @Resource
    private IBorInfoService borInfoService;
    @Resource
    private UserHolder userHolder;

    /**
     * 新增采购订单
     * @param purchaseOrderAddDTO
     * @return
     */
    @Transactional
    public JsonVO<String> addPurchaseOrder(PurchaseOrderAddDTO purchaseOrderAddDTO) {
        BorDO bor = BeanUtil.copyProperties(purchaseOrderAddDTO, BorDO.class);

        List<PurchaseOrderInfoDTO> borInfoDTOList = purchaseOrderAddDTO.getPurchaseOrderInfoDTOList();

        // 1、将bor插入数据库中，并返回生成的id
        bor.setExamine(0);      // 设置审核状态为未审核
        bor.setState(0);        // 设置入库状态为未入库
        try {
            bor.setUser(userHolder.getCurrentUser().getId());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        save(bor);

        String id = bor.getId();

        // 2、将borInfo插入到数据库中
        List<BorInfoDO> borInfoList = new ArrayList<>();
        for (PurchaseOrderInfoDTO borInfoDTO : borInfoDTOList) {
            BorInfoDO borInfo = BeanUtil.copyProperties(borInfoDTO, BorInfoDO.class);
            borInfo.setPid(id);    // 设置所属id
            borInfoList.add(borInfo);
        }
        borInfoService.saveBatch(borInfoList);

        return JsonVO.success(id);
    }

    /**
     * 修改采购订单
     * @param purchaseOrderUpdateDTO
     * @return
     */
    @Override
    @Transactional
    public JsonVO<String> updatePurchaseOrder(PurchaseOrderUpdateDTO purchaseOrderUpdateDTO) {

        String id = purchaseOrderUpdateDTO.getId();

        BorDO bor = BeanUtil.copyProperties(purchaseOrderUpdateDTO, BorDO.class);
        List<PurchaseOrderInfoDTO> borInfoDTOList = purchaseOrderUpdateDTO.getPurchaseOrderInfoDTOList();

        try {
            // 设置操作人 id
            bor.setUser(userHolder.getCurrentUser().getId());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        // 修改采购订单
        updateById(bor);

        // 修改采购订单详情
        // 1、删除原始的采购订单详情信息
        QueryWrapper<BorInfoDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("pid", id);
        borInfoService.remove(queryWrapper);
        // 2、插入新的采购订单详情信息
        ArrayList<BorInfoDO> borInfoList = new ArrayList<>();
        for (PurchaseOrderInfoDTO borInfoDTO : borInfoDTOList) {
            BorInfoDO borInfo = BeanUtil.copyProperties(borInfoDTO, BorInfoDO.class);
            borInfo.setPid(id);    // 设置所属id
            borInfoList.add(borInfo);
        }
        borInfoService.saveBatch(borInfoList);

        return JsonVO.success(id);
    }

    /**
     * 删除采购订单
     * @param ids
     * @return
     */
    @Transactional
    public JsonVO<String> deletePurchaseOrder(List<String> ids) {

        // 删除采购订单详情信息
        QueryWrapper<BorInfoDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.in("pid", ids);
        borInfoService.remove(queryWrapper);

        // 删除采购订单
        removeByIds(ids);

        return JsonVO.success("删除采购订单成功！！");
    }

    /**
     * 获取采购订单列表(条件+分页)
     * @Author 待兼唐怀瑟
     * @param query
     * @return
     */
    @Override
    public PageDTO<PurchaseOrderListDTO> listPurchaseOrders(PurchaseOrderQuery query) {
        // 分页插件对象
        IPage<BorDO> ipage = new Page<>(query.getPageIndex(), query.getPageSize());

        // 条件
        LambdaQueryWrapper<BorDO> w = new LambdaQueryWrapper<>();
        w.likeRight(StringUtils.isNotBlank(query.getNumber()), BorDO::getNumber, query.getNumber())
                .eq(StringUtils.isNotBlank(query.getSupplier()), BorDO::getSupplier, query.getSupplier())
                .eq(StringUtils.isNotBlank(query.getPeople()), BorDO::getPeople, query.getPeople())
                .eq(StringUtils.isNotBlank(query.getUser()), BorDO::getUser, query.getUser())
                .eq(StringUtils.isNotBlank(query.getExamine()), BorDO::getExamine, query.getExamine())
                .eq(StringUtils.isNotBlank(query.getState()), BorDO::getState, query.getState());

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        if (StringUtils.isNotBlank(query.getDocumentStartTime())) {
            LocalDateTime start = LocalDate.parse(query.getDocumentStartTime(), fmt).atStartOfDay();
            w.ge(BorDO::getTime, start);
        }
        if (StringUtils.isNotBlank(query.getDocumentEndTime())) {
            LocalDateTime end = LocalDate.parse(query.getDocumentEndTime(), fmt).atTime(23, 59, 59);
            w.le(BorDO::getTime, end);
        }
        if (StringUtils.isNotBlank(query.getArrivalStartTime())) {
            LocalDateTime start = LocalDate.parse(query.getArrivalStartTime(), fmt).atStartOfDay();
            w.ge(BorDO::getArrival, start);
        }
        if (StringUtils.isNotBlank(query.getArrivalEndTime())) {
            LocalDateTime end = LocalDate.parse(query.getArrivalEndTime(), fmt).atTime(23, 59, 59);
            w.le(BorDO::getArrival, end);
        }
        w.orderByDesc(BorDO::getTime);

        // 执行分页
        ipage = this.page(ipage, w);

        return PageDTO.create((Page<BorDO>)ipage, PurchaseOrderListDTO.class);
    }

    @Resource
    private BorInfoMapper borInfoMapper;
    @Resource
    private GoodsMapper goodsMapper;
    @Resource
    private BuyMapper buyMapper;

    /**
     * 获取指定采购订单详情
     * @Author 待兼唐怀瑟
     * @param id
     * @return
     */
    @Override
    public PurchaseOrderDetailDTO getPurchaseOrderDetail(String id) {
        BorDO bor = this.getById(id);
        if (bor == null) throw new RuntimeException("单据不存在");

        PurchaseOrderDetailDTO dto = new PurchaseOrderDetailDTO();

        // 采购订单详情
        List<BorInfoDO> infoList = borInfoMapper.selectList(
                new LambdaQueryWrapper<BorInfoDO>().eq(BorInfoDO::getPid, id)
                        .last("LIMIT 1"));
        if (!infoList.isEmpty()) {
            BorInfoDO info = infoList.get(0);
            GoodsDO g = goodsMapper.selectById(info.getGoods());

            dto.setGoods(info.getGoods());      // 商品编号
            dto.setName(g == null ? "" : g.getName()); // 商品名称
            dto.setSpec(g == null ? "" : g.getSpec()); // 规格型号
            dto.setAttr(info.getAttr());        // 辅助属性
            dto.setWarehouse(info.getWarehouse()); // 仓库
            dto.setUnit(info.getUnit());        // 单位
            dto.setPrice(info.getPrice().toPlainString()); // 单价
            dto.setNums(info.getNums().toPlainString());   // 数量
            dto.setHandle(info.getHandle().toPlainString());// 入库数量
            dto.setAmount(info.getTotal().toPlainString()); // 金额
            dto.setTax(info.getTax().toPlainString());      // 税率(%)
            dto.setTat(info.getTat().toPlainString());      // 税额
            dto.setTpt(info.getTpt().toPlainString());      // 价税合计
            dto.setData(info.getData());        // 备注信息（明细）
        }

        //抬头字段
        PurchaseOrderOtherDetailDTO header = new PurchaseOrderOtherDetailDTO();
        header.setSupplier(bor.getSupplier());   // 供应商
        header.setTime(bor.getTime().toLocalDate().toString()); // 单据日期
        header.setNumber(bor.getNumber());       // 单据编号
        header.setTotal(bor.getTotal().toPlainString()); // 单据金额
        header.setActual(bor.getActual().toPlainString()); // 实际金额
        header.setPeople(bor.getPeople());       // 关联人员
        header.setArrivalTime(bor.getArrival() == null ? "" : bor.getArrival().toLocalDate().toString()); // 到货日期
        header.setLogistics(bor.getLogistics()); // 物流信息
        header.setFile(bor.getFile());           // 单据附件
        header.setData(bor.getData());           // 备注信息（主单）

        dto.setPurchaseOrderOtherDetailDTO(header);
        return dto;
    }

    /**
     * 审核/反审核(支持批量)
     * @Author 待兼唐怀瑟
     * @param dto
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<String> batchApprovePurchaseOrders(AuditRequestDTO dto) {
        List<String> idList = dto.getIds()
                .stream()
                .map(String::valueOf)
                .collect(Collectors.toList());

        // 反审核锁:bor.number在buy.source中存在且 number非空禁止反审核
        if (dto.getType() == 0) {   // 反审核
            for (String id : idList) {
                // 用 bor.id → 拿到 bor 抬头
                BorDO bor = this.getById(id);
                if (bor == null) continue;

                // 锁:buy.source = bor.number且number非空禁止反审核
                BuyDO buy = buyMapper.selectOne(
                        new LambdaQueryWrapper<BuyDO>()
                                .eq(BuyDO::getSource, bor.getNumber())
                                .isNotNull(BuyDO::getNumber)
                                .last("LIMIT 1")
                );
                if (buy != null && buy.getNumber() != null && !buy.getNumber().isEmpty()) {
                    throw new RuntimeException("单据已生成采购单，禁止反审核：" + buy.getNumber());
                }
            }
        }

        // 批量更新 bor 审核状态
        LambdaUpdateWrapper<BorDO> wrapper = new LambdaUpdateWrapper<>();
        wrapper.set(BorDO::getExamine, dto.getType() == 1)
                .in(BorDO::getId, idList);

        this.update(wrapper);

        // 返回受影响 ID
        return idList;
    }
}
