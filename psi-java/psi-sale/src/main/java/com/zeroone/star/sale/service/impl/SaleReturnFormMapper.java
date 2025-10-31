package com.zeroone.star.sale.service.impl;

import com.zeroone.star.project.dto.j4.sale.SalesReturnOrderDTO;
import com.zeroone.star.project.dto.j4.sale.info.SalesReturnOrderInfo;
import com.zeroone.star.sale.entity.IsSre;
import com.zeroone.star.sale.entity.IsSreInfo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneOffset;

@Mapper(componentModel = "spring")
public interface SaleReturnFormMapper {

     /*
     SalesReturnOrderInfo转IsSreInfo
      */
    @Named("toIsSreInfo")
    IsSreInfo toIsSreInfo(SalesReturnOrderInfo salesReturnOrderInfo);

    // 修正：将LocalDate转换为时间戳（自动补充00:00:00时间）
    @Named("localDateToTimestamp")
    default Integer localDateToTimestamp(LocalDate localDate) {
        if (localDate == null) {
            return null;
        }
        // LocalDate转LocalDateTime（补充00:00:00），再转时间戳
        LocalDateTime dateTime = LocalDateTime.of(localDate, LocalTime.MIN);
        return (int) dateTime.toEpochSecond(ZoneOffset.of("+8"));
    }

    /*
SalesReturnOrderDTO转IsSre
 */
    @Mapping(
            source = "time",
            target = "time",
            qualifiedByName = "localDateToTimestamp"  // 引用修改后的转换方法
    )
    @Mapping(
            source = "salesReturnOrderInfos",
            target = "sreInfoList",
            qualifiedByName = "toIsSreInfo"
    )
    IsSre toIsSre(SalesReturnOrderDTO salesReturnOrderDTO);
}
