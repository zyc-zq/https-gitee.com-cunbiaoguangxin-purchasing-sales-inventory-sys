import { useHttp, DataUpType } from '@/plugins/http'
import type { ApiResponse } from '@/apis/type'

// 定义一个功能模块基础url，方便替换
const currBaseUrl = '/j3-purchase/purchase-note'

// 采购订单详情项
export interface PurchaseOrderInfoDTO {
  /** 辅助属性 */
  attr?: string
  /** 备注信息 */
  data?: string
  /** 折扣率 */
  discount?: number
  /** 折扣额 */
  dsc?: number
  /** 所属商品ID */
  goods: string
  /** 数量 */
  nums: number
  /** 单价 */
  price: number
  /** 税额 */
  tat?: number
  /** 税率 */
  tax?: number
  /** 金额 */
  total: number
  /** 价税合计 */
  tpt: number
  /** 单位 */
  unit: string
  /** 仓库ID */
  warehouse: string
}

// 新增采购订单请求参数
export interface PurchaseOrderAddDTO {
  /** 实际金额 */
  actual: number
  /** 到货时间 */
  arrival: string
  /** 备注信息 */
  data?: string
  /** 单据附件 */
  file?: string
  /** 物流信息 */
  logistics?: string
  /** 单据编号 */
  number: string
  /** 关联人员ID */
  people: string
  /** 采购订单详情列表 */
  purchaseNoteInfoDTOS?: PurchaseOrderInfoDTO[]
  /** 关联单据ID */
  source?: string
  /** 供应商ID */
  supplier: string
  /** 单据时间 */
  time: string
  /** 单据金额 */
  total: number
}

/**
 * 采购订单 API
 */
export class PurchaseOrderAPI {
  private static http = useHttp()

  /**
   * 新增采购订单
   * 接口路径: /j3-purchase/purchase-note/add
   * 请求方法: POST
   */
  static async addPurchaseOrder(
    data: PurchaseOrderAddDTO
  ): Promise<ApiResponse<string>> {
    try {
      // 验证必填字段
      this.validateRequiredFields(data)
      
      // 清理空值，确保数据格式正确
      const cleanData = this.cleanRequestData(data)
      
      // 验证清理后的数据
      if (!cleanData.purchaseNoteInfoDTOS || cleanData.purchaseNoteInfoDTOS.length === 0) {
        throw new Error('采购订单详情列表不能为空，请确保所有行的商品ID和仓库ID都已填写')
      }
      
      // 调试日志：打印请求数据
      console.log('采购订单请求数据:', JSON.stringify(cleanData, null, 2))
      
      const result = await this.http.post<string>(
        `${currBaseUrl}/add`,
        cleanData,
        {
          upType: DataUpType.json,
          showLoading: true
        }
      )
      return result
    } catch (error: any) {
      console.error('新增采购订单失败:', error)
      // 打印详细的错误信息
      if (error.response) {
        console.error('响应数据:', error.response.data)
        console.error('响应状态:', error.response.status)
      }
      throw error
    }
  }

  /**
   * 验证必填字段
   */
  private static validateRequiredFields(data: PurchaseOrderAddDTO): void {
    // 验证主对象必填字段
    if (!data.number || (typeof data.number === 'string' && data.number.trim() === '')) {
      throw new Error('单据编号不能为空')
    }
    if (!data.supplier || (typeof data.supplier === 'string' && data.supplier.trim() === '')) {
      throw new Error('供应商不能为空')
    }
    if (!data.people || (typeof data.people === 'string' && data.people.trim() === '')) {
      throw new Error('关联人员不能为空')
    }
    if (!data.time || (typeof data.time === 'string' && data.time.trim() === '')) {
      throw new Error('单据时间不能为空')
    }
    // arrival 可能是字符串或数字，需要先转换为字符串再验证
    const arrivalStr = data.arrival ? String(data.arrival).trim() : ''
    if (!arrivalStr) {
      throw new Error('到货时间不能为空')
    }

    // 验证详情列表
    if (!data.purchaseNoteInfoDTOS || data.purchaseNoteInfoDTOS.length === 0) {
      throw new Error('采购订单详情列表不能为空')
    }

    // 验证详情项必填字段
    data.purchaseNoteInfoDTOS.forEach((item, index) => {
      if (!item.goods || (typeof item.goods === 'string' && item.goods.trim() === '')) {
        throw new Error(`第 ${index + 1} 行的商品ID不能为空`)
      }
      if (!item.warehouse || (typeof item.warehouse === 'string' && item.warehouse.trim() === '')) {
        throw new Error(`第 ${index + 1} 行的仓库ID不能为空`)
      }
      if (!item.unit || (typeof item.unit === 'string' && item.unit.trim() === '')) {
        throw new Error(`第 ${index + 1} 行的单位不能为空`)
      }
    })
  }

