package com.zeroone.star.moneytransfer.service.impl;


import com.zeroone.star.moneytransfer.entity.Allot;
import com.zeroone.star.moneytransfer.entity.AllotInfo;
import com.zeroone.star.project.dto.j7.money.transfer.AddAllotDTO;
import com.zeroone.star.project.dto.j7.money.transfer.AllotInfoDTO;
import com.zeroone.star.project.dto.j7.money.transfer.AllotListDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Named;

/**
 * 类名：MsAllotMapper
 * 包名：com.zeroone.star.moneytransfer.service.impl
 * 描述：Allot的MapStruct映射接口
 * 作者：hh
 * 创建日期：2025/10/24
 * 版本号：V1.0
 */
@Mapper(componentModel = "spring")
public interface MsAllotMapper {
    @Named("")

    AllotListDTO allotToAllotListDto(Allot allot);

    Allot addAllotDtoToAllot(AddAllotDTO addAllotDTO);

    AllotInfoDTO allotInfoToAllotInfoDto(AllotInfo allotInfo);
}
