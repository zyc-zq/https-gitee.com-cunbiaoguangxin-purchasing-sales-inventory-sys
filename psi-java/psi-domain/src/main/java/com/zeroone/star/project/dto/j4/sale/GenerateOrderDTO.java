package com.zeroone.star.project.dto.j4.sale;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 描述：生成销售订单数据传输对象
 * </p>
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel("生成销售订单数据传输对象")
public class GenerateOrderDTO {
    
    // 订单基本信息
    @ApiModelProperty(value = "单据编号", example = "XSD202410210001")
    private String orderNo;
    
    @ApiModelProperty(value = "单据日期", example = "2025-10-21")
    private LocalDateTime orderDate;
    
    @ApiModelProperty(value = "客户ID", example = "1")
    private String customerId;
    
    @ApiModelProperty(value = "客户名称", example = "张三")
    private String customerName;
    
    @ApiModelProperty(value = "关联人员ID", example = "1")
    private String relatedPersonId;
    
    @ApiModelProperty(value = "关联人员名称", example = "李四")
    private String relatedPersonName;
    
    @ApiModelProperty(value = "到货日期", example = "2025-10-25")
    private LocalDateTime arrivalDate;
    
    @ApiModelProperty(value = "物流信息", example = "顺丰速运 SF1234567890")
    private String logisticsInfo;
    
    @ApiModelProperty(value = "单据附件", example = "附件URL")
    private String attachments;
    
    @ApiModelProperty(value = "备注信息", example = "加急订单")
    private String remarks;
    
    @ApiModelProperty(value = "单据金额", example = "1000.00")
    private BigDecimal totalAmount;
    
    @ApiModelProperty(value = "实际金额", example = "980.00")
    private BigDecimal actualAmount;
    
    @ApiModelProperty(value = "总数量", example = "10")
    private Integer totalQuantity;
    
    // 商品列表
    @ApiModelProperty(value = "商品列表", example = "[{\"productId\":\"1\",\"productName\":\"商品A\",\"productCode\":\"0001\",\"specification\":\"DJ-0001\",\"auxiliaryProperty\":\"纯白色\",\"unit\":\"个\",\"price\":100.0,\"quantity\":1,\"amount\":100.0}]")
    private List<OrderItemDTO> orderItems;
   
    /**
     * 订单商品项DTO
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OrderItemDTO {
        @ApiModelProperty(value = "商品ID", example = "1")
        private String productId;
        
        @ApiModelProperty(value = "商品名称", example = "商品A")
        private String productName;
        
        @ApiModelProperty(value = "商品编号", example = "0001")
        private String productCode;
        
        @ApiModelProperty(value = "规格型号", example = "DJ-0001")
        private String specification;
        
        @ApiModelProperty(value = "辅助属性", example = "纯白色M")
        private String auxiliaryProperty;
        
        @ApiModelProperty(value = "单位", example = "个")
        private String unit;
        
        @ApiModelProperty(value = "仓库ID", example = "1")
        private String warehouseId;
        
        @ApiModelProperty(value = "仓库名称", example = "主仓库")
        private String warehouseName;
        
        @ApiModelProperty(value = "单价", example = "100.0")
        private BigDecimal price;
        
        @ApiModelProperty(value = "数量", example = "1")
        private Integer quantity;
        
        @ApiModelProperty(value = "折扣率(%)", example = "0")
        private BigDecimal discountRate;
        
        @ApiModelProperty(value = "折扣额", example = "0")
        private BigDecimal discountAmount;
        
        @ApiModelProperty(value = "金额", example = "100.0")
        private BigDecimal amount;
        
        @ApiModelProperty(value = "备注信息", example = "无")
        private String itemRemarks;
    }
}
    