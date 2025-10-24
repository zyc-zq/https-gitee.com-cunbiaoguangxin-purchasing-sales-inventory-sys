package com.zeroone.star.project.dto.j8.finance.otherexpense;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 其他支出单详细信息
 * <p>
 * 涉及数据库表：<b>oce,oce_info,oce_bill</b>
 * </p>
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ApiModel("其他支出单详细信息")
public class OtherExpenseDetailDTO {

    @ApiModelProperty(value = "支出单ID", example = "test1")
    private String id;

//    @ApiModelProperty(value = "所属组织", example = "组织001")
//    private String frame;

    @ApiModelProperty(value = "供应商", example = "供应商001")
    private String supplier;

    @ApiModelProperty(value = "单据时间", example = "2025-10-20 15:23:00")
    private LocalDateTime time;

    @ApiModelProperty(value = "单据编号", example = "QTZCD2510201810404")
    private String number;

    @ApiModelProperty(value = "单据金额", example = "12345.67")
    private BigDecimal total;

    @ApiModelProperty(value = "实际金额", example = "12345.67")
    private BigDecimal actual;

    @ApiModelProperty(value = "实付金额", example = "12345.67")
    private BigDecimal money;

    @ApiModelProperty(value = "结算账户", example = "CCB001")
    private String account;

    @ApiModelProperty(value = "关联人员", example = "people001")
    private String people;

    @ApiModelProperty(value = "单据附件", example = "[\"/upload/invoice_20251020.pdf\"]")
    private String file;

    @ApiModelProperty(value = "备注信息", example = "备注test")
    private String data;

//    @ApiModelProperty(value = "扩展信息", example = "abc")
//    private String more;

    @ApiModelProperty(value = "审核状态", example = "1")
    private int examine;

//    @ApiModelProperty(value = "核销状态", example = "0")
//    private int nucleus;

//    @ApiModelProperty(value = "制单人", example = "制单人001")
//    private String user;

    @ApiModelProperty(
            value = "支出详情列表",
            example = "[{\"id\": \"info01\", \"pid\": \"oce01\", \"source\": \"交通费\", \"iet\": \"EXP001\", \"money\": 120.50, \"remark\": \"出租车票\", \"ietData\": {\"id\": \"EXP001\", \"name\": \"差旅费\", \"type\": 1}}]"
    )
    List<OtherExpenseInfoDTO> info;
}
