package com.zeroone.star.payment_order.service.impl;

import com.zeroone.star.payment_order.service.PaymentOrderImportService;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.j6.payment_order.PaymentOrderImportDTO;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class PaymentOrderImportServiceImpl implements PaymentOrderImportService {

    @Resource
    private EasyExcelComponent easyExcelComponent; // 公共Excel组件

    @Override
    public JsonVO<String> importExcel(MultipartFile file) {
        try {
            // 将MultipartFile转换为临时文件，获取文件路径
            File tempFile = File.createTempFile("temp", file.getOriginalFilename());
            file.transferTo(tempFile); // 将上传的文件内容写入临时文件
            String filePath = tempFile.getAbsolutePath(); // 获取临时文件路径

            // 解析Excel文件
            List<PaymentOrderImportDTO> dataList = easyExcelComponent.parseExcel(
                    filePath,
                    PaymentOrderImportDTO.class
            );
            if (dataList == null || dataList.isEmpty()) {
                return JsonVO.fail("Excel文件中没有有效数据");
            }
            return JsonVO.success("导入成功，共" + dataList.size() + "条数据");
        } catch (IOException e) {
            return JsonVO.fail("导入失败：" + e.getMessage());
        }
    }
}