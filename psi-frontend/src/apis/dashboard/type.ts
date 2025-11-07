export interface DashboardStatisticsVO {
  dailySales: { amount: number; rate: number }
  dailyGross: { amount: number; rate: number }
  dailyCount: { amount: number; rate: number }
  dailyIncome: { amount: number; rate: number }
}

export type DashboardFunctionsVO = Array<{ label: string; to: string }>

export type DashboardSummaryVO = Array<{ label: string; value: number; to: string }>

export interface OverviewRangeQuery {
  // 采购单
  startDate: string
  endDate: string
}
export interface PurchaseReturnQuery {
  //采购退货单
  type: string
  startDate: string
  endDate: string
}
export interface SaleQuery {
  //销售单
  type: string
  startDate: string
  endDate: string
}
export interface SaleReturnQuery {
  //销售退货单
  type: string
}
export interface ReceiptQuery {
  //收款单
  type: string
}
export interface PaymentTrendQuery {
  //付款单
  type: string
  from: string
  to: string
}

export interface DashboardTrendVO {
  type: string
  list: Array<{ date: string; value: number }>
}

export interface DashboardStockVO {
  list: Array<{ name: string; value: number }>
}

export interface DashboardAssetsVO {
  list: Array<{ label: string; value: string; to: string }>
}

export interface DashboardFundsVO {
  list: Array<{ name: string; value: number }>
}
