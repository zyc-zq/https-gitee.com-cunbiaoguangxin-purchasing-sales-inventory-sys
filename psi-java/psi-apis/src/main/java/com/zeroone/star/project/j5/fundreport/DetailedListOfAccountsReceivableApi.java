package com.zeroone.star.project.j5.fundreport;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.fundreport.CashBankStatementDTO;
import com.zeroone.star.project.query.j5.fundreport.CashBankStatementQuery;
import com.zeroone.star.project.query.j5.fundreport.DetailedListOfAccountsReceivableQuery;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.http.ResponseEntity;

/**
 * 应收账款明细表Api
 */
public interface DetailedListOfAccountsReceivableApi {

    /**
     * 查询应收账款明细表
     * @param query 查询参数
     * @return 应收账款明细列表
     */
    JsonVO<PageDTO<CashBankStatementDTO>> listDetailedListOfAccountsReceivable(DetailedListOfAccountsReceivableQuery query);



    /**
     * 导出应收账款明细表
     * @param query 查询参数
     * @return 应收账款明细列表
     */
    ResponseEntity<byte[]> exportDetailedListOfAccountsReceivableToExcel(DetailedListOfAccountsReceivableQuery query);

}
