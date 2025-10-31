package com.zeroone.star.sale.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j4.sale.SaleDetailDTO;
import com.zeroone.star.project.dto.j4.sale.SaleListDTO;
import com.zeroone.star.project.dto.j4.sale.SaleReturnGenerateDTO;
import com.zeroone.star.project.query.j4.sale.SaleQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.ResultStatus;
import com.zeroone.star.sale.entity.SaleForm;
import com.zeroone.star.sale.mapper.SaleFormInfoMapper;
import com.zeroone.star.sale.mapper.SaleFormMapper;
import com.zeroone.star.sale.service.SaleFormService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
public class SaleFormServiceImpl implements SaleFormService {

    @Resource
    private SaleFormMapper saleFormMapper;

    @Resource
    private SaleFormInfoMapper saleFormInfoMapper;

    @Override
    public JsonVO<PageDTO<SaleListDTO>> getSaleList(SaleQuery query) {
        try {
            // 防止非法分页参数
            long pageIndex = query.getPageIndex() < 1 ? 1 : query.getPageIndex();
            long pageSize = query.getPageSize() < 1 ? 10 : query.getPageSize();

            Page<SaleListDTO> mpPage = new Page<>(pageIndex, pageSize);
            Page<SaleListDTO> resultPage = saleFormMapper.selectSaleList(mpPage, query);

            PageDTO<SaleListDTO> pageDTO = PageDTO.create(resultPage);
            return JsonVO.success(pageDTO);

        } catch (Exception e) {
            log.error("获取销售单列表失败", e);
            return JsonVO.fail(null);
        }
    }

    @Override
    public JsonVO<List<SaleDetailDTO>> getSaleDetail(String customer, LocalDateTime time, String number) {
        try {
            // 参数校验：至少需要一个查询条件
            if ((customer == null || customer.trim().isEmpty()) &&
                    time == null &&
                    (number == null || number.trim().isEmpty())) {
                return JsonVO.create(null, ResultStatus.PARAMS_INVALID.getCode(), "至少需要提供一个查询条件");
            }

            // 根据条件查询销售单详情
            List<SaleDetailDTO> saleDetails = saleFormInfoMapper.selectSaleDetailByCondition(customer, time, number);
            if (saleDetails == null || saleDetails.isEmpty()) {
                return JsonVO.create(null, ResultStatus.FAIL.getCode(), "未找到对应的销售单详情");
            }

            return JsonVO.success(saleDetails);

        } catch (Exception e) {
            log.error("获取销售单详情失败, customer: {}, time: {}, number: {}", customer, time, number, e);
            return JsonVO.fail(null);
        }
    }

    @Override
    public JsonVO<SaleReturnGenerateDTO> getGenerateReturnData(String saleId) {
        try {
            if (saleId == null || saleId.trim().isEmpty()) {
                return JsonVO.create(null, ResultStatus.PARAMS_INVALID.getCode(), "销售单ID不能为空");
            }

            // 获取销售单基础信息 - 使用 selectSaleForReturn 方法
            SaleForm saleForm = saleFormMapper.selectSaleForReturn(saleId);
            if (saleForm == null) {
                return JsonVO.create(null, ResultStatus.FAIL.getCode(), "未找到对应的销售单");
            }

            // 基于销售单数据构建退货单数据
            SaleReturnGenerateDTO returnData = new SaleReturnGenerateDTO();
            BeanUtils.copyProperties(saleForm, returnData);

            // 设置退货单特定字段
            returnData.setSource(saleForm.getId()); // 关联原销售单
            returnData.setTime(LocalDateTime.now()); // 退货单时间为当前时间

            return JsonVO.success(returnData);

        } catch (Exception e) {
            log.error("获取销售退货单生成数据失败, saleId: {}", saleId, e);
            return JsonVO.fail(null);
        }
    }
}