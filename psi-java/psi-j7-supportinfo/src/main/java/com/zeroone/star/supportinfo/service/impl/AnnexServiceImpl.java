package com.zeroone.star.supportinfo.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.attachment.AnnexDTO;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.attachment.AnnexQuery;
import com.zeroone.star.supportinfo.entity.Annex;
import com.zeroone.star.supportinfo.mapper.AnnexMapper;
import com.zeroone.star.supportinfo.service.IAnnexService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.components.fastdfs.FastDfsFileInfo;
import com.zeroone.star.project.dto.PageDTO;

import java.io.File;
import io.github.bluemiaomiao.service.FastdfsClientService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 附件 服务实现类
 * </p>
 *
 * @author kai
 * @since 2025-10-23
 */
@Service
public class AnnexServiceImpl extends ServiceImpl<AnnexMapper, Annex> implements IAnnexService {
    @Resource
    private FastdfsClientService dfs;

    @Override
    public PageDTO<AnnexDTO> listByPage(AnnexQuery query) {
        QueryWrapper<Annex> wrapper = new QueryWrapper<>();
        wrapper.like(query.getFileType()!=null && !query.getFileType().isEmpty(),"file_type", query.getFileType());
        wrapper.like(query.getSaveType()!=null && !query.getSaveType().isEmpty(),"save_type", query.getSaveType());
        wrapper.like(query.getName()!=null && !query.getName().isEmpty(),"name", query.getName());
        wrapper.eq(query.getSavePath()!=null && !query.getSavePath().isEmpty(),"save_path", query.getSavePath());
        wrapper.eq(query.getStatus()!=null, "status", query.getStatus());
        Page<Annex> page=new Page<>(query.getPageIndex(), query.getPageSize());
        Page<Annex> entityPage=page(page, wrapper);
        //实体类转换为DTO
        List<AnnexDTO> dtoList= BeanUtil.copyToList(entityPage.getRecords(), AnnexDTO.class);
        //封装pageDTO
        Page<AnnexDTO> dto = new Page<>(query.getPageIndex(), query.getPageSize());
        dto.setTotal(entityPage.getTotal());
        dto.setRecords(dtoList);
        return PageDTO.create(dto);
    }


    @Override
    public void saveAttachment(MultipartFile file, FastDfsFileInfo info, String fileServerUrl) {
        if (file == null || file.isEmpty()) {
            throw new RuntimeException("文件不能为空");
        }
        // 获取文件名和后缀
        String originalFilename = file.getOriginalFilename();
        String suffix = "";
        if (originalFilename != null && originalFilename.contains(".")) {
            suffix = originalFilename.substring(originalFilename.lastIndexOf('.') + 1);
        }
        Annex annex = new Annex();
        annex.setName(originalFilename);
        annex.setFileType(suffix);
        annex.setSavePath(info.getGroup() + "/" + info.getStorageId());
        annex.setSaveType("FastDFS");
        annex.setStatus(1);
        // 保存到数据库
        save(annex);
    }

    @Override
    public String deleteById(String id){
        //查询附件
        Annex annex = getById(id);
        if (annex == null) {
            return "附件不存在";
        }
        // 删
        String filePath = annex.getSavePath();
        File file = new File(filePath);
        if (file.exists() && !file.delete()) {
            return "文件删除失败";
        }
        // 删除数据库记录
        return removeById(id) ? "附件删除成功" : "附件删除失败";
    }
    @Override
    public String update(AnnexDTO dto) {
        try {
            // 校验参数
            if (dto == null || dto.getId() == null) {
                return "参数不能为空";
            }

            // 查询原附件
            Annex oldAnnex = getById(dto.getId());
            if (oldAnnex == null) {
                return "附件不存在";
            }

            // 如果新文件路径与旧文件路径不同，删除旧文件
            if (!oldAnnex.getSavePath().equals(dto.getSavePath())) {
                File oldFile = new File(oldAnnex.getSavePath());
                if (oldFile.exists()) {
                    boolean deleted = oldFile.delete();
                    if (!deleted) {
                        return "旧文件删除失败";
                    }
                }
            }

            // 创建新的附件对象
            Annex annex = dtoToEntity(dto);

            // 保留原附件ID
            annex.setId(oldAnnex.getId());

            // 验证文件路径
            if (annex.getSavePath() == null || annex.getSavePath().trim().isEmpty()) {
                return "文件保存路径不能为空";
            }

            // 验证文件是否存在
            File newFile = new File(annex.getSavePath());
            if (!newFile.exists()) {
                return "新文件不存在: " + annex.getSavePath();
            }

            // 更新附件
            boolean result = updateById(annex);
            return result ? "附件更新成功" : "附件更新失败";
        } catch (Exception e) {
            return "附件更新失败: " + e.getMessage();
        }
    }

    /**
     * DTO 转 entity - 复用控制器的逻辑
     * @param dto
     * @return
     */
    private Annex dtoToEntity(AnnexDTO dto) {
        if (dto == null) {
            return null;
        }
        Annex annex = new Annex();
        // BeanUtils.copyProperties(目标对象, 源对象) 即可自动复制同名属性
        BeanUtils.copyProperties(dto, annex);
        return annex;
    }
}
