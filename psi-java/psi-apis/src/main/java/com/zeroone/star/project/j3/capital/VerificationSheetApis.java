package com.zeroone.star.project.j3.capital;

import com.zeroone.star.project.dto.j3.capital.PendingWriteOffDTO;
import com.zeroone.star.project.dto.j3.capital.WrittenOffDTO;
import com.zeroone.star.project.dto.j3.capital.WrittenOffReportDTO;
import com.zeroone.star.project.query.j3.capital.PendingWriteOffQuery;
import com.zeroone.star.project.query.j3.capital.WrittenOffQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

/**
 * @Author: 小夏
 * @CreateTime: 2025-10-18
 * @Description: 资金管理-核销单相关接口定义
 * @Version: 1.0
 */
public interface VerificationSheetApis {
    /**
     * 获取待核销单列表
     *
     * @param query 查询参数
     * @return 待核销单列表
     * @author: 简单点
     * @date: 2025/10/19
     */
    JsonVO<List<PendingWriteOffDTO>> listPendingWriteOff(PendingWriteOffQuery query);

    /**
     * 获取核销单列表
     *
     * @param query 查询参数
     * @return 核销单列表
     * @author: 简单点
     * @date: 2025/10/19
     */
    JsonVO<List<WrittenOffDTO>> listWrittenOff(WrittenOffQuery  query);



    /**
     * 获取核销单报表
     *
     * @param query 待核销单查询参数
     * @return 核销单报表
     * @author: 简单点
     * @date: 2025/10/19
     */
    JsonVO<List<WrittenOffReportDTO>> listWrittenOffReport(WrittenOffQuery  query);
}
