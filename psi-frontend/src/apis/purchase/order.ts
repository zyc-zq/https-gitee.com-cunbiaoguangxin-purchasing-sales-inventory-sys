import { useHttp, DataUpType } from '@/plugins/http'
import type { ApiResponse } from '@/apis/type'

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
  purchaseOrderInfoDTOList?: PurchaseOrderInfoDTO[]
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
   * 接口路径: /purchase-order/add
   * 请求方法: POST
   */
  static async addPurchaseOrder(
    data: PurchaseOrderAddDTO
  ): Promise<ApiResponse<string>> {
    try {
      const result = await this.http.post<PurchaseOrderAddDTO, ApiResponse<string>>(
        '/purchase-order/add',
        data,
        {
          upType: DataUpType.json,
          showLoading: true
        }
      )
      return result
    } catch (error) {
      console.error('新增采购订单失败:', error)
      throw error
    }
  }
}

