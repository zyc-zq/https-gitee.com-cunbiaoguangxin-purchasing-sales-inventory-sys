package com.zeroone.star.finance.controller;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.BillDTO;
import com.zeroone.star.project.dto.j8.finance.BillInfoDTO;
import com.zeroone.star.project.j8.finance.TradeExpense;
import com.zeroone.star.project.query.j8.finance.BillQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/tradeExpense/bill")
@Api(tags = "购销费用")
public class BillController implements TradeExpense {

    /**
     * 获取购销费用报表（支持条件查询 + 分页）
     * @param query 查询参数
     * @return 购销费用列表
     */
    @GetMapping("/list")
    @ApiOperation(value = "获取购销费用报表")
    @Override
    public JsonVO<PageDTO<BillDTO>> listBill(BillQuery query) {
        return null;
    }

    /**
     * 导出费用数据（Excel/CSV）
     * @return 报表
     */
    @GetMapping(value = "/export", produces = "application/octet-stream")
    @ApiOperation("导出Excel")
    public ResponseEntity<byte[]> exportBillExcel(List<Integer> ids){
        return null;
    }

    /**
     * 获取结算单数据
     * @param ids
     * @return 结算单数据详情
     */
    @GetMapping()
    @ApiOperation("获取结算单数据")
    @Override
    public JsonVO<BillInfoDTO> getSettle(List<Integer> ids) {
        return null;
    }
}
