package com.zeroone.star.project.j4;

import com.zeroone.star.project.vo.JsonVO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 描述：销售管理-销售单接口
 * </p>
 * <p>版权：&copy;01星球</p>
 * <p>地址：01星球总部</p>
 * @author 阿伟学长
 * @version 1.0.0
 */
public interface SaleFormApis {
    /**
     * 导出销售表简单报表
     */
    ResponseEntity<byte[]> exportSimpleSaleForm(List<String> ids);
    /**
     * 导出销售表详情报表
     */
    ResponseEntity<byte[]> exportDetailSaleForm(List<String> ids);

    /**
     * 导入销售表
     */
    JsonVO<String> exportDetailSaleForm(MultipartFile file);
}
