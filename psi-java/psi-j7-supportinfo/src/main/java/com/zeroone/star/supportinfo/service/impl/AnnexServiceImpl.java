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

import com.zeroone.star.project.query.j7.sysargs.supportinfo.attachment.AnnexQuery;
import io.github.bluemiaomiao.service.FastdfsClientService;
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
}
