package com.zeroone.star.project.j8.finance;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.BillDTO;
import com.zeroone.star.project.dto.j8.finance.BillInfoDTO;
import com.zeroone.star.project.query.j8.finance.BillQuery;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.http.ResponseEntity;

import java.util.List;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.tradeexpense.TradeExpenseResponseDTO;
import com.zeroone.star.project.query.j8.tradeexpense.TradeExpenseQuery;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.http.ResponseEntity;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.tradeexpense.TradeExpenseResponseDTO;
import com.zeroone.star.project.query.j8.tradeexpense.TradeExpenseQuery;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.http.ResponseEntity;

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
     * 1. 获取费用列表（支持条件查询 + 分页）
     *
     * @param query 条件查询对象
     * @return 查询结果
     */
    JsonVO<PageDTO<TradeExpenseResponseDTO>> queryTradeExpensePage(TradeExpenseQuery query);

    /**
     * 3.导出费用数据（Excel/CSV）
     *
     * @return 报表
     */
    ResponseEntity<byte[]> exportBillExcel();

    /**
     * 4. 获取购销费用报表（支持条件查询 + 分页）
     *
     * @param query 查询参数
     * @return 购销费用列表
     */
    JsonVO<PageDTO<BillDTO>> listBill(BillQuery query);

    /**
     * 5.导出报表数据
     *
     * @return 数据表
     */
    ResponseEntity<byte[]> exportReportData();
}
