import { defineStore } from 'pinia'

export interface PurchaseItem {
  // total price with tax
  tpt: number
  // ... other fields from table may exist
  [key: string]: any
}

export interface PurchaseBookData {
  headerForm: {
    supplier: string
    documentDate: string
    documentNumber: string
  }
  tableData: any[]
  isAudited: boolean
}

export interface PurchaseOrderData {
  headerForm: {
    supplier: string
    documentDate: string
    documentNumber: string
  }
  tableData: any[]
  isAudited: boolean
  isChecked: boolean
}

export const usePurchaseStore = defineStore('purchase', {
  state: () => ({
    items: [] as PurchaseItem[],
    // 采购订单数据
    purchaseBookData: null as PurchaseBookData | null,
    // 采购单数据
    purchaseOrderData: null as PurchaseOrderData | null
  }),
  getters: {
    getItems: (state) => state.items,
    getPurchaseBookData: (state) => state.purchaseBookData,
    getPurchaseOrderData: (state) => state.purchaseOrderData
  },
  actions: {
    setItems(items: PurchaseItem[]) {
      this.items = items
    },
    addItem(item: PurchaseItem) {
      this.items.push(item)
    },
    updateItem(index: number, item: Partial<PurchaseItem>) {
      if (index < 0 || index >= this.items.length) return
      this.items[index] = { ...this.items[index], ...item }
    },
    removeItem(index: number) {
      if (index < 0 || index >= this.items.length) return
      this.items.splice(index, 1)
    },
    reset() {
      this.items = []
    },
    // 保存采购订单数据
    savePurchaseBookData(data: PurchaseBookData) {
      this.purchaseBookData = data
    },
    // 清空采购订单数据
    clearPurchaseBookData() {
      this.purchaseBookData = null
    },
    // 保存采购单数据
    savePurchaseOrderData(data: PurchaseOrderData) {
      this.purchaseOrderData = data
    },
    // 清空采购单数据
    clearPurchaseOrderData() {
      this.purchaseOrderData = null
    }
  }
})


