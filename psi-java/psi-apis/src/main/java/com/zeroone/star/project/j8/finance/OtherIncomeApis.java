package com.zeroone.star.project.j8.finance;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.otherincome.*;
import com.zeroone.star.project.query.j8.finance.otherincome.OtherIncomeQuery;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import javax.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

/**
 * 其它收入单接口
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
public interface OtherIncomeApis {
    /**
     * 1.获取收入单列表（支持条件查询 + 分页）
     *
     * @param query 查询条件对象，包含分页信息、关键字等
     * @return 分页的收入单列表
     */
    JsonVO<PageDTO<OtherIncomeDTO>> getIncomeList(OtherIncomeQuery query);

    /**
     * 2.获取指定收入单详情
     *
     * @param id 收入单的唯一ID
     * @return 指定ID的收入单详细信息
     */
    JsonVO<OtherIncomeDetailDTO> getDetailIncomeById(String id);

    /**
     * 3.新增收入单
     *
     * @param dto 包含新增收入单所需数据的DTO对象
     * @return 新增记录的唯一ID
     */
    JsonVO<String> addIncome(AddOtherIncomeDTO dto);

    /**
     * 4.修改收入单
     *
     * @param dto 包含新增收入单所需数据的DTO对象
     * @return 新增记录的唯一ID
     */
    JsonVO<String> addIncome(@RequestBody ReOtherIncomeDTO dto);

    /**
     * 5.审核/反审核收入单（支持批量）
     *
     * @param requestParams 请求参数，包含ids（id列表）和examine（审核状态，0:未审核|1:已审核）
     *                      格式：{"ids": ["id1", "id2"], "examine": 0或1}
     * @return 审核/反审核结果
     */
    JsonVO<OtherIncomeCheckOrUncheckDTO> examineOtherIncome(@RequestBody Map<String, Object> requestParams);

    /**
     * 6.删除其他支出单（可批量）
     *
     * @param ids 删除其他支出单的ids
     * @return 删除是否成功
     */
    JsonVO<String> deleteIncomeForm(List<String> ids);

    /**
     * 7.通过文件导入数据
     *
     * @param file 上传的Excel或CSV文件
     * @return JsonVO<OtherExpenseImportResultDTO> 上传文件的详情况
     */
    JsonVO<OtherIncomeImportResultDTO> importExpenseData(MultipartFile file);

    /**
     * 8.导出其他收入单简单报表Excel（支持单个或批量导出）
     *
     * @param body 请求体，支持以下格式：
     *             1. 单个：{"number": "ICE20251020001"}
     *             2. 批量（方式1）：{"number": ["ICE20251020001", "ICE20251020002"]}
     *             3. 批量（方式2）：{"numbers": ["ICE20251020001", "ICE20251020002"]}
     * @param request HTTP请求对象
     * @return Excel文件流
     */
    ResponseEntity<byte[]> exportSimpleReportExcel(@RequestBody Map<String, Object> body, HttpServletRequest request);

    /**
     * 9.导出其他收入单详细报表Excel（支持单个或批量导出）
     *
     * @param body 请求体，支持以下格式：
     *             1. 单个：{"number": "ICE20251020001"}
     *             2. 批量（方式1）：{"number": ["ICE20251020001", "ICE20251020002"]}
     *             3. 批量（方式2）：{"numbers": ["ICE20251020001", "ICE20251020002"]}
     * @param request HTTP请求对象
     * @return Excel文件流
     */
    ResponseEntity<byte[]> exportDetailedReportExcel(@RequestBody Map<String, Object> body, HttpServletRequest request);
    
}
