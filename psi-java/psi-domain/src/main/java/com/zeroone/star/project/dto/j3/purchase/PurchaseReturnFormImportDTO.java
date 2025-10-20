package com.zeroone.star.project.dto.j3.purchase;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @Author: 斗气化码
 * @CreateTime: 2025-10-20
 * @Description: 采购退货单导入数据参数
 * @Version: 1.0
 */
@Data
@ApiModel("采购退货单导入数据参数")
public class PurchaseReturnFormImportDTO {
    @ApiModelProperty(value = "单据资料", example = "new SimplePurchaseReturnFormExportDTO()")
    private SimplePurchaseReturnFormExportDTO simplePurchaseReturnFormExportDTO;
    @ApiModelProperty(value = "商品资料", example = "new ArrayList<>()")
    private List<DetailPurchaseReturnFormExportDTO> detailPurchaseReturnFormExportDTOS;
}
