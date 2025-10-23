package com.zeroone.star.reportmanagement.entity.fundreport;


import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * 付款单详细信息数据对象
 *
 * @author toexpl
 * @since 2025/10/23
 */

@Getter
@Setter
@TableName("omy_info")
public class OmyInfoDO {

    /**
     * 唯一id
     */
    @TableId(value = "id")
    private String id;

    /**
     * 所属id
     */
    @TableId(value = "varchar(32)")
    private String pid;

    /**
     * 结算账户
     */
    @TableId(value = "varchar(32)")
    private String account;

    /**
     * 结算金额
     */
    @TableId(value = "decimal(12,4)")
    private BigDecimal money;

    /**
     * 结算号
     */
    @TableId(value = "varchar(256)")
    private String settle;

    /**
     * 备注信息
     */
    @TableId(value = "varchar(256)")
    private String data;
}
