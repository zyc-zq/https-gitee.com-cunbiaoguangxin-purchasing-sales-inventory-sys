package com.zeroone.star.finance.service.otherexpense;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * <p>
 * 资金详情 服务类
 * </p>
 *
 * @author awei
 * @since 2025-10-21
 */
public interface OtherExpenseService {

    ResponseEntity<byte[]> export(String date);

    ResponseEntity<byte[]> exportDetail(String date);
}
