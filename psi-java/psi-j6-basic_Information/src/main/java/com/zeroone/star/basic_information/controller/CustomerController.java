package com.zeroone.star.basic_information.controller;

import com.zeroone.star.basic_information.entity.Customer;
import com.zeroone.star.basic_information.service.ISCustomerService;
import com.zeroone.star.basic_information.service.impl.CustomerServiceImpl;
import com.zeroone.star.basic_information.service.impl.MsCustomerMapper;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j6.basic_information.customer_management.CustomerAddDTO;
import com.zeroone.star.project.dto.j6.basic_information.customer_management.CustomerDTO;
import com.zeroone.star.project.j6.basic_information.customer_management.CustomerAPis;
import com.zeroone.star.project.query.j6.basic_information.customer_management.CustomerQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.models.auth.In;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 客户， 控制器
 * @author cmanPro
 */
@RestController
@RequestMapping("/basic_information/customer")
@Api(tags = "customer")
@Validated
public class CustomerController implements CustomerAPis {
    @Resource
    ISCustomerService customerService;

    @Resource
    MsCustomerMapper msCustomerMapper;
    @Autowired
    private CustomerServiceImpl customerServiceImpl;

    @GetMapping("/query-all")
    @ApiOperation(value = "查询所有数据")
    public JsonVO<PageDTO<CustomerDTO>> queryAll(@Validated CustomerQuery condition) {
        return JsonVO.success(customerService.listAll(condition));
    }

    @Override
    @GetMapping("/query-one")
    @ApiOperation("查询客户信息")
    @ApiImplicitParam(name = "id", value = "客户ID", required = true)
    public JsonVO<CustomerDTO> queryCustomerById(@PathVariable Integer id)
    {
        return JsonVO.success(customerService.getById(id));
    }

    @PostMapping("/add")
    @ApiOperation("添加客户")
    @Override
    public JsonVO<String> addCustomer(@Validated @RequestBody CustomerAddDTO customerAddDTO) {
        Customer customer = msCustomerMapper.addDtoToCustomer(customerAddDTO);
        if(customerService.save(customer))
        {
            return JsonVO.success(customer.getId().toString());
        }
        return JsonVO.fail(null);
    }

    @PutMapping("/update")
    @ApiOperation("修改客户信息")
    @Override
    public JsonVO<String> updateCustomer(@Validated @RequestBody CustomerDTO customerDTO) {
        if(customerService.updateById(msCustomerMapper.customerDtoToCustomer(customerDTO))){
            return JsonVO.success(customerDTO.getId().toString());
        }
        return JsonVO.fail(null);
    }

    @DeleteMapping("/delete")
    @ApiOperation("删除客户")
    @Override

    public JsonVO<String> deleteCustomer( @ApiParam(value = "客户ID列表", required = true, example = "[\"1\", \"2\"]") @RequestBody List<Integer> ids) {
        if(customerService.removeByIds(ids)){
            return JsonVO.success(ids.toString());
        }
        return JsonVO.fail(null);
    }
}
