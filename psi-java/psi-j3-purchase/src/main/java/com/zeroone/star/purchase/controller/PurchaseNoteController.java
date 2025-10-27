package com.zeroone.star.purchase.controller;


import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseNoteBuildDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseNoteAddDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseNoteInfoDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseNoteListDTO;
import com.zeroone.star.project.j3.purchase.PurchaseNoteApis;
import com.zeroone.star.project.query.j3.purchase.PurchaseNoteQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.zeroone.star.project.dto.j3.purchase.RevisePurchaseDTO;
import com.zeroone.star.project.dto.j3.purchase.WriteOffDetailDTO;
import javax.validation.constraints.NotEmpty;
import javax.validation.Valid;
import java.util.List;

/**
 * @Author: 小夏
 * @CreateTime: 2025-10-18
 * @Description: 采购单接口功能
 * @Version: 1.0
 */
@RestController
@RequestMapping("purchase-note")
@Api(tags = "采购管理-采购单")
@Validated
public class PurchaseNoteController implements PurchaseNoteApis {


    @ApiOperation("获取采购单列表")
    @GetMapping("/list")
    public JsonVO<PageDTO<PurchaseNoteListDTO>> listPurchaseNote(@Validated PurchaseNoteQuery query) {
        return null;
    }

    @ApiOperation("获取采购单详情")
    @GetMapping("/info")
    public JsonVO<PurchaseNoteInfoDTO> getPurchaseNoteInfo(@NotEmpty(message = "ID不能为空") String id) {
        return null;
    }


    @ApiOperation("导入采购单")
    @PostMapping("/import")
    public JsonVO<String> importPurchaseNote(MultipartFile excelFile) {
        return null;
    }


    @ApiOperation("批量导出采购单简易报表")
    @GetMapping("/export/simple")
    public ResponseEntity<byte[]> exportPurchaseNoteSimpleReport(@RequestBody @NotEmpty(message = "采购单ID列表不能为空")List<String> ids) {
        return null;
    }


    @ApiOperation("批量导出采购单详细报表")
    @GetMapping("/export/detail")
    public ResponseEntity<byte[]> exportPurchaseNoteDetailReport(@RequestBody @NotEmpty(message = "采购单ID列表不能为空")List<String> ids) {
        return null;
    }
    /**
     * 获取生成采购退货单数据
     * buildBre 生成采购退单 传入一个ID, 返回一个采购退单详细信息
     *
     * @param
     * @return BreDTO 返回生成采购退货单数据
     * @author TWTW
     */
    @Override
    @ApiOperation("获取生成采购退货单数据")
    @PostMapping("/getBuildBre")
    public JsonVO<PurchaseNoteBuildDTO> getBuildBre(@NotEmpty(message = "ID不能为空") String id) {
        return null;
    }
    /***
     * 修改采购单
     * @return 采购单表
     */
    @PostMapping("/revise")
    @ApiOperation(value = "修改采购单")
    @Override
    public JsonVO<RevisePurchaseDTO> revisePurchase(@Valid @RequestBody RevisePurchaseDTO revisePurchaseDTO) {
        return null;
    }

    /**
     * 新增采购单
     *
     * @param purchaseNoteAddDTO 采购单参数
     * @return String
     * @author TWTW
     */
    @Override
    @ApiOperation("新增采购单")
    @PostMapping("/add")
    public JsonVO<String> addPurchase(@RequestBody @Validated PurchaseNoteAddDTO purchaseNoteAddDTO){
        return null;
    }

    /**
     * 删除采购单（支持批量）
     *
     * @param ids 采购单id
     * @return String
     * @author TWTW
     */
    @Override
    @ApiOperation("删除采购单（支持批量）")
    @PostMapping("/delete")
    public JsonVO<String> deletePurchase(@RequestBody @NotEmpty(message = "采购单ID列表不能为空") List<String> ids) {
        return null;
    }
    /**
     * 核对反核对（可以批量）
     * @return 核销详情
     */
    @PutMapping("/verification")
    @ApiOperation(value = "核对/反核对(支持批量)")
    @Override
    public JsonVO<WriteOffDetailDTO> verification(@RequestBody  @NotEmpty(message = "核对ID列表不能为空")List<String> ids) {
        return null;
    }

    /**
     * 审核反审核（可以批量）
     * @return 审核详情
     */
    @PutMapping("/audit")
    @ApiOperation(value = "审核/反审核(支持批量)")
    @Override
    public JsonVO<WriteOffDetailDTO> audit(@RequestBody  @NotEmpty(message = "审核ID列表不能为空")List<String> ids) {
        return null;
    }
}
