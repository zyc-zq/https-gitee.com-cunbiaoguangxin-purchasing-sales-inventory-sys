package com.zeroone.star.project.dto.j8.finance.otherincome;

import com.zeroone.star.project.dto.j8.finance.otherexpense.OtherIncomeBillDTO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 其他收入单详情信息 (单条明细)
 * 涉及数据表: ice_info,ice_bill
 */
@Data
@ApiModel("其他收入单详情信息")
public class OtherIncomeInfoDTO {
    @ApiModelProperty(value = "收入单详情信息ID", example = "info01")
    private String id;
    @ApiModelProperty(value = "对应收入单的ID", example = "income_test1")
    private String pid;
    @ApiModelProperty(value = "所属项目", example = "咨询服务费")
    private String source;
    @ApiModelProperty(value = "收支类型", example = "INC001")
    private String iet;
    @ApiModelProperty(value = "结算金额", example = "8888.88")
    private BigDecimal money;
    @ApiModelProperty(value = "备注信息", example = "项目款")
    private String data;
    @ApiModelProperty(value = "核销详情列表")
    List<OtherIncomeBillDTO> ietData;
}
