package com.zeroone.star.basic_information.controller;

import com.zeroone.star.basic_information.entity.Goods;
import com.zeroone.star.basic_information.service.IGoodsService;
import com.zeroone.star.basic_information.service.impl.MsGoodsMapper;
import com.zeroone.star.project.dto.j6.basic_information.product_management.GoodExportDTO;
import com.zeroone.star.project.dto.j6.basic_information.product_management.GoodsDTO;
import com.zeroone.star.project.dto.j6.basic_information.product_management.GoodsImportResultDTO;
import com.zeroone.star.project.j6.basic_information.product_management.ExportDataApis;
import com.zeroone.star.project.j6.basic_information.product_management.GoodsAPI;
import com.zeroone.star.project.j6.basic_information.product_management.ImportDataApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.util.List;

@RestController
@Api(tags = "商品管理")
@RequestMapping("/product")
public class GoodsController implements GoodsAPI, ExportDataApis, ImportDataApis {
    @Resource
    IGoodsService goodsService;
    @Resource
    MsGoodsMapper msGoodsMapper;

    @PutMapping("/update")
    @ApiOperation(value = "更新商品", notes = "更新商品的基本信息")
    @Override
    public JsonVO updateGoods(
            @ApiParam(value = "商品更新参数", required = true) GoodsDTO goods) {
        // 先检查商品是否存在
        Goods existGoods = goodsService.getById(goods.getId());
        if (existGoods == null) {
            return JsonVO.fail("商品不存在");
        }

        // 转换DTO为实体
        Goods entity = msGoodsMapper.goodsDtoToGoods(goods);

        // 执行更新
        boolean success = goodsService.updateById(entity);
        if (success) {
            return JsonVO.success("修改成功");
        }
        return JsonVO.fail("修改失败");
    }

    @DeleteMapping("/delete")
    @ApiOperation(value = "删除商品", notes = "支持批量删除商品")
    @Override
    public JsonVO deleteGoods(
            @ApiParam(value = "商品ID列表", required = true) @RequestBody List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return JsonVO.fail("商品ID不能为空");
        }

        // 批量删除（支持单个或多个）
        boolean success = goodsService.removeByIds(ids);
        if (success) {
            return JsonVO.success("删除成功，共删除" + ids.size() + "条记录");
        }
        return JsonVO.fail("删除失败");
    }
    @PostMapping("/import")
    @ApiOperation(value = "导入商品", notes = "通过Excel文件批量导入商品信息")
    @ApiParam(name = "file", value = "商品导入Excel文件", required = true)
    @Override
    public JsonVO<GoodsImportResultDTO> importGoods(
            @ApiParam(value = "商品导入文件", required = true) MultipartFile file) {

        return null;
    }

    @GetMapping("/export")
    @ApiOperation(value = "导出商品", notes = "根据条件导出商品数据到Excel")
    @Override
    public ResponseEntity<byte[]> exportGoods(
            @ApiParam(value = "商品导出参数") GoodExportDTO goodsExport) {
        return null;
    }
    @GetMapping("/downloadTemplate")
    @ApiOperation(value = "下载模版")
    @Override
    public ResponseEntity<byte[]> downloadTemplate() {
        return null;
    }
}