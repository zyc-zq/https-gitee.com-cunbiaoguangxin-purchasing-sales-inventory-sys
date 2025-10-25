/*
 * @Author: f1-duanhong 1271736670@qq.com
 * @Date: 2025-10-23 22:55:27
 * @LastEditors: f1-duanhong 1271736670@qq.com
 * @LastEditTime: 2025-10-25 23:20:41
 * @FilePath: \psi-frontend\src\apis\sysmanage\menu\index.ts
 * @Description: 系统配置-菜单管理相关接口
 */

/**
 * 菜单新增数据对象
 */
export interface Request {
    /**
     * 备注信息
     */
    data: string;
    /**
     * 菜单图标
     */
    ico: string;
    /**
     * 菜单标识
     */
    key: string;
    /**
     * 菜单模式
     */
    model: number;
    /**
     * 菜单名称
     */
    name: string;
    /**
     * 父菜单id
     */
    pid: number;
    /**
     * 菜单地址
     */
    resource: string;
    /**
     * 权限标识
     */
    root: string;
    /**
     * 菜单排序
     */
    sort?: number;
    /**
     * 菜单类型
     */
    type: number;
    [property: string]: any;
}

/**
 * @description 获取菜单列表
 */
export function getMenuList() {
  return http.get('/menu-manager/query-menuList')
}

/**
 * @description 获取菜单名称树
 */
export function getMenuTree() {
  return http.get('/menu-manager/query-menuTree')
}

/**
 * @description 新增菜单
 * @param params 菜单数据对象
 */
export function addMenu(params: Request) {
  return http.post('/menu-manager/add-menu', params)
}

/**
 * @description 获取指定菜单详情
 * @param id 菜单ID
 */
export function getMenuDetail(id: number) {
  return http.get(`/menu-manager/get-by-id/${id}`)
}

/**
 * @description 修改指定菜单
 * @param id 菜单ID
 * @param params 菜单数据对象
 */
export function updateMenu(id: number, params: Request) {
  return http.put(`/menu-manager/modify-menu/${id}`, params)
}

/**
 * @description 删除指定菜单
 * @param id 菜单ID
 */
export function deleteMenu(id: number) {
  return http.delete(`/menu-manager/delete-menu/${id}`)
}