  /**
   * 清理请求数据，移除可选字段的空值
   * 过滤掉无效的详情项（goods 或 warehouse 为空的项）
   * 转换日期格式为 YYYY-MM-DD
   * 将 ID 字段转换为字符串格式
   */
  private static cleanRequestData(data: PurchaseOrderAddDTO): any {
    const cleaned: any = {}
    
    // 必填字段列表（即使为空也要保留）
    const requiredFields = ['number', 'supplier', 'people', 'time', 'arrival', 'actual', 'total']
    
    // ID 字段列表（需要转换为字符串）
    const idFields = ['supplier', 'people', 'source']
    const detailIdFields = ['goods', 'warehouse'] // warehouse 是字符串类型，需要转换为字符串
    
    // 处理主对象
    Object.keys(data).forEach(key => {
      const value = (data as any)[key]
      const isRequired = requiredFields.includes(key)
      
      // 处理日期格式转换
      if (key === 'arrival' && value) {
        cleaned[key] = this.formatDate(value)
      } else if (key === 'time' && value) {
        cleaned[key] = this.formatDate(value)
      } else if (idFields.includes(key) && value !== undefined && value !== null) {
        // ID 字段转换为字符串
        cleaned[key] = String(value)
      } else if (isRequired) {
        // 如果是必填字段，直接保留
        cleaned[key] = value
      } else if (key === 'purchaseNoteInfoDTOS' && Array.isArray(value)) {
        // 处理嵌套数组：过滤掉无效项（goods 或 warehouse 为空的项）
        const validItems = value
          .filter(item => {
            // 只保留 goods 和 warehouse 都不为空的项
            const goods = item.goods
            const warehouse = item.warehouse
            const goodsStr = goods !== undefined && goods !== null ? String(goods).trim() : ''
            // warehouse 是字符串类型，检查是否不为空
            const warehouseStr = warehouse !== undefined && warehouse !== null ? String(warehouse).trim() : ''
            return goodsStr !== '' && warehouseStr !== ''
          })
          .map(item => {
            const cleanedItem: any = {}
            Object.keys(item).forEach(itemKey => {
              const itemValue = (item as any)[itemKey]
              // 详情项中的必填字段
              const detailRequiredFields = ['goods', 'nums', 'price', 'total', 'tpt', 'unit', 'warehouse']
              const isDetailRequired = detailRequiredFields.includes(itemKey)
              
              // ID 字段转换为字符串
              if (detailIdFields.includes(itemKey) && itemValue !== undefined && itemValue !== null) {
                cleanedItem[itemKey] = String(itemValue)
              } else if (isDetailRequired || (itemValue !== undefined && itemValue !== null && itemValue !== '')) {
                // 必填字段保留，可选字段移除空值
                cleanedItem[itemKey] = itemValue
              } else if (itemValue === 0 || itemValue === false) {
                // 保留数字 0 和 false
                cleanedItem[itemKey] = itemValue
              }
            })
            return cleanedItem
          })
        
        // 如果过滤后还有有效项，才添加到 cleaned 中
        if (validItems.length > 0) {
          cleaned[key] = validItems
        }
      } else if (value !== undefined && value !== null && value !== '') {
        // 可选字段：移除空字符串和 null/undefined
        cleaned[key] = value
      } else if (value === 0 || value === false || (Array.isArray(value) && value.length === 0)) {
        // 保留数字 0、false、空数组
        cleaned[key] = value
      }
    })
    
    return cleaned
  }

  /**
   * 格式化日期为 YYYY-MM-DD 格式
   */
  private static formatDate(dateValue: string | Date): string {
    if (!dateValue) return ''
    
    try {
      // 如果是 ISO 格式字符串（如 2025-11-17T16:00:00.000Z）
      if (typeof dateValue === 'string') {
        // 如果已经是 YYYY-MM-DD 格式，直接返回
        if (/^\d{4}-\d{2}-\d{2}$/.test(dateValue)) {
          return dateValue
        }
        
        // 如果是 ISO 格式，提取日期部分
        const date = new Date(dateValue)
        if (!isNaN(date.getTime())) {
          const year = date.getFullYear()
          const month = String(date.getMonth() + 1).padStart(2, '0')
          const day = String(date.getDate()).padStart(2, '0')
          return `${year}-${month}-${day}`
        }
      }
      
      // 如果是 Date 对象
      if (dateValue instanceof Date) {
        const year = dateValue.getFullYear()
        const month = String(dateValue.getMonth() + 1).padStart(2, '0')
        const day = String(dateValue.getDate()).padStart(2, '0')
        return `${year}-${month}-${day}`
      }
      
      return String(dateValue)
    } catch (error) {
      console.warn('日期格式转换失败:', dateValue, error)
      return String(dateValue)
    }
  }
}

