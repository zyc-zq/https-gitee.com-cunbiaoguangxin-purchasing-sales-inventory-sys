package com.zeroone.star.project.j7.sysargs.supportinfo.codemanage;

import com.zeroone.star.project.dto.j7.sysargs.supportinfo.codemanage.Code;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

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
    public JsonVO<Object> add(Code code);
    public JsonVO<Object> update(Code code);
    public JsonVO<Object> delete(List<Integer> ids);

}
