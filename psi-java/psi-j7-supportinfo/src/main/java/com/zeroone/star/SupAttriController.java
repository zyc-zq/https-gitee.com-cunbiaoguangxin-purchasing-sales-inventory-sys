package com.zeroone.star;

import com.zeroone.star.project.j7.sysargs.supportinfo.supportattri.SupAttriApis;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 类名：SupAttriController
 * 包名：com.zeroone.star
 * 描述：辅助属性
 * 作者：昭熙
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
@RestController
@RequestMapping("/attribute")
@Api(tags="辅助属性")
public class SupAttriController implements SupAttriApis {
    @Autowired
    private AttributeService attributeService;

    /**
     * 新增辅助属性接口
     * @param dto 新增参数（需校验）
     * @return 统一返回结果（成功/失败）
     */
    @ApiOperation("新增辅助属性")
    @PostMapping
    public Result<?> addAttribute(@RequestBody @Valid AddAttributeDTO dto) {
        boolean success = attributeService.addAttribute(dto);
        return success ? Result.ok("新增成功") : Result.fail("新增失败");
    }

    /**
     * 修改辅助属性接口
     * @param dto 修改参数（含ID，需校验）
     * @return 统一返回结果（成功/失败）
     */
    @ApiOperation("修改指定辅助属性")
    @PutMapping
    public Result<?> updateAttribute(@RequestBody @Valid UpdateAttributeDTO dto) {
        boolean success = attributeService.updateAttribute(dto);
        return success ? Result.ok("修改成功") : Result.fail("修改失败");
    }

    /**
     * 删除辅助属性接口
     * @param id 属性ID（路径参数）
     * @return 统一返回结果（成功/失败）
     */
    @ApiOperation("删除指定辅助属性")
    @DeleteMapping("/{id}")
    public Result<?> deleteAttribute(@PathVariable String id) {
        boolean success = attributeService.deleteAttribute(id);
        return success ? Result.ok("删除成功") : Result.fail("删除失败");
    }
}
