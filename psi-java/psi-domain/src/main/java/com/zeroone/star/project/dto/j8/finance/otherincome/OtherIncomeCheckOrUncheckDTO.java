package com.zeroone.star.project.dto.j8.finance.otherincome;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("其他收入单审核/反审核")
public class OtherIncomeCheckOrUncheckDTO {


    @ExcelProperty("审核状态")
    @ApiModelProperty(value = "审核状态",example = "1")
    private Integer examine;




}
