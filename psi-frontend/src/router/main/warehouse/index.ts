/*
 * @Description: 仓库管理的路由
 */
const routes = [
  {
    path: '/inventory-query',
    name: 'InventoryQuery',
    meta: {
      label: '库存查询'
    },
    component: () => import('@/views/warehouse/inventory/InventoryQuery.vue')
  },
  {
    path: '/batch-query',
    name: 'BatchQuery',
    meta: {
      label: '批次查询'
    },
    component: () => import('@/views/status/404.vue')
  },
  {
    path: '/inventory-check',
    name: 'InventoryCheck',
    meta: {
      label: '库存盘点'
    },
    component: () => import('@/views/warehouse/check/InventoryCheck.vue')
  },
  {
    path: '/other-inbound',
    name: 'OtherInbound',
    meta: {
      label: '其他入库单'
    },
    component: () => import('@/views/warehouse/inbound/OtherInbound.vue')
  },
  {
    path: '/other-outbound',
    name: 'OtherOutbound',
    meta: {
      label: '其他出库单'
    },
    component: () => import('@/views/warehouse/outbound/OtherOutbound.vue')
  },
  {
    path: '/transfer-order',
    name: 'TransferOrder',
    meta: {
      label: '调拨单'
    },
    component: () => import('@/views/warehouse/transfer/TransferOrder.vue')
  },
  {
      path: '/transfer-order-report',
      name: 'TransferOrderReport',
      meta: {
        label: '调拨单报表'
      },
      component: () => import('@/views/warehouse/transfer/TransferOrderReport.vue')
    },
  {
    path: '/other-inbound-report',
    name: 'OtherInboundReport',
    meta: {
      label: '其他入库单报表'
    },
    component: () => import('@/views/warehouse/inbound/OtherInboundReport.vue')
  },
  {
    path: '/other-outbound-report',
    name: 'OtherOutboundReport',
    meta: {
      label: '其他出库单报表'
    },
    component: () => import('@/views/warehouse/outbound/OtherOutboundReport.vue')
  },
  // 单据管理子菜单
  {
    path: '/warehouse/outbound-order',
    name: 'WarehouseOutboundOrder',
    meta: {
      label: '出库单'
    },
    component: () => import('@/views/warehouse/document/OutboundOrder.vue')
  },
  {
    path: '/warehouse/inbound-order',
    name: 'WarehouseInboundOrder',
    meta: {
      label: '入库单'
    },
    component: () => import('@/views/warehouse/document/InboundOrder.vue')
  },
  {
    path: '/warehouse/transfer-order',
    name: 'WarehouseTransferOrder',
    meta: {
      label: '调拨单'
    },
    component: () => import('@/views/warehouse/document/TransferOrder.vue')
  },
  {
    path: '/warehouse/inventory-check-order',
    name: 'WarehouseInventoryCheckOrder',
    meta: {
      label: '盘点单'
    },
    component: () => import('@/views/warehouse/document/InventoryCheckOrder.vue')
  },
  {
    path: '/warehouse/assemble-disassemble',
    name: 'WarehouseAssembleDisassemble',
    meta: {
      label: '组装拆卸单'
    },
    component: () => import('@/views/warehouse/document/AssembleDisassemble.vue')
  },
  // 账户管理子菜单
  {
    path: '/warehouse/transfer-account',
    name: 'WarehouseTransferAccount',
    meta: {
      label: '转账单'
    },
    component: () => import('@/views/warehouse/account/TransferAccount.vue')
  }
]

export default routes
