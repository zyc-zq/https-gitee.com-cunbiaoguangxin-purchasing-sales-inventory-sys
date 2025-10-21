package com.zeroone.star.project.j3.purchase;

import com.zeroone.star.project.dto.j3.purchase.BorDTO;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * @Author: 小夏
 * @CreateTime: 2025-10-18
 * @Description:采购订单相关接口定义
 * @Version: 1.0
 */
public interface PurchaseOrderApis {

    /**
     * 导入数据
     * @param file
     * @return
     */
    JsonVO<String> importBor(MultipartFile file);

    /**
     * 导出简单报表
     * @param borDTOList
     * @return
     */
    ResponseEntity<byte[]> exportBor(List<BorDTO> borDTOList);
}
