package com.zeroone.star.homepage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zeroone.star.homepage.entity.Buy;
import com.zeroone.star.project.dto.j1.homepage.DV;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
/**
 * <p>
 * 采购单 Mapper 接口
 * </p>
 *
 * @author zonk
 * @since 2025-11-1
 */
@Repository
public interface BuyMapper extends BaseMapper<Buy> {

    @Select({
            "<script>",
            "SELECT",
            "    DATE_FORMAT(time, '%Y-%m-%d') AS `date`,",
            "    SUM(actual) AS `value`",
            "FROM",
            "    buy",
            "WHERE",
            "    examine = 1",
            "    AND time >= #{startDate}", // MyBatis 会自动处理 LocalDate
            "    AND time &lt; DATE_ADD(#{endDate}, INTERVAL 1 DAY)",
            "GROUP BY",
            "    DATE_FORMAT(time, '%Y-%m-%d')",
            "ORDER BY",
            "    `date` ASC",
            "</script>"
    })
    ArrayList<DV> getPurchaseOrderStatistics(@Param("startDate") LocalDate startDate, // 【推荐】改为 LocalDate
                                             @Param("endDate") LocalDate endDate);   // 【推荐】改为 LocalDate
}