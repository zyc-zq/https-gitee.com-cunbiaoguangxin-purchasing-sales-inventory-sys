/*
 * @Author: f1-duanhong 1271736670@qq.com
 * @Date: 2025-10-29 07:53:32
 * @LastEditors: f1-duanhong 1271736670@qq.com
 * @LastEditTime: 2025-10-29 08:32:12
 * @FilePath: \psi-frontend\src\apis\warehouse\inventory\index.ts
 * @Description: 仓库管理-库存查询接口
 */

export interface Request {
  /**
   * 商品品牌
   */
  goodsBrand?: string
  /**
   * 商品类别ID
   */
  goodsCategoryId?: string
  /**
   * 商品类别（可选）
   */
  goodsCategoryName?: string
  /**
   * 商品条码
   */
  goodsCode?: string
  /**
   * 商品ID
   */
  goodsId?: string
  /**
   * 商品名称（可选）
   */
  goodsName?: string
  /**
   * 商品编号
   */
  goodsNumber?: string
  /**
   * 商品型号
   */
  goodsSpec?: string
  /**
   * 查询页码
   */
  pageIndex?: number
  /**
   * 查询条数
   */
  pageSize?: number
  /**
   * 库存类型：0-常规库存，1-非零库存，2-预警库存
   */
  stockState?: number
  /**
   * 仓库id
   */
  warehouseId?: string[]
  /**
   * 仓库信息（可选）
   */
  warehouseNames?: string[]
  [property: string]: any
}

export interface InventoryItem {
  id: string
  goodsId: string
  goodsName: string
  goodsNumber: string
  goodsSpec: string
  goodsBrand: string
  goodsCode: string
  categoryId: string
  categoryName: string
  goodsUnit: string
  remark: string
  totalStock: number
  stockState: number
  warehouseRecords: WarehouseRecord[]
  createTime: string
  updateTime: string
}

export interface WarehouseRecord {
  warehouseId: string
  warehouseName: string
  stockCount: number
  minStock: number
  maxStock: number
  warning: boolean
}

export interface ResponseData {
  rows: InventoryItem[]
  total: number
  pageIndex: number
  pageSize: number
  warehouseColumns?: WarehouseColumn[]
}

export interface WarehouseColumn {
  key: string
  name: string
  warehouseId: string
}

/**
 * @description 获取库存列表（条件+分页）
 * @param params 字典分页和搜索参数
 */
export function getInventoryList(
  params?: Request
): Promise<{ code: number; data: ResponseData; message: string }> {
  // 模拟网络延迟
  return new Promise((resolve) => {
    setTimeout(() => {
      // 模拟分页参数
      const pageIndex = params?.pageIndex || 1
      const pageSize = params?.pageSize || 30

      // 根据搜索条件过滤数据
      let filteredData = [...mockInventoryData]

      if (params?.goodsName) {
        filteredData = filteredData.filter((item) => item.goodsName.includes(params.goodsName!))
      }

      if (params?.goodsNumber) {
        filteredData = filteredData.filter((item) => item.goodsNumber.includes(params.goodsNumber!))
      }

      if (params?.goodsBrand) {
        filteredData = filteredData.filter((item) => item.goodsBrand === params.goodsBrand)
      }

      if (params?.goodsCategoryId) {
        filteredData = filteredData.filter((item) => item.categoryId === params.goodsCategoryId)
      }

      if (params?.stockState !== undefined) {
        filteredData = filteredData.filter((item) => item.stockState === params.stockState)
      }

      // 分页处理
      const startIndex = (pageIndex - 1) * pageSize
      const endIndex = startIndex + pageSize
      const pagedData = filteredData.slice(startIndex, endIndex)

      const response = {
        code: 200,
        data: {
          rows: pagedData,
          total: filteredData.length,
          pageIndex,
          pageSize,
          warehouseColumns: mockWarehouseColumns
        },
        message: '获取成功'
      }

      resolve(response)
    }, 500) // 模拟500ms网络延迟
  })
}

// 模拟仓库列数据
const mockWarehouseColumns: WarehouseColumn[] = [
  { key: 'wh1', name: '主仓库', warehouseId: 'warehouse_001' },
  { key: 'wh2', name: '分仓A', warehouseId: 'warehouse_002' },
  { key: 'wh3', name: '分仓B', warehouseId: 'warehouse_003' },
  { key: 'wh4', name: '电商仓', warehouseId: 'warehouse_004' }
]

