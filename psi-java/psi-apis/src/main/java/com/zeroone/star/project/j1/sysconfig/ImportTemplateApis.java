package com.zeroone.star.project.j1.sysconfig;

import com.zeroone.star.project.dto.j1.sysconfig.TemplateAddDTO;
import com.zeroone.star.project.dto.j1.sysconfig.TemplateUpdateDTO;
import com.zeroone.star.project.vo.JsonVO;

/**
 * <p>
 * 描述：导入模版
 * </p>
 *
 * @author heavydrink
 * @version 1.0.0
 */
public interface ImportTemplateApis {
    /*
    * 添加模板
    *@param 模板添加数据对象
    *@return 添加结果
    * @author cwznb
    * */
    JsonVO<String> importTemplate(TemplateAddDTO templateAddDTO);


    /*
     * 更新模板
     *@param 模板修改数据对象
     *@return 修改结果
     * @author cwznb
     * */
    JsonVO<String> updateTemplate(TemplateUpdateDTO templateUpdateDTO);

    /*
     * 删除模板
     *@param 模板id
     *@return 删除结果
     * @author cwznb
     * */
    JsonVO<String> deleteTemplate(String id);

}
