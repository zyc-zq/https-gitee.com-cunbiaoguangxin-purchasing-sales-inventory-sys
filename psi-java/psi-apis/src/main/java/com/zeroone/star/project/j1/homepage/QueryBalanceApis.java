package com.zeroone.star.project.j1.homepage;

import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j1.homepage.AccountBalanceVO;
import com.zeroone.star.project.vo.j1.homepage.BalanceSumVO;

import java.util.List;

public interface QueryBalanceApis {

    JsonVO<BalanceSumVO> queryBalanceSum();
    JsonVO<List<AccountBalanceVO>> queryAccountBalance();

}
