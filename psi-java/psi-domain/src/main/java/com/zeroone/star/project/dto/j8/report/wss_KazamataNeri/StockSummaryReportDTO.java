package com.zeroone.star.project.dto.j8.report.wss_KazamataNeri;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.zeroone.star.project.dto.j8.finance.otherexpense.OtherExpenseExcelDTO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@ApiModel("商品收发汇总表详细信息")
public class StockSummaryReportDTO extends ExcelDTO {
//    @ApiModelProperty(value = "goods的id,关联查询用，前端不传参", example = "g001")
//    private String number;
    @ExcelIgnore
    @ApiModelProperty(value = "仓库参数id" )
    private String warehouseNumber;

    @ExcelProperty(value = "商品名称", index = 0)
    @ApiModelProperty(value = "商品名称",example = "刀具")
    private String name;

    @ExcelProperty(value = "仓库", index = 1)
    @ApiModelProperty(value ="仓库信息",example = "1号仓库")
    private List<Integer> warehouse;

    @ExcelProperty(value = "商品编号", index = 2)
    @ApiModelProperty(value = "商品编号", example = "0001")
    private String number;

    @ExcelProperty(value = "规格型号", index = 3)
    @ApiModelProperty(value = "规格型号", example = "DJ-0001")
    private String spec;

    @ExcelProperty(value = "商品单位", index = 4)
    @ApiModelProperty(value = "商品单位", example = "个")
    private String unit;

    @ExcelIgnore
    @ApiModelProperty(value = "采购单(商品收发汇总表)")
    private BuyDTO buyDTO;

    @ExcelIgnore
    @ApiModelProperty(value = "采购退货单(商品收发汇总表)")
    private BreDTO breDTO;

    @ExcelIgnore
    @ApiModelProperty(value = "期初(商品收发汇总表)")
    private RoomDTO roomDTO;

    @ExcelIgnore
    @ApiModelProperty(value = "其它入库单(商品收发汇总表)")
    private EntryDTO entryDTO;

    @ExcelIgnore
    @ApiModelProperty(value = "其它出库单(商品收发汇总表)")
    private ExtryDTO extryDTO;

    @ExcelIgnore
    @ApiModelProperty(value = "销售单(商品收发汇总表)")
    private SellDTO sellDTO;

    @ExcelIgnore
    @ApiModelProperty(value = "销售退货单(商品收发汇总表)")
    private SreDTO sreDTO;

    @ExcelIgnore
    @ApiModelProperty(value = "调拨单-入(商品收发汇总表)")
    private SwapStorehouseDTO swapStorehouseDTO;

    @ExcelIgnore
    @ApiModelProperty(value = "调拨单-出(商品收发汇总表)")
    private SwapWarehouseDTO swapWarehouseDTO;

    @ExcelIgnore
    @ApiModelProperty(value = "时间")
    private LocalDateTime time;










    @ApiModelProperty(value = "期初成本")
    @ExcelProperty(value = "期初成本", index = 5)
    private BigDecimal roomPrice;

    @ApiModelProperty(value = "期初数量")
    @ExcelProperty(value = "期初数量", index = 6)
    private BigDecimal roomNums;

    @ApiModelProperty(value = "期初总成本")
    @ExcelProperty(value = "期初总成本", index = 7)
    private BigDecimal roomTotal;

    public BigDecimal getRoomPrice() {
        return roomDTO != null ? roomDTO.getPrice() : null;
    }
    public BigDecimal getRoomNums() {
        return roomDTO != null ? roomDTO.getNums() : null;
    }
    public BigDecimal getRoomTotal() {
        return roomDTO != null ? roomDTO.getTotal() : null;
    }


    // 新增用于导出的"采购成本"字段，在字段上添加@ExcelProperty
    @ApiModelProperty(value = "采购成本")
    @ExcelProperty(value = "采购成本", index = 8) // 正确：注解在字段上
    private BigDecimal buyPrice;