// 模拟库存数据
const mockInventoryData: InventoryItem[] = [
  {
    id: 'inv_001',
    goodsId: 'goods_001',
    goodsName: 'iPhone 15 Pro',
    goodsNumber: 'APPLE-IP15P-256',
    goodsSpec: '256GB 深空黑',
    goodsBrand: 'Apple',
    goodsCode: '6921734976012',
    categoryId: 'cat_001',
    categoryName: '智能手机',
    goodsUnit: '台',
    remark: '最新款苹果手机',
    totalStock: 150,
    stockState: 0,
    createTime: '2024-01-15 10:30:00',
    updateTime: '2024-10-29 14:20:00',
    warehouseRecords: [
      {
        warehouseId: 'warehouse_001',
        warehouseName: '主仓库',
        stockCount: 80,
        minStock: 10,
        maxStock: 200,
        warning: false
      },
      {
        warehouseId: 'warehouse_002',
        warehouseName: '分仓A',
        stockCount: 40,
        minStock: 5,
        maxStock: 100,
        warning: false
      },
      {
        warehouseId: 'warehouse_003',
        warehouseName: '分仓B',
        stockCount: 30,
        minStock: 5,
        maxStock: 80,
        warning: false
      }
    ]
  },
  {
    id: 'inv_002',
    goodsId: 'goods_002',
    goodsName: '华为Mate 60',
    goodsNumber: 'HUAWEI-M60-512',
    goodsSpec: '512GB 雅川青',
    goodsBrand: 'Huawei',
    goodsCode: '6921734976029',
    categoryId: 'cat_001',
    categoryName: '智能手机',
    goodsUnit: '台',
    remark: '华为旗舰机型',
    totalStock: 200,
    stockState: 0,
    createTime: '2024-02-20 09:15:00',
    updateTime: '2024-10-28 16:45:00',
    warehouseRecords: [
      {
        warehouseId: 'warehouse_001',
        warehouseName: '主仓库',
        stockCount: 120,
        minStock: 20,
        maxStock: 300,
        warning: false
      },
      {
        warehouseId: 'warehouse_004',
        warehouseName: '电商仓',
        stockCount: 80,
        minStock: 10,
        maxStock: 150,
        warning: false
      }
    ]
  },
  {
    id: 'inv_003',
    goodsId: 'goods_003',
    goodsName: '小米14',
    goodsNumber: 'XIAOMI-14-256',
    goodsSpec: '256GB 黑色',
    goodsBrand: 'Xiaomi',
    goodsCode: '6921734976036',
    categoryId: 'cat_001',
    categoryName: '智能手机',
    goodsUnit: '台',
    remark: '性价比旗舰',
    totalStock: 300,
    stockState: 0,
    createTime: '2024-03-10 14:20:00',
    updateTime: '2024-10-29 09:30:00',
    warehouseRecords: [
      {
        warehouseId: 'warehouse_001',
        warehouseName: '主仓库',
        stockCount: 150,
        minStock: 30,
        maxStock: 400,
        warning: false
      },
      {
        warehouseId: 'warehouse_002',
        warehouseName: '分仓A',
        stockCount: 100,
        minStock: 15,
        maxStock: 200,
        warning: false
      },
      {
        warehouseId: 'warehouse_003',
        warehouseName: '分仓B',
        stockCount: 50,
        minStock: 10,
        maxStock: 100,
        warning: false
      }
    ]
  },
  {
    id: 'inv_004',
    goodsId: 'goods_004',
    goodsName: 'MacBook Air M2',
    goodsNumber: 'APPLE-MBA-M2-256',
    goodsSpec: '13寸 M2芯片 8G 256G',
    goodsBrand: 'Apple',
    goodsCode: '6921734976043',
    categoryId: 'cat_002',
    categoryName: '笔记本电脑',
    goodsUnit: '台',
    remark: '轻薄办公本',
    totalStock: 80,
    stockState: 0,
    createTime: '2024-04-05 11:00:00',
    updateTime: '2024-10-27 13:15:00',
    warehouseRecords: [
      {
        warehouseId: 'warehouse_001',
        warehouseName: '主仓库',
        stockCount: 50,
        minStock: 5,
        maxStock: 100,
        warning: false
      },
      {
        warehouseId: 'warehouse_004',
        warehouseName: '电商仓',
        stockCount: 30,
        minStock: 3,
        maxStock: 50,
        warning: false
      }
    ]
  },
  {
    id: 'inv_005',
    goodsId: 'goods_005',
    goodsName: '联想小新Pro16',
    goodsNumber: 'LENOVO-XP16-512',
    goodsSpec: 'i7 16G 512G RTX4050',
    goodsBrand: 'Lenovo',
    goodsCode: '6921734976050',
    categoryId: 'cat_002',
    categoryName: '笔记本电脑',
    goodsUnit: '台',
    remark: '高性能游戏本',
    totalStock: 45,
    stockState: 2, // 预警库存
    createTime: '2024-05-12 16:30:00',
    updateTime: '2024-10-29 10:00:00',
    warehouseRecords: [
      {
        warehouseId: 'warehouse_001',
        warehouseName: '主仓库',
        stockCount: 25,
        minStock: 10,
        maxStock: 60,
        warning: true
      },
      {
        warehouseId: 'warehouse_003',
        warehouseName: '分仓B',
        stockCount: 20,
        minStock: 5,
        maxStock: 40,
        warning: true
      }
    ]
  },
  {
    id: 'inv_006',
    goodsId: 'goods_006',
    goodsName: 'AirPods Pro 2',
    goodsNumber: 'APPLE-APP2',
    goodsSpec: '二代 降噪耳机',
    goodsBrand: 'Apple',
    goodsCode: '6921734976067',
    categoryId: 'cat_003',
    categoryName: '耳机',
    goodsUnit: '副',
    remark: '主动降噪蓝牙耳机',
    totalStock: 500,
    stockState: 0,
    createTime: '2024-06-18 08:45:00',
    updateTime: '2024-10-28 17:20:00',
    warehouseRecords: [
      {
        warehouseId: 'warehouse_001',
        warehouseName: '主仓库',
        stockCount: 200,
        minStock: 50,
        maxStock: 600,
        warning: false
      },
      {
        warehouseId: 'warehouse_002',
        warehouseName: '分仓A',
        stockCount: 150,
        minStock: 30,
        maxStock: 300,
        warning: false
      },
      {
        warehouseId: 'warehouse_004',
        warehouseName: '电商仓',
        stockCount: 150,
        minStock: 30,
        maxStock: 300,
        warning: false
      }
    ]
  },
  {
    id: 'inv_007',
    goodsId: 'goods_007',
    goodsName: '华为FreeBuds 5',
    goodsNumber: 'HUAWEI-FB5',
    goodsSpec: '陶瓷白',
    goodsBrand: 'Huawei',
    goodsCode: '6921734976074',
    categoryId: 'cat_003',
    categoryName: '耳机',
    goodsUnit: '副',
    remark: '半入耳式降噪',
    totalStock: 350,
    stockState: 0,
    createTime: '2024-07-22 13:10:00',
    updateTime: '2024-10-29 11:30:00',
    warehouseRecords: [
      {
        warehouseId: 'warehouse_001',
        warehouseName: '主仓库',
        stockCount: 200,
        minStock: 40,
        maxStock: 400,
        warning: false
      },
      {
        warehouseId: 'warehouse_003',
        warehouseName: '分仓B',
        stockCount: 150,
        minStock: 20,
        maxStock: 200,
        warning: false
      }
    ]
  },
  {
    id: 'inv_008',
    goodsId: 'goods_008',
    goodsName: 'iPad Air 5',
    goodsNumber: 'APPLE-IPA5-64',
    goodsSpec: '10.9寸 64G WLAN版',
    goodsBrand: 'Apple',
    goodsCode: '6921734976081',
    categoryId: 'cat_004',
    categoryName: '平板电脑',
    goodsUnit: '台',
    remark: '轻薄平板',
    totalStock: 120,
    stockState: 0,
    createTime: '2024-08-30 15:25:00',
    updateTime: '2024-10-26 14:40:00',
    warehouseRecords: [
      {
        warehouseId: 'warehouse_001',
        warehouseName: '主仓库',
        stockCount: 70,
        minStock: 10,
        maxStock: 150,
        warning: false
      },
      {
        warehouseId: 'warehouse_004',
        warehouseName: '电商仓',
        stockCount: 50,
        minStock: 8,
        maxStock: 80,
        warning: false
      }
    ]
  },
  {
    id: 'inv_009',
    goodsId: 'goods_009',
    goodsName: '三星Galaxy Tab S9',
    goodsNumber: 'SAMSUNG-TS9-256',
    goodsSpec: '11寸 8G 256G',
    goodsBrand: 'Samsung',
    goodsCode: '6921734976098',
    categoryId: 'cat_004',
    categoryName: '平板电脑',
    goodsUnit: '台',
    remark: '安卓旗舰平板',
    totalStock: 60,
    stockState: 1, // 非零库存
    createTime: '2024-09-05 10:50:00',
    updateTime: '2024-10-29 08:15:00',
    warehouseRecords: [
      {
        warehouseId: 'warehouse_001',
        warehouseName: '主仓库',
        stockCount: 40,
        minStock: 5,
        maxStock: 80,
        warning: false
      },
      {
        warehouseId: 'warehouse_002',
        warehouseName: '分仓A',
        stockCount: 20,
        minStock: 3,
        maxStock: 40,
        warning: false
      }
    ]
  },
  {
    id: 'inv_010',
    goodsId: 'goods_010',
    goodsName: 'Apple Watch Series 9',
    goodsNumber: 'APPLE-AWS9-45',
    goodsSpec: '45mm GPS版 午夜色',
    goodsBrand: 'Apple',
    goodsCode: '6921734976104',
    categoryId: 'cat_005',
    categoryName: '智能手表',
    goodsUnit: '只',
    remark: '最新款苹果手表',
    totalStock: 200,
    stockState: 0,
    createTime: '2024-10-10 09:00:00',
    updateTime: '2024-10-29 12:00:00',
    warehouseRecords: [
      {
        warehouseId: 'warehouse_001',
        warehouseName: '主仓库',
        stockCount: 100,
        minStock: 20,
        maxStock: 250,
        warning: false
      },
      {
        warehouseId: 'warehouse_003',
        warehouseName: '分仓B',
        stockCount: 60,
        minStock: 10,
        maxStock: 100,
        warning: false
      },
      {
        warehouseId: 'warehouse_004',
        warehouseName: '电商仓',
        stockCount: 40,
        minStock: 8,
        maxStock: 80,
        warning: false
      }
    ]
  }
]

