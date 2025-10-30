package com.zeroone.star.project.j8.finance;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.otherexpense.AddOtherExpenseDTO;
import com.zeroone.star.project.dto.j8.finance.otherexpense.OtherExpenseDTO;
import com.zeroone.star.project.dto.j8.finance.otherexpense.OtherExpenseDetailDTO;
import com.zeroone.star.project.dto.j8.finance.otherexpense.OtherExpenseImportResultDTO;
import com.zeroone.star.project.query.j8.finance.othexpense.OtherExpenseQuery;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 其它支出单接口
 * ---------------------------------
 * 功能模块：
 * 1. 获取支出单列表（支持条件查询 + 分页）
 * 2. 获取指定支出单详情
 * 3. 新增支出单
 * 4. 修改支出单
 * 5. 审核/反审核支出单（支持批量）
 * 6. 删除支出单（支持批量）
 * 7. 导入数据（Excel/CSV）
 * 8. 导出简表（基础字段）
 * 9. 导出详表（含明细字段）
 */
public interface OtherExpenseApis {

    /**
     * 1.获取支出单列表（支持条件查询 + 分页）
     *
     * @param query 查询参数
     * @return 支出单列表
     */
    JsonVO<PageDTO<OtherExpenseDTO>> getExpenseList(OtherExpenseQuery query);

    /**
     * 2.获取支出单详情
     *
     * @param id 查询ID
     * @return 详情DTO
     */
    JsonVO<OtherExpenseDetailDTO> getDetailById(String id);


    /**
     * 3.新增支出单
     *
     * @param dto 新增支出单数据
     * @return 新增支出单结果
     */
    JsonVO<String> addOtherExpense(AddOtherExpenseDTO dto);

    /**
     * 4.修改支出单
     *
     * @param otherExpense 修改支出单数据
     * @return 修改支出单结果
     */
    JsonVO<String> updateOtherExpense(OtherExpenseDTO otherExpense);

    /**
     * 5.审核/反审核支出单（支持批量）
     *
     * @param ids 支出单id
     * @return 审核/反审核支出单结果
     */
    JsonVO<String> examineOtherExpense(List<String> ids);

    /**
     * 6.删除支出单（支持批量）
     *
     * @param ids 删除其他支出单的ids
     * @return 删除是否成功, 错误信息
     */
    JsonVO<String> deleteExpenseForm(List<String> ids);

    /**
     * 7.导入数据（Excel/CSV）
     *
     * @param file 上传的Excel或CSV文件
     * @return 导入结果统计信息
     */
    JsonVO<OtherExpenseImportResultDTO> importExpenseData(MultipartFile file);

    /**
     * 8.导出简表（基础字段）
     *
     * @param ids 支出单id列表
     * @return 表格
     */
    ResponseEntity<byte[]> export(List<String> ids);

    /**
     * 9.导出详表（含明细字段）
     *
     * @param ids 支出单id列表
     * @return 表格
     */
    ResponseEntity<byte[]> exportDetail(List<String> ids);

}
