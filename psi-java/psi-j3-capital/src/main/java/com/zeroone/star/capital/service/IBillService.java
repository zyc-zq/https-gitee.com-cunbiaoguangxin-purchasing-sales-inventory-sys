package com.zeroone.star.capital.service;

import com.zeroone.star.capital.DO.BillDO;
import com.baomidou.mybatisplus.extension.service.IService;
import feign.Response;
import org.springframework.http.ResponseEntity;

import java.util.List;

/**
 * <p>
 * 核销单 服务类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
public interface IBillService extends IService<BillDO> {

    /**
     * 导出简单报表
     * @author 小王
     * @param ids
     * @return
     */
    ResponseEntity<byte[]> exportBill(List<String> ids);
}
