package com.zeroone.star.project.dto.j7.money.transfer;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 类名：AllotListDTO
 * 包名：com.zeroone.star.project.dto.j7.money.transfer
 * 描述：
 * 作者：hh
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
@Data
@ApiModel("转账单列表数据对象")
@NoArgsConstructor
@AllArgsConstructor
public class AllotListDTO {
    //is_allot,is_allot_info
    @NotBlank(message = "id不能为空")
    @ApiModelProperty(value = "转账单id",example = "1",required = true)
    private String id;

    @NotBlank(message = "所属组织不能为空")
    @ApiModelProperty(value = "所属组织",example = "默认组织",required = true)
    private String frame;

    @NotBlank(message = "单据编号不能为空")
    @ApiModelProperty(value = "单据编号",example = "0001",required = true)
    private String number;

    @NotNull(message = "单据金额不能为空")
    @Min(value = 0, message = "金额不能小于0")
    @ApiModelProperty(value = "单据金额",example = "1600.00",required = true)
    private BigDecimal total;

    @ApiModelProperty(value = "单据日期",example = "2025-10-14")
    private LocalDate time;

    @Min(value = 0, message = "审核状态不能小于0")
    @Max(value = 1, message = "审核状态不能大于1")
    @ApiModelProperty(value = "审核状态",example = "1",required = true)
    private Integer examine;

    @NotBlank(message = "关联人员不能为空")
    @ApiModelProperty(value = "关联人员",example ="张三",required = true)
    private String people;

}
