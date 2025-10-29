/*
 * @Author: f1-duanhong 1271736670@qq.com
 * @Date: 2025-10-29 07:53:32
 * @LastEditors: f1-duanhong 1271736670@qq.com
 * @LastEditTime: 2025-10-29 21:06:42
 * @FilePath: \psi-frontend\src\apis\warehouse\inventory\index.ts
 * @Description: 仓库管理-库存查询接口
 */
import type {
  PageDTO,
  InventoryList,
  CommodityAttributeDto,
  WarehouseDto,
  CommodityType,
  DetailPageDTO,
  InventoryDetailDTO,
  DocumentInformation,
  Organization,
  DetailRequest
} from './type'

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
   * 商品条码
   */
  goodsCode?: string
  /**
   * 商品名称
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
  [property: string]: any
}

export interface ResponseData {
  rows: InventoryList[]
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
): Promise<{ code: number; data: PageDTO; message: string }> {
  // 模拟网络延迟
  return new Promise((resolve) => {
    setTimeout(() => {
      // 模拟分页参数
      const pageIndex = params?.pageIndex || 1
      const pageSize = params?.pageSize || 30

      // 根据搜索条件过滤数据
      let filteredData = [...mockInventoryData]

      if (params?.goodsName) {
        filteredData = filteredData.filter((item) => item.name?.includes(params.goodsName!))
      }

      if (params?.goodsNumber) {
        filteredData = filteredData.filter((item) => item.number?.includes(params.goodsNumber!))
      }

      if (params?.goodsBrand) {
        filteredData = filteredData.filter((item) => item.brand === params.goodsBrand)
      }

      if (params?.goodsCategoryId) {
        filteredData = filteredData.filter(
          (item) => item.categoryData?.id === params.goodsCategoryId
        )
      }

      if (params?.stockState !== undefined) {
        filteredData = filteredData.filter((item) => {
          // 根据库存状态过滤
          if (params.stockState === 0) return true // 常规库存
          if (params.stockState === 1) return item.totalStock! > 0 // 非零库存
          if (params.stockState === 2) {
            // 预警库存：库存低于阈值或高于最大库存
            return (
              item.warehouses?.some(
                (wh) =>
                  wh.stockNum! < (item.threshold || 0) ||
                  wh.stockNum! > (item.threshold || Infinity)
              ) || false
            )
          }
          return true
        })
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
          pages: Math.ceil(filteredData.length / pageSize),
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

// 模拟库存数据 - 符合实际的 InventoryList 接口
const mockInventoryData: InventoryList[] = [
  {
    id: 'goods_001',
    name: 'iPhone 15 Pro',
    number: 'APPLE-IP15P-256',
    spec: '256GB 深空黑',
    brand: 'Apple',
    code: '6921734976012',
    categoryData: {
      id: 'cat_001',
      name: '智能手机',
      sort: 1
    },
    unit: '台',
    remark: '最新款苹果手机',
    totalStock: 150,
    threshold: 10,
    attrs: [
      {
        attrId: 'attr_001_1',
        attrName: '256GB 深空黑',
        attrCode: 'APPLE-IP15P-256-BLACK',
        totalStock: 80,
        warehouses: [
          {
            warehouseId: 'warehouse_001',
            warehouseName: '主仓库',
            stockNum: 50,
            goodsId: 'goods_001',
            attrId: 'attr_001_1'
          },
          {
            warehouseId: 'warehouse_002',
            warehouseName: '分仓A',
            stockNum: 30,
            goodsId: 'goods_001',
            attrId: 'attr_001_1'
          }
        ]
      },
      {
        attrId: 'attr_001_2',
        attrName: '512GB 银色',
        attrCode: 'APPLE-IP15P-512-SILVER',
        totalStock: 70,
        warehouses: [
          {
            warehouseId: 'warehouse_001',
            warehouseName: '主仓库',
            stockNum: 30,
            goodsId: 'goods_001',
            attrId: 'attr_001_2'
          },
          {
            warehouseId: 'warehouse_003',
            warehouseName: '分仓B',
            stockNum: 40,
            goodsId: 'goods_001',
            attrId: 'attr_001_2'
          }
        ]
      }
    ],
    warehouses: [
      {
        warehouseId: 'warehouse_001',
        warehouseName: '主仓库',
        stockNum: 80,
        goodsId: 'goods_001'
      },
      {
        warehouseId: 'warehouse_002',
        warehouseName: '分仓A',
        stockNum: 40,
        goodsId: 'goods_001'
      },
      {
        warehouseId: 'warehouse_003',
        warehouseName: '分仓B',
        stockNum: 30,
        goodsId: 'goods_001'
      }
    ]
  },
  {
    id: 'goods_002',
    name: '华为Mate 60',
    number: 'HUAWEI-M60-512',
    spec: '512GB 雅川青',
    brand: 'Huawei',
    code: '6921734976029',
    categoryData: {
      id: 'cat_001',
      name: '智能手机',
      sort: 1
    },
    unit: '台',
    remark: '华为旗舰机型',
    totalStock: 200,
    threshold: 20,
    warehouses: [
      {
        warehouseId: 'warehouse_001',
        warehouseName: '主仓库',
        stockNum: 120,
        goodsId: 'goods_002'
      },
      {
        warehouseId: 'warehouse_004',
        warehouseName: '电商仓',
        stockNum: 80,
        goodsId: 'goods_002'
      }
    ]
  },
  {
    id: 'goods_003',
    name: '小米14',
    number: 'XIAOMI-14-256',
    spec: '256GB 黑色',
    brand: 'Xiaomi',
    code: '6921734976036',
    categoryData: {
      id: 'cat_001',
      name: '智能手机',
      sort: 1
    },
    unit: '台',
    remark: '性价比旗舰',
    totalStock: 300,
    threshold: 30,
    warehouses: [
      {
        warehouseId: 'warehouse_001',
        warehouseName: '主仓库',
        stockNum: 150,
        goodsId: 'goods_003'
      },
      {
        warehouseId: 'warehouse_002',
        warehouseName: '分仓A',
        stockNum: 100,
        goodsId: 'goods_003'
      },
      {
        warehouseId: 'warehouse_003',
        warehouseName: '分仓B',
        stockNum: 50,
        goodsId: 'goods_003'
      }
    ]
  },
  {
    id: 'goods_004',
    name: 'MacBook Air M2',
    number: 'APPLE-MBA-M2-256',
    spec: '13寸 M2芯片 8G 256G',
    brand: 'Apple',
    code: '6921734976043',
    categoryData: {
      id: 'cat_002',
      name: '笔记本电脑',
      sort: 2
    },
    unit: '台',
    remark: '轻薄办公本',
    totalStock: 80,
    threshold: 5,
    warehouses: [
      {
        warehouseId: 'warehouse_001',
        warehouseName: '主仓库',
        stockNum: 50,
        goodsId: 'goods_004'
      },
      {
        warehouseId: 'warehouse_004',
        warehouseName: '电商仓',
        stockNum: 30,
        goodsId: 'goods_004'
      }
    ]
  },
  {
    id: 'goods_005',
    name: '联想小新Pro16',
    number: 'LENOVO-XP16-512',
    spec: 'i7 16G 512G RTX4050',
    brand: 'Lenovo',
    code: '6921734976050',
    categoryData: {
      id: 'cat_002',
      name: '笔记本电脑',
      sort: 2
    },
    unit: '台',
    remark: '高性能游戏本',
    totalStock: 45,
    threshold: 10,
    warehouses: [
      {
        warehouseId: 'warehouse_001',
        warehouseName: '主仓库',
        stockNum: 25,
        goodsId: 'goods_005'
      },
      {
        warehouseId: 'warehouse_003',
        warehouseName: '分仓B',
        stockNum: 20,
        goodsId: 'goods_005'
      }
    ]
  },
  {
    id: 'goods_006',
    name: 'AirPods Pro 2',
    number: 'APPLE-APP2',
    spec: '二代 降噪耳机',
    brand: 'Apple',
    code: '6921734976067',
    categoryData: {
      id: 'cat_003',
      name: '耳机',
      sort: 3
    },
    unit: '副',
    remark: '主动降噪蓝牙耳机',
    totalStock: 500,
    threshold: 50,
    warehouses: [
      {
        warehouseId: 'warehouse_001',
        warehouseName: '主仓库',
        stockNum: 200,
        goodsId: 'goods_006'
      },
      {
        warehouseId: 'warehouse_002',
        warehouseName: '分仓A',
        stockNum: 150,
        goodsId: 'goods_006'
      },
      {
        warehouseId: 'warehouse_004',
        warehouseName: '电商仓',
        stockNum: 150,
        goodsId: 'goods_006'
      }
    ]
  },
  {
    id: 'goods_007',
    name: '华为FreeBuds 5',
    number: 'HUAWEI-FB5',
    spec: '陶瓷白',
    brand: 'Huawei',
    code: '6921734976074',
    categoryData: {
      id: 'cat_003',
      name: '耳机',
      sort: 3
    },
    unit: '副',
    remark: '半入耳式降噪',
    totalStock: 350,
    threshold: 40,
    warehouses: [
      {
        warehouseId: 'warehouse_001',
        warehouseName: '主仓库',
        stockNum: 200,
        goodsId: 'goods_007'
      },
      {
        warehouseId: 'warehouse_003',
        warehouseName: '分仓B',
        stockNum: 150,
        goodsId: 'goods_007'
      }
    ]
  },
  {
    id: 'goods_008',
    name: 'iPad Air 5',
    number: 'APPLE-IPA5-64',
    spec: '10.9寸 64G WLAN版',
    brand: 'Apple',
    code: '6921734976081',
    categoryData: {
      id: 'cat_004',
      name: '平板电脑',
      sort: 4
    },
    unit: '台',
    remark: '轻薄平板',
    totalStock: 120,
    threshold: 10,
    warehouses: [
      {
        warehouseId: 'warehouse_001',
        warehouseName: '主仓库',
        stockNum: 70,
        goodsId: 'goods_008'
      },
      {
        warehouseId: 'warehouse_004',
        warehouseName: '电商仓',
        stockNum: 50,
        goodsId: 'goods_008'
      }
    ]
  },
  {
    id: 'goods_009',
    name: '三星Galaxy Tab S9',
    number: 'SAMSUNG-TS9-256',
    spec: '11寸 8G 256G',
    brand: 'Samsung',
    code: '6921734976098',
    categoryData: {
      id: 'cat_004',
      name: '平板电脑',
      sort: 4
    },
    unit: '台',
    remark: '安卓旗舰平板',
    totalStock: 60,
    threshold: 5,
    warehouses: [
      {
        warehouseId: 'warehouse_001',
        warehouseName: '主仓库',
        stockNum: 40,
        goodsId: 'goods_009'
      },
      {
        warehouseId: 'warehouse_002',
        warehouseName: '分仓A',
        stockNum: 20,
        goodsId: 'goods_009'
      }
    ]
  },
  {
    id: 'goods_010',
    name: 'Apple Watch Series 9',
    number: 'APPLE-AWS9-45',
    spec: '45mm GPS版 午夜色',
    brand: 'Apple',
    code: '6921734976104',
    categoryData: {
      id: 'cat_005',
      name: '智能手表',
      sort: 5
    },
    unit: '只',
    remark: '最新款苹果手表',
    totalStock: 200,
    threshold: 20,
    warehouses: [
      {
        warehouseId: 'warehouse_001',
        warehouseName: '主仓库',
        stockNum: 100,
        goodsId: 'goods_010'
      },
      {
        warehouseId: 'warehouse_003',
        warehouseName: '分仓B',
        stockNum: 60,
        goodsId: 'goods_010'
      },
      {
        warehouseId: 'warehouse_004',
        warehouseName: '电商仓',
        stockNum: 40,
        goodsId: 'goods_010'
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
    { id: 'cat_001', name: '智能手机', sort: 1 },
    { id: 'cat_002', name: '笔记本电脑', sort: 2 },
    { id: 'cat_003', name: '耳机', sort: 3 },
    { id: 'cat_004', name: '平板电脑', sort: 4 },
    { id: 'cat_005', name: '智能手表', sort: 5 },
    { id: 'cat_006', name: '充电器', sort: 6 },
    { id: 'cat_007', name: '数据线', sort: 7 },
    { id: 'cat_008', name: '保护壳', sort: 8 }
  ]

  const brand = brands[Math.floor(Math.random() * brands.length)]
  const category = categories[Math.floor(Math.random() * categories.length)]

  const item: InventoryList = {
    id: `goods_${i.toString().padStart(3, '0')}`,
    name: `${brand} 测试商品 ${i}`,
    number: `${brand.toUpperCase().substring(0, 3)}-TEST-${i}`,
    spec: `规格${i} 颜色随机`,
    brand: brand,
    code: `6921734976${(100 + i).toString().padStart(3, '0')}`,
    categoryData: category,
    unit: Math.random() > 0.5 ? '台' : '个',
    remark: `测试商品备注 ${i}`,
    totalStock: Math.floor(Math.random() * 500) + 10,
    threshold: Math.floor(Math.random() * 20) + 5,
    warehouses: [
      {
        warehouseId: 'warehouse_001',
        warehouseName: '主仓库',
        stockNum: Math.floor(Math.random() * 200) + 10,
        goodsId: `goods_${i.toString().padStart(3, '0')}`
      },
      {
        warehouseId: 'warehouse_002',
        warehouseName: '分仓A',
        stockNum: Math.floor(Math.random() * 150) + 5,
        goodsId: `goods_${i.toString().padStart(3, '0')}`
      },
      {
        warehouseId: 'warehouse_003',
        warehouseName: '分仓B',
        stockNum: Math.floor(Math.random() * 100) + 5,
        goodsId: `goods_${i.toString().padStart(3, '0')}`
      }
    ].filter((wh) => Math.random() > 0.3) // 随机移除一些仓库记录
  }

  // 随机添加辅助属性
  if (Math.random() > 0.7) {
    item.attrs = [
      {
        attrId: `attr_${i}_1`,
        attrName: `颜色${i}-黑`,
        attrCode: `${item.number}-BLACK`,
        totalStock: Math.floor(item.totalStock! * 0.6),
        warehouses: item.warehouses!.map((wh) => ({
          ...wh,
          attrId: `attr_${i}_1`,
          stockNum: Math.floor(wh.stockNum! * 0.6)
        }))
      },
      {
        attrId: `attr_${i}_2`,
        attrName: `颜色${i}-白`,
        attrCode: `${item.number}-WHITE`,
        totalStock: Math.floor(item.totalStock! * 0.4),
        warehouses: item.warehouses!.map((wh) => ({
          ...wh,
          attrId: `attr_${i}_2`,
          stockNum: Math.floor(wh.stockNum! * 0.4)
        }))
      }
    ]
  }

  mockInventoryData.push(item)
}

export interface DetailRequest {
  /**
   * 商品属性ID
   */
  attrId: string
  /**
   * 单据编号
   */
  documentNumber?: string
  /**
   * 单据类型（可选多个）
   */
  documentTypes?: string[]
  /**
   * 结束日期
   */
  endDate?: Date
  /**
   * 商品ID
   */
  goodsId: string
  /**
   * 查询页码
   */
  pageIndex?: number
  /**
   * 查询条数
   */
  pageSize?: number
  /**
   * 开始日期
   */
  startDate?: Date
  [property: string]: any
}

