package com.zeroone.star.project.j6.basic_information.customer_management;

import com.zeroone.star.project.dto.j6.basic_information.customer_management.CustomerAddDTO;
import com.zeroone.star.project.dto.j6.basic_information.customer_management.CustomerDTO;
import com.zeroone.star.project.query.j6.basic_information.supplier_management.supplierListQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j6.basic_information.customer_management.CustomerVO;

import com.zeroone.star.project.vo.j6.basic_information.supplier_management.ImportResultVO;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * cmanPro
 * 客户API
 */
public interface CustomerAPis {
    /**
     * 获取指定客户信息
     * @param id 客户ID
     * @return 客户信息
     */
    JsonVO<CustomerDTO> queryCustomerById(Integer id);

    /**
     * 添加客户
     * @param customerAddDTO 客户信息
     * @return 添加结果
     */
    JsonVO<String> addCustomer(CustomerAddDTO customerAddDTO);

    /**
     * 修改客户信息
     * @param customerDTO 客户信息
     * @return 修改结果
     */
    JsonVO<String> updateCustomer(CustomerDTO customerDTO);

    /**
     * 删除客户（支持批量）
     * @param ids 供应商ID列表
     * @return 删除结果
     */
    JsonVO<String> deleteCustomer(List<Integer> ids);

    /**
     * 导入供应商数据
     * @param file Excel文件
     * @return 导入结果
     */
    JsonVO<ImportResultVO> importCustomer(MultipartFile file, String url);

    /**
     * 导出供应商数据
     * @param query 查询条件
     * @return 导出文件的URL
     */
    JsonVO<String> exportCustomer(supplierListQuery query);

    /**
     * 下载导入模板
     * @return 模板文件的URL
     */
    JsonVO<String> downloadTemplate();
}
