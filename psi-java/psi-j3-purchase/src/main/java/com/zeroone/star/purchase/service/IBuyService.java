package com.zeroone.star.purchase.service;

import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.purchase.DO.BuyDO;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.Pattern;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

/**
 * <p>
 * 采购单 服务类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
public interface IBuyService extends IService<BuyDO> {


    void exportPurchaseNoteStreaming(List<String> ids, ByteArrayOutputStream outputStream);

    void exportPurchaseNoteDetailStreaming(List<String> ids, ByteArrayOutputStream baos);

    JsonVO<String> importPurchaseNote(MultipartFile excelFile) throws IOException;
}
