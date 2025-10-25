package com.zeroone.star.supportinfo.controller;

import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.ExtendPageDTO;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.codemanage.*;

import com.zeroone.star.project.j7.sysargs.supportinfo.codemanage.CodeApis;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.codemanage.CodeDetailQuery;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.codemanage.CodeFormQuery;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.codemanage.CodeImgQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j7.sysargs.supportinfo.codemanage.CodeVO;
import com.zeroone.star.supportinfo.entity.Code;
import com.zeroone.star.supportinfo.service.ICodeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * 类名：CodeController
 * 包名：com.zeroone.star
 * 描述：
 * 作者：su,star
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
@RestController
@RequestMapping("/code")
@Api(tags = "条码管理")
public class CodeController implements CodeApis {
    /**
     *
     * @param codeTO
     * @return
     */
    @ApiOperation("新增条码")
    @PostMapping("/add")
    public JsonVO<String> add(@RequestBody CodeDTO codeTO) {
        return null;
    }

    /**
     *
     * @param codeTO
     * @return
     */
    @ApiOperation(("更改条码"))
    @PutMapping ("/update")
    public JsonVO<String> update(@RequestBody CodeDTO codeTO) {
        return null;
    }

    /**
     *
     * @param ids
     * @return
     */
    @ApiOperation("删除条码")
    @DeleteMapping ("/delete")
    public JsonVO<String> delete(@ApiParam (value = "条码id", required = true,example = "1,2,3") @RequestParam List<Integer> ids) {
        return null;
    }

    @GetMapping("/get-code-list")
    @ApiOperation(value = "获取条码列表")
    @Override
    public JsonVO<PageDTO<CodeListDTO>> getCodeList(CodeFormQuery query) {
        // 创建空的分页数据，不包含具体业务数据
        List<CodeListDTO> emptyList = new ArrayList<>();
        ExtendPageDTO<CodeListDTO> pageDTO = new ExtendPageDTO<>(emptyList, query.getPageIndex(), query.getPageSize(), 0);
        return JsonVO.success(pageDTO);

    }

    @GetMapping("/get-code-detail")
    @ApiOperation(value = "获取指定条码详情")
    @Override
    public JsonVO<CodeDetailDTO> getCodeDetail(CodeDetailQuery query) {
        // 返回成功响应，不包含具体业务数据
        return JsonVO.success(null);

    }

    @GetMapping("/get-code-image")
    @ApiOperation(value = "获取指定条码图片")
    @Override
    public JsonVO<String> getCodeImage(CodeImgQuery query) {
        String base64ImageExample = "mock-base64-image-data-for-code-" + query.getId();
        return JsonVO.success(base64ImageExample);
    }

    @Resource
    private EasyExcelComponent excle;
    @Resource
    private ICodeService codeService;


    /**
     * 导入数据
     * @param path 导入数据的路径
     * @return
     */
    @ApiOperation("导入数据")
    @PostMapping("/import")
    public JsonVO<List<CodeVO>> importCode(@RequestParam("path") String path){
//        解析excle问题
        List<ImportCodeDTO> importCodes = excle.parseExcel(path, ImportCodeDTO.class);
        List<CodeVO> iCodes = new ArrayList<>();
        List<Code> codes=new ArrayList<>();
        for (ImportCodeDTO importCod:importCodes){
            CodeVO isCode = new CodeVO();
            BeanUtils.copyProperties(importCod,isCode);
            isCode.setType(importCod.getType().equals("二维码")?1:0);
            iCodes.add(isCode);

            Code code = new Code();
            BeanUtils.copyProperties(importCod,code);
            code.setType(importCod.getType().equals("二维码")?1:0);
            codes.add(code);
        }
        codeService.saveBatch(codes);

        return JsonVO.success(iCodes);
    }
    /**
     * 导出exlce
     * @param exportDTO 导出数据
     * @return
     */
    @ApiOperation("导出数据")
    @PostMapping("/export")
    public JsonVO<String> exportCode(@RequestBody ExportDTO exportDTO){
        excle.generateExcel(exportDTO.getPath(),"import", ExportCodeDTO.class, exportDTO.getCodeList());
        return JsonVO.success("true");
    }

}
