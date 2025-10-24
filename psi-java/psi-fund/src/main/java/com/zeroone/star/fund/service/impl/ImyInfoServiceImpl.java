package com.zeroone.star.fund.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.zeroone.star.fund.entity.ImyInfo;
import com.zeroone.star.fund.mapper.ImyInfoMapper;
import com.zeroone.star.fund.service.IImyInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.fund.util.mapstruct.ReceiptMapper;
import com.zeroone.star.project.dto.j4.fund.FundReceiptDetailDTO;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 收款单详情 服务实现类
 * </p>
 *
 * @author icefast
 * @since 2025-10-24
 */
@Service
public class ImyInfoServiceImpl extends ServiceImpl<ImyInfoMapper, ImyInfo> implements IImyInfoService {
    @Autowired
    private ImyInfoMapper imyInfoMapper;

    @Override
    public JsonVO<FundReceiptDetailDTO> selectFundReceiptDetail(String id) {
        LambdaQueryWrapper<ImyInfo> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ImyInfo::getPid, id);
        ImyInfo imyInfo = imyInfoMapper.selectOne(queryWrapper);
        FundReceiptDetailDTO dto = ReceiptMapper.INSTANCE.toDTO(imyInfo);
        if (dto == null) {
            return JsonVO.fail(dto);
        }
        return JsonVO.success(dto);
    }
}
