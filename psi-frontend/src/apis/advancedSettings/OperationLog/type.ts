/**
 * 操作日志模块 - 类型定义
 */

export interface ApiResponse<T = any> {
  code: number
  message: string
  data?: T
  total?: number
}

export interface LogListQuery {
  info?: string
  user?: string
  startTime?: string
  endTime?: string
  page?: number
  size?: number
}

export interface LogItemDTO {
  id?: string
  time: string
  userName?: string
  userId?: string
  info: string
}


