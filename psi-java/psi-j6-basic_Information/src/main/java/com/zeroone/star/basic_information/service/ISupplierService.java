package com.zeroone.star.basic_information.service;

import com.zeroone.star.basic_information.entity.Supplier;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zeroone.star.project.dto.j6.basic_information.supplier_management.SupplierDTO;

/**
 * <p>
 * 供应商 服务类
 * </p>
 *
 * @author 趣味生煎
 * @since 2025-10-21
 */
public interface ISupplierService extends IService<Supplier> {

    /**
     * 根据id获取指定供应商信息
     * @param id
     * @return
     */
    SupplierDTO getById(Integer id);
}
