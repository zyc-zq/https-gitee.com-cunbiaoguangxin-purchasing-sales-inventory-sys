package com.zeroone.star.basic_information.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.basic_information.entity.Customer;
import com.zeroone.star.basic_information.mapper.CustomerMapper;
import com.zeroone.star.basic_information.mapper.CustomerMapper;
import com.zeroone.star.basic_information.service.ISCustomerService;
import com.zeroone.star.project.dto.j6.basic_information.customer_management.CustomerDTO;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * Service实现
 * @ author cmanPro
 */
@Service
public class CustomerServiceImpl extends ServiceImpl<CustomerMapper, Customer> implements ISCustomerService {
    @Resource
    MsCustomerMapper msCustomerMapper;

    @Override
    public CustomerDTO getById(Integer id) {
        Customer customer = baseMapper.selectById(id);
        if(customer == null)
        {
            return null;
        }
        return msCustomerMapper.customerToCustomerDTO(customer);
    }

}
