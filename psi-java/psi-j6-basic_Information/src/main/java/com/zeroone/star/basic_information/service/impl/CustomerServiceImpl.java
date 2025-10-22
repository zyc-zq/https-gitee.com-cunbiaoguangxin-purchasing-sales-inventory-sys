package com.zeroone.star.basic_information.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.basic_information.entity.Customer;
import com.zeroone.star.basic_information.mapper.CustomerMapper;
import com.zeroone.star.basic_information.service.ISCustomerService;
import org.springframework.stereotype.Service;

/**
 * Service实现
 * @ author cmanPro
 */
@Service
public class CustomerServiceImpl extends ServiceImpl<CustomerMapper, Customer> implements ISCustomerService {
}
