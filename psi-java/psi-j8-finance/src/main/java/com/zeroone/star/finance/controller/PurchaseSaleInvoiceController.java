package com.zeroone.star.finance.controller;

import com.zeroone.star.project.dto.j8.finance.PurchaseSaleInvoiceDTO;
import com.zeroone.star.project.j8.finance.PurchaseSaleInvoiceApi;
import com.zeroone.star.project.query.j8.finance.PurchaseSaleInvoiceQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import java.util.List;
/**
 * 库存余额 控制器类
 * @param
 * @return 获取购销发票报表
 * autor:冯烨
 */
@RestController
@RequestMapping("/stock")
@Api(tags = "查询购销发票报表")
public class PurchaseSaleInvoiceController implements PurchaseSaleInvoiceApi {

    @Override
    @ApiOperation("条件查询")
    @GetMapping("/query")
    public JsonVO<List<PurchaseSaleInvoiceDTO>> queryPurchaseSaleInvoices(PurchaseSaleInvoiceQuery queryDTO) {
        return null;
    }




















     /* @Override
    @ApiOperation("获取全部")
    @GetMapping("/all")
    public JsonVO<List<PurchaseSaleInvoiceDTO>> listPurchaseSaleInvoices(String type, String frame, String businessUnit) {
        return null;
    }
*/



    /*

    @Override
    @ApiOperation("新增")
    @GetMapping("/add")
    public PurchaseSaleInvoiceDTO addPurchaseSaleInvoice(PurchaseSaleInvoiceDTO dto) {
        return null;
    }
*/
  /*  @Override
    @ApiOperation("修改")
    @PutMapping("updata")
    public JsonVO<Boolean> updatePurchaseSaleInvoice(Long number, PurchaseSaleInvoiceDTO invoiceDTO) {
        return null;
    }
*/
  /*  @Override
    @ApiOperation("删除")
    @DeleteMapping("delete")
    public JsonVO<Boolean> deletePurchaseSaleInvoice(Long number) {
        return null;
    }
*/
   /* @Override
    @ApiOperation("获取全部")
    @GetMapping("/")
    public PurchaseSaleInvoiceDTO getByDocumentNumber(String documentNumber) {
        return null;
    }*/
}
