package com.zeroone.star.finance.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zeroone.star.finance.entity.Ice;
import com.zeroone.star.finance.entity.Otherincomeexportsimplereportview;
import com.zeroone.star.finance.entity.Otherincomeexportdetailreportview;
import com.zeroone.star.finance.service.IIceService;
import com.zeroone.star.finance.service.IOtherincomeexportsimplereportviewService;
import com.zeroone.star.finance.service.IOtherincomeexportdetailreportviewService;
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
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Map;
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
@RequestMapping("/finance/otherincome")
@Api(tags = "资金管理 - 其它收入单")
public class OtherIncomeController implements OtherIncomeApis {

    private static final Logger log = LoggerFactory.getLogger(OtherIncomeController.class);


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
        return null;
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
        return null;
    }

    /**
     * 3. 新增收入单
     *
     * @param dto 包含新增收入单所需数据的DTO对象
     * @return 新增记录的唯一ID
     */
    @PostMapping("/add")
    @ApiOperation("新增收入单")
    public JsonVO<String> addIncome(@RequestBody AddOtherIncomeDTO dto) {
        // TODO: 注入Service，并调用其方法实现新增逻辑，并返回新记录的ID
        // 例如: String newId = service.createIncome(dto);
        //       return JsonVO.success(newId);
        return null;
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
     * @param examine 审核状态（0:未审核|1:已审核）
     * @return 审核/反审核结果
     */
    /**
     * ice表服务
     */
    @Resource
    private IIceService iceService;

    @PostMapping("/examine")
    @ApiOperation(value = "审核或反审核")
    public JsonVO<OtherIncomeCheckOrUncheckDTO> examineOtherIncome(
            @RequestBody 
            @ApiParam(value = "审核/反审核请求参数，格式: {\"ids\": [\"id1\", \"id2\"], \"examine\": 0或1}", required = true)
            Map<String, Object> requestParams) {
        try {
            // 从请求参数中获取ids和examine
            Object idsObj = requestParams.get("ids");
            Object examineObj = requestParams.get("examine");
            
            // 参数校验
            if (idsObj == null || examineObj == null) {
                log.warn("examineOtherIncome: 参数不完整, ids={}, examine={}", idsObj, examineObj);
                return JsonVO.fail(null);
            }
            
            // 转换ids列表
            List<String> ids;
            if (idsObj instanceof List) {
                @SuppressWarnings("unchecked")
                List<Object> idList = (List<Object>) idsObj;
                ids = idList.stream()
                    .filter(id -> id != null)
                    .map(Object::toString)
                    .collect(Collectors.toList());
            } else if (idsObj instanceof String) {
                ids = Arrays.asList(idsObj.toString());
            } else {
                log.warn("examineOtherIncome: ids参数格式错误, ids={}", idsObj);
                return JsonVO.fail(null);
            }
            
            if (ids.isEmpty()) {
                log.warn("examineOtherIncome: ids列表为空");
                return JsonVO.fail(null);
            }
            
            // 转换examine值
            Integer examineInt;
            if (examineObj instanceof Integer) {
                examineInt = (Integer) examineObj;
            } else if (examineObj instanceof Boolean) {
                examineInt = (Boolean) examineObj ? 1 : 0;
            } else if (examineObj instanceof String) {
                examineInt = Integer.parseInt(examineObj.toString());
            } else {
                log.warn("examineOtherIncome: examine参数格式错误, examine={}", examineObj);
                return JsonVO.fail(null);
            }
            
            // 确保examine值只能是0或1
            if (examineInt != 0 && examineInt != 1) {
                log.warn("examineOtherIncome: examine值无效, examine={}", examineInt);
                return JsonVO.fail(null);
            }
            
            // 转换为Boolean类型（Ice实体中examine是Boolean类型）
            Boolean examineValue = examineInt == 1;
            
            log.info("examineOtherIncome: 开始批量更新审核状态, ids={}, examine={}", ids, examineValue);
            
            // 查询所有需要更新的记录
            List<Ice> iceList = iceService.listByIds(ids);
            
            if (iceList == null || iceList.isEmpty()) {
                log.warn("examineOtherIncome: 未找到对应的记录, ids={}", ids);
                return JsonVO.fail(null);
            }
            
            if (iceList.size() != ids.size()) {
                log.warn("examineOtherIncome: 部分记录未找到, 请求ids={}, 找到记录数={}", ids.size(), iceList.size());
            }
            
            // 批量更新examine状态
            for (Ice ice : iceList) {
                ice.setExamine(examineValue);
            }
            
            // 执行批量更新
            boolean updateResult = iceService.updateBatchById(iceList);
            
            if (updateResult) {
                log.info("examineOtherIncome: 批量更新成功, 更新记录数={}", iceList.size());
                
                // 构建返回DTO（返回第一个更新的记录信息作为示例）
                OtherIncomeCheckOrUncheckDTO resultDTO = new OtherIncomeCheckOrUncheckDTO();
                // Ice的id是String类型，DTO的id也是String类型，直接赋值
                resultDTO.setId(iceList.get(0).getId());
                resultDTO.setExamine(examineInt);
                
                return JsonVO.success(resultDTO);
            } else {
                log.error("examineOtherIncome: 批量更新失败");
                return JsonVO.fail(null);
            }
            
        } catch (Exception e) {
            log.error("examineOtherIncome: 更新审核状态时发生异常", e);
            return JsonVO.fail(null);
        }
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




    @PostMapping("/export/simple")
    @ApiOperation(value = "导出其他收入单简单报表Excel")
    public ResponseEntity<byte[]> exportSimpleReportExcel(@RequestBody Map<String, Object> body, HttpServletRequest request) {

        try {
            String contentType = request.getContentType();
            String auth = request.getHeader("Authorization");
            log.info("export/simple Content-Type={} AuthPresent={} BodyKeys={}", contentType, auth != null, body != null ? body.keySet() : null);
            
            // 支持单个或批量number
            List<String> numbers = new java.util.ArrayList<>();
            Object numberObj = body == null ? null : body.get("number");
            
            if (numberObj == null) {
                // 也支持numbers数组格式
                Object numbersObj = body != null ? body.get("numbers") : null;
                if (numbersObj instanceof List) {
                    @SuppressWarnings("unchecked")
                    List<Object> numberList = (List<Object>) numbersObj;
                    for (Object n : numberList) {
                        if (n != null) {
                            numbers.add(n.toString().trim());
                        }
                    }
                }
            } else if (numberObj instanceof List) {
                // 单个number字段但值是数组
                @SuppressWarnings("unchecked")
                List<Object> numberList = (List<Object>) numberObj;
                for (Object n : numberList) {
                    if (n != null) {
                        numbers.add(n.toString().trim());
                    }
                }
            } else {
                // 单个number字符串
                String numberStr = numberObj.toString().trim();
                if (!numberStr.isEmpty()) {
                    numbers.add(numberStr);
                }
            }
            
            if (numbers.isEmpty()) {
                log.warn("export/simple: 没有提供有效的单据编号");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
            }
            
            log.info("export/simple numbers={} count={}", numbers, numbers.size());
            
            // 根据单据编号列表查询数据（支持批量）
            List<Otherincomeexportsimplereportview> viewList;
            if (numbers.size() == 1) {
                // 单个查询
                Otherincomeexportsimplereportview view = iOtherincomeexportsimplereportviewService.getOne(
                    new QueryWrapper<Otherincomeexportsimplereportview>()
                        .eq("number", numbers.get(0))
                );
                viewList = view != null ? Arrays.asList(view) : new java.util.ArrayList<>();
            } else {
                // 批量查询
                viewList = iOtherincomeexportsimplereportviewService.list(
                    new QueryWrapper<Otherincomeexportsimplereportview>()
                        .in("number", numbers)
                );
            }
            
            // 如果查询结果为空，返回404错误
            if (viewList == null || viewList.isEmpty()) {
                log.warn("export/simple: 未找到对应的单据数据 numbers={}", numbers);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }
            
            log.info("export/simple: 查询到{}条数据", viewList.size());
            
            // 转换为DTO对象
            List<OtherIncomeExportSimpleReportDTO> dtoList = convertToDTO(viewList);
            
            // 定义输出流
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            
            // 使用EasyExcel的export方法导出到输出流
            excel.export("其他收入单简单报表", out, OtherIncomeExportSimpleReportDTO.class, dtoList);
            
            // 设置响应头
            HttpHeaders headers = new HttpHeaders();
            // 生成文件名：单个时包含编号，批量时显示数量
            String filename;
            if (numbers.size() == 1) {
                filename = "其他收入单简单报表-" + numbers.get(0) + "-" + java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) + ".xlsx";
            } else {
                filename = "其他收入单简单报表-批量(" + numbers.size() + "条)-" + java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) + ".xlsx";
            }
            // 使用UTF-8编码处理中文文件名，兼容不同浏览器（RFC 5987格式）
            try {
                String encodedFilename = java.net.URLEncoder.encode(filename, "UTF-8").replaceAll("\\+", "%20");
                String contentDisposition = String.format("attachment; filename=\"%s\"; filename*=UTF-8''%s", 
                    encodedFilename, encodedFilename);
                headers.set("Content-Disposition", contentDisposition);
            } catch (java.io.UnsupportedEncodingException e) {
                // 如果编码失败，使用原始文件名
                headers.setContentDispositionFormData("attachment", filename);
            }
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            
            // 返回响应
            ResponseEntity<byte[]> response = new ResponseEntity<>(out.toByteArray(), headers, HttpStatus.OK);
            out.close();
            return response;
            
        } catch (Exception e) {
            // 处理异常
            log.error("export/simple failed", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * 9.导出其他收入单详细报表Excel
     *
     * @param body 请求体，包含numbers数组，例如：{"numbers": ["ICE20251020001", "ICE20251020002"]}
     * @param request HTTP请求对象
     * @return Excel文件流
     */
    @Resource
    private IOtherincomeexportdetailreportviewService iOtherincomeexportdetailreportviewService;

    @PostMapping("/export/detail")
    @ApiOperation(value = "导出其他收入单详细报表Excel")
    public ResponseEntity<byte[]> exportDetailedReportExcel(@RequestBody Map<String, Object> body, HttpServletRequest request) {

        try {
            String contentType = request.getContentType();
            String auth = request.getHeader("Authorization");
            log.info("export/detail Content-Type={} AuthPresent={} BodyKeys={}", contentType, auth != null, body != null ? body.keySet() : null);
            
            // 支持单个或批量number
            List<String> numbers = new java.util.ArrayList<>();
            Object numberObj = body == null ? null : body.get("number");
            
            if (numberObj == null) {
                // 也支持numbers数组格式
                Object numbersObj = body != null ? body.get("numbers") : null;
                if (numbersObj instanceof List) {
                    @SuppressWarnings("unchecked")
                    List<Object> numberList = (List<Object>) numbersObj;
                    for (Object n : numberList) {
                        if (n != null) {
                            numbers.add(n.toString().trim());
                        }
                    }
                }
            } else if (numberObj instanceof List) {
                // 单个number字段但值是数组
                @SuppressWarnings("unchecked")
                List<Object> numberList = (List<Object>) numberObj;
                for (Object n : numberList) {
                    if (n != null) {
                        numbers.add(n.toString().trim());
                    }
                }
            } else {
                // 单个number字符串
                String numberStr = numberObj.toString().trim();
                if (!numberStr.isEmpty()) {
                    numbers.add(numberStr);
                }
            }
            
            if (numbers.isEmpty()) {
                log.warn("export/detail: 没有提供有效的单据编号");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
            }
            
            log.info("export/detail numbers={} count={}", numbers, numbers.size());
            
            // 根据单据编号列表查询数据（支持批量）
            List<Otherincomeexportdetailreportview> viewList;
            if (numbers.size() == 1) {
                // 单个查询
                Otherincomeexportdetailreportview view = iOtherincomeexportdetailreportviewService.getOne(
                    new QueryWrapper<Otherincomeexportdetailreportview>()
                        .eq("number", numbers.get(0))
                );
                viewList = view != null ? Arrays.asList(view) : new java.util.ArrayList<>();
            } else {
                // 批量查询
                viewList = iOtherincomeexportdetailreportviewService.list(
                    new QueryWrapper<Otherincomeexportdetailreportview>()
                        .in("number", numbers)
                );
            }
            
            // 如果查询结果为空，返回404错误
            if (viewList == null || viewList.isEmpty()) {
                log.warn("export/detail: 未找到对应的单据数据 numbers={}", numbers);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }
            
            log.info("export/detail: 查询到{}条数据", viewList.size());
            
            // 转换为DTO对象
            List<OtherIncomeExportDetailedReportDTO> dtoList = convertToDetailDTO(viewList);
            
            // 定义输出流
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            
            // 使用EasyExcel的export方法导出到输出流
            excel.export("其他收入单详细报表", out, OtherIncomeExportDetailedReportDTO.class, dtoList);
            
            // 设置响应头
            HttpHeaders headers = new HttpHeaders();
            // 生成文件名：单个时包含编号，批量时显示数量
            String filename;
            if (numbers.size() == 1) {
                filename = "其他收入单详细报表-" + numbers.get(0) + "-" + java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) + ".xlsx";
            } else {
                filename = "其他收入单详细报表-批量(" + numbers.size() + "条)-" + java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) + ".xlsx";
            }
            // 使用UTF-8编码处理中文文件名，兼容不同浏览器（RFC 5987格式）
            try {
                String encodedFilename = java.net.URLEncoder.encode(filename, "UTF-8").replaceAll("\\+", "%20");
                String contentDisposition = String.format("attachment; filename=\"%s\"; filename*=UTF-8''%s", 
                    encodedFilename, encodedFilename);
                headers.set("Content-Disposition", contentDisposition);
            } catch (java.io.UnsupportedEncodingException e) {
                // 如果编码失败，使用原始文件名
                headers.setContentDispositionFormData("attachment", filename);
            }
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            
            // 返回响应
            ResponseEntity<byte[]> response = new ResponseEntity<>(out.toByteArray(), headers, HttpStatus.OK);
            out.close();
            return response;
            
        } catch (Exception e) {
            // 处理异常
            log.error("export/detail failed", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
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

    /**
     * 将详细报表视图对象转换为DTO对象
     * 
     * @param viewList 详细报表视图对象列表
     * @return DTO对象列表
     */
    private List<OtherIncomeExportDetailedReportDTO> convertToDetailDTO(List<Otherincomeexportdetailreportview> viewList) {
        return viewList.stream().map(view -> {
            OtherIncomeExportDetailedReportDTO dto = new OtherIncomeExportDetailedReportDTO();
            dto.setCustomer(view.getCustomer());
            dto.setTime(view.getTime());
            dto.setNumber(view.getNumber());
            // 注意：实体类中没有 iet 字段（收入类别），如果视图中没有该字段，设置为null
            // 如果需要从其他数据源获取，可以在这里添加相应的逻辑
            dto.setIet(null);
            dto.setMoney(view.getMoney());
            dto.setData(view.getData());
            dto.setTotal(view.getTotal());
            dto.setAccount(view.getAccount());
            // DTO中的字段名是 bill_money，但实体类中是 billMoney
            dto.setBill_money(view.getBillMoney());
            dto.setPeople(view.getPeople());
            return dto;
        }).collect(Collectors.toList());
    }

}
