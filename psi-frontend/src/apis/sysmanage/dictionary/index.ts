/*
 * @Author: f1-duanhong 1271736670@qq.com
 * @Date: 2025-10-25 22:59:12
 * @LastEditors: f1-duanhong 1271736670@qq.com
 * @LastEditTime: 2025-10-25 23:36:45
 * @FilePath: \psi-frontend\src\apis\sysmanage\dictionary\index.ts
 * @Description: 系统配置-字典管理相关接口
 */
import type { DicPageRequest, DicRequest, TypePageRequest, TypeRequest } from './type'

/**
 * 字典
 */

/**
 * @description 获取字典列表（条件+分页）
 * @param params 字典分页和搜索参数
 */
export function getDictionaryList(params?: DicPageRequest) {
  return http.get('/dictionary-manager/dict-queryList', params)
}

/**
 * @description 获取字典名称列表
 */
export function getDictionaryNames() {
  return http.get('/dictionary-manager/dict-getNames')
}

/**
 * @description 新增字典
 * @param params 字典数据对象
 */
export function addDictionary(params: DicRequest) {
  return http.post('/dictionary-manager/dict-add', params)
}

/**
 * @description 修改字典
 * @param id 字典ID
 * @param params 字典数据对象
 */
export function updateDictionary(id: number, params: DicRequest) {
  return http.put(`/dictionary-manager/dict-update/${id}`, params)
}

/**
 * @description 删除字典
 * @param id 字典ID
 */
export function deleteDictionary(id: number) {
  return http.delete(`/dictionary-manager/dict-delete/${id}`)
}

/**
 * 字典类型
 */

/**
 * @description 获取字典类型列表（条件+分页）
 * @param params 字典类型分页和搜索参数
 */
export function getDictionaryTypeList(params?: TypePageRequest) {
  return http.get('/dictionary-manager/dict-queryList-type', params)
}

/**
 * @description 获取字典类型名称列表
 */
export function getDictionaryTypeNames() {
  return http.get('/dictionary-manager/dict-getNames-type')
}

/**
 * @description 新增字典类型
 * @param params 字典类型数据对象
 */
export function addDictionaryType(params: TypeRequest) {
  return http.post('/dictionary-manager/add-dict-type', params)
}

/**
 * @description 修改字典类型
 * @param id 字典类型ID
 * @param params 字典类型数据对象
 */
export function updateDictionaryType(id: number, params: TypeRequest) {
  return http.put(`/dictionary-manager/update-dict-type/${id}`, params)
}

/**
 * @description 删除字典类型
 * @param id 字典类型ID
 */
export function deleteDictionaryType(id: number) {
  return http.delete(`/dictionary-manager/remove-dict-type/${id}`)
}
