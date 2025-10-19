package com.zeroone.star.project.dto.j7.money.transfer;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Data
@ApiModel("转账单详细信息导出模型")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExportAllotDTO {
    @ApiModelProperty("所属组织")
    @ExcelProperty(value = "所属组织", index = 0)
    private String frameName;
    @ApiModelProperty("单据时间")
    @ExcelProperty(value = "单据时间", index = 1)
    private Date time;
    @ApiModelProperty("单据编号")
    @ExcelProperty(value = "单据编号", index = 2)
    private String number;
    @ApiModelProperty("单据金额")
    @ExcelProperty(value = "单据金额", index = 3)
    private BigDecimal total;
    @ApiModelProperty("关联人员名称")
    @ExcelProperty(value = "关联人员名称", index = 4)
    private String peopleName;
    @ApiModelProperty("审核状态 0:未审核 1:已审核")
    @ExcelProperty(value = "审核状态", index = 5)
    private Integer examine;
    @ApiModelProperty("制单人")
    @ExcelProperty(value = "制单人", index = 6)
    private String userName;
    @ApiModelProperty("备注信息")
    @ExcelProperty(value = "备注信息", index = 7)
    private String data;

    @ApiModelProperty("总数")
    @ExcelProperty(value = "总数", index = 8)
    private Integer count;
    @ApiModelProperty("总金额")
    @ExcelProperty(value = "总金额", index = 9)
    private BigDecimal sumMoney;
}
