package com.zeroone.star.sale.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.sale.entity.SreInfo;
import com.zeroone.star.sale.mapper.SaleReturnInfoMapper;
import com.zeroone.star.sale.service.SaleReturnInfoService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.Map;

@Service
public class SaleReturnInfoServiceImpl extends ServiceImpl<SaleReturnInfoMapper, SreInfo> implements SaleReturnInfoService {
}
