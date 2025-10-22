package com.zeroone.star.fund.controller;

import com.zeroone.star.project.j4.FundReceiptFormApis;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 描述：资金管理-收款单控制器类
 * </p>
 * <p>版权：&copy;01星球</p>
 * <p>地址：01星球总部</p>
 * @author 阿伟学长
 * @version 1.0.0
 */
@RestController
@RequestMapping("/fund/receipt")
@Api(tags = "收款单")
public class FundReceiptFormController implements FundReceiptFormApis {


}
