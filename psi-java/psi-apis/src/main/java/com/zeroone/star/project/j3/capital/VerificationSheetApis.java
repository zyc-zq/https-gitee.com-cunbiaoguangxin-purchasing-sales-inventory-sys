package com.zeroone.star.project.j3.capital;

import com.zeroone.star.project.dto.j3.capital.BillDTO;
import com.zeroone.star.project.dto.j3.capital.BillInfoDTO;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.http.ResponseEntity;

import java.util.List;

/**
 * @Author: 小夏
 * @CreateTime: 2025-10-18
 * @Description: 资金管理-核销单相关接口定义
 * @Version: 1.0
 */
public interface VerificationSheetApis {


    /**
     * 导出核销单简单报表
     * @param billInfoDTOList
     * @return
     */
    ResponseEntity<byte[]> exportBillInfo(List<BillInfoDTO> billInfoDTOList);


    /**
     * 导出核销单详细报表
     * @param billDTOList
     * @return 下载链接url
     */
    ResponseEntity<byte[]> exportBill(List<BillDTO> billDTOList);
}
