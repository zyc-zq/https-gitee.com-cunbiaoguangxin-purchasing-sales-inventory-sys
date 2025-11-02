package com.zeroone.star.capital.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateTime;
import com.zeroone.star.capital.DO.BillDO;
import com.zeroone.star.capital.mapper.BillMapper;

import com.zeroone.star.capital.service.IBillService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetDTO;
import lombok.SneakyThrows;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 核销单 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Service
public class BillServiceImpl extends ServiceImpl<BillMapper, BillDO> implements IBillService {

    @Resource
    BillMapper billMapper;

    @Resource
    EasyExcelComponent excel;


    /**
     * 导出简单报表
     * @author 小王
     * @param ids
     * @return
     */
    @SneakyThrows
    @Override
    public ResponseEntity<byte[]> exportBill(List<String> ids) {
        //TODO:将billDOS对象转成VerificationSheetDTO，还需要添加其他字段来完成dataList的封装
        List<BillDO> billDOS = billMapper.selectBatchIds(ids);
        List<VerificationSheetDTO> dataList = new ArrayList<>();
        // 1. 转换原始数据并添加到列表
        for (BillDO billDO : billDOS) {
            VerificationSheetDTO dto = new VerificationSheetDTO();
            dto.setId(billDO.getId());
            dto.setFrame(billDO.getFrame());
            dto.setCustomer(billDO.getCustomer());
            dto.setSupplier(billDO.getSupplier());
            dto.setTime(billDO.getTime());
            dto.setNumber(billDO.getNumber());

            // 处理核销类型
            String typeStr = String.valueOf(billDO.getType());
            if ("预收冲应收".equals(typeStr)) {
                dto.setType(0);
            } else if ("预付冲应付".equals(typeStr)) {
                dto.setType(1);
            } else if ("应收冲应付".equals(typeStr)) {
                dto.setType(2);
            } else if ("销退冲销售".equals(typeStr)) {
                dto.setType(3);
            } else if ("购退冲采购".equals(typeStr)) {
                dto.setType(4);
            } else {
                dto.setType(0);
            }

            dto.setPmy(billDO.getPmy());
            dto.setPeople(billDO.getPeople());
            dto.setData(billDO.getData());

            // 处理审核状态
            Integer examineStr = billDO.getExamine();
            dto.setExamine(examineStr);

            dto.setUser(billDO.getUser());
            dataList.add(dto);
        }

        // 2. 计算汇总数据（总数、总核销金额）
        int totalCount = dataList.size(); // 数据总条数
        BigDecimal totalVerificationAmount = dataList.stream()
                .map(VerificationSheetDTO::getPmy) // 取每个DTO的总核金额
                .filter(Objects::nonNull) // 过滤空值
                .reduce(BigDecimal.ZERO, BigDecimal::add); // 累加计算总和

        // 3. 创建汇总行DTO，添加到数据列表末尾
        VerificationSheetDTO summaryDto = new VerificationSheetDTO();
        summaryDto.setId("总计"); // 用id字段显示“总计”标签（可根据Excel列调整字段）
        summaryDto.setPmy(totalVerificationAmount); // 总核销金额
        // 其他字段设为空或占位符，避免干扰
        summaryDto.setFrame("");
        summaryDto.setCustomer("");
        summaryDto.setSupplier("");
        summaryDto.setTime(null);
        summaryDto.setNumber("");
        summaryDto.setType(null);
        summaryDto.setPeople("");
        summaryDto.setData("");
        summaryDto.setExamine(null);
        summaryDto.setUser("");

        dataList.add(summaryDto); // 将汇总行添加到列表末尾
        //定义输出流
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        //生成excel
        excel.export("核销单简单报表",out, VerificationSheetDTO.class,dataList);
        //响应给前端
        HttpHeaders headers = new HttpHeaders();
        String filename = "bill-" + DateTime.now().toString("yyyyMMddHHmmss") + ".xlsx";
        headers.setContentDispositionFormData("attachment", filename);
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        ResponseEntity<byte[]> res = new ResponseEntity<>(out.toByteArray(), headers, HttpStatus.CREATED);
        out.close();
        return res;
    }
}