    // 新增用于导出的"采购数量"字段
    @ApiModelProperty(value = "采购数量")
    @ExcelProperty(value = "采购数量", index = 9)
    private BigDecimal buyNums;

    // 新增用于导出的"采购总成本"字段
    @ApiModelProperty(value = "采购总成本")
    @ExcelProperty(value = "采购总成本", index = 10)
    private BigDecimal buyTotal;

    // 手动编写getter方法，从buyDTO中获取值（处理空指针）
    public BigDecimal getBuyPrice() {
        return buyDTO != null ? buyDTO.getPrice() : null;
    }
    public BigDecimal getBuyNums() {
        return buyDTO != null ? buyDTO.getNums() : null;
    }
    public BigDecimal getBuyTotal() {
        return buyDTO != null ? buyDTO.getTotal() : null;
    }


    @ApiModelProperty(value = "采购退货成本")
    @ExcelProperty(value = "采购退货成本", index = 11)
    private BigDecimal brePrice;

    @ApiModelProperty(value = "采购退货数量")
    @ExcelProperty(value = "采购退货数量", index = 12)
    private BigDecimal breNums;

    @ApiModelProperty(value = "采购退货总成本")
    @ExcelProperty(value = "采购退货总成本", index = 13)
    private BigDecimal breTotal;

    // 手动编写getter方法，从breDTO中获取值
    public BigDecimal getBrePrice() {
        return breDTO != null ? breDTO.getPrice() : null;
    }
    public BigDecimal getBreNums() {
        return breDTO != null ? breDTO.getNums() : null;
    }
    public BigDecimal getBreTotal() {
        return breDTO != null ? breDTO.getTotal() : null;
    }


    @ExcelProperty(value = "销售单价", index = 14)
    private BigDecimal sellPrice;

    @ExcelProperty(value = "销售数量", index = 15)
    private BigDecimal sellNums;

    @ExcelProperty(value = "销售总金额", index = 16)
    private BigDecimal sellTotal;

    public BigDecimal getSellPrice() {
        return sellDTO != null ? sellDTO.getPrice() : null;
    }
    public BigDecimal getSellNums() {
        return sellDTO != null ? sellDTO.getNums() : null;
    }
    public BigDecimal getSellTotal() {
        return sellDTO != null ? sellDTO.getTotal() : null;
    }


    @ApiModelProperty(value = "销售退货单价")
    @ExcelProperty(value = "销售退货单价", index = 17)
    private BigDecimal srePrice;

    @ApiModelProperty(value = "销售退货数量")
    @ExcelProperty(value = "销售退货数量", index = 18)
    private BigDecimal sreNums;

    @ApiModelProperty(value = "销售退货总金额")
    @ExcelProperty(value = "销售退货总金额", index = 19)
    private BigDecimal sreTotal;

    public BigDecimal getSrePrice() {
        return sreDTO != null ? sreDTO.getPrice() : null;
    }
    public BigDecimal getSreNums() {
        return sreDTO != null ? sreDTO.getNums() : null;
    }
    public BigDecimal getSreTotal() {
        return sreDTO != null ? sreDTO.getTotal() : null;
    }

    @ApiModelProperty(value = "调拨出库成本")
    @ExcelProperty(value = "调拨出库成本", index = 20)
    private BigDecimal swapOutPrice;

    @ApiModelProperty(value = "调拨出库数量")
    @ExcelProperty(value = "调拨出库数量", index = 21)
    private BigDecimal swapOutNums;

    @ApiModelProperty(value = "调拨出库总成本")
    @ExcelProperty(value = "调拨出库总成本", index = 22)
    private BigDecimal swapOutTotal;

    public BigDecimal getSwapOutPrice() {
        return swapWarehouseDTO != null ? swapWarehouseDTO.getPrice() : null;
    }
    public BigDecimal getSwapOutNums() {
        return swapWarehouseDTO != null ? swapWarehouseDTO.getNums() : null;
    }
    public BigDecimal getSwapOutTotal() {
        return swapWarehouseDTO != null ? swapWarehouseDTO.getTotal() : null;
    }
    @ApiModelProperty(value = "调拨入库成本")
    @ExcelProperty(value = "调拨入库成本", index = 23)
    private BigDecimal swapInPrice;

