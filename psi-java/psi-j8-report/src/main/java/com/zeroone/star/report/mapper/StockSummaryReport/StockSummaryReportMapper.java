package com.zeroone.star.report.mapper.StockSummaryReport;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.report.wss_KazamataNeri.*;
import com.zeroone.star.project.query.j8.report.StockSummaryReportQuery;
import com.zeroone.star.report.entity.do_KazamataNeri.Warehouse;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface StockSummaryReportMapper {



//    JsonVO<PageDTO<StockSummaryReportDTO>> listStockSummaryReport(StockSummaryReportQuery stockSummaryReportQuery);
//    Page<StockSummaryReportDTO> listStockSummaryReport(StockSummaryReportQuery stockSummaryReportQuery);

    /**
     * 查找采购退货单的成本，数量，总成本
     * @param stockSummaryReportDTO
     * @return
     */
//    @Select("select price,nums,total from bre_info right join goods on bre_info.goods = #{id}")
//    @ResultMap("StockSummaryReportMap")
//    List<BreDTO> findBreByGoods();
    BreDTO findBreByGoods(StockSummaryReportDTO stockSummaryReportDTO);

    /**
     * 查找采购单的成本，数量，总成本
     * @param stockSummaryReportDTO
     * @return
     */
//    @Select("select price,nums,total from buy_info right join goods on buy_info.goods = #{number}")
//    @ResultMap("StockSummaryReportMap")
    BuyDTO findBuyByGoods(StockSummaryReportDTO stockSummaryReportDTO);

    /**
     * 查找其他出库单的成本，数量，总成本
     * @param stockSummaryReportDTO
     * @return
     */
//    @Select("select price,nums,total from entry_info right join goods on entry_info.goods = #{stockSummaryReportDTO}")
//    @ResultMap("StockSummaryReportMap")
    EntryDTO findEntryByGoods(StockSummaryReportDTO stockSummaryReportDTO);

    /**
     * 查找其他入库单的成本，数量，总成本
     * @param stockSummaryReportDTO
     * @return
     */
//    @Select("select price,nums,total from extry_info right join goods on extry_info.goods = #{stockSummaryReportDTO}")
//    @ResultMap("StockSummaryReportMap")
    ExtryDTO findExtryByGoods(StockSummaryReportDTO stockSummaryReportDTO);

    /**
     * 查找期初的成本，数量，总成本
     * @param stockSummaryReportDTO
     * @return
     */
//    @Select("select price,nums,price * nums from room_info " +
//                "right join goods on #{stockSummaryReportDTO} = " +
//            "(select goods from room where room_info.pstockSummaryReportDTO = room.stockSummaryReportDTO)")
//    @ResultMap("StockSummaryReportMap")
    RoomDTO findRoomByGoods(StockSummaryReportDTO stockSummaryReportDTO);

    /**
     * 查找销售单的成本，数量，总成本
     * @param stockSummaryReportDTO
     * @return
     */
//    @Select("select price,nums,total from sell_info right join goods on sell_info.goods = #{stockSummaryReportDTO}")
//    @ResultMap("StockSummaryReportMap")
    SellDTO findSellByGoods(StockSummaryReportDTO stockSummaryReportDTO);

    /**
     * 查找销售退货单的成本，数量，总成本
     * @param stockSummaryReportDTO
     * @return
     */
//    @Select("select price,nums,total from sre_info right join goods on sre_info.goods = #{stockSummaryReportDTO}")
//    @ResultMap("StockSummaryReportMap")
    SreDTO findSreByGoods(StockSummaryReportDTO stockSummaryReportDTO);

    /**
     * 查找调拨单-入的成本，数量，总成本
     * @param stockSummaryReportDTO
     * @return
     */
//    @Select("select price,nums,total from swap_info right join goods on swap_info.goods = #{stockSummaryReportDTO} where storehouse is not null")
//    @ResultMap("StockSummaryReportMap")
    SwapStorehouseDTO findSwapStorehouseByGoods(StockSummaryReportDTO stockSummaryReportDTO);

    /**
     * 查找调拨单-出的成本，数量，总成本
     * @param stockSummaryReportDTO
     * @return
     */
//    @Select("select price,nums,total from swap_info right join goods on swap_info.goods = #{stockSummaryReportDTO} where warehouse is not null")
//    @ResultMap("StockSummaryReportMap")
    SwapWarehouseDTO findWarehouseByGoods(StockSummaryReportDTO stockSummaryReportDTO);

    /**
     * 查询商品
     * @param stockSummaryReportQuery
     * @return
     */
//    @ResultMap("StockSummaryReportMap")
//    @Results(number = "StockSummaryReportDTO", value = {
//            @Result(property = "breDTO", column = "id",
//                    one = @One(select = "findBreByGoods")),
//            @Result(property = "buyDTO", column = "id",
//                    one = @One(select = "findBuyByGoods")),
//            @Result(property = "entryDTO", column = "id",
//                    one = @One(select = "findEntryByGoods")),
//            @Result(property = "extryDTO", column = "id",
//                    one = @One(select = "findExtryByGoods")),
//            @Result(property = "roomDTO", column = "id",
//                    one = @One(select = "findRoomByGoods")),
//            @Result(property = "sellDTO", column = "id",
//                    one = @One(select = "findSellByGoods")),
//            @Result(property = "sreDTO", column = "id",
//                    one = @One(select = "findSreByGoods")),
//            @Result(property = "swapStorehouseDTO", column = "id",
//                    one = @One(select = "findSwapStorehouseByGoods")),
//            @Result(property = "swapWarehouseDTO", column = "id",
//                    one = @One(select = "findSwapWarehouseByGoods")),
//    })
//    @Select({
//            "<script>",
//            "select",
//            "goods.name, goods.number, goods.spec, goods.unit",
//            "from",
//            "goods left join summary on goods.id = summary.goods",
//            "<where>",
//            "<if test='goods != null and goods != \"\"'>",
//            "AND goods.name LIKE concat('%', #{goods}, '%')",
//            "</if>",
//            "<if test='startTime != null'>",
//            "AND summary.time >= #{startTime}",
//            "</if>",
//            "<if test='endTime != null'>",
//            "AND summary.time <= #{endTime}",
//            "</if>",
//            "</where>",
//            "</script>"
//    })
//    @ResultType(com.zeroone.star.project.dto.j8.report.wss_KazamataNeri.StockSummaryReportDTO.class)
    List<StockSummaryReportDTO> findGoods(StockSummaryReportQuery stockSummaryReportQuery);

//    @Select("select * from warehouse")
//    List<Warehouse> findWareHouse(StockSummaryReportQuery stockSummaryReportQuery);
}









///**
// * 查找其他出库单的成本，数量，总成本
// * @param stockSummaryReportQuery
// * @return
// */
//@Select("select price,nums,total from sor_info")
//SorDTO findSorByGoods(StockSummaryReportQuery stockSummaryReportQuery);