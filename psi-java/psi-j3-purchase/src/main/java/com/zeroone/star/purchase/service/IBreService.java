package com.zeroone.star.purchase.service;

import com.zeroone.star.purchase.DO.BreDO;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.http.ResponseEntity;

import java.util.List;

/**
 * <p>
 * 采购退货单 服务类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
public interface IBreService extends IService<BreDO> {


    /**
     * 导出采购退货单详细报表
     * @param ids 采购退货单id
     * @return 带有导出报表信息的响应实体
     * @author 简单点
     * @date 2025/10/27
     */
    ResponseEntity<byte[]> exportBreInfo(List<String> ids);
}
