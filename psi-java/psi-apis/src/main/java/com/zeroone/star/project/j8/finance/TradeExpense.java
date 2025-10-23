package com.zeroone.star.project.j8.finance;

import cn.hutool.json.JSON;
import com.zeroone.star.project.vo.JsonVO;

/**
 * 购销费用接口
 * ---------------------------------
 * 功能模块：
 * 1. 获取费用列表（支持条件查询 + 分页）
 * 2. 获取结算单数据
 * 3. 导出费用数据（Excel/CSV）
 * 4. 获取购销费用报表（支持条件查询 + 分页）
 * 5. 导出报表数据（Excel/CSV）
 */
public interface TradeExpense {
    /**
     * 5.导出报表数据
     */
    void exportReportData();
}
