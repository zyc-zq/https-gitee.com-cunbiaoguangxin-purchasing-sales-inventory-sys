package com.zeroone.star.moneytransfer.service;

import com.zeroone.star.moneytransfer.entity.Allot;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j7.money.transfer.AddAllotDTO;
import com.zeroone.star.project.dto.j7.money.transfer.AllotDetailDTO;
import com.zeroone.star.project.dto.j7.money.transfer.AllotInfoDTO;
import com.zeroone.star.project.dto.j7.money.transfer.AllotListDTO;
import com.zeroone.star.project.query.j7.money.transfer.AllotDetailQuery;
import com.zeroone.star.project.query.j7.money.transfer.AllotQuery;

import java.util.List;

/**
 * <p>
 * 转账单 服务类
 * </p>
 *
 * @author hh
 * @since 2025-10-23
 */
public interface IAllotService extends IService<Allot> {


    /**
     *
     * 获取转账单列表
     * @param query 分页查询条件
     * @return
     */
    PageDTO<AllotListDTO> listAllot(AllotQuery query);

    /**
     * 新增转账单
     * @param allotDTO 转账单对象
     * @return
     */
    String saveAllot(AddAllotDTO allotDTO);

    /**
     * 获取转账单详情
     * @param id 查询账单的id
     * @return
     */
    AllotDetailDTO getAllotdetail(String id);

    /**
     * 获取账户列表
     * @return
     */
    List<String> getAccounts();

    /**
     * 获取关联人员列表
     * @return
     */
    List<String> getPeopleList();

}