/**
 * @description 获取库存详情列表（条件+分页）
 * @param params 详情查询参数
 */
export function getInventoryDetailList(
  params: DetailRequest
): Promise<{ code: number; data: DetailPageDTO; message: string }> {
  // 模拟网络延迟
  return new Promise((resolve) => {
    setTimeout(() => {
      // 模拟分页参数
      const pageIndex = params?.pageIndex || 1
      const pageSize = params?.pageSize || 20

      // 根据搜索条件过滤数据
      let filteredData = [...mockInventoryDetailData]

      // 按商品ID过滤
      if (params.goodsId) {
        filteredData = filteredData.filter((item) => item.goodsId === params.goodsId)
      }

      // 按商品属性ID过滤
      if (params.attrId) {
        filteredData = filteredData.filter((item) => item.attrId === params.attrId)
      }

      // 按单据编号过滤
      if (params.documentNumber) {
        filteredData = filteredData.filter((item) =>
          item.costData?.number?.includes(params.documentNumber!)
        )
      }

      // 按单据类型过滤
      if (params.documentTypes && params.documentTypes.length > 0) {
        filteredData = filteredData.filter((item) => params.documentTypes!.includes(item.type!))
      }

      // 按日期范围过滤
      if (params.startDate) {
        const startDate = new Date(params.startDate)
        filteredData = filteredData.filter((item) => new Date(item.time!) >= startDate)
      }

      if (params.endDate) {
        const endDate = new Date(params.endDate)
        endDate.setHours(23, 59, 59, 999) // 设置为当天结束时间
        filteredData = filteredData.filter((item) => new Date(item.time!) <= endDate)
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
          pages: Math.ceil(filteredData.length / pageSize)
        },
        message: '获取成功'
      }

      resolve(response)
    }, 500) // 模拟500ms网络延迟
  })
}

