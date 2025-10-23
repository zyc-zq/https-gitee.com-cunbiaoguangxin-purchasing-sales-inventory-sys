/**
 * 菜单列表
 */
export interface MenuListDto {
    /**
     * 子菜单列表
     */
    children?: MenuListDto[];
    /**
     * 备注信息
     */
    data?: string;
    /**
     * 菜单ID
     */
    id?: number;
    /**
     * 菜单标识
     */
    key?: string;
    /**
     * 菜单名称
     */
    name?: string;
    /**
     * 父级菜单ID
     */
    pid?: number;
    /**
     * 菜单地址
     */
    resource?: string;
    /**
     * 菜单排序
     */
    sort?: number;
    /**
     * 菜单类型
     */
    type?: number;
    [property: string]: any;
}
