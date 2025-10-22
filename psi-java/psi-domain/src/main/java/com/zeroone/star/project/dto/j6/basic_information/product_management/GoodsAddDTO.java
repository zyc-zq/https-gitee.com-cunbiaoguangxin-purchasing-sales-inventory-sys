package com.zeroone.star.project.dto.j6.basic_information.product_management;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * @author chupeiqing
 * @version 1.0
 * @date:
 */
@Data
@ApiModel("商品修改数据传输对象")
public class GoodsAddDTO {
    @ApiModelProperty(value = "商品名称", example = "苹果手机", required = true)
    @NotBlank(message = "商品名称不能为空")
    private String name;

    @ApiModelProperty(value = "拼音", example = "pgsjpg")
    private String py;

    @ApiModelProperty(value = "商品编号", example = "GD001", required = true)
    @NotBlank(message = "商品编号不能为空")
    private String number;

    @ApiModelProperty(value = "规格", example = "256G")
    private String spec;

    @ApiModelProperty(value = "分类ID", example = "cat001", required = true)
    @NotBlank(message = "分类不能为空")
    private String category;

    @ApiModelProperty(value = "品牌", example = "Apple")
    private String brand;

    @ApiModelProperty(value = "单位", example = "台", required = true)
    @NotBlank(message = "单位不能为空")
    private String unit;

    @ApiModelProperty(value = "采购价", example = "5000.00", required = true)
    @NotNull(message = "采购价不能为空")
    private BigDecimal buy;

    @ApiModelProperty(value = "销售价", example = "6000.00", required = true)
    @NotNull(message = "销售价不能为空")
    private BigDecimal sell;

    @ApiModelProperty(value = "条码", example = "6901234567890")
    private String code;

    @ApiModelProperty(value = "存放位置", example = "A区01货架")
    private String location;

    @ApiModelProperty(value = "商品类型", example = "1")
    private Integer type;

    @ApiModelProperty(value = "商品图片", example = "[\"url1\",\"url2\"]")
    private String imgs;

    @ApiModelProperty(value = "商品详情", example = "商品详细描述")
    private String details;

    @ApiModelProperty(value = "多单位", example = "{}")
    private String units;

    @ApiModelProperty(value = "策略", example = "{}")
    private String strategy;

    @ApiModelProperty(value = "是否序列号管理", example = "0")
    private Integer serial;

    @ApiModelProperty(value = "是否批次管理", example = "0")
    private Integer batch;

    @ApiModelProperty(value = "是否有效期管理", example = "0")
    private Integer validity;

    @ApiModelProperty(value = "保质期（天）", example = "365")
    private Integer protect;

    @ApiModelProperty(value = "预警阈值", example = "10")
    private Integer threshold;

    @ApiModelProperty(value = "更多信息", example = "{}")
    private String more;

}
