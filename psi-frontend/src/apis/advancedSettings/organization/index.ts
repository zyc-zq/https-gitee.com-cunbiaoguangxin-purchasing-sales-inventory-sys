/**
 * 组织机构管理 API 接口
 * @description 组织机构管理模块的 API 接口定义
 */

import { useHttp } from '@/plugins/http'

/**
 * 组织机构数据传输对象
 */
export interface OrganizationDTO {
  /** 组织ID */
  id?: string
  /** 组织名称 */
  name: string
  /** 所属组织ID */
  parentId?: string
  /** 组织排序 */
  sort?: number
  /** 备注信息 */
  remark?: string
}

/**
 * 组织机构详情响应
 */
export interface OrganizationDetail {
  /** 组织ID */
  id: string
  /** 组织名称 */
  name: string
  /** 所属组织 */
  parentOrg?: string
  /** 组织排序 */
  sort: number
  /** 备注信息 */
  remark?: string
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
 * 获取组织结构树
 * @description 调用后端接口获取组织结构树
 * @returns Promise<ApiResponse<OrganizationDTO[]>> 返回组织结构树数据
 */
export function getOrgTree(): Promise<ApiResponse<OrganizationDTO[]>> {
  const http = useHttp()
  return http.get<OrganizationDTO[]>('/organization/tree')
}

/**
 * 获取组织列表
 * @description 调用后端接口获取组织列表
 * @returns Promise<ApiResponse<OrganizationDTO[]>> 返回组织列表数据
 */
export function getOrgList(): Promise<ApiResponse<OrganizationDTO[]>> {
  const http = useHttp()
  return http.get<OrganizationDTO[]>('/organization')
}

/**
 * 获取指定组织详情
 * @param id 组织ID
 * @returns Promise<ApiResponse<OrganizationDetail>> 返回组织详情
 */
export function getOrgDetail(id: string): Promise<ApiResponse<OrganizationDetail>> {
  const http = useHttp()
  return http.get<OrganizationDetail>(`/org/detail`, { params: { id } })
}

/**
 * 新增组织
 * @param data 组织数据
 * @returns Promise<ApiResponse> 返回新增结果
 */
export function addOrganization(data: OrganizationDTO): Promise<ApiResponse> {
  const http = useHttp()
  return http.post('/org', data)
}

/**
 * 修改指定组织
 * @param id 组织ID
 * @param data 组织数据
 * @returns Promise<ApiResponse> 返回修改结果
 */
export function updateOrganization(id: string, data: OrganizationDTO): Promise<ApiResponse> {
  const http = useHttp()
  return http.put(`/org`, data)
}

/**
 * 删除指定组织
 * @param id 组织ID
 * @returns Promise<ApiResponse> 返回删除结果
 */
export function deleteOrganization(id: string): Promise<ApiResponse> {
  const http = useHttp()
  return http.delete(`/org`)
}

export default {
  getOrgTree,
  getOrgList,
  getOrgDetail,
  addOrganization,
  updateOrganization,
  deleteOrganization
}

