package com.zeroone.star.capital.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.capital.DO.BillDO;
import com.zeroone.star.capital.mapper.BillMapper;

import com.zeroone.star.capital.service.IBillService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetBillWrittenDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetPendingBillOffDTO;
import com.zeroone.star.project.query.j3.capital.VerificationBillWrittenQuery;
import com.zeroone.star.project.query.j3.capital.VerificationPendingBillQuery;
import com.zeroone.star.project.vo.JsonVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;



/**
 * <p>
 * 核销单 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Service
@Slf4j
@SuppressWarnings("all")
public class BillServiceImpl extends ServiceImpl<BillMapper, BillDO> implements IBillService {


    @Resource
    private BillMapper billMapper;

    /**
     * 获取需要核销的单据列表
     * @param query 查询参数
     * @return 核销单列表
     * @author: 简单点
     * @date: 2025/10/19
     */
    @Override
    @Transactional
    public JsonVO<PageDTO<VerificationSheetPendingBillOffDTO>> listPendingWriteOff(VerificationPendingBillQuery query) {
        try{
            log.info("查询核销单参数：{}", query);
            log.info(query.getData());
            //创建分页对象
            Page<VerificationSheetPendingBillOffDTO> page = new Page<>(query.getPageIndex(), query.getPageSize());
            //执行查询
            Page<VerificationSheetPendingBillOffDTO> resultPage = chooseType2(page, query);
            //检查是否为空
            if (resultPage == null) {
                return JsonVO.fail(null);
            }
            PageDTO<VerificationSheetPendingBillOffDTO> pageDTO = PageDTO.create(resultPage);
            log.info("查询结果：{}", pageDTO);
            return JsonVO.success(pageDTO);
        }catch (Exception e){
            log.error("查询核销单列表异常：{}", e.getMessage());
            return JsonVO.fail(null);
        }
    }

    /**
     * 选择核销单类型  对应   imy_bill  sell_bill  sre_bill  ice_bill
     * @param page 分页对象
     * @param query 查询参数
     * @author: 简单点
     * @date: 2025/10/19
     * @return 查询结果
     */
    private Page<VerificationSheetPendingBillOffDTO> chooseType2(Page<VerificationSheetPendingBillOffDTO> page,
                                                                 VerificationPendingBillQuery query){
        switch (query.getType2()){
            case 0:return billMapper.listPendingWriteOff00(page, query);
            case 1:return billMapper.listPendingWriteOff01(page, query);
            case 2:return billMapper.listPendingWriteOff02(page, query);
            case 3:return billMapper.listPendingWriteOff03(page, query);
        }
        return null;
    }

    /**
     * 查询核销单列表
     * @param query 查询参数
     * @return 查询结
     * @author: 简单点
     * @date: 2025/10/19
     */
    @Override
    @Transactional
    public JsonVO<PageDTO<VerificationSheetBillWrittenDTO>> listWrittenOff(VerificationBillWrittenQuery query) {
        try{//创建分页对象
            Page<VerificationSheetBillWrittenDTO> page = new Page<>(query.getPageIndex(), query.getPageSize());
            //执行查询
            Page<VerificationSheetBillWrittenDTO> resultPage = billMapper.listWrittenOff(page, query);
            log.info("查询核销单结果：{}", resultPage.getRecords());
            if (resultPage.getRecords() == null || resultPage.getRecords().isEmpty()) {
                return JsonVO.fail(null);
            }
            PageDTO<VerificationSheetBillWrittenDTO> pageDTO = PageDTO.create(resultPage);
            //检查是否为空
            if (pageDTO.getRows().isEmpty()) {
                return JsonVO.fail(pageDTO);
            }
            log.info("查询结果；{}", pageDTO);
            return JsonVO.success(pageDTO);
        }catch (Exception e){
            log.error("查询核销单列表异常：{}", e.getMessage());
            return JsonVO.fail(null);
        }
    }


}