// 生成更多测试数据（共50条）
for (let i = 11; i <= 50; i++) {
  const brands = [
    'Apple',
    'Huawei',
    'Xiaomi',
    'Samsung',
    'Lenovo',
    'Dell',
    'Sony',
    'Bose',
    'Anker',
    'Baseus'
  ]
  const categories = [
    { id: 'cat_001', name: '智能手机' },
    { id: 'cat_002', name: '笔记本电脑' },
    { id: 'cat_003', name: '耳机' },
    { id: 'cat_004', name: '平板电脑' },
    { id: 'cat_005', name: '智能手表' },
    { id: 'cat_006', name: '充电器' },
    { id: 'cat_007', name: '数据线' },
    { id: 'cat_008', name: '保护壳' }
  ]

  const brand = brands[Math.floor(Math.random() * brands.length)]
  const category = categories[Math.floor(Math.random() * categories.length)]
  const stockState = Math.floor(Math.random() * 3) // 0,1,2

  mockInventoryData.push({
    id: `inv_${i.toString().padStart(3, '0')}`,
    goodsId: `goods_${i.toString().padStart(3, '0')}`,
    goodsName: `${brand} 测试商品 ${i}`,
    goodsNumber: `${brand.toUpperCase().substring(0, 3)}-TEST-${i}`,
    goodsSpec: `规格${i} 颜色随机`,
    goodsBrand: brand,
    goodsCode: `6921734976${(100 + i).toString().padStart(3, '0')}`,
    categoryId: category.id,
    categoryName: category.name,
    goodsUnit: Math.random() > 0.5 ? '台' : '个',
    remark: `测试商品备注 ${i}`,
    totalStock: Math.floor(Math.random() * 500) + 10,
    stockState,
    createTime: `2024-${Math.floor(Math.random() * 12) + 1}-${Math.floor(Math.random() * 28) + 1} ${Math.floor(Math.random() * 24)}:${Math.floor(Math.random() * 60)}:00`,
    updateTime: '2024-10-29 00:00:00',
    warehouseRecords: [
      {
        warehouseId: 'warehouse_001',
        warehouseName: '主仓库',
        stockCount: Math.floor(Math.random() * 200) + 10,
        minStock: 5,
        maxStock: 300,
        warning: Math.random() > 0.8
      },
      {
        warehouseId: 'warehouse_002',
        warehouseName: '分仓A',
        stockCount: Math.floor(Math.random() * 150) + 5,
        minStock: 3,
        maxStock: 200,
        warning: Math.random() > 0.8
      },
      {
        warehouseId: 'warehouse_003',
        warehouseName: '分仓B',
        stockCount: Math.floor(Math.random() * 100) + 5,
        minStock: 2,
        maxStock: 150,
        warning: Math.random() > 0.8
      }
    ].filter((wh) => Math.random() > 0.3) // 随机移除一些仓库记录
  })
}
