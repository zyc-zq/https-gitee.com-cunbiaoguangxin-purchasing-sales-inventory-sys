package com.zeroone.star.sysconfig.controller;

import com.zeroone.star.project.dto.j1.sysconfig.TemplateAddDTO;
import com.zeroone.star.project.dto.j1.sysconfig.TemplateUpdateDTO;
import com.zeroone.star.project.j1.sysconfig.ImportTemplateApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/import-template")
@Api(tags="导入模板")
public class ImportTemplateController implements ImportTemplateApis {

    @PostMapping(value = "/import" , consumes = "multipart/form-data")
    @Override
    public JsonVO<String> importTemplate(@ModelAttribute TemplateAddDTO templateAddDTO) {
        return JsonVO.success("导入成功");
    }
    @PutMapping(value = "/update", consumes = "multipart/form-data")
    @Override
    public JsonVO<String> updateTemplate(@ModelAttribute TemplateUpdateDTO templateUpdateDTO) {
        return JsonVO.success("修改成功");
    }
    @DeleteMapping("delete/{savePath}")
    @Override
    public JsonVO<String> deleteTemplate(@PathVariable @ApiParam(value="模板文件路径") String savePath) {
        return JsonVO.success("删除成功");
    }
}
