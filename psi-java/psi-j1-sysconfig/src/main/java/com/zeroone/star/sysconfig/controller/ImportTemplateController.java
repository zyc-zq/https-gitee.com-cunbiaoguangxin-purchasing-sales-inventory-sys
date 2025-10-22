package com.zeroone.star.sysconfig.controller;

import com.zeroone.star.project.dto.j1.sysconfig.TemplateAddDTO;
import com.zeroone.star.project.dto.j1.sysconfig.TemplateUpdateDTO;
import com.zeroone.star.project.j1.sysconfig.ImportTemplateApis;
import com.zeroone.star.project.query.j1.sysconfig.TempImportQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j1.sysconfig.TempImportDownloadVO;
import com.zeroone.star.project.vo.j1.sysconfig.TempImportVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/import-template")
@Api(tags="导入模板")
public class ImportTemplateController implements ImportTemplateApis {

/**
 * Handles HTTP POST requests for importing template data.
 * This endpoint accepts multipart/form-data content type for file uploads.
 *
 * @param templateAddDTO The data transfer object containing template information to be imported
 * @return JsonVO containing a success message if the import operation is completed successfully
 */
    @PostMapping(value = "/import" , consumes = "multipart/form-data")
    @Override
    @ApiOperation("新增模板")
    public JsonVO<String> importTemplate(@ModelAttribute TemplateAddDTO templateAddDTO) {
        return JsonVO.success("导入成功");
    }
    @PutMapping(value = "/update", consumes = "multipart/form-data")
    @Override
    @ApiOperation("修改指定模板")
    public JsonVO<String> updateTemplate(@ModelAttribute TemplateUpdateDTO templateUpdateDTO) {
        return JsonVO.success("修改成功");
    }
    @DeleteMapping("delete/{savePath}")
    @Override
    @ApiOperation("删除指定模板")
    public JsonVO<String> deleteTemplate(@PathVariable @ApiParam(value="模板文件路径") String savePath) {
        return JsonVO.success("删除成功");
    }




    @GetMapping("/list")
    @Override
    @ApiOperation("获取导入模板列表")
    public JsonVO<List<TempImportVO>> queryTemplateList(TempImportQuery query) {
        return JsonVO.success(new ArrayList<TempImportVO>());
    }

    @GetMapping("/download/{id}")
    @Override
    @ApiOperation("获取指定导入模板详情（下载）")
    public JsonVO<TempImportDownloadVO> getDownloadInfoById(@PathVariable("id") String id) {
        return JsonVO.success(new TempImportDownloadVO());
    }


}
