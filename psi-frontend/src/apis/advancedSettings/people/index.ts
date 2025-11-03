import { useHttp } from '@/plugins/http'
import type { ApiResponse, OrgNode, PeopleDTO, PeopleListQuery } from './type'

/**
 * 获取组织结构树
 沿用项目统一组织树接口
 */
export function getOrgTree() {
  const http = useHttp()
  return http.get<OrgNode[]>('/organization/tree') as unknown as Promise<ApiResponse<OrgNode[]>>
}

/**
 * 获取人员列表（条件+分页）
 * OpenAPI: GET /per
 * - 查询参数：name, number, card, sex, tel, add, data, pageIndex, pageSize
 * - 响应：{ code, message, data: { pageIndex, pageSize, total, pages, rows: [...] } }
 * 适配：将本地查询参数与 OpenAPI 字段名映射，并解析分页结构
 */
export function getPeopleList(params: PeopleListQuery) {
  const http = useHttp()
  const query: any = {
    name: params.name,
    number: params.number,
    card: params.idCard,
    sex: params.sex === '' || params.sex === undefined ? undefined : String(params.sex),
    tel: params.tel,
    add: params.address,
    data: params.remark,
    pageIndex: params.page || 1,
    pageSize: params.size || 30
  }
  return http.get('/per', { params: query }) as unknown as Promise<ApiResponse<any>>
}

/**
 * 获取指定人员详情
 * OpenAPI: GET /per/detail?id=...
 */
export function getPeopleDetail(id: string) {
  const http = useHttp()
  return http.get('/per/detail', { params: { id } }) as unknown as Promise<ApiResponse<any>>
}

/**
 * 新增人员
 * OpenAPI: POST /per/add
 * - 请求体字段映射：
 *   PeopleDTO.name -> name
 *   PeopleDTO.number -> number
 *   PeopleDTO.orgId -> frame
 *   PeopleDTO.sex(number) -> sex(string)
 *   PeopleDTO.tel -> tel
 *   PeopleDTO.address -> add
 *   PeopleDTO.idCard -> card
 *   PeopleDTO.remark -> data
 */
export function addPeople(data: PeopleDTO) {
  const http = useHttp()
  const body = {
    name: data.name,
    number: data.number,
    frame: data.orgId || '',
    sex: data.sex !== undefined && data.sex !== null ? String(data.sex) : '',
    tel: data.tel || '',
    add: data.address || '',
    card: data.idCard || '',
    data: data.remark || ''
  }
  return http.post('/per/add', body) as unknown as Promise<ApiResponse>
}

/**
 * 修改指定人员
 * OpenAPI: PUT /per/modify-per
 * - 接口要求数组，单条编辑封装为长度为 1 的数组
 * - 字段映射同新增
 */
export function updatePeople(id: string, data: Partial<PeopleDTO>) {
  const http = useHttp()
  const item = {
    id,
    name: data.name,
    number: data.number,
    frame: data.orgId || '',
    sex: data.sex !== undefined && data.sex !== null ? String(data.sex) : undefined,
    tel: data.tel,
    add: data.address,
    card: data.idCard,
    data: data.remark
  }
  return http.put('/per/modify-per', [item]) as unknown as Promise<ApiResponse>
}

/**
 * 删除指定人员（支持批量）
 * OpenAPI: DELETE /personnel/delete?ids=1,2,3
 */
export function deletePeople(ids: string[] | string) {
  const http = useHttp()
  const params = { ids: Array.isArray(ids) ? ids.join(',') : ids }
  return http.delete('/personnel/delete', { params }) as unknown as Promise<ApiResponse>
}

/**
 * 导入人员
 * OpenAPI: POST /personnel/import (multipart/form-data)
 */
export function importPeople(data: FormData) {
  const http = useHttp()
  return http.post('/personnel/import', data) as unknown as Promise<ApiResponse>
}

/**
 * 导出人员
 * OpenAPI: POST /personnel/export  Body: { ids: string[] }
 */
export function exportPeople(ids?: string[]) {
  const http = useHttp()
  const body = { ids: ids || [] }
  return http.post('/personnel/export', body, { responseType: 'blob' } as any) as unknown as Promise<any>
}

export default {
  getOrgTree,
  getPeopleList,
  getPeopleDetail,
  addPeople,
  updatePeople,
  deletePeople,
  importPeople,
  exportPeople
}


