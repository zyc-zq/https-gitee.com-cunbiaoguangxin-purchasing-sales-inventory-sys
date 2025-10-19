package com.zeroone.star.project.j7.sysargs.supportinfo.codemanage;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.codemanage.CodeDetailDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.codemanage.CodeListDTO;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.codemanage.CodeDetailQuery;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.codemanage.CodeFormQuery;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.codemanage.CodeImgQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;


import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 类名：CodeApis
 * 包名：com.zeroone.star.project.j7.sysargs.supportinfo.codemanage
 * 描述：条码管理接口
 * 作者：hh
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
public interface CodeApis {
    /**
     * 获取条码列表（带条件分页）
     * @param query 查询参数
     * @return 条码列表
     */
    @GetMapping("/get-code-list")
    @ApiOperation("获取条码列表（带条件分页）")
    JsonVO<PageDTO<CodeListDTO>> getCodeList(@RequestBody CodeFormQuery query);

    /**
     * 获取指定条码详情
     * @param query 查询参数
     * @return 条码详情
     */
    @GetMapping("/get-code-detail")
    @ApiOperation("获取指定条码详情")
    JsonVO<CodeDetailDTO> getCodeDetail(@RequestBody CodeDetailQuery query);

    /**
     * 获取指定条码图片
     * @param query 查询参数
     * @param response 响应对象
     */
    @GetMapping("/get-code-image")
    @ApiOperation("获取指定条码图片")
    void getCodeImage(@RequestBody CodeImgQuery query, HttpServletResponse response);
}