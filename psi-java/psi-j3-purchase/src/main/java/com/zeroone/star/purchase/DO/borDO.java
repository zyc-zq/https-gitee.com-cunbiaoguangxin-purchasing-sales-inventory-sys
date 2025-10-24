package com.zeroone.star.purchase.DO;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @Author: 小王
 * @description: 采购订单实体
 * @create: 2025-10-24
 * @Version: 1.0
 **/
@Data
@ApiModel("采购订单实体")
public class borDO {
    @ApiModelProperty(value = "实际金额", example = "1234.5678")
    private Double actual;

    @ApiModelProperty(value = "到货时间", example = "2025-10-24")
    private LocalDateTime arrival;

    @ApiModelProperty(value = "备注信息", example = "到货备注")
    private String data;

    @ApiModelProperty(value = "审核状态[0:未审核|1:已审核]", example = "0")
    private Integer examine;

    @ApiModelProperty(value = "单据附件", example = "附件路径xxx")
    private String file;

    @ApiModelProperty(value = "所属组织", example = "采购部")
    private String frame;

    @ApiModelProperty(value = "id", example = "30001")
    private String id;

    @ApiModelProperty(value = "物流信息", example = "顺丰单号123456")
    private String logistics;

    @ApiModelProperty(value = "扩展信息", example = "扩展内容xxx")
    private String more;

    @ApiModelProperty(value = "单据编号", example = "PO20251024001")
    private String number;

    @ApiModelProperty(value = "关联人员", example = "赵六")
    private String people;

    @ApiModelProperty(value = "关联单据|Sor", example = "SOR20251024001")
    private String source;

    @ApiModelProperty(value = "入库状态[0:未入库|1:部分入库|2:已入]", example = "2")
    private Integer state;

    @ApiModelProperty(value = "供应商", example = "XX供应公司")
    private String supplier;

    @ApiModelProperty(value = "单据时间", example = "2025-10-24 10:00:00")
    private LocalDateTime time;

    @ApiModelProperty(value = "单据金额", example = "5678.9012")
    private Double total;

    @ApiModelProperty(value = "制单人", example = "孙七")
    private String user;

}
