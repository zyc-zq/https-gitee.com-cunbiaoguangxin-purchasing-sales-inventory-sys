package com.zeroone.star.project.dto.j7.money.transfer;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.math.BigDecimal;

/**
 * 类名：AllotDetailDTO
 * 包名：com.zeroone.star.project.dto.j7.money.transfer
 * 描述：
 * 作者：hh
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
@Data
@ApiModel("allot_info数据对象")
public class AllotInfoDTO {
    @NotBlank(message = "id不能为空")
    @ApiModelProperty(value = "主键ID", example = "789012")
    private String id;

    /**
     * 所属ID
     */
    @NotBlank(message = "所属id不能为空")
    @ApiModelProperty(value = "所属ID（关联主单据ID）", example = "123456")
    private String pid;

    /**
     * 转出账户
     */
    @ApiModelProperty(value = "转出账户", example = "工行-营业部-6222021234567890123")
    private String account;

    /**
     * 转入账户
     */
    @ApiModelProperty(value = "转入账户", example = "建行-科技支行-6217001234567890123")
    private String tat;

    /**
     * 结算金额
     */
    @ApiModelProperty(value = "结算金额", example = "3500.80")
    private BigDecimal money;

    /**
     * 结算号
     */
    @ApiModelProperty(value = "结算号", example = "SETTLE20251027008")
    private String settle;

    /**
     * 备注信息
     */
    @ApiModelProperty(value = "备注信息", example = "本次结算为跨部门设备调拨尾款，已核对明细")
    private String data;

}
