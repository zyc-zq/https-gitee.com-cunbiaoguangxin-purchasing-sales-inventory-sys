/*
 * @Author: f1-duanhong 1271736670@qq.com
 * @Date: 2025-10-25 22:59:12
 * @LastEditors: f1-duanhong 1271736670@qq.com
 * @LastEditTime: 2025-10-26 00:51:12
 * @FilePath: \psi-frontend\src\apis\sysmanage\dictionary\index.ts
 * @Description: 系统配置-字典管理相关接口
 */
import type { DicPageRequest, DicRequest, TypePageRequest, TypeRequest } from './type'

// 导出类型
export type { DicPageRequest, DicRequest, TypePageRequest, TypeRequest }

// 模拟字典类型数据
const mockDictionaryTypes = [
  {
    id: 1,
    code: 'USER_STATUS',
    name: '用户状态',
    remark: '系统用户状态字典',
    createTime: '2024-01-15 10:30:00'
  },
  {
    id: 2,
    code: 'GENDER',
    name: '性别',
    remark: '性别字典',
    createTime: '2024-01-16 14:20:00'
  },
  {
    id: 3,
    code: 'ORDER_STATUS',
    name: '订单状态',
    remark: '订单流程状态',
    createTime: '2024-01-17 09:15:00'
  },
  {
    id: 4,
    code: 'PRODUCT_CATEGORY',
    name: '产品分类',
    remark: '产品分类字典',
    createTime: '2024-01-18 16:45:00'
  },
  {
    id: 5,
    code: 'NOTICE_TYPE',
    name: '通知类型',
    remark: '系统通知类型',
    createTime: '2024-01-19 11:30:00'
  }
]

// 模拟字典数据
const mockDictionaries = [
  {
    id: 1,
    name: '启用',
    type_name: '用户状态',
    value: '1',
    remark: '用户正常使用状态',
    tid: 1,
    createTime: '2024-01-15 10:35:00'
  },
  {
    id: 2,
    name: '禁用',
    type_name: '用户状态',
    value: '0',
    remark: '用户被禁用状态',
    tid: 1,
    createTime: '2024-01-15 10:36:00'
  },
  {
    id: 3,
    name: '男',
    type_name: '性别',
    value: 'male',
    remark: '男性',
    tid: 2,
    createTime: '2024-01-16 14:25:00'
  },
  {
    id: 4,
    name: '女',
    type_name: '性别',
    value: 'female',
    remark: '女性',
    tid: 2,
    createTime: '2024-01-16 14:26:00'
  },
  {
    id: 5,
    name: '待支付',
    type_name: '订单状态',
    value: 'pending',
    remark: '订单等待支付',
    tid: 3,
    createTime: '2024-01-17 09:20:00'
  },
  {
    id: 6,
    name: '已支付',
    type_name: '订单状态',
    value: 'paid',
    remark: '订单已支付',
    tid: 3,
    createTime: '2024-01-17 09:21:00'
  },
  {
    id: 7,
    name: '已完成',
    type_name: '订单状态',
    value: 'completed',
    remark: '订单已完成',
    tid: 3,
    createTime: '2024-01-17 09:22:00'
  },
  {
    id: 8,
    name: '电子产品',
    type_name: '产品分类',
    value: 'electronics',
    remark: '电子类产品',
    tid: 4,
    createTime: '2024-01-18 16:50:00'
  },
  {
    id: 9,
    name: '服装',
    type_name: '产品分类',
    value: 'clothing',
    remark: '服装类产品',
    tid: 4,
    createTime: '2024-01-18 16:51:00'
  },
  {
    id: 10,
    name: '系统通知',
    type_name: '通知类型',
    value: 'system',
    remark: '系统级通知',
    tid: 5,
    createTime: '2024-01-19 11:35:00'
  }
]

/**
 * 字典
 */

/**
 * @description 获取字典列表（条件+分页）
 * @param params 字典分页和搜索参数
 */
export function getDictionaryList(params?: DicPageRequest) {
  return new Promise((resolve) => {
    setTimeout(() => {
      // 模拟搜索和分页
      let filteredData = [...mockDictionaries]

      // 模拟搜索条件过滤
      if (params?.name) {
        filteredData = filteredData.filter(item =>
          item.name.includes(params.name!)
        )
      }
      if (params?.value) {
        filteredData = filteredData.filter(item =>
          item.value.includes(params.value!)
        )
      }
      if (params?.tid) {
        filteredData = filteredData.filter(item =>
          item.tid === Number(params.tid)
        )
      }

      // 模拟分页
      const page = params?.pageIndex ? Number(params.pageIndex) : 1
      const limit = params?.pageSize ? Number(params.pageSize) : 10
      const startIndex = (page - 1) * limit
      const endIndex = startIndex + limit
      const pagedData = filteredData.slice(startIndex, endIndex)

      resolve({
        code: 200,
        message: '成功',
        data: pagedData,
        total: filteredData.length
      })
    }, 500)
  })
}

/**
 * @description 获取字典名称列表
 */
export function getDictionaryNames() {
  return new Promise((resolve) => {
    setTimeout(() => {
      const names = mockDictionaries.map(item => ({
        id: item.id,
        name: item.name,
        type_name: item.type_name
      }))

      resolve({
        code: 200,
        message: '成功',
        data: names
      })
    }, 300)
  })
}

/**
 * @description 新增字典
 * @param params 字典数据对象
 */
