package com.zeroone.star.storemanagement.convertor;

import com.zeroone.star.project.dto.j2.store.OtherInImportExcelDTO;
import com.zeroone.star.project.dto.j2.store.OtherInListAddDTO;
import com.zeroone.star.project.dto.j2.store.OtherInListDTO;
import com.zeroone.star.project.dto.j2.store.OtherInListDetailDTO;
import com.zeroone.star.project.dto.j2.store.OtherOutListInfoDTO;
import com.zeroone.star.storemanagement.entity.EntryDO;
import com.zeroone.star.storemanagement.entity.EntryInfoDO;
import org.mapstruct.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import com.zeroone.star.storemanagement.entity.ExtryInfoDO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MsEntryMapper {
    /**
     * 映射DTO
     * @param entity 实体
     * @return DTO
     */
    OtherInListDetailDTO entryToOtherInListDetailDTO(EntryDO entity);

    /**
     * 映射DTO
     * @param entity ExtryInfoDO
     * @return DTO
     */
    OtherOutListInfoDTO extryInfoToOtherOutListInfoDTO(ExtryInfoDO entity);

    /**
     * 映射实体
     * @param dto EntryAddDTO
     * @return 实体
     */
    EntryDO addDtoToEntry(OtherInListAddDTO dto);

    /**
     * 映射实体
     * @param dto EntryDTO
     * @return 实体
     */
    EntryDO entryDtoToEntry(OtherInListDTO dto);

    /**
     * OtherInImportExcelDTO  --> EntryDO
     * @return
     */
    @Mapping(source = "total1", target = "total")
    @Mapping(source = "data1", target = "data")
    @Mapping(target = "type", ignore = true)
    @Mapping(target = "time", ignore = true)
    EntryDO otherInImportExcelDTOToEntryDO(OtherInImportExcelDTO otherInImportExcelDTO);

    /**
     * OtherInImportExcelDTO  --> EntryDO 的before方法
     */
    @BeforeMapping
    default void otherInImportExcelDTOToEntryDOBefore(OtherInImportExcelDTO source, @MappingTarget EntryDO target){
        if(source.getType().equals("其它入库单")) {
            target.setType(0);
        }
        else if(source.getType().equals("盘盈单")){
            target.setType(1);
        }
        else{
            target.setType(-1);
        }
        DateTimeFormatter inputFmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate localDate = LocalDate.parse(source.getTime(), inputFmt);
        LocalDateTime localDateTime = localDate.atTime(0, 0, 0);
        target.setTime(localDateTime);
    }


    /**
     * OtherInImportExcelDTO --> EntryInfoDO
     */
    @Mapping(source = "total2", target = "total")
    @Mapping(source = "data2", target = "data")
    @Mapping(target = "mfd", ignore = true)
    EntryInfoDO otherInImportExcelDTOToEntryInfoDO(OtherInImportExcelDTO otherInImportExcelDTO);
    /**
     * OtherInImportExcelDTO --> EntryInfoDO 的After方法
     */
    @AfterMapping
    default void otherInImportExcelDTOToEntryInfoDOBefore(OtherInImportExcelDTO source, @MappingTarget EntryInfoDO target){
        if(source.getMfd() != null) {
            target.setMfd(LocalDate.parse(source.getMfd()));
        }
        else {
            target.setMfd(null);
        }
    }
    /**
     * OtherInImportExcelDTO --> EntryInfoDO 的List方法
     */
    List<EntryInfoDO> otherInImportExcelDTOListToEntryInfoDOList(List<OtherInImportExcelDTO> otherInImportExcelDTOList);
}
