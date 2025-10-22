package com.zeroone.star.project.query.j6.payment_order;

import com.zeroone.star.project.query.PageQuery;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;

@EqualsAndHashCode(callSuper = false)
@Data
@ApiModel("信息表查询条件")
public class IsOmyInfoQuery extends PageQuery {

    @ApiModelProperty(value = "结算账户",example = "四川账户")
    private Integer account;


}
