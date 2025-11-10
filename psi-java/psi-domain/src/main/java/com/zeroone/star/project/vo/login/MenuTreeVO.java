package com.zeroone.star.project.vo.login;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.util.ArrayList;

import java.util.List;

/**
 * <p>
 * 描述：树状菜单显示数据
 * </p>
 * <p>版权：&copy;01星球</p>
 * <p>地址：01星球总部</p>
 * @author MRME39
 * @version 1.0.0
 */
@Data
public class MenuTreeVO{
    @ApiModelProperty(value = "序号", example = "001")
    private String id;
    @ApiModelProperty(value = "菜单名称", example = "主页")
    private String name;
    @ApiModelProperty(value = "路由路径", example = "/home")
    private String href;
    @ApiModelProperty(value = "菜单类型", example = "true")
    private boolean hasReport;
    @ApiModelProperty(value = "节点包含的子节点")
    private List<MenuTreeVO> children = new ArrayList<>();

    public void addChild(MenuTreeVO m){
        this.children.add(m);
    }
}
