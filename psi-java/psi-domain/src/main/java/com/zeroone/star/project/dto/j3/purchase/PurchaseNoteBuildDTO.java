package com.zeroone.star.project.dto.j3.purchase;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author TWTW
 * @date 2025/10/20 16:22
 * @description 采购退货单数据传输对象，用于采购单相关的参数传递与响应
 * Version: 1.0
 */
@TableName(value ="buy")
@Data
@ApiModel(description = "采购退货单数据传输对象")
public class PurchaseNoteBuildDTO {
    @ApiModelProperty(value = "主键ID", required = true, example = "BUY_ID_123456", position = 1)
    private String id;

    @ApiModelProperty(value = "关联单据（BOR）", required = true, example = "BOR_20251019001", position = 2)
    private String source;

    @ApiModelProperty(value = "所属组织（默认值：0）", required = true, example = "0", position = 3)
    private String frame;

    @ApiModelProperty(value = "供应商", required = true, example = "SUPPLIER_001", position = 4)
    private String supplier;

    @ApiModelProperty(value = "单据时间", required = true, example = "2025-10-19 09:30:00", position = 5)
    private LocalDateTime time;

    @ApiModelProperty(value = "单据编号", required = true, example = "BUY_20251019001", position = 6)
    private String number;

    @ApiModelProperty(value = "单据金额", required = true, example = "10000.0000", position = 7)
    private BigDecimal total;

    @ApiModelProperty(value = "实际金额", required = true, example = "9800.0000", position = 8)
    private BigDecimal actual;

    @ApiModelProperty(value = "实付金额", required = true, example = "9800.0000", position = 9)
    private BigDecimal money;

    @ApiModelProperty(value = "单据费用（默认值：0.0000）", required = true, example = "200.0000", position = 10)
    private BigDecimal cost;

    @ApiModelProperty(value = "结算账户", required = false, example = "ACCOUNT_001", position = 11)
    private String account;

    @ApiModelProperty(value = "关联人员", required = false, example = "USER_001", position = 12)
    private String people;

    @ApiModelProperty(value = "物流信息", required = false, example = "顺丰快递：SF1234567890", position = 13)
    private String logistics;

    @ApiModelProperty(value = "单据附件", required = false, example = "purchase_1.pdf,purchase_2.jpg", position = 14)
    private String file;

    @ApiModelProperty(value = "备注信息", required = false, example = "月度常规采购", position = 15)
    private String data;

    @ApiModelProperty(value = "扩展信息", required = false, example = "{\"type\":\"monthly\",\"priority\":\"normal\"}", position = 16)
    private String more;

    @ApiModelProperty(value = "审核状态[0:未审核|1:已审核]", required = true, example = "1", position = 17)
    private Integer examine;

    @ApiModelProperty(value = "核销状态[0:未核销|1:部分核销|2:已核销]", required = true, example = "2", position = 18)
    private Integer nucleus;

    @ApiModelProperty(value = "费用状态[0:未结算|1:部分结算|2:已结算|3:无需结算]", required = true, example = "2", position = 19)
    private Integer cse;

    @ApiModelProperty(value = "发票状态[0:未开票|1:部分开票|2:已开票|3:无需开具]", required = true, example = "2", position = 20)
    private Integer invoice;

    @ApiModelProperty(value = "核对状态[0:未核对|1:已核对]（对应数据库字段`check`）", required = true, example = "1", position = 21)
    private Integer check;

    @ApiModelProperty(value = "制单人", required = true, example = "ADMIN", position = 22)
    private String user;


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("id=").append(id);
        sb.append("Hash = ").append(hashCode());
        sb.append(", source=").append(source);
        sb.append(", frame=").append(frame);
        sb.append(", supplier=").append(supplier);
        sb.append(", time=").append(time);
        sb.append(", number=").append(number);
        sb.append(", total=").append(total);
        sb.append(", actual=").append(actual);
        sb.append(", money=").append(money);
        sb.append(", cost=").append(cost);
        sb.append(", account=").append(account);
        sb.append(", people=").append(people);
        sb.append(", logistics=").append(logistics);
        sb.append(", file=").append(file);
        sb.append(", data=").append(data);
        sb.append(", more=").append(more);
        sb.append(", examine=").append(examine);
        sb.append(", nucleus=").append(nucleus);
        sb.append(", cse=").append(cse);
        sb.append(", invoice=").append(invoice);
        sb.append(", check=").append(check);
        sb.append(", user=").append(user);
        sb.append("]");
        return sb.toString();
    }
}