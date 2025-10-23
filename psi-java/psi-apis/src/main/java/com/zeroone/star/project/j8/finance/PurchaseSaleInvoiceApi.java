package com.zeroone.star.project.j8.finance;

import com.zeroone.star.project.dto.j8.finance.PurchaseSaleInvoiceDTO;
import com.zeroone.star.project.query.j8.finance.PurchaseSaleInvoiceQueryDTO;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.web.bind.annotation.*;

import java.util.List;
/**
 * 获取所有发票
 * 新增
 * 删除
 * 修改
 * 查询
 * @return 查询购销发票列表
 * autor：冯烨
 */
public interface PurchaseSaleInvoiceApi {

    /**
     * 获取所有发票
     * @return 查询购销发票列表
     */
    @GetMapping("/purchaseSaleInvoices")
    JsonVO<List<PurchaseSaleInvoiceDTO>> listPurchaseSaleInvoices(
            @RequestParam(required = false) String documentType,
            @RequestParam(required = false) String organization,
            @RequestParam(required = false) String businessUnit);


    /**
     * / 查询
     * @return 查询购销发票列表
     * autor：冯烨
     */
   JsonVO<List<PurchaseSaleInvoiceDTO>>queryPurchaseSaleInvoices(PurchaseSaleInvoiceQueryDTO queryDTO);






    /**
     * / 新增购销
     * @return 新增购销发票
     * autor：冯烨
     */
    @PostMapping("/purchaseSaleInvoices")
    PurchaseSaleInvoiceDTO addPurchaseSaleInvoice(@RequestBody PurchaseSaleInvoiceDTO dto);


    /**
     * 查询购销发票
     * @return 根据单据编号查询购销发票
     * autor：冯烨
     *//*

    @GetMapping("/purchaseSaleInvoices/byDocumentNumber")
    PurchaseSaleInvoiceDTO getByDocumentNumber(@RequestParam String documentNumber);*/

    //  /**
    //     * 修改发票
    //     * @return 根据单据编号修改购销发票
    //     * autor：冯烨
    //     *//*
    @PutMapping("/purchaseSaleInvoices/{id}")
    JsonVO<Boolean> updatePurchaseSaleInvoice(@PathVariable Long number, @RequestBody PurchaseSaleInvoiceDTO invoiceDTO);





    //
/**
 * 删除发票
 * @return 根据单据编号删除发票
 * autor：冯烨
 */
    @DeleteMapping("/purchaseSaleInvoices/{id}")
    JsonVO<Boolean> deletePurchaseSaleInvoice(@PathVariable Long number);







}
