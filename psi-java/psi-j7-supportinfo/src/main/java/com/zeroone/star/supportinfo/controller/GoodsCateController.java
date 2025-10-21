package com.zeroone.star.supportinfo.controller;

import com.zeroone.star.project.j7.sysargs.supportinfo.goodscategory.GoodsCateApis;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 类名：GoodCateController
 * 包名：com.zeroone.star
 * 描述：
 * 作者：hh
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
@RestController
@RequestMapping("/category")
@Api(tags="商品类别")
public class GoodsCateController implements GoodsCateApis {
}