// 模拟库存详情数据
const mockInventoryDetailData: (InventoryDetailDTO & { goodsId: string; attrId: string })[] = [
  {
    id: 'detail_001',
    goodsId: 'goods_001',
    attrId: '',
    direction: 1, // 增加
    nums: 50,
    time: new Date('2024-10-01 10:30:00'),
    type: 'buy', // 采购单
    costData: {
      id: 'doc_001',
      number: 'PO20241001001',
      frameData: {
        id: 'org_001',
        name: '总部仓库'
      }
    }
  },
  {
    id: 'detail_002',
    goodsId: 'goods_001',
    attrId: '',
    direction: 0, // 减少
    nums: 20,
    time: new Date('2024-10-02 14:15:00'),
    type: 'sell', // 销售单
    costData: {
      id: 'doc_002',
      number: 'SO20241002001',
      frameData: {
        id: 'org_001',
        name: '总部仓库'
      }
    }
  },
  {
    id: 'detail_003',
    goodsId: 'goods_001',
    attrId: '',
    direction: 1, // 增加
    nums: 30,
    time: new Date('2024-10-03 09:45:00'),
    type: 'swapEnter', // 调拨单-入
    costData: {
      id: 'doc_003',
      number: 'TR20241003001',
      frameData: {
        id: 'org_002',
        name: '分仓A'
      }
    }
  },
  {
    id: 'detail_004',
    goodsId: 'goods_001',
    attrId: '',
    direction: 0, // 减少
    nums: 15,
    time: new Date('2024-10-04 16:20:00'),
    type: 'sre', // 销售退货单
    costData: {
      id: 'doc_004',
      number: 'SR20241004001',
      frameData: {
        id: 'org_001',
        name: '总部仓库'
      }
    }
  },
  {
    id: 'detail_005',
    goodsId: 'goods_001',
    attrId: '',
    direction: 1, // 增加
    nums: 40,
    time: new Date('2024-10-05 11:10:00'),
    type: 'bre', // 采购退货单
    costData: {
      id: 'doc_005',
      number: 'PR20241005001',
      frameData: {
        id: 'org_003',
        name: '分仓B'
      }
    }
  },
  {
    id: 'detail_006',
    goodsId: 'goods_001',
    attrId: '',
    direction: 0, // 减少
    nums: 25,
    time: new Date('2024-10-06 13:30:00'),
    type: 'swapOut', // 调拨单-出
    costData: {
      id: 'doc_006',
      number: 'TO20241006001',
      frameData: {
        id: 'org_001',
        name: '总部仓库'
      }
    }
  },
  {
    id: 'detail_007',
    goodsId: 'goods_001',
    attrId: '',
    direction: 1, // 增加
    nums: 60,
    time: new Date('2024-10-07 08:50:00'),
    type: 'entry', // 其它入库单
    costData: {
      id: 'doc_007',
      number: 'OI20241007001',
      frameData: {
        id: 'org_004',
        name: '电商仓'
      }
    }
  },
  {
    id: 'detail_008',
    goodsId: 'goods_001',
    attrId: '',
    direction: 0, // 减少
    nums: 35,
    time: new Date('2024-10-08 15:40:00'),
    type: 'extry', // 其它出库单
    costData: {
      id: 'doc_008',
      number: 'OE20241008001',
      frameData: {
        id: 'org_002',
        name: '分仓A'
      }
    }
  },
  {
    id: 'detail_009',
    goodsId: 'goods_001',
    attrId: 'attr_001_1',
    direction: 1, // 增加
    nums: 20,
    time: new Date('2024-10-09 10:00:00'),
    type: 'buy', // 采购单
    costData: {
      id: 'doc_009',
      number: 'PO20241009001',
      frameData: {
        id: 'org_001',
        name: '总部仓库'
      }
    }
  },
  {
    id: 'detail_010',
    goodsId: 'goods_001',
    attrId: 'attr_001_1',
    direction: 0, // 减少
    nums: 10,
    time: new Date('2024-10-10 14:25:00'),
    type: 'sell', // 销售单
    costData: {
      id: 'doc_010',
      number: 'SO20241010001',
      frameData: {
        id: 'org_001',
        name: '总部仓库'
      }
    }
  },
  {
    id: 'detail_011',
    goodsId: 'goods_002',
    attrId: '',
    direction: 1, // 增加
    nums: 80,
    time: new Date('2024-10-01 09:15:00'),
    type: 'buy', // 采购单
    costData: {
      id: 'doc_011',
      number: 'PO20241001002',
      frameData: {
        id: 'org_001',
        name: '总部仓库'
      }
    }
  },
  {
    id: 'detail_012',
    goodsId: 'goods_002',
    attrId: '',
    direction: 0, // 减少
    nums: 30,
    time: new Date('2024-10-02 16:30:00'),
    type: 'sell', // 销售单
    costData: {
      id: 'doc_012',
      number: 'SO20241002002',
      frameData: {
        id: 'org_004',
        name: '电商仓'
      }
    }
  },
  {
    id: 'detail_013',
    goodsId: 'goods_002',
    attrId: '',
    direction: 1, // 增加
    nums: 40,
    time: new Date('2024-10-03 11:20:00'),
    type: 'entry', // 其它入库单
    costData: {
      id: 'doc_013',
      number: 'OI20241003001',
      frameData: {
        id: 'org_001',
        name: '总部仓库'
      }
    }
  },
  {
    id: 'detail_014',
    goodsId: 'goods_003',
    attrId: '',
    direction: 1, // 增加
    nums: 100,
    time: new Date('2024-10-01 13:45:00'),
    type: 'buy', // 采购单
    costData: {
      id: 'doc_014',
      number: 'PO20241001003',
      frameData: {
        id: 'org_001',
        name: '总部仓库'
      }
    }
  },
  {
    id: 'detail_015',
    goodsId: 'goods_003',
    attrId: '',
    direction: 0, // 减少
    nums: 50,
    time: new Date('2024-10-02 15:10:00'),
    type: 'sell', // 销售单
    costData: {
      id: 'doc_015',
      number: 'SO20241002003',
      frameData: {
        id: 'org_002',
        name: '分仓A'
      }
    }
  }
]

