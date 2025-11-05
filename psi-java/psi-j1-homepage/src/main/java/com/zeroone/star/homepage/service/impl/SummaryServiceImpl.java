package com.zeroone.star.homepage.service.impl;

import com.zeroone.star.homepage.mapper.SummaryMapper;
import com.zeroone.star.homepage.service.ISummaryService;
import com.zeroone.star.project.components.user.UserDTO;
import com.zeroone.star.project.components.user.UserHolder;
import com.zeroone.star.project.dto.j1.homepage.SummaryDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.ArrayList;

@Slf4j
@Service
public class SummaryServiceImpl implements ISummaryService {

    @Resource
    private SummaryMapper summaryMapper;

    @Resource
    private UserHolder userHolder;

    /**
     * 获取汇总信息
     * @return 包含多个SummaryDTO的列表，每个DTO代表一项汇总数据
     */
    @Override
    public ArrayList<SummaryDTO> getSummaryInfo() {
        String cur_userID;
        try {
            UserDTO currentUser = userHolder.getCurrentUser();
            if (currentUser == null) {
                log.warn("无法获取当前登录用户信息");
                return new ArrayList<>();
            }
            cur_userID = currentUser.getId();
        } catch (Exception e) {
            log.error("获取当前用户信息时发生异常", e);
            return new ArrayList<>();
        }

        String framePID = summaryMapper.getCur_FrameID(cur_userID);
        if (framePID == null) {
            log.warn("无法获取用户 {} 的组织frameID", cur_userID);
            return new ArrayList<>();
        }

        // 1. 依次调用Mapper方法查询所有原始数据
        Long totalGoods = summaryMapper.getTotalGoodsCount();
        BigDecimal totalStock = summaryMapper.getTotalStockSum();
        Long totalCustomers = summaryMapper.getTotalCustomersCount(framePID);
        Long totalSuppliers = summaryMapper.getTotalSuppliersCount(framePID);
        Long stockWarnings = summaryMapper.getStockWarningCount();
        Long expiryWarnings = summaryMapper.getExpiryWarningCount();

        // 2. 创建一个列表来存储所有 SummaryDTO 对象
        ArrayList<SummaryDTO> resultList = new ArrayList<>();

        // 3. 将每一项数据分别封装成一个 SummaryDTO 对象并添加到列表中
        // 注意：DTO 中的 value 是 Integer, 需要进行类型转换
        // "to" 字段的值需要你根据前端路由来确定，这里我先提供一些示例值
        resultList.add(new SummaryDTO("商品总数", totalGoods.intValue(), "/goods"));
        resultList.add(new SummaryDTO("库存总数", totalStock.intValue(), "/stock")); // 假设路由为 /stock
        resultList.add(new SummaryDTO("客户总数", totalCustomers.intValue(), "/customer"));
        resultList.add(new SummaryDTO("供应商总数", totalSuppliers.intValue(), "/supplier"));
        resultList.add(new SummaryDTO("库存预警", stockWarnings.intValue(), "/warnings/stock")); // 假设路由
        resultList.add(new SummaryDTO("保质期预警", expiryWarnings.intValue(), "/warnings/expiry")); // 假设路由

        // 4. 返回最终的列表
        return resultList;
    }
}