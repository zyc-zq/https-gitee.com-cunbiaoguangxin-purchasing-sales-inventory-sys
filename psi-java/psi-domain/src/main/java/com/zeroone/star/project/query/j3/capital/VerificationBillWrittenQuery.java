package com.zeroone.star.project.query.j3.capital;

import com.zeroone.star.project.query.PageQuery;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * <p>
 * 核销单查询参数
 * </p>
 *
 * @author 简单点
 * @since 2025-10-19
 */
@Getter
@Setter
@ApiModel("核销单查询参数")
public class VerificationBillWrittenQuery extends PageQuery {
    //该类的字段对应数据库表 bill
    //bill表中的id与bill_info中的pid为关联字段

    @ApiModelProperty(value = "客户",example = "张三")
    private String customer;

    @ApiModelProperty(value = "供应商",example = "李四")
    private String supplier;

    @ApiModelProperty(value = "单据编号",example = "SKD2509231616598")
    private String number;

    @ApiModelProperty(value = "核销类型",example = "0",notes = "[0:预收冲应收|1:预付冲应付|2:应收冲应付|3:销退冲销售|4:购退冲采购]")
    private Integer type;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @ApiModelProperty(value = "核销单开始日期",example = "2025-10-19")
    private LocalDate startTime;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @ApiModelProperty(value = "核销单截至日期",example = "2025-10-19")
    private LocalDate endTime;

    @ApiModelProperty(value = "制单人",example = "王五")
    private String user;

    @ApiModelProperty(value = "关联人员",example = "陈六")
    private String people;

    @ApiModelProperty(value = "审核状态",example = "1")
    private Integer examine;

    @ApiModelProperty(value = "备注信息",example = "无")
    private String data;
}
