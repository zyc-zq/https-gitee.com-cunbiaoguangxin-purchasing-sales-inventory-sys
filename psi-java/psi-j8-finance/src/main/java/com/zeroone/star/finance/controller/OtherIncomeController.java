package com.zeroone.star.finance.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zeroone.star.finance.entity.Ice;
import com.zeroone.star.finance.entity.Otherincomeexportdetailreportview;
import com.zeroone.star.finance.entity.Otherincomeexportsimplereportview;
import com.zeroone.star.finance.service.IIceService;
import com.zeroone.star.finance.service.IOtherincomeexportdetailreportviewService;
import com.zeroone.star.finance.service.IOtherincomeexportsimplereportviewService;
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
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import java.util.stream.Collectors;
import java.math.BigDecimal;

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


    //用于导出excel
    @Resource
    private EasyExcelComponent excel;

    @Resource
    private IOtherincomeexportsimplereportviewService iOtherincomeexportsimplereportviewService;

    @Resource
    private IOtherincomeexportdetailreportviewService iOtherincomeexportdetailreportviewService;

    @PostMapping("/export/simple")
    @ApiOperation(value = "导出其他收入单简单报表Excel")
    public ResponseEntity<byte[]> exportSimpleReportExcel(@RequestBody Map<String, Object> body) {
        try {
            log.info("export/simple: 开始导出简单报表, body keys={}", body != null ? body.keySet() : null);
            
            // 解析请求参数中的iceIds
            List<String> iceIds = parseIdList(body, "iceIds");
            
            // 参数校验
            if (iceIds.isEmpty()) {
                log.warn("export/simple: 未提供有效的iceIds");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
            }
            
            log.info("export/simple: iceIds={} count={}", iceIds, iceIds.size());
            
            // 构建查询条件：根据id字段查询
            QueryWrapper<Otherincomeexportsimplereportview> queryWrapper = new QueryWrapper<>();
            queryWrapper.in("id", iceIds);
            
            // 执行查询
            List<Otherincomeexportsimplereportview> viewList = iOtherincomeexportsimplereportviewService.list(queryWrapper);
            
            // 如果查询结果为空，返回404错误
            if (viewList == null || viewList.isEmpty()) {
                log.warn("export/simple: 未找到对应的单据数据, iceIds={}", iceIds);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }
            
            log.info("export/simple: 查询到{}条原始数据", viewList.size());
            
            // 按id分组，并对bill_money进行求和
            // 使用Java Stream进行分组聚合
            Map<String, List<Otherincomeexportsimplereportview>> groupedByIceId = viewList.stream()
                .collect(Collectors.groupingBy(Otherincomeexportsimplereportview::getId));
            
            log.info("export/simple: 分组后共{}个不同的iceId", groupedByIceId.size());
            
            // 对每个分组进行聚合：bill_money求和，其他字段取第一行
            List<Otherincomeexportsimplereportview> aggregatedList = new ArrayList<>();
            for (Map.Entry<String, List<Otherincomeexportsimplereportview>> entry : groupedByIceId.entrySet()) {
                List<Otherincomeexportsimplereportview> groupList = entry.getValue();
                if (groupList.isEmpty()) {
                    continue;
                }
                
                // 取第一行作为基础数据（其他字段都一样，取任意一行即可）
                Otherincomeexportsimplereportview first = groupList.get(0);
                
                // 创建聚合后的对象
                Otherincomeexportsimplereportview aggregated = new Otherincomeexportsimplereportview();
                aggregated.setId(first.getId());
                aggregated.setFrame(first.getFrame());
                aggregated.setCustomer(first.getCustomer());
                aggregated.setTime(first.getTime());
                aggregated.setNumber(first.getNumber());
                aggregated.setTotal(first.getTotal());
                aggregated.setActual(first.getActual());
                aggregated.setMoney(first.getMoney());
                aggregated.setAccount(first.getAccount());
                aggregated.setPeople(first.getPeople());
                aggregated.setData(first.getData());
                aggregated.setExamine(first.getExamine());
                aggregated.setNucleus(first.getNucleus());
                aggregated.setUser(first.getUser());
                aggregated.setBillId(first.getBillId());
                
                // 对bill_money进行求和
                BigDecimal sumBillMoney = groupList.stream()
                    .map(view -> view.getBillMoney() != null ? view.getBillMoney() : BigDecimal.ZERO)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
                aggregated.setBillMoney(sumBillMoney);
                
                aggregatedList.add(aggregated);
                
                log.debug("export/simple: iceId={}, 原始{}条记录, bill_money求和={}", 
                    entry.getKey(), groupList.size(), sumBillMoney);
            }
            
            log.info("export/simple: 聚合后共{}条数据", aggregatedList.size());
            
            // 转换为DTO对象
            List<OtherIncomeExportSimpleReportDTO> dtoList = convertToSimpleDTO(aggregatedList);
            
            // 计算汇总数据：总数、总单据金额、总实际金额、总单据收款、总核销金额
            int totalCount = dtoList.size();
            BigDecimal sumTotal = dtoList.stream()
                .map(dto -> dto.getTotal() != null ? dto.getTotal() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal sumActual = dtoList.stream()
                .map(dto -> dto.getActual() != null ? dto.getActual() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal sumMoney = dtoList.stream()
                .map(dto -> dto.getMoney() != null ? dto.getMoney() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal sumBillMoney = dtoList.stream()
                .map(dto -> dto.getBillMoney() != null ? dto.getBillMoney() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
            
            // 创建汇总行（添加到列表末尾）
            // 汇总信息连续显示在每一列中，不留空列
            OtherIncomeExportSimpleReportDTO summaryRow = new OtherIncomeExportSimpleReportDTO();
            summaryRow.setFrame("合计");  // 所属组织列
            summaryRow.setCustomer("总数：" + totalCount);  // 客户列
            summaryRow.setTime(null);  // 单据时间列留空
            summaryRow.setNumber(null);  // 单据编号列留空
            summaryRow.setTotal(sumTotal);  // 单据金额列
            summaryRow.setActual(sumActual);  // 实际金额列
            summaryRow.setMoney(sumMoney);  // 单据收款列
            summaryRow.setBillMoney(sumBillMoney);  // 核销金额列
            summaryRow.setAccount(null);  // 结算账户列留空
            summaryRow.setPeople(null);  // 关联人员列留空
            summaryRow.setExamine(null);  // 审核状态列留空
            summaryRow.setNucleus(null);  // 核销状态列留空
            summaryRow.setUser(null);  // 制单人列留空
            summaryRow.setData(null);  // 备注信息列留空
            
            // 将汇总行添加到列表末尾
            dtoList.add(summaryRow);
            
            log.info("export/simple: 汇总数据 - 总数: {}, 总单据金额: {}, 总实际金额: {}, 总单据收款: {}, 总核销金额: {}", 
                totalCount, sumTotal, sumActual, sumMoney, sumBillMoney);
            
            // 定义输出流
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            
            // 使用EasyExcel的export方法导出到输出流
            excel.export("其他收入单简单报表", out, OtherIncomeExportSimpleReportDTO.class, dtoList);
            
            // 设置响应头
            HttpHeaders headers = new HttpHeaders();
            // 生成文件名：包含数量和时间戳
            String filename = "其他收入单简单报表-批量(" + aggregatedList.size() + "条)-" 
                + java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) + ".xlsx";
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
     * @param body 请求体，包含iceIds数组，例如：{"iceIds": ["ice001", "ice002"]}
     * @param request HTTP请求对象
     * @return ZIP文件流（包含多个Excel文件）
     */
    @PostMapping("/export/detail")
    @ApiOperation(value = "导出其他收入单详细报表Excel（ZIP格式）")
    public ResponseEntity<byte[]> exportDetailedReportExcel(@RequestBody Map<String, Object> body, HttpServletRequest request) {
        try {
            log.info("export/detail: 开始导出详细报表, body keys={}", body != null ? body.keySet() : null);
            
            // 解析请求参数中的iceIds
            List<String> iceIds = parseIdList(body, "iceIds");
            
            // 参数校验
            if (iceIds.isEmpty()) {
                log.warn("export/detail: 未提供有效的iceIds");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
            }
            
            log.info("export/detail: iceIds={} count={}", iceIds, iceIds.size());
            
            // 构建查询条件：根据ice_id字段查询
            QueryWrapper<Otherincomeexportdetailreportview> queryWrapper = new QueryWrapper<>();
            queryWrapper.in("ice_id", iceIds);
            
            // 执行查询
            List<Otherincomeexportdetailreportview> viewList = iOtherincomeexportdetailreportviewService.list(queryWrapper);
            
            // 如果查询结果为空，返回404错误
            if (viewList == null || viewList.isEmpty()) {
                log.warn("export/detail: 未找到对应的单据数据, iceIds={}", iceIds);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }
            
            log.info("export/detail: 查询到{}条原始数据", viewList.size());
            
            // 按iceId分组，并对bill_money和money进行求和
            Map<String, List<Otherincomeexportdetailreportview>> groupedByIceId = viewList.stream()
                .collect(Collectors.groupingBy(Otherincomeexportdetailreportview::getIceId));
            
            log.info("export/detail: 分组后共{}个不同的iceId", groupedByIceId.size());
            
            // 创建ZIP输出流
            ByteArrayOutputStream zipOut = new ByteArrayOutputStream();
            ZipOutputStream zos = new ZipOutputStream(zipOut);
            
            // 遍历每个iceId分组，生成对应的Excel文件
            int fileIndex = 1;
            for (Map.Entry<String, List<Otherincomeexportdetailreportview>> entry : groupedByIceId.entrySet()) {
                String iceId = entry.getKey();
                List<Otherincomeexportdetailreportview> groupList = entry.getValue();
                
                if (groupList.isEmpty()) {
                    continue;
                }
                
                log.info("export/detail: 处理iceId={}, 原始{}条记录", iceId, groupList.size());
                
                // 对每个分组进行聚合：bill_money和money求和，其他字段取第一行
                List<Otherincomeexportdetailreportview> aggregatedList = new ArrayList<>();
                Otherincomeexportdetailreportview first = groupList.get(0);
                
                // 创建聚合后的对象
                Otherincomeexportdetailreportview aggregated = new Otherincomeexportdetailreportview();
                aggregated.setIceId(first.getIceId());
                aggregated.setCustomer(first.getCustomer());
                aggregated.setTime(first.getTime());
                aggregated.setNumber(first.getNumber());
                aggregated.setData(first.getData());
                aggregated.setTotal(first.getTotal());
                aggregated.setAccount(first.getAccount());
                aggregated.setPeople(first.getPeople());
                aggregated.setIceInfoId(first.getIceInfoId());
                aggregated.setIceBillId(first.getIceBillId());
                
                // 对money和bill_money进行求和
                BigDecimal sumMoney = groupList.stream()
                    .map(view -> view.getMoney() != null ? view.getMoney() : BigDecimal.ZERO)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
                aggregated.setMoney(sumMoney);
                
                BigDecimal sumBillMoney = groupList.stream()
                    .map(view -> view.getBillMoney() != null ? view.getBillMoney() : BigDecimal.ZERO)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
                aggregated.setBillMoney(sumBillMoney);
                
                aggregatedList.add(aggregated);
                
                log.debug("export/detail: iceId={}, money求和={}, bill_money求和={}", 
                    iceId, sumMoney, sumBillMoney);
                
                // 转换为DTO对象
                List<OtherIncomeExportDetailedReportDTO> dtoList = convertToDetailDTO(aggregatedList);
                
                // 生成Excel文件到内存
                ByteArrayOutputStream excelOut = new ByteArrayOutputStream();
                excel.export("其他收入单详细报表", excelOut, OtherIncomeExportDetailedReportDTO.class, dtoList);
                
                // 生成Excel文件名
                String excelFileName = String.format("其他收入单详细报表-%s-%s.xlsx", 
                    iceId,
                    java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMddHHmmss")));
                
                // 将Excel文件添加到ZIP中
                ZipEntry zipEntry = new ZipEntry(excelFileName);
                zos.putNextEntry(zipEntry);
                zos.write(excelOut.toByteArray());
                zos.closeEntry();
                excelOut.close();
                
                fileIndex++;
            }
            
            // 关闭ZIP输出流
            zos.close();
            
            log.info("export/detail: 成功生成ZIP文件，包含{}个Excel文件", groupedByIceId.size());
            
            // 设置响应头
            HttpHeaders headers = new HttpHeaders();
            String filename = "其他收入单详细报表-批量(" + groupedByIceId.size() + "组)-" 
                + java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) + ".zip";
            
            // 使用UTF-8编码处理中文文件名
            try {
                String encodedFilename = java.net.URLEncoder.encode(filename, "UTF-8").replaceAll("\\+", "%20");
                String contentDisposition = String.format("attachment; filename=\"%s\"; filename*=UTF-8''%s", 
                    encodedFilename, encodedFilename);
                headers.set("Content-Disposition", contentDisposition);
            } catch (java.io.UnsupportedEncodingException e) {
                headers.setContentDispositionFormData("attachment", filename);
            }
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            
            // 返回响应
            return new ResponseEntity<>(zipOut.toByteArray(), headers, HttpStatus.OK);
            
        } catch (Exception e) {
            log.error("export/detail failed", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * 解析ID列表的辅助方法
     */
    private List<String> parseIdList(Map<String, Object> body, String key) {
        List<String> ids = new ArrayList<>();
        if (body == null) {
            return ids;
        }
        
        Object idsObj = body.get(key);
        if (idsObj instanceof List) {
            @SuppressWarnings("unchecked")
            List<Object> idList = (List<Object>) idsObj;
            for (Object id : idList) {
                if (id != null) {
                    String idStr = id.toString().trim();
                    if (!idStr.isEmpty()) {
                        ids.add(idStr);
                    }
                }
            }
        } else if (idsObj instanceof String) {
            String idStr = idsObj.toString().trim();
            if (!idStr.isEmpty()) {
                ids.add(idStr);
            }
        }
        return ids;
    }

    /**
     * 将简单报表视图对象转换为DTO对象
     * 
     * @param viewList 简单报表视图对象列表
     * @return DTO对象列表
     */
    private List<OtherIncomeExportSimpleReportDTO> convertToSimpleDTO(List<Otherincomeexportsimplereportview> viewList) {
        return viewList.stream().map(view -> {
            OtherIncomeExportSimpleReportDTO dto = new OtherIncomeExportSimpleReportDTO();
            dto.setFrame(view.getFrame());
            dto.setCustomer(view.getCustomer());
            dto.setTime(view.getTime());
            dto.setNumber(view.getNumber());
            dto.setTotal(view.getTotal());
            dto.setActual(view.getActual());
            dto.setMoney(view.getMoney());
            dto.setBillMoney(view.getBillMoney());
            dto.setAccount(view.getAccount());
            dto.setPeople(view.getPeople());
            dto.setExamine(view.getExamine());
            // 将核销状态从Byte转换为中文描述：0->未核销, 1->部分核销, 2->已核销
            dto.setNucleus(convertNucleusStatus(view.getNucleus()));
            dto.setUser(view.getUser());
            dto.setData(view.getData());
            return dto;
        }).collect(Collectors.toList());
    }
    
    /**
     * 将核销状态的Byte值转换为中文描述
     * 
     * @param nucleus 核销状态值（0:未核销, 1:部分核销, 2:已核销）
     * @return 中文描述
     */
    private String convertNucleusStatus(Byte nucleus) {
        if (nucleus == null) {
            return "";
        }
        switch (nucleus) {
            case 0:
                return "未核销";
            case 1:
                return "部分核销";
            case 2:
                return "已核销";
            default:
                return "";
        }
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
            // 注意：实体类中没有 iet 字段（收入类别），设置为null
            // 如果需要从其他数据源获取，可以在这里添加相应的逻辑
            dto.setIet(null);
            dto.setMoney(view.getMoney());
            dto.setData(view.getData());
            dto.setTotal(view.getTotal());
            dto.setAccount(view.getAccount());
            // DTO中的字段名是 bill_money，实体类中是 billMoney
            dto.setBill_money(view.getBillMoney());
            dto.setPeople(view.getPeople());
            return dto;
        }).collect(Collectors.toList());
    }

}
