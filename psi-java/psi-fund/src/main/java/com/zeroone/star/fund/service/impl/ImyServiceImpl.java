package com.zeroone.star.fund.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.fund.entity.Imy;
import com.zeroone.star.fund.mapper.ImyMapper;
import com.zeroone.star.fund.service.IImyService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j4.fund.FundReceiptListDTO;
import com.zeroone.star.project.query.j4.fund.FundReceiptListQuery;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 收款单 服务实现类
 * </p>
 *
 * @author icefast
 * @since 2025-10-24
 */
@Service
public class ImyServiceImpl extends ServiceImpl<ImyMapper, Imy> implements IImyService {
    @Autowired
    private ImyMapper imyMapper;

    @Override
    public JsonVO<PageDTO<FundReceiptListDTO>> pageList(FundReceiptListQuery query) {
        IPage<FundReceiptListDTO> page = new Page<>(query.getPageIndex(), query.getPageSize());
        PageDTO<FundReceiptListDTO> res = imyMapper.listAll(page, query);
        return JsonVO.success(res);
    }
}
