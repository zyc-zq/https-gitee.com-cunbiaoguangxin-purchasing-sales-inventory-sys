package com.zeroone.star.fund.controller;

import com.zeroone.star.project.j4.FundReceiptFormApis;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/fund")
@Api(tags = "资金管理")
public class FundController implements FundReceiptFormApis {
}
