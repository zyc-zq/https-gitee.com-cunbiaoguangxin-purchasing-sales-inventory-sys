package com.zeroone.star.finance.service.otherexpense;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.otherexpense.OtherExpenseDTO;
import com.zeroone.star.project.dto.j8.finance.otherexpense.OtherExpenseDetailDTO;
import com.zeroone.star.project.dto.j8.finance.otherexpense.OtherExpenseImportResultDTO;
import com.zeroone.star.project.query.j8.finance.othexpense.OtherExpenseQuery;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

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

    JsonVO<OtherExpenseImportResultDTO> importOtherExpenseExcel(MultipartFile file);

    ResponseEntity<byte[]> export(List<String> ids);

    ResponseEntity<byte[]> exportDetail(List<String> ids);

}
