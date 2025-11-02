package com.zeroone.star.purchase.service;

import com.zeroone.star.purchase.DO.BorDO;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 采购订单 服务类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
public interface IBorService extends IService<BorDO> {

    /**
     * 导出简单报表
     * @author 小王
     * @param ids
     * @return
     */
    ResponseEntity<byte[]> exportBor(List<String> ids);

    /**
     * 导入数据
     * @author 小王
     * @param file
     */
    Boolean importBor(MultipartFile file);

}
