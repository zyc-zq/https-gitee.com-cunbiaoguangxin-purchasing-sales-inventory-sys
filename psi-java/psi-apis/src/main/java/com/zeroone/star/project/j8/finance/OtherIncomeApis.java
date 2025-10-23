package com.zeroone.star.project.j8.finance;

import com.zeroone.star.project.dto.j8.finance.OtherIncomeCheckOrUncheckDTO;
import com.zeroone.star.project.dto.j8.finance.OtherIncomeExportSimpleReportDTO;
import com.zeroone.star.project.vo.JsonVO;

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
    JsonVO<OtherIncomeExportSimpleReportDTO> getEasyExcel();
}
