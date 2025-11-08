package com.zeroone.star.report.mapper.StockSummaryReport;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.report.wss_KazamataNeri.*;
import com.zeroone.star.project.query.j8.report.StockSummaryReportQuery;
import com.zeroone.star.report.entity.do_KazamataNeri.Warehouse;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface StockSummaryReportMapper {
    /**
     * 查找采购退货单的成本，数量，总成本
     * @param stockSummaryReportDTO
     * @return
     */
    BreDTO findBreByGoods(StockSummaryReportDTO stockSummaryReportDTO);

    /**
     * 查找采购单的成本，数量，总成本
     * @param stockSummaryReportDTO
     * @return
     */
    BuyDTO findBuyByGoods(StockSummaryReportDTO stockSummaryReportDTO);

    /**
     * 查找其他出库单的成本，数量，总成本
     * @param stockSummaryReportDTO
     * @return
     */
    EntryDTO findEntryByGoods(StockSummaryReportDTO stockSummaryReportDTO);

    /**
     * 查找其他入库单的成本，数量，总成本
     * @param stockSummaryReportDTO
     * @return
     */
    ExtryDTO findExtryByGoods(StockSummaryReportDTO stockSummaryReportDTO);

    /**
     * 查找期初的成本，数量，总成本
     * @param stockSummaryReportDTO
     * @return
     */
    RoomDTO findRoomByGoods(StockSummaryReportDTO stockSummaryReportDTO);

    /**
     * 查找销售单的成本，数量，总成本
     * @param stockSummaryReportDTO
     * @return
     */
    SellDTO findSellByGoods(StockSummaryReportDTO stockSummaryReportDTO);

    /**
     * 查找销售退货单的成本，数量，总成本
     * @param stockSummaryReportDTO
     * @return
     */
    SreDTO findSreByGoods(StockSummaryReportDTO stockSummaryReportDTO);

    /**
     * 查找调拨单-入的成本，数量，总成本
     * @param stockSummaryReportDTO
     * @return
     */
    SwapStorehouseDTO findSwapStorehouseByGoods(StockSummaryReportDTO stockSummaryReportDTO);

    /**
     * 查找调拨单-出的成本，数量，总成本
     * @param stockSummaryReportDTO
     * @return
     */
    SwapWarehouseDTO findWarehouseByGoods(StockSummaryReportDTO stockSummaryReportDTO);

    /**
     * 查询商品
     * @param stockSummaryReportQuery
     * @return
     */
    List<StockSummaryReportDTO> findGoods(StockSummaryReportQuery stockSummaryReportQuery);


}









///**
// * 查找其他出库单的成本，数量，总成本
// * @param stockSummaryReportQuery
// * @return
// */
//@Select("select price,nums,total from sor_info")
//SorDTO findSorByGoods(StockSummaryReportQuery stockSummaryReportQuery);