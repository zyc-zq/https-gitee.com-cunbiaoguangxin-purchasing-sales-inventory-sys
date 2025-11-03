/**
 * 系统设置 API 接口
 * @file src/apis/advancedSettings/systemSettings/index.ts
 * @description 系统设置模块的 API 接口定义，包括获取和保存系统配置
 */

import { useHttp } from '@/plugins/http'

/**
 * 系统配置数据传输对象
 */
export interface SystemDTO {
  /** 配置项 ID */
  id?: string
  /** 配置名称 */
  name?: string
  /** 配置内容 */
  info?: string
  /** 备注信息 */
  remark?: string
}

/**
 * 保存配置请求数据格式
 */
export type SaveSystemRequest = SystemDTO[]

/**
 * 获取配置响应格式
 */
export interface SystemJsonVO {
  /** 状态码，10000 表示成功 */
  code: number
  /** 提示信息 */
  message: string
  /** 数据对象 */
  data?: SystemDTO[]
}

/**
 * 保存配置响应格式
 */
export interface SystemRespJsonVO {
  /** 状态码，10000 表示成功 */
  code: number
  /** 提示信息 */
  message: string
  /** 数据对象 */
  data?: number
}

/**
 * 获取系统配置信息
 * @description 调用后端 GET /getMsg 接口获取所有系统配置
 * @returns Promise<SystemJsonVO> 返回配置列表
 * 
 * @example
 * ```typescript
 * const response = await getSystemSettings()
 * if (response.code === 10000) {
 *   console.log('配置数据:', response.data)
 * }
 * ```
 */
export function getSystemSettings(): Promise<SystemJsonVO> {
  const http = useHttp()
  return http.get<SystemJsonVO>('/getMsg') as Promise<SystemJsonVO>
}

/**
 * 保存系统配置信息
 * @description 调用后端 PUT /system/putMsg 接口保存系统配置
 * @param configs 配置数据数组，根据 OpenAPI 规范是 SystemDTO 对象数组
 * @returns Promise<SystemRespJsonVO> 返回保存结果
 * 
 * @example
 * ```typescript
 * const configs = [
 *   {
 *     id: 'basic_system_name',
 *     name: '系统名称',
 *     info: '点可云进销存软件',
 *     remark: '系统基础配置'
 *   }
 * ]
 * const response = await saveSystemSettings(configs)
 * if (response.code === 10000) {
 *   console.log('保存成功')
 * }
 * ```
 */
export function saveSystemSettings(configs: SaveSystemRequest): Promise<SystemRespJsonVO> {
  const http = useHttp()
  return http.put<SystemRespJsonVO>('/system/putMsg', configs) as Promise<SystemRespJsonVO>
}

/**
 * 数据转换工具函数
 * @description 将前端表单数据转换为后端 API 格式
 */
