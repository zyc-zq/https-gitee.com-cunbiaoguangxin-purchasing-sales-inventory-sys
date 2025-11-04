package com.zeroone.star.purchase.service.impl;

import com.zeroone.star.project.dto.j3.purchase.PurchaseReturnAddDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseReturnGoodsDetailDTO;
import com.zeroone.star.project.vo.j3.purchase.PurchaseReturnDetailVO;
import com.zeroone.star.purchase.DO.BreDO;
import com.zeroone.star.purchase.DO.BreInfoDO;
import com.zeroone.star.purchase.mapper.BreInfoMapper;
import com.zeroone.star.purchase.service.IBreInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.purchase.service.IBreService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

/**
 * <p>
 * 采购退货单详情 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Service
public class BreInfoServiceImpl extends ServiceImpl<BreInfoMapper, BreInfoDO> implements IBreInfoService {

    /**
     * 注入BreInfoMapper
     *
     * @Author：xiaoliu
     */
    @Resource
    private BreInfoMapper breInfoMapper;

    /**
     * 注入IBreService
     * @Author：xiaoliu
     */
    @Resource
    private IBreService iBreService;

    /**
     * @auther xiaoliu
     * 获取取指定采购退货单详情VO
     * @param id
     * @return
     */
    @Override
    public PurchaseReturnDetailVO getPurchaseReturnDetailVO(String id) {
        // 1.查询表bre，得到退货单数据
        BreDO breDO = iBreService.getById(id);

        // 2.BreDO转PurchaseReturnDetailVO
        PurchaseReturnDetailVO purchaseReturnDetailVO = new PurchaseReturnDetailVO();
        BeanUtils.copyProperties(breDO, purchaseReturnDetailVO);

        // 3.查询bre_info,goods表得 到采购退货商品详情DTO
        List<PurchaseReturnGoodsDetailDTO> purchaseReturnGoodsDetailDTOList = breInfoMapper.selectPurchaseReturnGoodsDetail(id);

        // 4.封装为VO对象
        purchaseReturnDetailVO.setDetails(purchaseReturnGoodsDetailDTOList);

        return purchaseReturnDetailVO;
    }
}
