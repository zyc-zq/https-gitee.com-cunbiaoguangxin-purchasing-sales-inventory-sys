package com.zeroone.star.reportmanagement.mapper.salesreport;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.dto.j5.salesreport.SalesRankingTableDTO;
import com.zeroone.star.project.query.j5.salesreport.SalesRankingTableQury;
import com.zeroone.star.reportmanagement.entity.GoodsDO;
import com.zeroone.star.reportmanagement.entity.SellInfoDO;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper
public interface SalesRankingMapper {

    Page<SalesRankingTableDTO> getSalesRankingList(Page<SalesRankingTableDTO> page,
                                                   @Param("query")SalesRankingTableQury qury);

}
