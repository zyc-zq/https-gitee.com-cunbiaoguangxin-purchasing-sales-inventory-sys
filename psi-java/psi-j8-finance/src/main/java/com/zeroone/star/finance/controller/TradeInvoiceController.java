package com.zeroone.star.finance.controller;

import com.zeroone.star.finance.service.IInvoiceSummaryViewService;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.tradeinvoice.PurchaseSaleInvoiceDTO;
import com.zeroone.star.project.dto.j8.finance.tradeinvoice.TradeInvoiceDTO;
import com.zeroone.star.project.j8.finance.TradeInvoiceApis;
import com.zeroone.star.project.query.j8.finance.tradeinvoice.PurchaseSaleInvoiceQuery;
import com.zeroone.star.project.query.j8.finance.tradeinvoice.TradeInvoiceQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 购销发票controller
 * ---------------------------------
 * 功能模块：
 * 1. 获取发票列表（支持条件查询 + 分页）
 * 2. 开票（新增发票数据）
 * 3. 导出发票数据（Excel/CSV）
 * 4. 获取购销发票报表（支持条件查询 + 分页）
 * 5. 导出报表数据（Excel/CSV）
 */
@RestController
@RequestMapping("/finance/invoice")
@Api(tags = "资金管理 - 购销发票接口")
public class TradeInvoiceController implements TradeInvoiceApis {
    /**
     * 1.获取发票列表（支持条件查询 + 分页）
     *
     * @param tradeInvoiceQuery 查询参数
     * @return 发票列表
     */
    @Resource
    IInvoiceSummaryViewService service;
/*
    @Resource
    IInvoiceSummaryViewService service;
    @GetMapping("/list/invoice")
    @ApiOperation("获取全部发票列表")
    public JsonVO<PageDTO<PurchaseSaleInvoiceDTO>> getTradeInvoice(TradeInvoiceQuery tradeInvoiceQuery) {
        //TODO 获取发票列表逻辑
        return  null;// JsonVO.success(service.getTradeInvoice(tradeInvoiceQuery));
    }
*/
    @GetMapping("/list/invoice")
    @ApiOperation("获取全部发票列表")
    @Override
    public JsonVO<PageDTO<PurchaseSaleInvoiceDTO>> getTradeInvoice(TradeInvoiceQuery tradeInvoiceQuery) {
        return null;
    }

    /**
     * 2.开票（新增发票数据）
     *
     * @param tradeInvoiceDTO 发票数据
     * @return 新增发票结果
     */
    @PostMapping("/add")
    @ApiOperation("开票")
    public JsonVO<String> addTradeInvoice(TradeInvoiceDTO tradeInvoiceDTO) {
        //TODO 开票逻辑
        return null;
    }

    /**
     * 3.导出的购销的发票为excel
     *
     * @param
     * @return JsonVO<byte [ ]> 报表下载的路径
     */
    @ApiOperation("导出购销发票（Excel）")
    @GetMapping(value = "/export/excel", produces = "application/octet-stream")
    public JsonVO<byte[]> exportExcel() {
        return null;
    }

    /**
     * 3.导出的购销发票为csv
     *
     * @param
     * @return JsonVO<byte [ ]> 报表下载的路径
     */
    @ApiOperation("导出购销发票（CSV）")
    @GetMapping(value = "/export/CSV", produces = "application/octet-stream")
    public JsonVO<byte[]> exportCsv() {
        return null;
    }

    /**
     * 4. 获取购销发票报表（支持条件查询 + 分页）
     *
     * @param query@return
     */
    @GetMapping("/list/report")
    @ApiOperation("条件查询获取发票列表")
    public JsonVO<PageDTO<PurchaseSaleInvoiceDTO>> listPurchaseSaleInvoices(PurchaseSaleInvoiceQuery query) {

          //  // 1. 调用Service层方法执行查询（需注入对应的Service实例）
          PageDTO<PurchaseSaleInvoiceDTO> pageResult = service.listPurchaseSaleInvoices(query);

            //2. 封装成功响应（假设JsonVO有静态方法success()处理成功场景）
         return JsonVO.success(pageResult);

    }

    /**
     * 5.导出购销发票报表
     *
     * @return
     */
    @GetMapping("/export/report")
    @ApiOperation("导出购销发票报表")
    //TODO ()里面参数的Query等待写查询的人给的补充
    public ResponseEntity<byte[]> exportInvoiceReportExcel() {
        return null;
    }
}
