package com.zeroone.star.report.service.impl;

import com.zeroone.star.project.dto.DataTransCallBack;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.query.j8.report.StockDetailReportQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j8.report.StockDetailReportVO;
import com.zeroone.star.report.entity.SummaryDO;
import com.zeroone.star.report.mapper.StockDetailReportMapper;
import com.zeroone.star.report.service.StockDetailReportService;
import org.apache.poi.hpsf.Decimal;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.math.BigDecimal;

@Service
public class StockDetailReportServiceImpl implements StockDetailReportService {

    private final StockDetailReportMapper stockDetailReportMapper;

    public StockDetailReportServiceImpl(StockDetailReportMapper stockDetailReportMapper) {
        this.stockDetailReportMapper = stockDetailReportMapper;
    }


    @Override
    public JsonVO<PageDTO<StockDetailReportVO>> listStockDetail(StockDetailReportQuery stockDetailReportQuery) {
        // 使用MyBatis-Plus分页插件
        Page<StockDetailReportVO> page = new Page<>((int) stockDetailReportQuery.getPageIndex(), (int) stockDetailReportQuery.getPageSize());
        Page<SummaryDO> resultPage = stockDetailReportMapper.pageQuery(page, stockDetailReportQuery);
//        Page<StockDetailReportVO> pageDTO = resultPage.convert(StockDetailReportVO::new);
        // 使用 PageDTO.create() 方法进行类型转换
        PageDTO<StockDetailReportVO> pageDTO = PageDTO.create(resultPage, new DataTransCallBack<StockDetailReportVO, SummaryDO>() {
            @Override
            public StockDetailReportVO executeTrans(SummaryDO src) {
                // 创建 StockDetailReportVO 实例
                StockDetailReportVO vo = new StockDetailReportVO();

                // 字段映射
                vo.setType(src.getType());
                vo.setClasss(src.getClasss());
                vo.setInfo(src.getInfo());
                vo.setTimeStr(src.getTime() != null ? src.getTime().toString() : null);
                vo.setPid(src.getPid());
                vo.setGoods(src.getGoods());
                vo.setAttr(src.getAttr());
                vo.setWarehouse(src.getWarehouse());
                BigDecimal price = src.getPrice();
                BigDecimal nums = src.getNums();
                BigDecimal bct = price.multiply(nums);
                if(src.getDirection() == 1){
                    vo.setNums(price);
                    vo.setPrice(nums);
                    vo.setBct(bct);
                }
                else{
                    vo.setOutBct(price);
                    vo.setOutNums(nums);
                    vo.setOutUct(bct);
                }
                vo.setTotalNums(src.getUct());
                vo.setTotalBct(src.getBct());
                vo.setTotalCost(src.getBct().multiply(src.getUct()));
                return vo;
            }
        });

        return JsonVO.success(pageDTO);
    }
}
