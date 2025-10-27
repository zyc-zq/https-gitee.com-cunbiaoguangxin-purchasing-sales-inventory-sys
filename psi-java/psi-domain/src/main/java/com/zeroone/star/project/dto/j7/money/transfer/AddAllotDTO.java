package com.zeroone.star.project.dto.j7.money.transfer;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 类名：AddAllotDTO
 * 包名：com.zeroone.star.project.dto.j7.money.transfer
 * 描述：新增转账单
 * 作者：hh
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
@Data
@ApiModel("新增转账单数据对象")
public class AddAllotDTO   {

    //新增时候，同时新增allot_info，所以信息一起收集
    @ApiModelProperty(value = "主键ID", example = "123456")
    private String id;

    /**
     * 所属组织
     */
    @ApiModelProperty(value = "所属组织", example = "技术研发中心")
    private String frame;

    /**
     * 单据时间
     */
    @ApiModelProperty(value = "单据时间", example = "2025-10-27")
    private LocalDate time;

    /**
     * 单据编号
     */
    @ApiModelProperty(value = "单据编号", example = "ALLOT20251027001")
    private String number;

    /**
     * 单据金额
     */
    @ApiModelProperty(value = "单据金额", example = "5680.30")
    private BigDecimal total;

    /**
     * 关联人员
     */
    @ApiModelProperty(value = "关联人员", example = "张三,李四,王五")
    private String people;

    /**
     * 单据附件
     */
    @ApiModelProperty(value = "单据附件", example = "/upload/allot/20251027/attachment.pdf")
    private String file;

    /**
     * 备注信息
     */
    @ApiModelProperty(value = "备注信息", example = "此单据为Q4季度设备分配单，需优先处理")
    private String data;

    /**
     * 扩展信息
     */
    @ApiModelProperty(value = "扩展信息", example = "{\"source\":\"ERP系统\",\"operatorType\":\"自动分配\"}")
    private String more;

    /**
     * 审核状态[0:未审核|1:已审核]
     */
    @ApiModelProperty(value = "审核状态[0:未审核|1:已审核]", example = "0")
    private Integer examine;

    /**
     * 制单人
     */
    @ApiModelProperty(value = "制单人", example = "赵六")
    private String user;


    //添加allotInfo的字段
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


}
