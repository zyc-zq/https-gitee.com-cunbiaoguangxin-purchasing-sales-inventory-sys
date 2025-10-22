package com.zeroone.star.project.j4;

import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.SneakyThrows;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.multipart.MultipartFile;

/**
 * <p>
 * 描述：销售管理-销售退货单接口
 * </p>
 * <p>版权：&copy;01星球</p>
 * <p>地址：01星球总部</p>
 * @author 阿伟学长
 * @version 1.0.0
 */
public interface SaleReturnFormApis {

    public JsonVO<String> exportSimpleFund();

    public ResponseEntity<String> importFund(@ApiParam("导入退货单文件") MultipartFile file) ;

    public JsonVO<String> exportDetailFund();
}
