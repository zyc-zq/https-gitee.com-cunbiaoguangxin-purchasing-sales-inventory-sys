package com.zeroone.star.sysconfig.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zeroone.star.project.dto.j1.sysconfig.DictTypeDTO;
import com.zeroone.star.project.dto.j1.sysconfig.DictTypeDeleteDTO;
import com.zeroone.star.project.dto.j1.sysconfig.DictTypeUpdateDTO;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.sysconfig.entity.Dict;
import com.zeroone.star.sysconfig.entity.DictType;
import com.zeroone.star.sysconfig.mapper.DictMapper;
import com.zeroone.star.sysconfig.mapper.DictTypeMapper;
import com.zeroone.star.sysconfig.service.IDictTypeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 * 字典类型 服务实现类
 * </p>
 *
 * @author heavydrink
 * @since 2025-10-22
 */
@Service
public class DictTypeServiceImpl extends ServiceImpl<DictTypeMapper, DictType> implements IDictTypeService {

    @Resource
    private DictMapper dictMapper;
    @Override
    public JsonVO<String> addDictType(DictTypeDTO dictTypeDTO) {

        QueryWrapper<DictType> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("code", dictTypeDTO.getCode());
        DictType isexist=this.getOne(queryWrapper);
        if(isexist!=null){
            return JsonVO.fail("此编码已存在");
        }
        DictType dictType=new DictType();
        BeanUtils.copyProperties(dictTypeDTO,dictType);
        dictType.setId(java.util.UUID.randomUUID().toString().replace("-", ""));

        boolean result = this.save(dictType);
        if(result){
            return JsonVO.success("新增成功");
        }
        else {
            return JsonVO.fail("新增失败");
        }
    }

    @Override
    public JsonVO<String> updateDictType(DictTypeUpdateDTO updateDTO) {
        DictType exist = this.getById(updateDTO.getId());
        if (exist == null) {
            return JsonVO.fail("字典类型不存在");
        }

        Boolean nameexist=this.lambdaQuery()
                .eq(DictType::getName,updateDTO.getName())
                .ne(DictType::getId, updateDTO.getId())
                .exists();

        if(nameexist) {
            return JsonVO.fail("字典类型已经存在");
        }
        DictType dictType=new DictType();
        BeanUtils.copyProperties(updateDTO,dictType);
        boolean result = this.updateById(dictType);
        if(result){
            return JsonVO.success("修改成功");
        }
        else {
            return JsonVO.fail("修改失败");
        }
    }

    @Override
    public JsonVO<String> deleteDictType(DictTypeDeleteDTO deleteDTO) {
        DictType exist=this.getById(deleteDTO.getId());
        if(exist==null){
            return JsonVO.fail("字典类型不存在");
        }
        QueryWrapper<Dict> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("tid", deleteDTO.getId());
        Dict isexist = dictMapper.selectOne(queryWrapper);
        if(isexist!=null){
            return JsonVO.fail("该字典类型下存在关联字典项，无法删除");
        }
        else {
            boolean result = this.removeById(deleteDTO.getId());
            if(result){
                return JsonVO.success("删除成功");
            }
            else {
                return  JsonVO.fail("删除失败");
            }
    }}
}
