package com.zeroone.star.finance.controller;

import com.zeroone.star.finance.entity.Otherincomeexportsimplereportview;
import com.zeroone.star.finance.service.IOtherincomeexportsimplereportviewService;
import com.zeroone.star.finance.service.impl.IceServiceImpl;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.otherincome.*;
import com.zeroone.star.project.j8.finance.OtherIncomeApis;
import com.zeroone.star.project.query.j8.finance.otherincome.OtherIncomeQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 其它收入单的Controller层
 * ---------------------------------
 * 功能模块：
 * 1. 获取收入单列表（支持条件查询 + 分页）
 * 2. 获取指定收入单详情
 * 3. 新增收入单
 * 4. 修改收入单
 * 5. 审核/反审核收入单（支持批量）
 * 6. 删除收入单（支持批量）
 * 7. 导入数据（Excel/CSV）
 * 8. 导出简表（基础字段）
 * 9. 导出详表（含明细字段）
 */
@RestController
@RequestMapping("/finance/other-income")
@Api(tags = "资金管理 - 其它收入单")
public class OtherIncomeController implements OtherIncomeApis {

    @Resource
    private IceServiceImpl incomeOrderService;
    /**
     * 1. 获取收入单列表（支持条件查询 + 分页）
     *
     * @param query 查询条件对象
     * @return 分页的收入单列表
     */
    @PostMapping("/list")
    @ApiOperation("获取其它收入单列表")
    public JsonVO<PageDTO<OtherIncomeDTO>> getIncomeList(@RequestBody OtherIncomeQuery query) {
        // TODO: 注入Service，并调用其方法实现查询逻辑（分页、条件查询）
        // 例如: return service.listIncomes(query);
        return JsonVO.success(incomeOrderService.listIncomeOrders(query));

    }

    /**
     * 2. 获取指定收入单详情
     *
     * @param id 收入单的唯一ID
     * @return 指定ID的收入单详细信息
     */
    @GetMapping("/{id}")
    @ApiOperation("获取收入单详情")
    public JsonVO<OtherIncomeDetailDTO> getDetailIncomeById(@PathVariable String id) {
        // TODO: 注入Service，并调用其方法实现根据ID查询详情的逻辑
        // 例如: return service.getIncomeDetail(id);
        OtherIncomeDetailDTO vo = incomeOrderService.getIncomeOrder(id);
        return JsonVO.success(vo);
    }

    /**
     * 3. 新增收入单
     *
     * @param dto 包含新增收入单所需数据的DTO对象
     * @return 新增记录的唯一ID
     */
    @PostMapping("/add")
    @ApiOperation("新增收入单")
    public JsonVO<String> addIncome(@Validated @RequestBody AddOtherIncomeDTO dto) {
        // TODO: 注入Service，并调用其方法实现新增逻辑，并返回新记录的ID
        // 例如: String newId = service.createIncome(dto);
        //       return JsonVO.success(newId);
        String id;
        try {
            id = incomeOrderService.addIncomeOrder(dto);
        }catch (IllegalArgumentException  e){
            return JsonVO.fail(e.getMessage());
        }
        return JsonVO.success(id);
    }


    /**
     * 4.修改收入单
     *
     * @param dto 包含新增收入单所需数据的DTO对象
     * @return 新增记录的唯一ID
     */
    @PostMapping("/revise")
    @ApiOperation("修改收入单")
    public JsonVO<String> addIncome(@RequestBody ReOtherIncomeDTO dto) {
        // TODO: 注入Service，并调用其方法实现新增逻辑，并返回新记录的ID
        // 例如: String newId = service.createIncome(dto);
        //       return JsonVO.success(newId);
        return null;
    }

    /**
     * 5.审核/反审核收入单（支持批量）
     *
     * @param ids 操作的id集合
     * @return 审核/反审核结果
     */
    @GetMapping("/examine")
    @ApiOperation(value = "审核或反审核")
    public JsonVO<OtherIncomeCheckOrUncheckDTO> examineOtherIncome(List<String> ids) {
        return null;
    }

