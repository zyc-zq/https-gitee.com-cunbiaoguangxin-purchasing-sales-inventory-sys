package com.zeroone.star.storemanagement.convertor;

import com.zeroone.star.project.dto.j2.store.*;
import com.zeroone.star.storemanagement.entity.EntryDO;
import com.zeroone.star.storemanagement.entity.EntryInfoDO;
import org.mapstruct.*;

import java.lang.annotation.Target;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import com.zeroone.star.storemanagement.entity.ExtryInfoDO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring" ,uses={JsonTypeConvertor.class})
public interface MsEntryMapper {
    /**
     * 映射DTO
     * @param entity 实体
     * @return DTO
     */
    @Mapping(target = "file", source = "file", qualifiedByName = "jsonToFile")
    @Mapping(target = "logistics", source = "logistics", qualifiedByName = "jsonToLogistics")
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
    @Mapping(target = "file", source = "file", qualifiedByName = "fileToJson")
    @Mapping(target = "logistics", source = "logistics", qualifiedByName = "logisticsToJson")
    EntryDO addDtoToEntry(OtherInListAddDTO dto);

    /**
     * 映射实体
     * @param dto OtherInListDetailDto
     * @return 实体
     */
    @Mapping(target = "file", source = "file", qualifiedByName = "fileToJson")
    @Mapping(target = "logistics", source = "logistics", qualifiedByName = "logisticsToJson")
    EntryDO otherInListDetailDtoToEntry(OtherInListDetailDTO dto);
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
    default void otherInImportExcelDTOToEntryInfoDOAfter(OtherInImportExcelDTO source, @MappingTarget EntryInfoDO target){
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

    /**
     * EntryInfoDO --> OtherInDetailExportExcel
     * @param entryInfoDO
     * @return
     */
    OtherInDetailExportExcelDTO entryInfoDOToOtherInDetailExportExcel(EntryInfoDO entryInfoDO);


    /**
     * EntryDO --> OtherInEasyExportExcelDTO
     * @param entryDO
     * @return
     */
    OtherInEasyExportExcelDTO entryDOToOtherInEasyExportExcelDTO(EntryDO entryDO);
    /**
     * EntryDO --> OtherInEasyExportExcelDTO 的List映射
     */
    List<OtherInEasyExportExcelDTO> entryDOListToOtherInEasyExportExcelDTOList (List<EntryDO> entryDOList);
}
