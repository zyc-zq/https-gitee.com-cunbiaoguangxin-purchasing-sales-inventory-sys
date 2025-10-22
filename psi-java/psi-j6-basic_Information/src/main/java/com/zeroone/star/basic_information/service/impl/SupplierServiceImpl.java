package com.zeroone.star.basic_information.service.impl;

import com.zeroone.star.basic_information.entity.Supplier;
import com.zeroone.star.basic_information.mapper.SupplierMapper;
import com.zeroone.star.basic_information.service.ISupplierService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.dto.j6.basic_information.supplier_management.SupplierDTO;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 * 供应商 服务实现类
 * </p>
 *
 * @author 趣味生煎
 * @since 2025-10-21
 */
@Service
public class SupplierServiceImpl extends ServiceImpl<SupplierMapper, Supplier> implements ISupplierService {

    @Resource
    MsSupplierMapper ms;

    @Override
    public SupplierDTO getById(Integer id) {
        Supplier supplier = baseMapper.selectById(id);
        if (supplier == null) {
            return null;
        }
        return ms.supplierToSupplierDto(supplier);
    }
}