    /**
     * 6.删除其他支出单（可批量）
     *
     * @param ids 删除其他支出单的ids
     * @return 删除是否成功
     */
    @DeleteMapping("/batch-delete")
    @ApiOperation("批量删除收入单")
    public JsonVO<String> deleteIncomeForm(@RequestBody @ApiParam(value = "删除的id列表", required = true, example = "[\"1\" , \"2\" ]") List<String> ids) {
        return null;
    }

    /**
     * 7.通过文件导入数据
     *
     * @param file 上传的Excel或CSV文件
     * @return JsonVO<OtherExpenseImportResultDTO> 上传文件的详情况
     */
    @PostMapping("/import")
    @ApiOperation("导入支出单数据(Excel/CSV)")
    public JsonVO<OtherIncomeImportResultDTO> importExpenseData(@RequestParam("file") MultipartFile file) {
        return null;
    }

    /**
     * 8.导出其他收入单简单报表Excel
     *
     * @return Excel文件流
     */
    @Resource
    private IOtherincomeexportsimplereportviewService iOtherincomeexportsimplereportviewService;

    //用于导出excel
    @Resource
    private EasyExcelComponent excel;


    @GetMapping("/export/simple")
    @ApiOperation(value = "导出其他收入单简单报表Excel")
    public ResponseEntity<byte[]> exportSimpleReportExcel() {

        try {
            // 查询所有数据
            List<Otherincomeexportsimplereportview> viewList = iOtherincomeexportsimplereportviewService.list();
            
            // 转换为DTO对象
            List<OtherIncomeExportSimpleReportDTO> dtoList = convertToDTO(viewList);
            
            // 定义输出流
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            
            // 使用EasyExcel的export方法导出到输出流
            excel.export("其他收入单简单报表", out, OtherIncomeExportSimpleReportDTO.class, dtoList);
            
            // 设置响应头
            HttpHeaders headers = new HttpHeaders();
            String filename = "其他收入单简单报表-" + java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) + ".xlsx";
            headers.setContentDispositionFormData("attachment", filename);
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            
            // 返回响应
            ResponseEntity<byte[]> response = new ResponseEntity<>(out.toByteArray(), headers, HttpStatus.OK);
            out.close();
            return response;
            
        } catch (Exception e) {
            // 处理异常
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * 9.导出其他收入单详细报表Excel
     *
     * @return Excel文件流
     */
    @GetMapping("/export/detail")
    @ApiOperation(value = "导出其他收入复杂报表Excel")
    public ResponseEntity<byte[]> exportDetailedReportExcel() {
        return null;
    }
    
    /**
     * 将视图对象转换为DTO对象
     * 
     * @param viewList 视图对象列表
     * @return DTO对象列表
     */
    private List<OtherIncomeExportSimpleReportDTO> convertToDTO(List<Otherincomeexportsimplereportview> viewList) {
        return viewList.stream().map(view -> {
            OtherIncomeExportSimpleReportDTO dto = new OtherIncomeExportSimpleReportDTO();
            dto.setFrame(view.getFrame());
            dto.setCustomer(view.getCustomer());
            dto.setTime(view.getTime());
            dto.setNumber(view.getNumber());
            dto.setTotal(view.getTotal());
            dto.setActual(view.getActual());
            dto.setMoney(view.getMoney());
            dto.setBillMoney(view.getBillMoney()); // 字段名现在匹配了
            dto.setAccount(view.getAccount());
            dto.setPeople(view.getPeople());
            dto.setExamine(view.getExamine()); // 现在都是Boolean类型，直接赋值
            dto.setNucleus(view.getNucleus()); // 现在都是Boolean类型，直接赋值
            dto.setUser(view.getUser());
            dto.setData(view.getData());
            return dto;
        }).collect(Collectors.toList());
    }
}
