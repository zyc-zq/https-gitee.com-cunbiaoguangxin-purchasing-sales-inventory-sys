package com.zeroone.star.payment_order.controller;

import com.zeroone.star.payment_order.service.PaymentOrderService;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j6.payment_order.*;
import com.zeroone.star.project.j6.payment_order.PaymentOrderApis;
import com.zeroone.star.project.query.j6.payment_order.OmyQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payment-order")
@Api(tags = "付款单管理")
public class PaymentOrderController implements PaymentOrderApis {

    @Autowired
    private PaymentOrderService paymentOrderService;

    @PostMapping("/add-omy-with-info")
    @Override
    public JsonVO<String> addOmyWithInfo(@Validated @RequestBody OmyWithInfoAddDTO addDto) {
        paymentOrderService.insertOmyWithInfo(addDto);
        return JsonVO.success("新增付款单成功");
    }


    @PutMapping("/modify-omy-all")
    @Override
    public JsonVO<String> modifyOmyAll(@Validated @RequestBody OmyAllDTO dto,String id) {
        paymentOrderService.updateOmyAll(dto,id);
        return JsonVO.success("修改付款单成功");
    }

    @GetMapping("query-all-with-bill")
    @Override
    public JsonVO<PageDTO<OmyWithBillDTO>> queryAllWithBill(@Validated  OmyQuery condition) {
        PageDTO<OmyWithBillDTO> result = paymentOrderService.listOmyWithBill(condition);
        return JsonVO.success(result);
    }

    @GetMapping("/query-by-id-with-info/{id}")
    @Override
    public JsonVO<OmyWithInfoDTO> queryByIdWithInfo(@PathVariable String id) {
        OmyWithInfoDTO result = paymentOrderService.getOmyWithInfoById(id);
        return JsonVO.success(result);
    }

    @DeleteMapping("/remove-omy")
    @Override
    public JsonVO<String> removeOmy(@RequestBody List<String> ids) {
        String result = paymentOrderService.removeOmy(ids);
        return JsonVO.success(result);
    }

    @PutMapping("/modify-examine-status")
    @Override
    public JsonVO<String> modifyExamineStatus(@RequestBody List<String> ids) {
        String result = paymentOrderService.updateExamineStatus(ids);
        return JsonVO.success(result);
    }
}
