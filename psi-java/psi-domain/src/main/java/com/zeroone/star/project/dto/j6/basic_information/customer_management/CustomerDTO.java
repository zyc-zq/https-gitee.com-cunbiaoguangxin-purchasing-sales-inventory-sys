package com.zeroone.star.project.dto.j6.basic_information.customer_management;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @author cmanPro
 * @version 1.0
 * 描述：客户
 */

@Data
@ApiModel("客户")
public class CustomerDTO {
    @NotBlank(message = "客户ID不能为空")
    @ApiModelProperty(value = "id", required = true)
    private Integer id;


}
