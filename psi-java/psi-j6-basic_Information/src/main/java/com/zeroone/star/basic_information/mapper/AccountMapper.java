package com.zeroone.star.basic_information.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zeroone.star.basic_information.entity.Account;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 描述: 资金账户Mapper接口
 * </p>
 *
 * @author goldenHour
 * @version 1.0.0
 */
@Mapper
public interface AccountMapper extends BaseMapper<Account> {
}
