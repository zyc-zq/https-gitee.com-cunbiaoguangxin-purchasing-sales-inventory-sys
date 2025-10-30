package com.zeroone.star.purchase.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zeroone.star.project.query.j3.purchase.PurchaseReturnQuery;
import com.zeroone.star.project.vo.j3.purchase.PurchaseReturnDetailVO;
import com.zeroone.star.purchase.DO.BreDO;
import com.zeroone.star.purchase.mapper.BreMapper;
import com.zeroone.star.purchase.service.IBreService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

/**
 * <p>
 * 采购退货单 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Service
public class BreServiceImpl extends ServiceImpl<BreMapper, BreDO> implements IBreService {

    /**
     * @param purchaseReturnQuery
     * @return QueryWrapper<BreDO>
     * @author: xiaoliu
     * @author xiaoliu
     * 获取查询包装类（用户根据哪些字段查询，根据前端用户传来的请求对象，得到 mybatis 框架支持的查询类）
     */
    //@Override
    public QueryWrapper<BreDO> getQueryWrapper(PurchaseReturnQuery purchaseReturnQuery) {
        QueryWrapper<BreDO> queryWrapper = new QueryWrapper<>();
        if (purchaseReturnQuery == null) {
            // 查询条件为空，返回空wrapper
            return queryWrapper;
        }

        // 获取请求中的各个字段
        String name = purchaseReturnQuery.getName();
        String number = purchaseReturnQuery.getNumber();
        String supplier = purchaseReturnQuery.getSupplier();
        String createUser = purchaseReturnQuery.getCreateUser();
        LocalDateTime timeStart = purchaseReturnQuery.getTimeStart();
        LocalDateTime timeEnd = purchaseReturnQuery.getTimeEnd();
        String people = purchaseReturnQuery.getPeople();
        Integer examine = purchaseReturnQuery.getExamine();
        Integer nucleus = purchaseReturnQuery.getNucleus();
        Integer cse = purchaseReturnQuery.getCse();
        Integer invoice = purchaseReturnQuery.getInvoice();
        Integer checkStatus = purchaseReturnQuery.getCheckStatus();
        String data = purchaseReturnQuery.getData();

        // 根据请求中的各个字段，进行条件拼接
        queryWrapper
                // 单据编号精确查询
                .eq(StringUtils.isNotBlank(number), "number", number)
                // 供应商
                .eq(supplier != null, "supplier", supplier)
                // 关联人员
                .eq(people != null, "people", people)
                // 制单人
                .eq(createUser != null, "user", createUser)
                // 审核状态
                .eq(examine != null, "examine", examine)
                // 核销状态
                .eq(nucleus != null, "nucleus", nucleus)
                // 费用状态
                .eq(cse != null, "cse", cse)
                // 发票状态
                .eq(invoice != null, "invoice", invoice)
                // 核对状态
                .eq(checkStatus != null, "check", checkStatus)
                // 备注模糊查询
                .like(StringUtils.isNotBlank(data), "data", data);

        // 商品名称需联表模糊查询
        // TODO 后期做性能优化
        if (StringUtils.isNotBlank(name)) {
            queryWrapper.inSql("id",
                    String.format(
                            "SELECT DISTINCT bi.pid FROM bre_info bi " +
                                    "JOIN goods g ON bi.goods = g.id " +
                                    "WHERE g.name LIKE '%%%s%%'",
                            name.replace("'", "''") // 防止注入
                    )
            );
        }

        // 单据时间区间
        if (timeStart != null && timeEnd != null) {
            queryWrapper.between("time", timeStart, timeEnd);
        } else if (timeStart != null) {
            queryWrapper.ge("time", timeStart);
        } else if (timeEnd != null) {
            queryWrapper.le("time", timeEnd);
        }

        // 默认排序（按创建时间降序）
        queryWrapper.orderByDesc("time");

        return queryWrapper;
    }

    /**
     * @param purchaseReturnQuery
     * @return List<BreDO>
     * @author xiaoliu
     * 获取BreDO列表
     */
    @Override
    public List<BreDO> getBreDOList(PurchaseReturnQuery purchaseReturnQuery) {
        // 1.获取查询构造器
        QueryWrapper<BreDO> queryWrapper = this.getQueryWrapper(purchaseReturnQuery);

        // 2.查询数据
        List<BreDO> breDOList = this.list(queryWrapper);

        // 3.返回数据
        return breDOList == null ? Collections.emptyList() : breDOList;
    }

    /**
     * @author xiaoliu
     * 获取采购退货单详情VO
     * @param id
     * @return
     */
    @Override
    public PurchaseReturnDetailVO getPurchaseReturnDetailVO(String id) {
        // 1.查询bre表，得到BreDO
        BreDO breDO = this.getById(id);

        // 2.BreDO转PurchaseReturnDetailVO
        PurchaseReturnDetailVO purchaseReturnDetailVO = new PurchaseReturnDetailVO();
        BeanUtils.copyProperties(breDO, purchaseReturnDetailVO);

        // 3.返回数据
        return purchaseReturnDetailVO;
    }
}
