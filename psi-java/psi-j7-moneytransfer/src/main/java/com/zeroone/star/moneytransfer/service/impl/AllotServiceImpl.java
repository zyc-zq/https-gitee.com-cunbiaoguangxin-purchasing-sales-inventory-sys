package com.zeroone.star.moneytransfer.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.moneytransfer.entity.Allot;
import com.zeroone.star.moneytransfer.entity.AllotInfo;
import com.zeroone.star.moneytransfer.mapper.AllotInfoMapper;
import com.zeroone.star.moneytransfer.mapper.AllotMapper;
import com.zeroone.star.moneytransfer.service.IAllotService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j7.money.transfer.AddAllotDTO;
import com.zeroone.star.project.dto.j7.money.transfer.AllotInfoDTO;
import com.zeroone.star.project.dto.j7.money.transfer.AllotListDTO;
import com.zeroone.star.project.query.j7.money.transfer.AllotDetailQuery;
import com.zeroone.star.project.query.j7.money.transfer.AllotQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;

/**
 * <p>
 * 转账单 服务实现类
 * </p>
 *
 * @author hh
 * @since 2025-10-23
 */
@Service
public class AllotServiceImpl extends ServiceImpl<AllotMapper, Allot> implements IAllotService {
     @Resource
     MsAllotMapper msAllotMapper;
     @Resource
     MsAllotInfoMapper msAllotInfoMapper;

    @Autowired
    AllotInfoMapper allotInfoMapper;

    @Override
    public PageDTO<AllotListDTO> listAllot(AllotQuery query) {
        // 构建分页查询对象
        Page<Allot> page = new Page<>(query.getPageIndex(), query.getPageSize());
        // 构建查询条件对象
        QueryWrapper<Allot> queryWrapper = new QueryWrapper<>();
        QueryWrapper<AllotInfo> queryWrapper1=new QueryWrapper<>();
        //查询条件

        //单据编号
        queryWrapper.like(!StringUtils.isEmpty(query.getNumber()),"number",query.getNumber());

        //资金账户
        //根据allotinfo找到账户对应的pid从而定位到allot的id
        queryWrapper1.eq(!StringUtils.isEmpty(query.getAccount()),"account",query.getAccount());
        AllotInfo allotInfo=allotInfoMapper.selectOne(queryWrapper1);
        if(allotInfo!=null){
            queryWrapper.eq("id",allotInfo.getPid());
        }

        //开始日期--没有找到开始日期


        //结束日期
        queryWrapper.isNotNull("time").le("time",query.getTime());
        //制单人
        queryWrapper.eq(!StringUtils.isEmpty(query.getUser()),"user",query.getUser());
        //审核状态
        queryWrapper.eq("examine",query.getExamine());
        //制单人
        queryWrapper.eq(!StringUtils.isEmpty(query.getPeople()),"people",query.getPeople());
        //备注信息
        queryWrapper.like(!StringUtils.isEmpty(query.getData()),"data",query.getData());
        // 分页查询
        Page<Allot> pageRes = baseMapper.selectPage(page, queryWrapper);

//        pageRes.setRecords()
//
//        msAllotMapper.allotToAllotListDto()
//        return PageDTO.create(pageRes, );
            return  null;
    }

    @Override
    public String saveAllot(AddAllotDTO allotDTO) {
        //转为allot
        Allot allot=msAllotMapper.addAllotDtoToAllot(allotDTO);
        //生成id
        baseMapper.insert(allot);

        //返回id
        return allot.getId();
    }

    @Override
    public AllotInfoDTO getAllotdetail(AllotDetailQuery query) {
        //获取账单详情--AllotInfo表
        //根据单据编号找到唯一账单id---对应allot_info中的pid
        QueryWrapper<Allot> queryWrapper=new QueryWrapper<>();
        queryWrapper.isNotNull("time").eq("time",query.getTime());
        queryWrapper.eq(!StringUtils.isEmpty(query.getNumber()),"number",query.getNumber());
        Allot allot= getBaseMapper().selectOne(queryWrapper);
        if (allot==null){
            return  null;
        }
        String pid=allot.getId();
        AllotInfo allotInfo=allotInfoMapper.selectById(pid);
        return msAllotInfoMapper.allotInfoToAllotInfoDto(allotInfo);
    }
}
