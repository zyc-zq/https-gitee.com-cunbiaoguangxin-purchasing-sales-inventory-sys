package com.zeroone.star.project.j7.sysargs.supportinfo.inandexpend;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.inandexpend.IetDetailDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.inandexpend.IetListDTO;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.inandexpend.IetQuery;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.inandexpend.IetDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.inandexpend.IetAddDTO;
import com.zeroone.star.project.vo.JsonVO;

import java.util.List;

/**
 * 类名：InandExApis
 * 包名：com.zeroone.star.project.j7.sysargs.supportinfo.inandexpend
 * 描述：收支类别接口
 * 作者：map
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */

public interface InandExApis {

    /**
     * 查询收支类别名称
     * @param type 查询参数——收支类型
     * @return 类别名称列表
     */
    JsonVO<List<String>> listInandexName(Integer type);
    /**
     * 查询收支类别列表
     * @param query 查询参数
     * @return
     */
    JsonVO<PageDTO<IetListDTO>> listInandex(IetQuery query);
    /**
     * 查询类别详情
     * @param id
     * @return
     */
    JsonVO<IetDetailDTO> getInandexDetail(String id);

    /**
     *
     * 新增收支类别
     * @param  ietAddDTO 查询参数——收支类型
     * @return 类别名称列表
     */
    JsonVO<String> addInandex(IetAddDTO ietAddDTO);

    /**
     * 修改指定类别
     * @param ietDTO 查询参数
     * @return
     */
    JsonVO<String> updateInandex(IetDTO ietDTO);

    /**
     * 删除指定类别
     * @param id 删除的收支类别id
     * @return
     */
    JsonVO<String> deleteInandex(String id);}
