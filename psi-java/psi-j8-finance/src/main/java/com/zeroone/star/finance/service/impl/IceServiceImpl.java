package com.zeroone.star.finance.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.finance.entity.Ice;
import com.zeroone.star.finance.mapper.IceMapper;
import com.zeroone.star.finance.service.IIceService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.otherincome.*;
import com.zeroone.star.project.query.j8.finance.otherincome.OtherIncomeQuery;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 其它收入单 服务实现类
 * </p>
 *
 * @author 幻風
 * @since 2025-10-24
 */
@Service
public class IceServiceImpl extends ServiceImpl<IceMapper, Ice> implements IIceService {


    @Override
    public PageDTO<OtherIncomeDTO> listIncomeOrders(OtherIncomeQuery query) {
        // 构建分页查询对象
        Page<Ice> entityPage = new Page<>(query.getPageIndex(), query.getPageSize());
        baseMapper.selectOtherIncomePage(entityPage, query);
        return PageDTO.create(entityPage, (entity) -> {
            OtherIncomeDTO dto = new OtherIncomeDTO();
            BeanUtils.copyProperties(entity, dto);
            return dto;
        });
    }

    @Override
    public OtherIncomeDetailDTO getIncomeOrder(String  id) {
        Ice entity = baseMapper.selectOtherIncomeById(id);
        if (entity == null) {
            return null;
        }
        OtherIncomeDetailDTO dto = new OtherIncomeDetailDTO();
        BeanUtils.copyProperties(entity, dto);
        if (entity.getIceBills() != null && !entity.getIceBills().isEmpty()) {
            List<OtherIncomeBillDTO> billDTOs = entity.getIceBills().stream()
                    .map(billEntity -> {
                        OtherIncomeBillDTO billDTO = new OtherIncomeBillDTO();
                        BeanUtils.copyProperties(billEntity, billDTO);
                        return billDTO;
                    })
                    .collect(Collectors.toList());
            dto.setBill(billDTOs); // 假设 DTO 中有 setIceBills 方法
        }

        // 5. 【关键】手动处理嵌套的明细信息列表
        if (entity.getIceInfos() != null && !entity.getIceInfos().isEmpty()) {
            List<OtherIncomeInfoDTO> infoDTOs = entity.getIceInfos().stream()
                    .map(infoEntity -> {
                        OtherIncomeInfoDTO infoDTO = new OtherIncomeInfoDTO();
                        BeanUtils.copyProperties(infoEntity, infoDTO);

                        if(infoEntity.getIetData()!=null  ){
                            IncomeExpendTypeDTO ietDTO = new IncomeExpendTypeDTO();
                            BeanUtils.copyProperties(infoEntity.getIetData(), ietDTO);
                            infoDTO.setIetData(ietDTO);
                        }


                        return infoDTO;
                    })
                    .collect(Collectors.toList());
            dto.setInfo(infoDTOs); // 假设 DTO 中有 setIceInfos 方法
        }
        return dto;
    }

    @Override
    public String addIncomeOrder(AddOtherIncomeDTO dto) {
        Ice incomeOrder = new Ice();
        //转化为实体
        BeanUtils.copyProperties(dto, incomeOrder);
        incomeOrder.setExamine(0);
        incomeOrder.setNucleus(0);
        incomeOrder.setUser("null");

        //保存
        this.save(incomeOrder);

        return incomeOrder.getId();
    }
}
