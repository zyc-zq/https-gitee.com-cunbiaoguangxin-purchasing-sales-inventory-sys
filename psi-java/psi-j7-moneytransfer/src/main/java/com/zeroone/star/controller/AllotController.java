package com.zeroone.star.controller;

import cn.hutool.core.date.DateTime;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.j7.money.transfer.ExportAllotDTO;
import com.zeroone.star.project.dto.j7.money.transfer.ExportAllotDetailDTO;
import com.zeroone.star.project.dto.j7.money.transfer.ImportAllotDTO;
import com.zeroone.star.project.j7.money.transfer.AllotApis;
import com.zeroone.star.project.utils.j7.EasyExcelUtils;

import com.zeroone.star.project.vo.JsonVO;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.*;

/**
 * 类名：AllotController
 * 包名：com.zeroone.star.controller
 * 描述：
 * 作者：hh
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
@RestController
@RequestMapping("/allot")
@Api(tags = "转账单")
public class AllotController implements AllotApis {
    @Resource
    private EasyExcelUtils easyExcelUtils;

    @Resource
    private EasyExcelComponent excel;

    private List<ExportAllotDTO> allotDTOList;

    private List<ExportAllotDetailDTO> allotDetailDTOList;

    /**
     *
     * @param file excel表
     * @return
     */
    @PostMapping("/import")
    @ApiOperation(value = "导入转账报表")
    public JsonVO<Object> importAllot(@ApiParam(value = "上传的文件", required = true) @RequestPart("file") MultipartFile  file) {
        // 从资源目录读取Excel文件
        if (file.isEmpty()) {
            return JsonVO.fail("请选择文件");
        }
        InputStream inputStream = null;
        try {
            inputStream=file.getInputStream();
        }catch (Exception e){
            return JsonVO.fail("请选择文件");
        }

        if (inputStream != null) {
            try {
                // 获取Excel读取器
                ExcelReader reader = ExcelUtil.getReader(inputStream);
                List<List<Object>> mapData = reader.read(2,5000);
                for (int i = 0; i < reader.getRowCount()-1; i++) {
                    try {
                        ImportAllotDTO importAllotDTO = easyExcelUtils.excelToBean(mapData.get(i), ImportAllotDTO.class, i);
                        System.out.println(importAllotDTO);
                    }catch (Exception e){
                        System.out.println(e.getMessage());
                        break;
                    }
                }
                reader.close();
            } catch (Exception e) {
                System.err.println("读取Excel文件时发生错误: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            System.err.println("未找到Excel文件: excel/import_template.xlsx");
        }
        return JsonVO.success("导入成功");
    }


    @PostConstruct
    public void init() {
        // 构造第一个转账单数据
        ExportAllotDTO dto1 = ExportAllotDTO.builder()
                .frameName("财务部")
                .time(new Date())
                .number("ZC20251018001")
                .total(new BigDecimal("5000.00"))
                .peopleName("张三")
                .examine(1)
                .userName("李四")
                .data("差旅费报销")
                .sumMoney(new BigDecimal("16000.00")) // 总合计金额
                .count(3) // 总数
                .build();

        // 构造第二个转账单数据
        ExportAllotDTO dto2 = ExportAllotDTO.builder()
                .frameName("人事部")
                .time(new Date())
                .number("ZC20251018002")
                .total(new BigDecimal("3000.00"))
                .peopleName("王五")
                .examine(0)
                .userName("赵六")
                .data("办公用品采购")
                .sumMoney(new BigDecimal("16000.00")) // 总合计金额
                .count(3) // 总数
                .build();

        // 构造第三个转账单数据
        ExportAllotDTO dto3 = ExportAllotDTO.builder()
                .frameName("市场部")
                .time(new Date())
                .number("ZC20251018003")
                .total(new BigDecimal("8000.00"))
                .peopleName("孙七")
                .examine(1)
                .userName("周八")
                .data("客户接待费用")
                .sumMoney(new BigDecimal("16000.00")) // 总合计金额
                .count(3) // 总数
                .build();

        allotDTOList = Arrays.asList(dto1, dto2, dto3);
// 测试数据1
        ExportAllotDetailDTO dto4 = ExportAllotDetailDTO.builder()
                .time(new Date())
                .number("ZC20251018001")
                .outName("工商银行账户")
                .inName("建设银行账户")
                .money(new BigDecimal("5000.00"))
                .settle("JS20251018001")
                .data("差旅费报销")
                .total(new BigDecimal("5000.00"))
                .peopleName("张三")
                .remark("北京出差费用")
                .build();

// 测试数据2
        ExportAllotDetailDTO dto5 = ExportAllotDetailDTO.builder()
                .time(new Date())
                .number("ZC20251018002")
                .outName("农业银行账户")
                .inName("招商银行账户")
                .money(new BigDecimal("3000.00"))
                .settle("JS20251018002")
                .data("办公用品采购")
                .total(new BigDecimal("3000.00"))
                .peopleName("王五")
                .remark("打印机及耗材购买")
                .build();

// 测试数据3
        ExportAllotDetailDTO dto6 = ExportAllotDetailDTO.builder()
                .time(new Date())
                .number("ZC20251018003")
                .outName("中国银行账户")
                .inName("交通银行账户")
                .money(new BigDecimal("8000.00"))
                .settle("JS20251018003")
                .data("客户接待费用")
                .total(new BigDecimal("8000.00"))
                .peopleName("孙七")
                .remark("重要客户商务宴请")
                .build();
        allotDetailDTOList = Arrays.asList(dto4, dto5, dto6);
    }
    /**
     *
     * @param ids
     * @return
     */
    @GetMapping("/export/detail")
    @ApiOperation(value = "导出转账单详情报表")
    public ResponseEntity<byte[]> exportAllotDetail( @ApiParam(value = "转账单ID列表", required = true, example = "1,2,3")@RequestParam List<Integer> ids) {
        // 定义输出流
        HttpHeaders headers;
        ResponseEntity<byte[]> res;


        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            // 生成Excel
            excel.export("转账单信息", out, ExportAllotDetailDTO.class,allotDetailDTOList);
            // 响应给前端
            headers= new HttpHeaders();
            String filename = "detail-" + DateTime.now().toString("yyyyMMddHHmmssS") + ".xlsx";
            headers.setContentDispositionFormData("attachment", filename);
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            res= new ResponseEntity<>(out.toByteArray(), headers, HttpStatus.CREATED);
            out.close();
        }catch (IOException e){
            return new ResponseEntity<>("导出失败".getBytes(),HttpStatus.BAD_REQUEST);
        }

        return res;
    }

    /**
     * 导出简略转账单
     * @param ids
     * @return
     */
    @GetMapping("/export")
    @ApiOperation(value = "导出简略转账单报表")
    public ResponseEntity<byte[]> exportAllot(@ApiParam(value = "转账单ID列表", required = true, example = "1,2,3")@RequestParam List<Integer> ids) {
        // 定义输出流
        HttpHeaders headers;
        ResponseEntity<byte[]> res;
        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            // 生成Excel
            excel.export("转账单信息", out, ExportAllotDTO.class,allotDTOList);
            // 响应给前端
            headers= new HttpHeaders();
            String filename = "brief-" + DateTime.now().toString("yyyyMMddHHmmssS") + ".xlsx";
            headers.setContentDispositionFormData("attachment", filename);
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            res= new ResponseEntity<>(out.toByteArray(), headers, HttpStatus.CREATED);
            out.close();
        }catch (IOException e){
            return new ResponseEntity<>("导出失败".getBytes(),HttpStatus.BAD_REQUEST);
        }
        return res;
    }

}
