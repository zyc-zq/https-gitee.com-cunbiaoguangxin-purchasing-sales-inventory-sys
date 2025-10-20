package com.zeroone.star.project.dto.j6.basic_information.supplier_management;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Range;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author 趣味生煎
 * @version 1.0
 * 描述：供应商添加对象
 */
@Data
@ApiModel("供应商添加对象")
public class SupplierAddDTO {

    @ApiModelProperty(value = "供应商名称", example = "01star-j6", required = true)
    @NotBlank(message = "供应商名称不能为空")
    private String name;

    @NotNull(message = "供应商编号不能为空")
    @ApiModelProperty(value = "供应商编号", example = "1", required = true)
    private String number;

    @ApiModelProperty(value = "所属组织", example = "1")
    private Integer frame;

    @ApiModelProperty(value = "所属用户", example = "1")
    private Integer user;

    @ApiModelProperty(value = "供应商类别", example = "1")
    private String category;

    @NotNull(message = "增值税税率不能为空")
    @ApiModelProperty(value = "增值税税率", example = "3.5", required = true)
    private Double rate;

    @ApiModelProperty(value = "开户银行", example = "中国工商银行")
    private String bank;

    @ApiModelProperty(value = "银行账号", example = "123456789")
    private String account;

    @ApiModelProperty(value = "纳税号码", example = "123456789")
    private String tax;

    @ApiModelProperty(value = "备注")
    private String data;

    @ApiModelProperty(value = "联系资料")
    private String contacts;
}
