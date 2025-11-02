package com.zeroone.star.finance.service.otherexpense;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.otherexpense.OtherExpenseDTO;
import com.zeroone.star.project.dto.j8.finance.otherexpense.OtherExpenseDetailDTO;
import com.zeroone.star.project.dto.j8.finance.otherexpense.OtherExpenseImportResultDTO;
import com.zeroone.star.project.query.j8.finance.othexpense.OtherExpenseQuery;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.http.ResponseEntity;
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
    JsonVO<PageDTO<OtherExpenseDTO>> getExpenseList(OtherExpenseQuery query);

    JsonVO<OtherExpenseDetailDTO> getDetailById(String id);

    ResponseEntity<byte[]> export(String date);

    ResponseEntity<byte[]> exportDetail(String date);


    JsonVO<OtherExpenseImportResultDTO> importOtherExpenseExcel(MultipartFile file);
}
