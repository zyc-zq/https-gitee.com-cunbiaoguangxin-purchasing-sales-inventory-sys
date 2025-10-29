package com.zeroone.star.reportmanagement.controller.fundreport;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.fundreport.CustomerStatementMainDTO;
import com.zeroone.star.project.j5.fundreport.CustomerStatementApi;
import com.zeroone.star.project.query.j5.fundreport.CustomerStatementQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.reportmanagement.service.CustomerStatementService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 客户对账单控制器
 *
 * @author toexpl
 * @since 2025/10/21
 */

@RestController
@RequestMapping("/j5-reportmanagement/customer-statement")
@Api(tags = "客户对账单")
public class CustomerStatementController implements CustomerStatementApi {

    @Autowired
    CustomerStatementService customerStatementService;
    @Resource
    EasyExcelComponent easyExcelComponent;

    /**
     * 客户对账单信息查询
     * @param query
     * @return
     */
    @Override
    @ApiOperation(value = "客户对账单信息查询")
    @GetMapping
    public JsonVO<PageDTO<CustomerStatementMainDTO>> customerStatementQueryBy(CustomerStatementQuery query) {

//        必须严格对前端数据进行校验
//        int nameLength=query.getName().length();
//        if(nameLength<1||nameLength>100){
//            return JsonVO.<PageDTO<CustomerStatementMainDTO>>fail("客户名字长度不可大于100");
//        }
//        if(query.getName().contains("'")||query.getName().contains("\"")){
//            return JsonVO.fail("客户名称含有非法字符");
//        }
//
//        LocalDateTime now=LocalDateTime.now();
//        if(query.getBeginTime().isAfter(now)){
//            return JsonVO.fail("开始时间不可晚于当前时间");
//        }
//
//        if(query.getEndTime().isAfter(now)){
//            return JsonVO.fail("结束时间不可晚于当前时间");
//        }
//
//        if(query.getBeginTime().isAfter(query.getEndTime())){
//            return JsonVO.fail("开始时间不可晚于结束时间")
//        }

//        目前先将理想化情况都写出


        Page<CustomerStatementMainDTO> page = customerStatementService.listCustomerStatement(query);

        PageDTO<CustomerStatementMainDTO> pageDTO=PageDTO.create(page);

        return JsonVO.success(pageDTO);

    }

    /**
     * 客户对账单导出
     * @param query
     * @return
     */
    @SneakyThrows
    @Override
    @GetMapping(value = "/export",produces = "application/octet-stream")
    @ApiOperation(value = "客户对账单导出Excel")
    public ResponseEntity<byte[]> customerStatementExport(CustomerStatementQuery query) {

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        List<CustomerStatementMainDTO> list = customerStatementService.exportCustomerStatement(query);

        easyExcelComponent.export("客户对账单",outputStream, CustomerStatementMainDTO.class,list);

        HttpHeaders headers = new HttpHeaders();
        String filename = URLEncoder.encode("cus-"+LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"))+".xlsx",
                StandardCharsets.UTF_8.name());
        headers.setContentDispositionFormData("attachment",filename);
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);

        return new ResponseEntity<>(outputStream.toByteArray(),headers, HttpStatus.OK);
    }
}