export class SystemConfigTransformer {
  /**
   * 将前端表单数据转换为后端 API 格式
   * @param formData 前端表单数据
   * @returns SaveSystemRequest 后端 API 格式数据
   */
  static transformToApiFormat(formData: any): SaveSystemRequest {
    const configs: SaveSystemRequest = []
    
    // 基础信息配置
    if (formData.basic) {
      configs.push(
        { id: 'basic_system_name', name: '系统名称', info: formData.basic.systemName || '', remark: '系统基础配置' },
        { id: 'basic_company_name', name: '公司名称', info: formData.basic.companyName || '', remark: '公司基础信息' },
        { id: 'basic_filing_info', name: '备案信息', info: formData.basic.filingInfo || '', remark: '备案相关信息' },
        { id: 'basic_notice', name: '公告信息', info: formData.basic.notice || '', remark: '系统公告内容' }
      )
    }
    
    // 功能参数配置
    if (formData.function) {
      const func = formData.function
      configs.push(
        { id: 'func_auto_audit', name: '自动审核', info: func.autoAudit ? '1' : '0', remark: '是否启用自动审核' },
        { id: 'func_enable_tax', name: '启用税金', info: func.enableTax ? '1' : '0', remark: '是否启用税金计算' },
        { id: 'func_tax_rate', name: '税率', info: (func.taxRate || 13).toString(), remark: '增值税税率百分比' },
        { id: 'func_negative_inventory', name: '允许负库存', info: func.allowNegativeInventory ? '1' : '0', remark: '是否允许负库存' },
        { id: 'func_pricing_method', name: '计价方法', info: func.pricingMethod || '', remark: '商品计价方式' },
        { id: 'func_accounting_type', name: '核算类型', info: func.accountingType || '', remark: '库存核算方式' },
        { id: 'func_cost_rule', name: '成本规则', info: func.costRule || '', remark: '成本计算规则' },
        { id: 'func_quantity_decimal', name: '数量小数位数', info: (func.quantityDecimal || 2).toString(), remark: '数量显示小数位数' },
        { id: 'func_amount_decimal', name: '金额小数位数', info: (func.amountDecimal || 2).toString(), remark: '金额显示小数位数' },
        { id: 'func_report_days', name: '报表天数', info: (func.reportDays || 365).toString(), remark: '报表统计天数' }
      )
    }
    
    // 物流配置
    if (formData.logistics && Array.isArray(formData.logistics)) {
      formData.logistics.forEach((logistics: any) => {
        configs.push({
          id: `logistics_${logistics.key || ''}`,
          name: logistics.name || '',
          info: logistics.enabled ? '1' : '0',
          remark: `物流服务商${logistics.name || ''}的启用状态`
        })
      })
    }
    
    // 列表配置（品牌、单位、类别等）
    const listConfigs = [
      { key: 'brand', name: '商品品牌', data: formData.brand },
      { key: 'unit', name: '计量单位', data: formData.unit },
      { key: 'customer_category', name: '客户类别', data: formData.customerCategory },
      { key: 'customer_grade', name: '客户等级', data: formData.customerGrade },
      { key: 'supplier_category', name: '供应商类别', data: formData.supplierCategory }
    ]
    
    listConfigs.forEach(config => {
      if (config.data && Array.isArray(config.data)) {
        configs.push({
          id: `list_${config.key}`,
          name: config.name,
          info: JSON.stringify(config.data),
          remark: `${config.name}列表配置`
        })
      }
    })
    
    return configs
  }
  
  /**
   * 将后端 API 格式数据转换为前端表单数据
   * @param configs 后端 API 格式数据
   * @returns any 前端表单数据
   */
  static transformFromApiFormat(configs: SystemDTO[]): any {
    const formData: any = {
      basic: {},
      function: {},
      logistics: [],
      brand: [],
      unit: [],
      customerCategory: [],
      customerGrade: [],
      supplierCategory: []
    }
    
    configs.forEach(config => {
      const { id, name, info } = config
      
      if (!id || !info) return
      
      // 基础信息
      if (id.indexOf('basic_') === 0) {
        switch (id) {
          case 'basic_system_name':
            formData.basic.systemName = info
            break
          case 'basic_company_name':
            formData.basic.companyName = info
            break
          case 'basic_filing_info':
            formData.basic.filingInfo = info
            break
          case 'basic_notice':
            formData.basic.notice = info
            break
        }
      }
      
      // 功能参数
      else if (id.indexOf('func_') === 0) {
        switch (id) {
          case 'func_auto_audit':
            formData.function.autoAudit = info === '1'
            break
          case 'func_enable_tax':
            formData.function.enableTax = info === '1'
            break
          case 'func_tax_rate':
            formData.function.taxRate = parseInt(info) || 13
            break
          case 'func_negative_inventory':
            formData.function.allowNegativeInventory = info === '1'
            break
          case 'func_pricing_method':
            formData.function.pricingMethod = info
            break
          case 'func_accounting_type':
            formData.function.accountingType = info
            break
          case 'func_cost_rule':
            formData.function.costRule = info
            break
          case 'func_quantity_decimal':
            formData.function.quantityDecimal = parseInt(info) || 2
            break
          case 'func_amount_decimal':
            formData.function.amountDecimal = parseInt(info) || 2
            break
          case 'func_report_days':
            formData.function.reportDays = parseInt(info) || 365
            break
        }
      }
      
      // 物流配置
      else if (id.indexOf('logistics_') === 0) {
        const key = id.replace('logistics_', '')
        formData.logistics.push({
          key,
          name: name || '',
          enabled: info === '1'
        })
      }
      
      // 列表配置
      else if (id.indexOf('list_') === 0) {
        try {
          const listData = JSON.parse(info)
          const listKey = id.replace('list_', '')
          if (Array.isArray(listData)) {
            formData[listKey] = listData
          }
        } catch (e) {
          console.warn('解析列表配置失败:', id, info)
        }
      }
    })
    
    return formData
  }
}

export default {
  getSystemSettings,
  saveSystemSettings,
  SystemConfigTransformer
}