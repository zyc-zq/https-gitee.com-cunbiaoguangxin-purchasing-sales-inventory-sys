package com.zeroone.star.moneytransfer.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.moneytransfer.entity.Allot;
import com.zeroone.star.moneytransfer.mapper.AllotMapper;
import com.zeroone.star.moneytransfer.service.IAllotService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j7.money.transfer.AddAllotDTO;
import com.zeroone.star.project.dto.j7.money.transfer.AllotDetailDTO;
import com.zeroone.star.project.dto.j7.money.transfer.AllotListDTO;
import com.zeroone.star.project.query.j7.money.transfer.AllotQuery;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * <p>
 * 转账单 服务实现类
 * </p>
 *
 * @author hh
 * @since 2025-10-23
 */
@Service
public class AllotServiceImpl extends ServiceImpl<AllotMapper, Allot> implements IAllotService {


    @Override
    public PageDTO<AllotListDTO> listAllot(AllotQuery query) {

        return null;
    }

    @Override
    public String saveAllot(AddAllotDTO allotDTO) {
        return "";
    }

    @Override
    public AllotDetailDTO getAllotdetail(String id) {
        return null;
    }
}
