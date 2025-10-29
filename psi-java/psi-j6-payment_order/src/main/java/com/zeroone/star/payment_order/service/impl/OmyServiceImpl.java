package com.zeroone.star.payment_order.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.payment_order.mapper.OmyInfoMapper;
import com.zeroone.star.payment_order.mapper.OmyMapper;
import com.zeroone.star.payment_order.service.IOmyService;
import com.zeroone.star.project.dto.j6.payment_order.OmyImportDTO;
import com.zeroone.star.project.dto.j6.payment_order.OmyInfoImportDTO;
import com.zeroone.star.project.entity.j6.payment_order.OmyDO;
import com.zeroone.star.project.entity.j6.payment_order.OmyInfoDO;
import com.zeroone.star.project.vo.j6.payment_order.OmyInfoDetailVO;
import com.zeroone.star.project.vo.j6.payment_order.OmySimpleVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * 付款单Service实现类
 */
@Service
public class OmyServiceImpl extends ServiceImpl<OmyMapper, OmyDO> implements IOmyService {

    @Resource
    private OmyInfoMapper omyInfoMapper;

    /**
     * 批量导入付款单（包含详情）
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public int batchImport(List<OmyImportDTO> importList) {
        int successCount = 0;
        for (OmyImportDTO dto : importList) {
            // 1. 保存付款单主表
            OmyDO omyDO = new OmyDO();
            BeanUtils.copyProperties(dto, omyDO);
            baseMapper.insert(omyDO);

            // 2. 保存付款单详情表
            if (dto.getInfoList() != null && !dto.getInfoList().isEmpty()) {
                for (OmyInfoImportDTO infoDTO : dto.getInfoList()) {
                    OmyInfoDO infoDO = new OmyInfoDO();
                    BeanUtils.copyProperties(infoDTO, infoDO);
                    omyInfoMapper.insert(infoDO);
                }
            }
            successCount++;
        }
        return successCount;
    }

    /**
     * 查询所有付款单（用于导出简单报表）
     */
    @Override
    public List<OmySimpleVO> listAllForSimpleReport() {
        List<OmyDO> omyList = baseMapper.selectList(null);
        List<OmySimpleVO> voList = new ArrayList<>();

        for (OmyDO omyDO : omyList) {
            OmySimpleVO vo = new OmySimpleVO();
            BeanUtils.copyProperties(omyDO, vo);

            // 转换状态为文本描述
            vo.setExamineDesc(omyDO.getExamine() == 0 ? "未审核" : "已审核");
            switch (omyDO.getNucleus()) {
                case 0:
                    vo.setNucleusDesc("未核销");
                    break;
                case 1:
                    vo.setNucleusDesc("部分核销");
                    break;
                case 2:
                    vo.setNucleusDesc("已核销");
                    break;
                default:
                    vo.setNucleusDesc("未知");
            }
            voList.add(vo);
        }
        return voList;
    }

    /**
     * 查询所有付款单详情（用于导出详细报表）
     */
    @Override
    public List<OmyInfoDetailVO> listAllForDetailReport() {
        // 1. 查询所有付款单ID
        List<OmyDO> omyList = baseMapper.selectList(null);
        List<OmyInfoDetailVO> voList = new ArrayList<>();

        // 2. 逐个查询详情并转换
        for (OmyDO omyDO : omyList) {
            List<OmyInfoDO> infoList = omyInfoMapper.selectByPid(omyDO.getId());
            for (OmyInfoDO infoDO : infoList) {
                OmyInfoDetailVO vo = new OmyInfoDetailVO();
                BeanUtils.copyProperties(infoDO, vo);
                voList.add(vo);
            }
        }
        return voList;
    }
}
