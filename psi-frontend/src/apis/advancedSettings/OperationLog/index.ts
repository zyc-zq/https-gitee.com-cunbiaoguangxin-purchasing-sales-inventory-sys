import { useHttp } from '@/plugins/http'
import type { ApiResponse, LogListQuery, LogItemDTO } from './type'

/**
 * 获取日志列表（条件+分页）
 */
export function getLogList(params: LogListQuery) {
  const http = useHttp()
  const query: any = {
    info: params.info,
    user: params.user,
    startTime: params.startTime,
    endTime: params.endTime,
    pageIndex: params.page || 1,
    pageSize: params.size || 30
  }
  return http.get('/log/query-log', { params: query }) as unknown as Promise<ApiResponse<any>>
}

/**
 * 新增日志
 * NOTE: 并非页面必需，预留能力
 */
export function addLog(data: LogItemDTO) {
  const http = useHttp()
  return http.post('/log/logs', data) as unknown as Promise<ApiResponse>
}

/**
 * 清空日志
 * 路径对齐为 POST /oplog/clear
 */
export function clearLog() {
  const http = useHttp()
  return http.post('/log/clear', {}) as unknown as Promise<ApiResponse>
}

export default { getLogList, addLog, clearLog }


