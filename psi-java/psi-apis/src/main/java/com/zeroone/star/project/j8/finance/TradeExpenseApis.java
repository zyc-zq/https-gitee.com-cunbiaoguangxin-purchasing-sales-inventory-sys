package com.zeroone.star.project.j8.finance;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.tradeexpense.BillDTO;
import com.zeroone.star.project.dto.j8.finance.tradeexpense.BillInfoDTO;
import com.zeroone.star.project.dto.j8.finance.tradeexpense.TradeExpenseResponseDTO;
import com.zeroone.star.project.query.j8.finance.tradeexpense.BillQuery;
import com.zeroone.star.project.query.j8.finance.tradeexpense.TradeExpenseQuery;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.http.ResponseEntity;

import java.io.IOException;
import java.util.List;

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
public interface TradeExpenseApis {
    JsonVO<PageDTO<TradeExpenseResponseDTO>> queryTradeExpensePage(TradeExpenseQuery query);
    JsonVO<List<BillInfoDTO>> getSettles(List<Integer> ids);
    ResponseEntity<byte[]> exportBillExcel();
    JsonVO<PageDTO<BillDTO>> listBill(BillQuery query);
    ResponseEntity<byte[]> exportReportData() throws IOException;
}