export function addDictionary(params: DicRequest) {
  return new Promise((resolve) => {
    setTimeout(() => {
      // 查找对应的字典类型ID
      const dictType = mockDictionaryTypes.find(type => type.name === params.type_name)

      const newDictionary = {
        id: mockDictionaries.length + 1,
        name: params.name,
        type_name: params.type_name,
        value: params.value,
        remark: params.remark || '',
        tid: dictType?.id || 0,
        createTime: new Date().toLocaleString('zh-CN')
      }

      mockDictionaries.push(newDictionary)

      resolve({
        code: 200,
        message: '新增成功',
        data: newDictionary
      })
    }, 500)
  })
}

/**
 * @description 修改字典
 * @param id 字典ID
 * @param params 字典数据对象
 */
export function updateDictionary(id: number, params: DicRequest) {
  return new Promise((resolve) => {
    setTimeout(() => {
      const index = mockDictionaries.findIndex(item => item.id === id)
      if (index !== -1) {
        // 查找对应的字典类型ID
        const dictType = mockDictionaryTypes.find(type => type.name === params.type_name)

        mockDictionaries[index] = {
          ...mockDictionaries[index],
          name: params.name,
          type_name: params.type_name,
          value: params.value,
          remark: params.remark || '',
          tid: dictType?.id || mockDictionaries[index].tid
        }

        resolve({
          code: 200,
          message: '修改成功',
          data: mockDictionaries[index]
        })
      } else {
        resolve({
          code: 404,
          message: '字典不存在'
        })
      }
    }, 500)
  })
}

/**
 * @description 删除字典
 * @param id 字典ID
 */
export function deleteDictionary(id: number) {
  return new Promise((resolve) => {
    setTimeout(() => {
      const index = mockDictionaries.findIndex(item => item.id === id)
      if (index !== -1) {
        mockDictionaries.splice(index, 1)
        resolve({
          code: 200,
          message: '删除成功'
        })
      } else {
        resolve({
          code: 404,
          message: '字典不存在'
        })
      }
    }, 500)
  })
}

/**
 * 字典类型
 */

/**
 * @description 获取字典类型列表（条件+分页）
 * @param params 字典类型分页和搜索参数
 */
export function getDictionaryTypeList(params?: TypePageRequest) {
  return new Promise((resolve) => {
    setTimeout(() => {
      // 模拟搜索和分页
      let filteredData = [...mockDictionaryTypes]

      // 模拟搜索条件过滤
      if (params?.name) {
        filteredData = filteredData.filter(item =>
          item.name.includes(params.name!)
        )
      }
      if (params?.code) {
        filteredData = filteredData.filter(item =>
          item.code.includes(params.code)
        )
      }

      // 模拟分页
      const page = params?.pageIndex ? Number(params.pageIndex) : 1
      const limit = params?.pageSize ? Number(params.pageSize) : 10
      const startIndex = (page - 1) * limit
      const endIndex = startIndex + limit
      const pagedData = filteredData.slice(startIndex, endIndex)

      resolve({
        code: 200,
        message: '成功',
        data: pagedData,
        total: filteredData.length
      })
    }, 500)
  })
}

/**
 * @description 获取字典类型名称列表
 */
export function getDictionaryTypeNames() {
  return new Promise((resolve) => {
    setTimeout(() => {
      const names = mockDictionaryTypes.map(item => ({
        id: item.id,
        name: item.name,
        code: item.code
      }))

      resolve({
        code: 200,
        message: '成功',
        data: names
      })
    }, 300)
  })
}

/**
 * @description 新增字典类型
 * @param params 字典类型数据对象
 */
export function addDictionaryType(params: TypeRequest) {
  return new Promise((resolve) => {
    setTimeout(() => {
      const newType = {
        id: mockDictionaryTypes.length + 1,
        code: params.code,
        name: params.name,
        remark: params.remark || '',
        createTime: new Date().toLocaleString('zh-CN')
      }

      mockDictionaryTypes.push(newType)

      resolve({
        code: 200,
        message: '新增成功',
        data: newType
      })
    }, 500)
  })
}

/**
 * @description 修改字典类型
 * @param id 字典类型ID
 * @param params 字典类型数据对象
 */
export function updateDictionaryType(id: number, params: TypeRequest) {
  return new Promise((resolve) => {
    setTimeout(() => {
      const index = mockDictionaryTypes.findIndex(item => item.id === id)
      if (index !== -1) {
        mockDictionaryTypes[index] = {
          ...mockDictionaryTypes[index],
          code: params.code,
          name: params.name,
          remark: params.remark || ''
        }

        resolve({
          code: 200,
          message: '修改成功',
          data: mockDictionaryTypes[index]
        })
      } else {
        resolve({
          code: 404,
          message: '字典类型不存在'
        })
      }
    }, 500)
  })
}

/**
 * @description 删除字典类型
 * @param id 字典类型ID
 */
export function deleteDictionaryType(id: number) {
  return new Promise((resolve) => {
    setTimeout(() => {
      const index = mockDictionaryTypes.findIndex(item => item.id === id)
      if (index !== -1) {
        // 同时删除该类型下的所有字典项
        const dictIndexes = mockDictionaries
          .map((item, index) => item.tid === id ? index : -1)
          .filter(index => index !== -1)
          .reverse() // 从后往前删除，避免索引变化

        dictIndexes.forEach(index => {
          mockDictionaries.splice(index, 1)
        })

        mockDictionaryTypes.splice(index, 1)
        resolve({
          code: 200,
          message: '删除成功'
        })
      } else {
        resolve({
          code: 404,
          message: '字典类型不存在'
        })
      }
    }, 500)
  })
}