    @ApiModelProperty(value = "调拨入库数量")
    @ExcelProperty(value = "调拨入库数量", index = 24)
    private BigDecimal swapInNums;

    @ApiModelProperty(value = "调拨入库总成本")
    @ExcelProperty(value = "调拨入库总成本", index = 25)
    private BigDecimal swapInTotal;

    public BigDecimal getSwapInPrice() {
        return swapStorehouseDTO != null ? swapStorehouseDTO.getPrice() : null;
    }
    public BigDecimal getSwapInNums() {
        return swapStorehouseDTO != null ? swapStorehouseDTO.getNums() : null;
    }
    public BigDecimal getSwapInTotal() {
        return swapStorehouseDTO != null ? swapStorehouseDTO.getTotal() : null;
    }




    @ApiModelProperty(value = "其它出库成本")
    @ExcelProperty(value = "其它出库成本", index = 26)
    private BigDecimal extryPrice;

    @ApiModelProperty(value = "其它出库数量")
    @ExcelProperty(value = "其它出库数量", index = 27)
    private BigDecimal extryNums;

    @ApiModelProperty(value = "其它出库总成本")
    @ExcelProperty(value = "其它出库总成本", index = 28)
    private BigDecimal extryTotal;

    public BigDecimal getExtryPrice() {
        return extryDTO != null ? extryDTO.getPrice() : null;
    }
    public BigDecimal getExtryNums() {
        return extryDTO != null ? extryDTO.getNums() : null;
    }
    public BigDecimal getExtryTotal() {
        return extryDTO != null ? extryDTO.getTotal() : null;
    }

    @ApiModelProperty(value = "其它入库成本")
    @ExcelProperty(value = "其它入库成本", index = 29)
    private BigDecimal entryPrice;

    @ApiModelProperty(value = "其它入库数量")
    @ExcelProperty(value = "其它入库数量", index = 30)
    private BigDecimal entryNums;

    @ApiModelProperty(value = "其它入库总成本")
    @ExcelProperty(value = "其它入库总成本", index = 31)
    private BigDecimal entryTotal;

    public BigDecimal getEntryPrice() {
        return entryDTO != null ? entryDTO.getPrice() : null;
    }
    public BigDecimal getEntryNums() {
        return entryDTO != null ? entryDTO.getNums() : null;
    }
    public BigDecimal getEntryTotal() {
        return entryDTO != null ? entryDTO.getTotal() : null;
    }

    @ApiModelProperty(value = "汇总成本")
    @ExcelProperty(value = "汇总成本")
    private BigDecimal SumPrice;

    @ApiModelProperty(value = "汇总数量")
    @ExcelProperty(value = "汇总数量")
    private BigDecimal SumNums;

    @ApiModelProperty(allowableValues = "汇总总成本")
    @ExcelProperty(value = "汇总总成本")
    private BigDecimal SumTotal;


    public BigDecimal getSumPrice() {
        return getBrePrice().add(getBuyPrice().add(getEntryPrice().add(getExtryPrice().add(getRoomPrice().add(getSellPrice().add(getSellPrice().add(getSrePrice().add(getSwapInPrice().add(getSwapOutPrice())))))))));
    }

    public BigDecimal getSumNums() {
        return getBreNums().add(getBuyNums().add(getEntryNums().add(getExtryNums().add(getRoomNums().add(getSellNums().add(getSellNums().add(getSreNums().add(getSwapInNums().add(getSwapOutNums())))))))));
    }

    public BigDecimal getSumTotal() {
        return getBreTotal().add(getBuyTotal().add(getEntryTotal().add(getExtryTotal().add(getRoomTotal().add(getSellTotal().add(getSellTotal().add(getSreTotal().add(getSwapInTotal().add(getSwapOutTotal())))))))));
    }














}






























