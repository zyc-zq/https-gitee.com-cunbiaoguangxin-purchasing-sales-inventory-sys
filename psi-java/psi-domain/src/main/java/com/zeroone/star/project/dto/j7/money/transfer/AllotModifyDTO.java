package com.zeroone.star.project.dto.j7.money.transfer;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
@ApiModel("转账单修改数据对象")
@NoArgsConstructor
@AllArgsConstructor
public class AllotModifyDTO {
    @NotBlank(message = "id不能为空")
    @ApiModelProperty(value = "转账单id",example = "1")
    private String id;

    @ApiModelProperty(value = "单据时间", example = "2025-10-21")
    private LocalDate time;

    @ApiModelProperty(value = "单据编号", example = "DJ20xxx")
    private String number;

    @ApiModelProperty(value = "单据金额", example = "1890.50")
    private BigDecimal total;

    @ApiModelProperty(value = "关联人员名称", example = "张三")
    private String people;

    @ApiModelProperty(value = "审核状态 0:未审核 1:已审核", example = "0")
    private Integer examine;

    @ApiModelProperty(value = "制单人", example = "李四")
    private String user;

    @ApiModelProperty(value = "备注信息", example = "信息")
    private String data;

    @ApiModelProperty(value = "总金额", example = "100.00")
    private BigDecimal sumMoney;

    @ApiModelProperty(value = "表单详询")
    private List<AddAllotDTO> allotList;
}
