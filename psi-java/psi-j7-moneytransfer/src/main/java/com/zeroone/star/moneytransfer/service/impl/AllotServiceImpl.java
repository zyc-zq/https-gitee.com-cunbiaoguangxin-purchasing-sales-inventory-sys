package com.zeroone.star.moneytransfer.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.moneytransfer.entity.Allot;
import com.zeroone.star.moneytransfer.entity.AllotInfo;
import com.zeroone.star.moneytransfer.mapper.AllotInfoMapper;
import com.zeroone.star.moneytransfer.mapper.AllotMapper;
import com.zeroone.star.moneytransfer.service.IAllotService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.dto.DataTransCallBack;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j7.money.transfer.AddAllotDTO;
import com.zeroone.star.project.dto.j7.money.transfer.AllotInfoDTO;
import com.zeroone.star.project.dto.j7.money.transfer.AllotListDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.supportattri.AttributeDetailDTO;
import com.zeroone.star.project.query.j7.money.transfer.AllotDetailQuery;
import com.zeroone.star.project.query.j7.money.transfer.AllotQuery;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
    @Resource
    AllotMapper allotMapper;

    @Resource
    AllotInfoMapper allotInfoMapper;

    @SneakyThrows
    @Override
    public PageDTO<AllotListDTO> listAllot(AllotQuery query) {
        //要联合frame,people,user，alloInfo查询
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
        //可能是转出账户也可能是转入账户
        if(!StringUtils.isEmpty(query.getAccount())){
            queryWrapper1.eq("account",query.getAccount()).or()
                    .eq("tat",query.getAccount());
            List<AllotInfo> allotInfoList=allotInfoMapper.selectList(queryWrapper1);
            Set<String> pids=new HashSet<>();//去重
            if(allotInfoList.size()!=0){
                for(AllotInfo allotInfo:allotInfoList){
                    pids.add(allotInfo.getPid());
                }
                if(pids.size()!=0){
                    queryWrapper.in("id",pids);
                }
            }
        }



        if (query.getTime() != null) {
            queryWrapper.ge("time", query.getTime());
        }

// 结束时间：如果endTime不为null，才添加 time <= endTime
        if (query.getLeaveTime() != null) {
            queryWrapper.le("time", query.getLeaveTime());
        }
        //制单人
        queryWrapper.eq(!StringUtils.isEmpty(query.getUser()),"user",query.getUser());
        //审核状态
        queryWrapper.eq(query.getExamine()!=null,"examine",query.getExamine());
        //制单人
        queryWrapper.eq(!StringUtils.isEmpty(query.getPeople()),"people",query.getPeople());
        //备注信息
        queryWrapper.like(!StringUtils.isEmpty(query.getData()),"data",query.getData());
        // 分页查询
        Page<Allot> allotPage = baseMapper.selectPage(page, queryWrapper);

        //因为涉及联表返回值不能直接映射

        List<Allot> allotList=allotPage.getRecords();
        List<AllotListDTO> dtoList=new ArrayList<>();
        for(Allot allot:allotList){
            //先把对应字段转换了
            AllotListDTO dto=msAllotMapper.allotToAllotListDto(allot);
            dto.setFrame(allotMapper.getFrameName(allot));
            dto.setPeople(allotMapper.getPeopleName(allot));
            dtoList.add(dto);
        }
        Page<AllotListDTO> pageRes = new Page<>(query.getPageIndex(), query.getPageSize());
        pageRes.setTotal(dtoList.size());
        pageRes.setRecords(dtoList);
        return PageDTO.create(pageRes);

    }


    @Transactional
    @Override
    public String saveAllot(AddAllotDTO allotDTO) {

        Allot allot=msAllotMapper.addAllotDtoToAllot(allotDTO);

        allot.setExamine(0);
        baseMapper.insert(allot);
        //根据id生成单据编号

        //返回id
        return allot.getId();
    }

    @Transactional
    @Override
    public AllotInfoDTO getAllotdetail(AllotDetailQuery query) {
        //没有搜索信息就返回详情表，有number或time就返回指定详情
        if(query==null){
            System.out.println("查询条件为空，返回null");
            return null;
        }
        //获取账单详情--AllotInfo表
        //根据单据编号找到唯一账单id---对应allot_info中的pid
        QueryWrapper<Allot> queryWrapper=new QueryWrapper<>();
        if(query.getTime()!=null){
            queryWrapper.eq("time",query.getTime());
        }

        queryWrapper.eq(!StringUtils.isEmpty(query.getNumber()),"number",query.getNumber());
        Allot allot= baseMapper.selectOne(queryWrapper);
        if (allot==null){
            return  null;
        }
        String pid=allot.getId();
        QueryWrapper<AllotInfo> q2=new QueryWrapper<>();
        System.out.println("转账单id： "+pid);
        q2.eq(!StringUtils.isEmpty(pid),"pid",pid);
        AllotInfo allotInfo=allotInfoMapper.selectOne(q2);
        if(allotInfo==null){
            return null;
        }
        AllotInfoDTO allotInfoDTO=msAllotInfoMapper.allotInfoToAllotInfoDto(allotInfo);

        allotInfoDTO.setAccount(allotInfoMapper.getAccountName(allotInfo));
        allotInfoDTO.setTat(allotInfoMapper.getTatName(allotInfo));

        return allotInfoDTO;
        //处理转出，转入账户
    }

    public List<String> getAccounts(){return  allotInfoMapper.getAccountStringList();}

    public List<String> getPeopleList(){return  allotMapper.getPeopleList();}
}