// 生成更多测试数据（共100条）
for (let i = 16; i <= 100; i++) {
  const goodsIds = ['goods_001', 'goods_002', 'goods_003', 'goods_004', 'goods_005']
  const attrIds = ['', 'attr_001_1', 'attr_001_2', 'attr_002_1']
  const types = ['buy', 'sell', 'bre', 'sre', 'swapOut', 'swapEnter', 'entry', 'extry']
  const directions = [0, 1] // 0:减少, 1:增加
  const organizations = [
    { id: 'org_001', name: '总部仓库' },
    { id: 'org_002', name: '分仓A' },
    { id: 'org_003', name: '分仓B' },
    { id: 'org_004', name: '电商仓' }
  ]

  const goodsId = goodsIds[Math.floor(Math.random() * goodsIds.length)]
  const attrId = attrIds[Math.floor(Math.random() * attrIds.length)]
  const type = types[Math.floor(Math.random() * types.length)]
  const direction = directions[Math.floor(Math.random() * directions.length)]
  const org = organizations[Math.floor(Math.random() * organizations.length)]

  const baseDate = new Date('2024-10-01')
  const randomDays = Math.floor(Math.random() * 30) // 10月内的随机日期
  const randomDate = new Date(baseDate)
  randomDate.setDate(baseDate.getDate() + randomDays)

  // 随机时间
  const hours = Math.floor(Math.random() * 8) + 8 // 8:00-16:00
  const minutes = Math.floor(Math.random() * 60)
  randomDate.setHours(hours, minutes, 0, 0)

  mockInventoryDetailData.push({
    id: `detail_${i.toString().padStart(3, '0')}`,
    goodsId,
    attrId,
    direction,
    nums: Math.floor(Math.random() * 100) + 1,
    time: randomDate,
    type,
    costData: {
      id: `doc_${i.toString().padStart(3, '0')}`,
      number: `${getDocumentPrefix(type)}202410${randomDays.toString().padStart(2, '0')}${i.toString().padStart(3, '0')}`,
      frameData: org
    }
  })
}

// 获取单据类型前缀
function getDocumentPrefix(type: string): string {
  const prefixMap: Record<string, string> = {
    buy: 'PO', // 采购单
    sell: 'SO', // 销售单
    bre: 'PR', // 采购退货单
    sre: 'SR', // 销售退货单
    swapOut: 'TO', // 调拨单-出
    swapEnter: 'TI', // 调拨单-入
    entry: 'OI', // 其它入库单
    extry: 'OE' // 其它出库单
  }
  return prefixMap[type] || 'DOC'
}
