package com.zeroone.star.purchase.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.dto.j3.purchase.PurchaseUpdateDTO;
import com.zeroone.star.project.j3.purchase.PurchaseReturnFormApis;
import com.zeroone.star.project.vo.JsonVO;

import com.zeroone.star.project.vo.j3.purchase.PurchaseReturnDetailVO;
import com.zeroone.star.project.vo.j3.purchase.PurchaseReturnListVO;
import com.zeroone.star.purchase.DO.BreDO;
import com.zeroone.star.purchase.service.IBreBillService;
import com.zeroone.star.purchase.service.IBreInfoService;

import com.zeroone.star.purchase.service.IBreService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseReturnAddDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseReturnGoodsDetailDTO;
import com.zeroone.star.project.query.j3.purchase.PurchaseReturnQuery;

import io.swagger.annotations.ApiImplicitParam;
import com.zeroone.star.project.dto.j3.purchase.PurchaseReturnBreDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseReturnBreInfoDTO;
import com.zeroone.star.project.query.j3.purchase.BreAuditQuery;
import com.zeroone.star.project.vo.j3.purchase.ImportResultVO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Author: 小夏
 * @CreateTime: 2025-10-18
 * @Description: 采购退货单接口功能
 * @Version: 1.0
 */
@RestController
@RequestMapping("purchase-return-form")
@Api(tags = "采购管理-采购退货单")
public class PurchaseReturnFormController implements PurchaseReturnFormApis {


    @Resource
    private IBreService breService;

    /**
     * 注入采购退货单服务：IBreService
     */
    @Autowired
    private IBreService iBreService;

    /**
     * 注入采购退货单核销详情服务：IBreBillService
     *
     */
    @Autowired
    private IBreBillService iBreBillService;

    /**
     * 注入采购退货单详情服务：IBreInfoService
     *
     */
    @Autowired
    private IBreInfoService iBreInfoService;


    /**
     * 删除采购退货单接口
     * @param pid 需要删除的订单 id
     * @return 删除状态 0表示失败 1表示成功
     * */
    @DeleteMapping("/delete")
    @ApiOperation(value = "删除采购退货单 (支持批量)")
    public JsonVO<Integer> deletePurchaseReturnForm(@RequestBody List<String> pid){
        return null;
    }

    /**
     * 更新采购退货单接口
     * @param purchaseUpdateDTO 前端更新之后的 DTO 对象
     * @return 在数据库的更新状态 0表示失败 1表示成功
     * */
    @PutMapping("/update")
    @ApiOperation(value = "修改采购退货单")
    public JsonVO<Integer> updatePurchaseReturnForm(@RequestBody PurchaseUpdateDTO purchaseUpdateDTO){
        return null;
    }

    /**
     * @param pid 需要核对或者反核对的订单
     * @return 核对或反核对之后的状态 0表示失败 1表示成功
     * */
    @ApiOperation(value = "核对/反核对 (支持批量)")
    @PostMapping("/checkout")
    public JsonVO<Integer> checkOut(@RequestBody List<String> pid){
        return null;
    }

    /**
     * @author xiaoliu
     * @CreateTime: 2025-10-20
     * 获取采购退货单列表（条件+分页）
     * @param purchaseReturnQuery
     * @return
     */
    @Override
    @GetMapping("/list")
    @ApiOperation(value= "获取采购退货单列表（条件+分页）")
    public JsonVO<PageDTO<PurchaseReturnListVO>> listPurchaseReturns(PurchaseReturnQuery purchaseReturnQuery) {
        // 1.获取获取采购退货单列表VO并封装为PageDTO
        PageDTO<PurchaseReturnListVO> breVOPageDTO = iBreService.getPurchaseReturnPageDATO(purchaseReturnQuery);

        // 2.返回查询结果
        return JsonVO.success(breVOPageDTO);
    }


    /**
     * @author xiaoliu
     * @CreateTime: 2025-10-20
     * 获取指定采购退货单详情
     * @param id 采购退货单id
     * @return 采购退货单详情
     */
    @Override
    @GetMapping("/detail")
    @ApiOperation(value = "获取指定采购退货单详情")
    @ApiImplicitParam(name= "id",value = "采购退货单id",required = true,example = "b005")
    public JsonVO<PurchaseReturnDetailVO> getPurchaseReturnDetail(@RequestParam String id) {

        // 1.获取指定采购退货单详情VO
        PurchaseReturnDetailVO purchaseReturnDetailVO = iBreInfoService.getPurchaseReturnDetailVO(id);

        // 2.返回查询结果
        return JsonVO.success(purchaseReturnDetailVO);
    }

    /**
     * @author xiaoliu
     * @CreateTime: 2025-10-20
     * 新增采购退货单
     * @param purchaseReturnAddDTO 采购退货单详情
     * @return 采购退货单id
     */
    @Override
    @PostMapping("/add")
    @ApiOperation(value = "新增采购退货单")
    @Transactional
    public JsonVO<String> savePurchaseReturn(@RequestBody PurchaseReturnAddDTO purchaseReturnAddDTO) {
        // TODO 新增采购退货单
        String breId = iBreService.addPurchaseReturn(purchaseReturnAddDTO);
        return JsonVO.success(breId);
    }

    /**
     * @author 斗气化码
     * 批量审核/反审核
     * @param ids 待审核采购退货单id
     * @return 审核结果
     */
    @PostMapping("/approve")
    @ApiOperation(value = "批量审核/反审核")
    @ApiImplicitParam(name = "ids", value = "待审核采购退货单id", required = true)
    @Override
    public JsonVO<String> approve(List<Long> ids) {
        return null;
    }

    /**
     * @author 斗气化码
     * 导入数据
     * @param file 导入文件
     * @param query 导入查询参数
     * @return 导入结果
     */
    @PostMapping("/import")
    @ApiOperation(value = "导入数据")
    @Override
    public JsonVO<ImportResultVO> importData(@RequestParam("file") MultipartFile file, BreAuditQuery query) {
        return null;
    }

    /**
     * @author 斗气化码
     * 导出简单报表
     * @param breDTOList 导出采购退货单简单报表列表
     * @return 带有导出报表信息的响应实体
     */
    @GetMapping("/bre-export")
    @ApiOperation(value = "导出简单报表")
    @ApiImplicitParam(name = "breDTOList", value = "导出采购退货单简单报表列表", required = true)
    @Override
    public ResponseEntity<byte[]> exportBre(List<PurchaseReturnBreDTO> breDTOList) {
        return null;
    }

    /**
     * 导出详细报表
     * @param ids 导出采购退货单详细报表列表
     * @return 带有导出报表信息的响应实体
     * @author 简单点
     * @since 2025-10-20
     */
    @GetMapping("/breInfo-export")
    @ApiOperation(value = "采购退货单的详细报表")
//    @ApiImplicitParam(name = "breInfoDTOList", value = "导出采购退货单详细报表列表", required = true)
    @Override
    public ResponseEntity<byte[]> exportBreInfo(@RequestParam List<String> ids) {
        return breService.exportBreInfo(ids);
    }
}
