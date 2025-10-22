package com.zeroone.star.project.dto.j8.report.wss_KazamataNeri;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("商品收发汇总表详细信息")
public class StockSummaryReportDTO {
    @ApiModelProperty(value = "商品名称",example = "刀具")
    private String goodsName;

    @ApiModelProperty(value ="仓库信息",example = "1号仓库")
    private String warehouseName;

    @ApiModelProperty(value = "商品编号", example = "0001")
    private String number;

    @ApiModelProperty(value = "规格型号", example = "DJ-0001")
    private String spec;

    @ApiModelProperty(value = "商品单位", example = "个")
    private String unit;

    @ApiModelProperty(value = "采购单(商品收发汇总表)")
    private BorDTO borDTO;

    @ApiModelProperty(value = "采购退货单(商品收发汇总表)")
    private BreDTO breDTO;

    @ApiModelProperty(value = "其它入库单(商品收发汇总表)")
    private EntryDTO entryDTO;

    @ApiModelProperty(value = "期初(商品收发汇总表)")
    private expectDTO expectDTO;

    @ApiModelProperty(value = "其它出库单(商品收发汇总表)")
    private ExtryDTO extryDTO;

    @ApiModelProperty(value = "销售单(商品收发汇总表)")
    private SorDTO sorDTO;

    @ApiModelProperty(value = "销售退货单(商品收发汇总表)")
    private SreDto sreDTO;

    @ApiModelProperty(value = "调拨单-入(商品收发汇总表)")
    private SwapStorehouseDTO swapStorehouseDTO;

    @ApiModelProperty(value = "调拨单-出(商品收发汇总表)")
    private SwapWarehouseDTO swapWarehouseDTO;




}






























