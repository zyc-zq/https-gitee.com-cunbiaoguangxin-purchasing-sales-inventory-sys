package com.zeroone.star.purchase.service;

import com.zeroone.star.project.dto.j3.purchase.PurchaseReturnBreAuditDTO;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j3.purchase.ImportResultVO;
import com.zeroone.star.purchase.DO.BreDO;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 采购退货单 服务类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
public interface IBreService extends IService<BreDO> {

    /**
     * @param purchaseReturnBreAuditDTO 采购退货单审核DTO
     * @author 斗气化码
     * 批量审核/反审核
     */
    JsonVO<String> approve(PurchaseReturnBreAuditDTO purchaseReturnBreAuditDTO);

    /**
     * @param file 导入文件
     * @author 斗气化码
     * 导入数据
     */
    JsonVO<String> importData(MultipartFile file);

    /**
     * @param ids 导出采购退货单简单报表id
     * @author 斗气化码
     * 导出简单报表
     */
    ResponseEntity<byte[]> exportBre(List<String> ids);

    /**
     * @param ids 导出采购退货单详细报表id
     * @author 斗气化码
     * 导出详细报表
     */
    ResponseEntity<byte[]> exportBreInfo(List<String> ids);
}
