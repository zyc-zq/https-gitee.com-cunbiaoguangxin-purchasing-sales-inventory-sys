package com.zeroone.star.project.dto.j7.money.transfer;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.models.auth.In;
import lombok.Data;
import net.sf.jsqlparser.statement.create.table.Index;

/**
 * 类名：AllotDetailDTO
 * 包名：com.zeroone.star.project.dto.j7.money.transfer
 * 描述：
 * 作者：hh
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
@Data
@ApiModel("转账单详情数据对象")
public class AllotDetailDTO extends AddAllotDTO{
//    is_allot_info
    @ApiModelProperty(value = "关联人员",example ="关联人员id")
    private Integer people;

}
