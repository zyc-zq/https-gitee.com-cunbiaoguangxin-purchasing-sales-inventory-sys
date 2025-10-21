package com.zeroone.star.project.j7.sysargs.supportinfo.codemanage;

import com.zeroone.star.project.dto.j7.sysargs.supportinfo.codemanage.CodeTO;
import com.zeroone.star.project.vo.JsonVO;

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
    public JsonVO<String> add(CodeTO codeTO);
    public JsonVO<String> update(CodeTO codeTO);
    public JsonVO<String> delete(List<Integer> ids);

}
