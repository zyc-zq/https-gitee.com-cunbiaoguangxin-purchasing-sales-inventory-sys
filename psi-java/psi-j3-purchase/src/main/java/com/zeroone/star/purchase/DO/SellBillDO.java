package com.zeroone.star.purchase.DO;



import cn.hutool.core.date.DateTime;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * <p>
 * 销售单核销表
 * </p>
 *
 * @author 简单点
 * @since 2025-10-25
 */

@TableName(value = "sell_bill")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SellBillDO {

    /**
     * 销售单核销id
     */
    @TableId(value = "id",type= IdType.AUTO)
    @NotNull(message = "销售单id不能为空")
    private String id;

    /**
     * 所属单据
     */
    @NotNull(message = "所属单据不能为空")
    private String pid;

    /**
     * 核销类型
     */
    @NotNull(message = "核销类型不能为空")
    private String type;

    /**
     * 关联单据
     */
    @NotNull(message = "关联单据不能为空")
    private String source;

    /**
     * 单据时间
     */
    @NotNull(message = "单据时间不能为空")
    private LocalDateTime time;

    /**
     * 核销金额
     */
    @NotNull(message = "核销金额不能为空")
    private BigDecimal money;
}
