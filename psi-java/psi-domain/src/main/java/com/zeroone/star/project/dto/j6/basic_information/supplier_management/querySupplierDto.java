package com.zeroone.star.project.dto.j6.basic_information.supplier_management;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * <p>
 * 描述：供应商DTO
 * </p>
 * <p>版权：&copy;01星球</p>
 * <p>地址：01星球总部</p>
 * @author 阿伟学长
 * @version 1.0.0
 */
@Data
@ApiModel("供应商查询传输对象")
public class querySupplierDto {
    @ApiModelProperty(value = "供应商名称",example = "供应商名称")
    private String name;
    @ApiModelProperty(value = "供应商编号",example = "123456")
    private String number;
    @ApiModelProperty(value = "供应商类别",example = "常规类别")
    private String category;
    @ApiModelProperty(value = "供应商联系人",example = "联系人")
    private String contacts;
    @ApiModelProperty(value = "供应商电话",example = "12345678910")
    private String phone;
    @ApiModelProperty(value = "联系人备注",example = "任意备注")
    private String data;
    @ApiModelProperty(value = "所属用户",example = "小王")
    private  String user;

}
