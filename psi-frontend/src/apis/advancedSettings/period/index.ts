import { useHttp } from '@/plugins/http'
import type { ApiResponse, PeriodListQuery } from './type'

/**
 * 获取结账记录列表（条件 + 分页）
 * 约定接口：GET /period
 * - query: pageIndex, pageSize
 * - 返回结构兼容两类：
 *   1) data: { pageIndex, pageSize, total, rows }
 *   2) data: PeriodItemDTO[]（或 data 缺省，直接 total 字段）
 */
export function getPeriodList(params: PeriodListQuery) {
  const http = useHttp()
  const query = {
    pageIndex: params.page || 1,
    pageSize: params.size || 30
  }
  return http.get('/period', { params: query }) as unknown as Promise<ApiResponse<any>>
}

/**
 * 结账
 * 约定接口：POST /period/settle
 * - body: { date: 'YYYY-MM-DD' }
 */
export function settlePeriod(date: string) {
  const http = useHttp()
  return http.post('/periods/save', { date }) as unknown as Promise<ApiResponse>
}

/**
 * 反结账
 * 约定接口：POST /period/reverse
 */
export function reversePeriod() {
  const http = useHttp()
  return http.post('/period/reverse', {}) as unknown as Promise<ApiResponse>
}

export default {
  getPeriodList,
  settlePeriod,
  reversePeriod
}


