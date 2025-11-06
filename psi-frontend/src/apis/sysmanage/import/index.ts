/*
 * @Author: f1-duanhong 1271736670@qq.com
 * @Date: 2025-10-25 22:59:12
 * @LastEditors: f1-duanhong 1271736670@qq.com
 * @LastEditTime: 2025-11-07 00:02:34
 * @FilePath: \psi-frontend\src\apis\sysmanage\import\index.ts
 * @Description: 系统配置-导入模板相关接口
 */
import { useHttp, type RequestCallback } from '@/plugins/http'
import type { PageDTO } from '@/components/mytable/type'
import type {
  PageRequest,
  ImportTemplateList,
  ImportTemplateForm,
  ImportTemplateDetail
} from './type'

// 定义一个功能模块基础url，方便替换
const currBaseUrl = '/j1-sysc/import-template'
const http = useHttp()

// 通用请求处理函数
const handleRequest = async <T>(
  request: Promise<any>,
  success: RequestCallback,
  fail: RequestCallback
) => {
  try {
    const res = await request
    if (res.data) {
      success(res.data)
    } else {
      fail(res)
    }
  } catch (err) {
    fail(err)
  }
}

/**
 * @description 获取模板列表（条件+分页）
 * @param params 分页和搜索参数
 * @param success 成功回调
 * @param fail 失败回调
 */
export const getTemplateList = async (
  params: PageRequest,
  success: RequestCallback,
  fail: RequestCallback
) => {
  return handleRequest(
    http.get<PageDTO<ImportTemplateList>>(`${currBaseUrl}/list`, params, { showLoading: true }),
    success,
    fail
  )
}

/**
 * @description 获取指定模板详情
 * @param id 模板ID
 * @param success 成功回调
 * @param fail 失败回调
 */
export const getTemplateDetail = async (
  id: string,
  success: RequestCallback,
  fail: RequestCallback
) => {
  return handleRequest(
    http.get<ImportTemplateDetail>(`${currBaseUrl}/download/${id}`, {}, { showLoading: true }),
    success,
    fail
  )
}

/**
 * @description 新增模板
 * @param params 模板数据对象
 * @param success 成功回调
 * @param fail 失败回调
 */
export const importTemplate = async (
  params: ImportTemplateForm,
  success: RequestCallback,
  fail: RequestCallback
) => {
  // 使用 FormData 处理文件上传
  const formData = new FormData()

  // 添加文件
  if (params.file) {
    formData.append('file', params.file)
  }

  // 添加其他字段
  if (params.templateName) formData.append('templateName', params.templateName)
  if (params.templateCode) formData.append('templateCode', params.templateCode)
  if (params.saveType) formData.append('saveType', params.saveType)
  if (params.remark) formData.append('remark', params.remark)
  if (params.status !== undefined) formData.append('status', params.status.toString())

  return handleRequest(
    http.post<string>(`${currBaseUrl}/import`, formData, {
      showLoading: true,
      headers: {
        'Content-Type': 'multipart/form-data'
      }
    }),
    success,
    fail
  )
}

/**
 * @description 修改指定模板
 * @param id 模板ID
 * @param params 模板数据对象
 * @param success 成功回调
 * @param fail 失败回调
 */
export const updateTemplate = async (
  id: string,
  params: ImportTemplateForm,
  success: RequestCallback,
  fail: RequestCallback
) => {
  // 使用 FormData 处理文件上传
  const formData = new FormData()

  // 添加文件
  if (params.file) {
    formData.append('file', params.file)
  }

  // 添加其他字段
  if (params.templateName) formData.append('templateName', params.templateName)
  if (params.templateCode) formData.append('templateCode', params.templateCode)
  if (params.saveType) formData.append('saveType', params.saveType)
  if (params.remark) formData.append('remark', params.remark)
  if (params.status !== undefined) formData.append('status', params.status.toString())
  if (params.savePath) formData.append('savePath', params.savePath)

  return handleRequest(
    http.put<string>(`${currBaseUrl}/update/${id}`, formData, {
      showLoading: true,
      headers: {
        'Content-Type': 'multipart/form-data'
      }
    }),
    success,
    fail
  )
}

/**
 * @description 删除指定模板
 * @param id 模板ID
 * @param success 成功回调
 * @param fail 失败回调
 */
export const deleteTemplate = async (
  id: string,
  success: RequestCallback,
  fail: RequestCallback
) => {
  return handleRequest(
    http.delete<string>(`${currBaseUrl}/delete/${id}`, {}, { showLoading: true }),
    success,
    fail
  )
}
