package com.zeroone.star.purchase.service;

import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.purchase.DO.BreDO;
import com.baomidou.mybatisplus.extension.service.IService;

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

    JsonVO<Integer> checkOut(List<String> pid);
}
