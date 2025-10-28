package com.zeroone.star.payment_order.service;

import org.springframework.web.multipart.MultipartFile;
import com.zeroone.star.project.vo.JsonVO;

public interface PaymentOrderImportService {
    JsonVO<String> importExcel(MultipartFile file);
}
