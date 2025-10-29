package com.zeroone.star.finance.service.otherexpense;

import com.zeroone.star.project.dto.j8.finance.otherexpense.OtherExpenseImportResultDTO;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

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


    JsonVO<OtherExpenseImportResultDTO> importOtherExpenseExcel(MultipartFile file);
}
