package com.zeroone.star.project.dto.j7.money.transfer;

import cn.hutool.core.date.DateTime;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 类名：ImportAllotDTO
 * 包名：com.zeroone.star.project.dto.j7.money.transfer
 * 描述：导入数据传递参数封装类
 * 作者：hh
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
@Data
@ApiModel("转账单导入模型")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ImportAllotDTO {
    @ApiModelProperty("单据日期")
    @ExcelProperty(value = "单据日期", index = 0)
    private DateTime time;
    @ApiModelProperty("单据编号")
    @ExcelProperty(value = "单据编号", index = 1)
    private String number;
    @ApiModelProperty("单据金额")
    @ExcelProperty(value = "单据金额", index = 2)
    private BigDecimal total;
    //    @ApiModelProperty(value="关联人员编号",required = false)
//    private String peopleId;
    @ApiModelProperty(value = "关联人员名称")
    @ExcelProperty(value = "关联人员名称", index = 3)
    private String peopleName;
    @ApiModelProperty("备注信息")
    @ExcelProperty(value = "备注信息", index = 4)
    private String data;

    @ApiModelProperty(value = "转出账户名称")
    @ExcelProperty(value = "转出账户名称", index = 5)
    private String outName;
    @ApiModelProperty(value = "转入账户名称")
    @ExcelProperty(value = "转入账户名称", index = 6)
    private String inName;
    @ApiModelProperty("结算号")
    @ExcelProperty(value = "结算号", index = 7)
    private String settle;
    @ApiModelProperty("备注信息")
    @ExcelProperty(value = "详细备注信息", index = 8)
    private String remark;
}