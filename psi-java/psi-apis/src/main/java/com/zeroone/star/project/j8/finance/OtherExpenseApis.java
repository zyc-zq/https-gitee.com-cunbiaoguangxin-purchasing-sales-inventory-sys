package com.zeroone.star.project.j8.finance;

import com.zeroone.star.project.dto.j8.finance.OtherExpenseDTO;
import com.zeroone.star.project.dto.j8.finance.OtherExpenseDetailDTO;
import com.zeroone.star.project.dto.j8.finance.OtherExpenseImportResultDTO;
import com.zeroone.star.project.query.j8.finance.OtherExpenseQuery;
import com.zeroone.star.project.vo.JsonVO;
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
     * 删除其他的支出单
     *
     * @param ids 删除其他支出单的ids
     * @return 删除是否成功, 错误信息
     */
    JsonVO<String> deleteExpenseForm(List<String> ids);

    /**
     * 导入其它支出单数据（Excel/CSV）
     *
     * @param file 上传的Excel或CSV文件
     * @return 导入结果统计信息
     */
    JsonVO<OtherExpenseImportResultDTO> importExpenseData(MultipartFile file);

    /**
     * 获取支出单列表
     *
     * @param query 查询参数
     * @return 支出单列表
     */
    JsonVO<List<OtherExpenseDTO>> getExpenseList(OtherExpenseQuery query);

    /**
     * 获取支出单详情
     *
     * @param id 查询ID
     * @return 详情DTO
     */
    JsonVO<OtherExpenseDetailDTO> getDetailById(String id);
}
