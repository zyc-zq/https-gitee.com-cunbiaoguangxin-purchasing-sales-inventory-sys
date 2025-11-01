import { useHttp } from '@/plugins/http'

export interface ApiResponse<T = any> {
  code: number
  message: string
  data?: T
  total?: number
}

export interface OrgNode {
  id: string
  name: string
  parentId?: string | null
  children?: OrgNode[]
}

export interface RoleNameDTO {
  id: string
  name: string
}

export interface UserDTO {
  id?: string
  name: string
  orgId: string | null
  roleId?: string | null
  username: string
  tel: string
  pwd?: string
  avatar?: string
  remark?: string
  more?: Record<string, any>
}

export interface UserListQuery {
  name?: string
  username?: string
  tel?: string
  remark?: string
  page?: number
  size?: number
}

// 获取组织结构树
export function getOrgTree() {
  const http = useHttp()
  return http.get<OrgNode[]>('/organization/tree') as unknown as Promise<ApiResponse<OrgNode[]>>
}

// 获取角色名称列表（条件）
export function getRoleNameList(params?: Record<string, any>) {
  const http = useHttp()
  return http.get<RoleNameDTO[]>('/role/list', { params }) as unknown as Promise<ApiResponse<RoleNameDTO[]>>
}

// 获取用户列表（条件+分页）
export function getUserList(params: UserListQuery) {
  const http = useHttp()
  return http.get<UserDTO[]>('/user', { params }) as unknown as Promise<ApiResponse<UserDTO[]>>
}

// 获取指定用户详情
export function getUserDetail(id: string) {
  const http = useHttp()
  return http.get<UserDTO>('/user/detail', { params: { id } }) as unknown as Promise<ApiResponse<UserDTO>>
}

// 新增用户
export function addUser(data: UserDTO) {
  const http = useHttp()
  return http.post('/user/add-user', data) as unknown as Promise<ApiResponse>
}

// 修改指定用户
export function updateUser(id: string, data: Partial<UserDTO>) {
  const http = useHttp()
  return http.put('/user/mod-user', { id, ...data }) as unknown as Promise<ApiResponse>
}

// 删除指定用户
export function deleteUser(id: string) {
  const http = useHttp()
  return http.delete('/user/del-user', { params: { id } }) as unknown as Promise<ApiResponse>
}

export default {
  getOrgTree,
  getRoleNameList,
  getUserList,
  getUserDetail,
  addUser,
  updateUser,
  deleteUser
}


