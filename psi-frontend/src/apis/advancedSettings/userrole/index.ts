/**
 * 用户角色管理 API 接口
 * @description 用户角色管理模块的 API 接口定义
 */

import { useHttp } from '@/plugins/http'

/**
 * 角色数据传输对象
 */
export interface RoleDTO {
  /** 角色ID */
  id?: string
  /** 角色名称 */
  name: string
  /** 备注信息 */
  remark?: string
  /** 功能权限 */
  functionPermissions?: any
  /** 数据权限 */
  dataPermissions?: any
}

/**
 * 角色详情响应
 */
export interface RoleDetail {
  /** 角色ID */
  id: string
  /** 角色名称 */
  name: string
  /** 备注信息 */
  remark?: string
  /** 功能权限 */
  functionPermissions?: any
  /** 数据权限 */
  dataPermissions?: any
}

/**
 * API 响应格式
 */
export interface ApiResponse<T = any> {
  /** 状态码，10000 表示成功 */
  code: number
  /** 提示信息 */
  message: string
  /** 数据对象 */
  data?: T
}

/**
 * 功能权限树节点
 */
export interface PermissionTreeNode {
  /** 节点ID */
  id: string
  /** 节点名称 */
  name: string
  /** 父节点ID */
  parentId?: string
  /** 子节点 */
  children?: PermissionTreeNode[]
  /** 其他属性 */
  [key: string]: any
}

/**
 * 获取功能权限列表（树形结构）
 * @description 调用后端接口获取功能权限树形结构数据
 * @returns Promise<ApiResponse<PermissionTreeNode[]>> 返回功能权限树形结构
 */
export function getPermissionList(): Promise<ApiResponse<PermissionTreeNode[]>> {
  const http = useHttp()
  return http.get<PermissionTreeNode[]>('/role/permission')
}

/**
 * 获取角色列表
 * @description 调用后端接口获取角色列表
 * @returns Promise<ApiResponse<RoleDTO[]>> 返回角色列表
 */
export function getRoleList(): Promise<ApiResponse<RoleDTO[]>> {
  const http = useHttp()
  return http.get<RoleDTO[]>('/roles')
}

/**
 * 获取角色详情
 * @param id 角色ID
 * @returns Promise<ApiResponse<RoleDetail>> 返回角色详情
 */
export function getRoleDetail(id: string): Promise<ApiResponse<RoleDetail>> {
  const http = useHttp()
  return http.get<RoleDetail>(`/roles/detail`)
}

/**
 * 新增角色
 * @param data 角色数据
 * @returns Promise<ApiResponse> 返回新增结果
 */
export function addRole(data: RoleDTO): Promise<ApiResponse> {
  const http = useHttp()
  return http.post('/role/add-role', data)
}

/**
 * 修改角色
 * @param id 角色ID
 * @param data 角色数据
 * @returns Promise<ApiResponse> 返回修改结果
 */
export function updateRole(id: string, data: RoleDTO): Promise<ApiResponse> {
  const http = useHttp()
  return http.put(`/role/modify-role`, data)
}

/**
 * 删除角色
 * @param id 角色ID
 * @returns Promise<ApiResponse> 返回删除结果
 */
export function deleteRole(id: string): Promise<ApiResponse> {
  const http = useHttp()
  return http.delete(`/role/delete-role`)
}

export default {
  getPermissionList,
  getRoleList,
  getRoleDetail,
  addRole,
  updateRole,
  deleteRole
}
