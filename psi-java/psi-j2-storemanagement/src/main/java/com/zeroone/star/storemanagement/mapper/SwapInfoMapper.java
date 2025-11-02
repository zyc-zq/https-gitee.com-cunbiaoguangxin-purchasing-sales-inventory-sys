package com.zeroone.star.storemanagement.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j2.store.TransferDetailListDTO;
import com.zeroone.star.project.dto.j2.store.TransferListDTO;
import com.zeroone.star.project.query.j2.store.TransferQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.storemanagement.entity.SwapInfoDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SwapInfoMapper extends BaseMapper<SwapInfoDO> {
    /*用来查询Swap_info中是否已经有即将插入的信息，有返回id字段*/
    String selectValue(@Param("swapInfoDO") SwapInfoDO swapInfoDO);
    /**
     * 查看调拨单详细信息，前端传来的调拨单id，对应的swap_info表里的pid
     * @param id  调拨单id，然后根据此信息去查并返回调拨单详细信息
     * @return 拨单详细信息
     */
    TransferDetailListDTO detailTransfer(String id);

    /**新增详细调拨单信息中的swap_info信息*/
    void insertSwapInfo(SwapInfoDO swapInfoDO);

    /*获取swap_info的id数量*/
    @Select("SELECT COUNT(id) FROM swap_info")
    int countId();

    /**
     * 根据id查询到调拨单的id
     */
    @Select("SELECT pid FROM swap_info WHERE id = #{id}")
    String getSwapById(@Param("id") String id);

    /**
     * 更新调拨单详情信息
     */
    int updateSwap(SwapInfoDO swapInfo);

    /**
     * 根据ID列表查询对应的pid列表
     */
    List<String> getPidListByIds(@Param("ids") List<Integer> ids);


}
