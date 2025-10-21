package com.zeroone.star.basic_information.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.basic_information.entity.Account;
import com.zeroone.star.basic_information.mapper.AccountMapper;
import com.zeroone.star.basic_information.service.IAccountService;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 描述: 资金账户接口实现类
 * </p>
 *
 * @author goldenHour
 * @version 1.0.0
 */

@Service
public class IAccountServiceImpl extends ServiceImpl<AccountMapper,Account> implements IAccountService {
}
