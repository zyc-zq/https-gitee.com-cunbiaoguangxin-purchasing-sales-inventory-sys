package com.zeroone.star.project.vo.login;

import com.zeroone.star.project.utils.tree.TreeNode;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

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
@EqualsAndHashCode(callSuper = true)
@Data
public class MenuTreeVO extends TreeNode {
    @ApiModelProperty(value = "序号", example = "001")
    private String id;
    @ApiModelProperty(value = "菜单名称", example = "主页")
    private String text;
    @ApiModelProperty(value = "图标", example = "dashboard")
    private String ico;
    @ApiModelProperty(value = "路由地址", example = "/dashboard")
    private String href;
    @ApiModelProperty(value = "父级菜单编号", example = "000")
    private String pid;
    @ApiModelProperty(value = "节点包含的子节点")
    private List<MenuTreeVO> children = new ArrayList<>();

//    public List<MenuTreeVO> getchildren() {
//        return childrenElementTrans();
//    }

}
