package com.zeroone.star.basic_information.controller;

import com.zeroone.star.basic_information.service.IAccountService;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j6.basic_information.fund_account.AccountDTO;
import com.zeroone.star.project.dto.j6.basic_information.fund_account.AccountListDTO;
import com.zeroone.star.project.dto.j6.basic_information.fund_account.FrameDTO;
import com.zeroone.star.project.dto.j6.basic_information.fund_account.SaveAccountDTO;
import com.zeroone.star.project.j6.basic_information.fund_account.AccountApis;
import com.zeroone.star.project.query.j6.basic_information.fund_account.AccountQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;


import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 描述: 资金账户控制层
 * </p>
 *
 * @author goldenHour
 * @version 1.0.0
 */
@RestController
@RequestMapping("/account")
public class AccountController implements AccountApis {

    @Resource
    IAccountService accountService;


    @ApiOperation("查询账户列表")
    @GetMapping("/list")
    @Override
    public JsonVO<PageDTO<AccountListDTO>> listAccounts(AccountQuery query)
    {
       return null;
    }

    @ApiOperation("获取账户详情")
    @GetMapping("/get")
    @Override
    public JsonVO<AccountDTO> getAccount(String id)
    {
        return null;
    }

    @ApiOperation("添加账户")
    @PostMapping("/add")
    @Override
    public JsonVO<String> addAccount(SaveAccountDTO saveAccountDTO)
    {
        return null;
    }

    @ApiOperation("删除账户")
    @DeleteMapping("/delete")
    @Override
    public JsonVO<String> deleteAccount(String id)
    {
        return null;
    }

    @ApiOperation("修改账户")
    @PutMapping("/update")
    @Override
    public JsonVO<String> updateAccount(SaveAccountDTO saveAccountDTO)
    {
        return null;
    }

    @ApiOperation("获取组织结构树")
    @GetMapping("/frame/get")
    @Override
    public JsonVO<List<FrameDTO>> getFrames() {
        return null;
    }

}
