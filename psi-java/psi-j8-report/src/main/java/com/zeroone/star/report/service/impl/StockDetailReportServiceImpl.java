package com.zeroone.star.report.service.impl;

import cn.hutool.core.date.DateTime;
import com.zeroone.star.project.dto.DataTransCallBack;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.query.j8.report.StockDetailReportQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j8.report.StockDetailReportVO;
import com.zeroone.star.report.entity.OrderDO;
import com.zeroone.star.report.entity.SummaryDO;
import com.zeroone.star.report.mapper.StockDetailReportMapper;
import com.zeroone.star.report.service.StockDetailReportService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.hpsf.Decimal;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.*;

@Service
@Slf4j
public class StockDetailReportServiceImpl implements StockDetailReportService {

    private final StockDetailReportMapper stockDetailReportMapper;

    private final DataSource dataSource;

    public StockDetailReportServiceImpl(StockDetailReportMapper stockDetailReportMapper, DataSource dataSource) {
        this.stockDetailReportMapper = stockDetailReportMapper;
        this.dataSource = dataSource;
    }


    /**
     * 获取商品收发明细列表
     *
     * @param stockDetailReportQuery 查询条件
     * @return null
     */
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
                return convertToVO(src);
            }
        });

        return JsonVO.success(pageDTO);
    }

    //判断表的某列是否存在
    private boolean checkColumnExists(String tableName, String columnName) {
        Connection connection = null;
        ResultSet resultSet = null;
        try {
            connection = dataSource.getConnection();
            DatabaseMetaData metaData = connection.getMetaData();

            // 查询表的列信息
            resultSet = metaData.getColumns(null, null, tableName, "%");

            while (resultSet.next()) {
                String column = resultSet.getString("COLUMN_NAME");
                if (column.equalsIgnoreCase(columnName)) {
                    return true;
                }
            }
        } catch (SQLException e) {
            log.error("检查列是否存在时出错", e);
        } finally {
            try {
                if (resultSet != null) resultSet.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                log.error("关闭资源时出错", e);
            }
        }
        return false;
    }


    /**
     * 导出商品收发明细数据
     *@param response 响应
     * @return null
     */
    @Override
    public void exportDetailData(StockDetailReportQuery stockDetailReportQuery, HttpServletResponse response) {

        //先分页查询
        Page<StockDetailReportVO> page = new Page<>((int) stockDetailReportQuery.getPageIndex(), (int) stockDetailReportQuery.getPageSize());
        //按照商品查询排序
        Page<SummaryDO> resultPage = stockDetailReportMapper.pageQuery(page, stockDetailReportQuery);

        List<SummaryDO> list = resultPage.getRecords();
        List<StockDetailReportVO> listVO = new ArrayList<>();
        List<StockDetailReportVO> listVO2 = new ArrayList<>();
        log.info("summary表查询的结果： " + list);

        for (SummaryDO summaryDO : list) {
            listVO2.add(convertToVO(summaryDO));
        }
        log.info("转换成VO： " + listVO2);
        String lastGoodName = "";
        //补充组织，来往单位，编号，加上期初
        for (StockDetailReportVO stockDetailReportVO : listVO2) {
            //根据单据类型orderId获取orderType,去对应的表查询组织，来往单位，编号
            String orderId = stockDetailReportVO.getClasss();
            String goodName = stockDetailReportVO.getGoods();
            String orderType = "";
            for(int i=0; i<orderId.length(); i++){
                if(orderId.charAt(i) >= '0' && orderId.charAt(i) <= '9') {
                    orderType = orderId.substring(0, i);
                    break;
                }
            }
            //新的商品，需要加上期初
            if(!lastGoodName.equals(goodName)){
                //查询期初，即查询当前时间段开始前的汇总数据
                LocalDate startDate = stockDetailReportQuery.getStartTime();
                //new一个空的，汇总数据全为0
                StockDetailReportVO stockDetailReportVO1 = new StockDetailReportVO();
                stockDetailReportVO1.setTotalBct(BigDecimal.valueOf(0L));
                stockDetailReportVO1.setTotalNums(BigDecimal.valueOf(0L));
                stockDetailReportVO1.setTotalCost(BigDecimal.valueOf(0L));
                stockDetailReportVO1.setType("期初");
                if(startDate!= null){
                    //查询startDate之前的数据
                    SummaryDO listBefore = stockDetailReportMapper.getSummaryBefore(goodName, startDate);
                    log.info("期初数据： " + listBefore);
                    //设置期初数据
                    if(listBefore != null) {
                        BigDecimal uct = listBefore.getUct();
                        BigDecimal bct = listBefore.getBct();
                        stockDetailReportVO1.setTotalBct(uct);
                        stockDetailReportVO1.setTotalNums(bct);
                        stockDetailReportVO1.setTotalCost(uct.multiply(bct));
                    }
                }
                log.info("期初数据： " + stockDetailReportVO1);
                listVO.add(stockDetailReportVO1);
                lastGoodName = goodName;
            }

            //根据订单类型查询OrderDO
            // 检查表结构，确定是否包含supplier字段
            boolean hasSupplierColumn = checkColumnExists(orderType, "supplier");
            boolean hasCustomerColumn = checkColumnExists(orderType, "customer");
            // 设置参数
            OrderDO orderDO = stockDetailReportMapper.getOrderById(orderType, orderId ,hasSupplierColumn ,hasCustomerColumn);
            stockDetailReportVO.setClasss(orderDO.getFrame());
            stockDetailReportVO.setInfo(orderDO.getCurrent ());
            stockDetailReportVO.setPid(orderDO.getNumber());
            //存入
            listVO.add(stockDetailReportVO);
        }
        log.info("补充组织，来往单位，编号,期初： " + listVO2);


        //2. 通过POI将数据写入到Excel文件中
        InputStream in = this.getClass().getClassLoader().getResourceAsStream("template/商品收发明细表模板.xlsx");


        try {
            //基于模板文件创建一个新的Excel文件
            XSSFWorkbook excel = new XSSFWorkbook(in);

            //获取表格文件的Sheet页
            XSSFSheet sheet = excel.getSheet("Sheet1");

            for(int i=0; i<listVO.size(); i++) {
                StockDetailReportVO stockDetailReportVO = listVO.get(i);
                int rowIndex = i + 2;

                // 获取或创建行
                XSSFRow row = sheet.getRow(rowIndex);
                if (row == null) {
                    row = sheet.createRow(rowIndex);
                }

                // 填充数据
                for (int colIndex = 0; colIndex < 18; colIndex++) {
                    XSSFCell cell = row.getCell(colIndex);
                    if (cell == null) {
                        cell = row.createCell(colIndex);
                    }

                    switch (colIndex) {
                        case 0:
                            cell.setCellValue(stockDetailReportVO.getType());
                            break;
                        case 1:
                            cell.setCellValue(stockDetailReportVO.getClasss());
                            break;
                        case 2:
                            cell.setCellValue(stockDetailReportVO.getInfo());
                            break;
                        case 3:
                            cell.setCellValue(stockDetailReportVO.getTimeStr());
                            break;
                        case 4:
                            cell.setCellValue(stockDetailReportVO.getPid());
                            break;
                        case 5:
                            cell.setCellValue(stockDetailReportVO.getGoods());
                            break;
                        case 6:
                            cell.setCellValue(stockDetailReportVO.getAttr());
                            break;
                        case 7:
                            cell.setCellValue(stockDetailReportVO.getWarehouse());
                            break;
                        case 8:
                            cell.setCellValue(stockDetailReportVO.getUnit());
                            break;
                        case 9:
                            BigDecimal price = stockDetailReportVO.getPrice();
                            if (price != null) {
                                cell.setCellValue(price.doubleValue());
                            } else {
                                cell.setCellValue(0.0);
                            }
                            break;
                        case 10:
                            BigDecimal nums = stockDetailReportVO.getNums();
                            if (nums != null) {
                                cell.setCellValue(nums.doubleValue());
                            } else {
                                cell.setCellValue(0.0);
                            }
                            break;
                        case 11:
                            BigDecimal bct = stockDetailReportVO.getBct();
                            if (bct != null) {
                                cell.setCellValue(bct.doubleValue());
                            } else {
                                cell.setCellValue(0.0);
                            }
                            break;
                        case 12:
                            BigDecimal outUct = stockDetailReportVO.getOutUct();
                            if (outUct != null) {
                                cell.setCellValue(outUct.doubleValue());
                            } else {
                                cell.setCellValue(0.0);
                            }
                            break;
                        case 13:
                            BigDecimal outNums = stockDetailReportVO.getOutNums();
                            if (outNums != null) {
                                cell.setCellValue(outNums.doubleValue());
                            } else {
                                cell.setCellValue(0.0);
                            }
                            break;
                        case 14:
                            BigDecimal outBct = stockDetailReportVO.getOutBct();
                            if (outBct != null) {
                                cell.setCellValue(outBct.doubleValue());
                            } else {
                                cell.setCellValue(0.0);
                            }
                            break;
                        case 15:
                            BigDecimal totalBct = stockDetailReportVO.getTotalBct();
                            if (totalBct != null) {
                                cell.setCellValue(totalBct.doubleValue());
                            } else {
                                cell.setCellValue(0.0);
                            }
                            break;
                        case 16:
                            BigDecimal totalNums = stockDetailReportVO.getTotalNums();
                            if (totalNums != null) {
                                cell.setCellValue(totalNums.doubleValue());
                            } else {
                                cell.setCellValue(0.0);
                            }
                            break;
                        case 17:
                            BigDecimal totalCost = stockDetailReportVO.getTotalCost();
                            if (totalCost != null) {
                                cell.setCellValue(totalCost.doubleValue());
                            } else {
                                cell.setCellValue(0.0);
                            }
                            break;
                    }

                }
            }


            //3. 通过输出流将Excel文件下载到客户端浏览器
            //设置响应头信息
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition", "attachment; filename=商品收发明细表.xlsx");
            //创建Excel文件 生成的Excel文件通过HTTP响应输出流写入到客户端浏览器
            ServletOutputStream out = response.getOutputStream();
            excel.write(out);
            //确保所有数据都被写入到输出流中，防止数据丢失。
            //关闭流
            out.flush();
            out.close();
            excel.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    /**
     * 将SummaryDO转换为StockDetailReportVO
     * @param src 源数据对象
     * @return 视图对象
     */
    private static StockDetailReportVO convertToVO(SummaryDO src) {
        StockDetailReportVO vo = new StockDetailReportVO();

        // 字段映射
        vo.setType(src.getType());
        vo.setClasss(src.getClasss());
        //设置时间格式为年月日
        vo.setTimeStr(src.getTime() != null ? src.getTime().toString() : null);
        vo.setPid(src.getPid());
        vo.setGoods(src.getGoods());
        vo.setAttr(src.getAttr());
        vo.setWarehouse(src.getWarehouse());
        vo.setUnit(src.getUnit());

        BigDecimal price = src.getPrice();
        BigDecimal nums = src.getNums();
        BigDecimal bct = price.multiply(nums);

        if (src.getDirection() == 1) {
            vo.setNums(price);
            vo.setPrice(nums);
            vo.setBct(bct);
        } else {
            vo.setOutUct(price);
            vo.setOutNums(nums);
            vo.setOutBct(bct);
        }

        vo.setTotalNums(src.getUct());
        vo.setTotalBct(src.getBct());
        vo.setTotalCost(src.getBct().multiply(src.getUct()));

        return vo;
    }

}
