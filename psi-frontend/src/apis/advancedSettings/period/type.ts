/**
 * 结账管理模块 - 类型定义
 */

export interface ApiResponse<T = any> {
  code: number
  message: string
  data?: T
  total?: number
}

export interface PeriodListQuery {
  page?: number
  size?: number
}

export interface PeriodItemDTO {
  id?: string
  settleDate: string
  operateTime: string
  operatorName?: string
}


