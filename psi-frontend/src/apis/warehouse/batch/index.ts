/*
 * @Author: f1-duanhong 1271736670@qq.com
 * @Date: 2025-10-29 23:20:00
 * @LastEditors: f1-duanhong 1271736670@qq.com
 * @LastEditTime: 2025-10-29 23:43:50
 * @FilePath: \psi-frontend\src\apis\warehouse\batch\index.ts
 * @Description: 仓库管理-批次查询接口
 */
import type {
  PageDTO,
  BatchDTO,
  BatchNumber,
  BatchDocumentInfo,
  WarehouseDTO,
  Type,
  DetailPageDTO,
  BatchDetailDTO
} from './type'

export interface Request {
  /**
   * 批次ID
   */
  batchId?: number
  /**
   * 批次号码
   */
  batchNumber?: string
  /**
   * 批次类型：0-常规批次，1-非零批次，2-预警批次
   */
  batchState?: number
  /**
   * 商品品牌
   */
  goodsBrand?: string
  /**
   * 商品类别ID
   */
  goodsCategoryId?: number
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
  goodsId?: number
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
   * 生产日期
   */
  productDate?: string
  /**
   * 仓库ID
   */
  warehouseIds?: number[]
  /**
   * 仓库信息（可选）
   */
  warehouseName?: string[]
  [property: string]: any
}

export interface PageRequest {
  /**
   * 结束日期
   */
  endTime?: string
  /**
   * 单据编号
   */
  number?: string
  /**
   * 查询页码
   */
  pageIndex: number
  /**
   * 查询条数
   */
  pageSize: number
  /**
   * 批次pid(点开详情时的查询条件,内部使用)
   */
  pid: string
  /**
   * 开始日期
   */
  startTime?: string
  /**
   * 单据类型
   */
  type?: string[]
  [property: string]: any
}

/**
 * @description 获取批次列表（条件+分页）
 * @param params 批次查询参数
 */
export function getBatchList(
  params?: Request
): Promise<{ code: number; data: PageDTO; message: string }> {
  return new Promise((resolve) => {
    setTimeout(() => {
      // 模拟分页参数
      const pageIndex = params?.pageIndex || 1
      const pageSize = params?.pageSize || 30

      // 根据搜索条件过滤数据
      let filteredData = [...mockBatchData]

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
        filteredData = filteredData.filter((item) => item.categoryId === params.goodsCategoryId)
      }

      if (params?.batchState !== undefined) {
        filteredData = filteredData.filter((item) => {
          // 根据批次状态过滤
          if (params.batchState === 0) return true // 常规批次
          if (params.batchState === 1) return item.totalStock! > 0 // 非零批次
          if (params.batchState === 2) {
            // 预警批次：库存低于阈值
            return item.totalStock! < (item.threshold || 0)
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
          pages: Math.ceil(filteredData.length / pageSize)
        },
        message: '获取成功'
      }

      resolve(response)
    }, 500)
  })
}

/**
 * @description 获取指定批次详情数据
 * @param params 批次详情查询参数
 */
export function getBatchDetailList(
  params: PageRequest
): Promise<{ code: number; data: DetailPageDTO; message: string }> {
  return new Promise((resolve) => {
    setTimeout(() => {
      // 模拟分页参数
      const pageIndex = params?.pageIndex || 1
      const pageSize = params?.pageSize || 20

      // 根据搜索条件过滤数据
      let filteredData = [...mockBatchDetailData]

      // 按批次ID过滤
      if (params.pid) {
        filteredData = filteredData.filter((item) => item.pid === params.pid)
      }

      // 按单据编号过滤
      if (params.number) {
        filteredData = filteredData.filter((item) => item.number?.includes(params.number!))
      }

      // 按单据类型过滤
      if (params.type && params.type.length > 0) {
        filteredData = filteredData.filter((item) => params.type!.includes(item.type!))
      }

      // 按日期范围过滤
      if (params.startTime) {
        const startDate = new Date(params.startTime)
        filteredData = filteredData.filter((item) => new Date(item.time!) >= startDate)
      }

      if (params.endTime) {
        const endDate = new Date(params.endTime)
        endDate.setHours(23, 59, 59, 999)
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
    }, 500)
  })
}

// 模拟批次数据
const mockBatchData: BatchDTO[] = [
  {
    id: 1,
    name: 'iPhone 15 Pro',
    number: 'APPLE-IP15P-256',
    spec: '256GB 深空黑',
    brand: 'Apple',
    code: '6921734976012',
    categoryId: 1,
    categoryData: {
      id: '1',
      name: '智能手机',
      sort: 1
    },
    unit: '台',
    remark: '最新款苹果手机',
    totalStock: 150,
    threshold: 10,
    protect: 365,
    batch: 1,
    batches: [
      {
        id: 101,
        batchNumber: 'BATCH202410001',
        totalStock: 80,
        warehouses: [
          {
            warehouseId: 'warehouse_001',
            warehouseName: '主仓库',
            stockNum: 50,
            goodsId: '1'
          },
          {
            warehouseId: 'warehouse_002',
            warehouseName: '分仓A',
            stockNum: 30,
            goodsId: '1'
          }
        ],
        batchDocuments: [
          {
            id: 1001,
            name: '采购入库',
            produceDate: '2024-10-01',
            expireDate: '2025-10-01',
            protect: 365,
            totalStock: 50,
            batch: 101
          }
        ]
      },
      {
        id: 102,
        batchNumber: 'BATCH202410002',
        totalStock: 70,
        warehouses: [
          {
            warehouseId: 'warehouse_001',
            warehouseName: '主仓库',
            stockNum: 30,
            goodsId: '1'
          },
          {
            warehouseId: 'warehouse_003',
            warehouseName: '分仓B',
            stockNum: 40,
            goodsId: '1'
          }
        ],
        batchDocuments: [
          {
            id: 1002,
            name: '调拨入库',
            produceDate: '2024-10-05',
            expireDate: '2025-10-05',
            protect: 365,
            totalStock: 40,
            batch: 102
          }
        ]
      }
    ],
    warehouses: [
      {
        warehouseId: 'warehouse_001',
        warehouseName: '主仓库',
        stockNum: 80,
        goodsId: '1'
      },
      {
        warehouseId: 'warehouse_002',
        warehouseName: '分仓A',
        stockNum: 40,
        goodsId: '1'
      },
      {
        warehouseId: 'warehouse_003',
        warehouseName: '分仓B',
        stockNum: 30,
        goodsId: '1'
      }
    ]
  },
  {
    id: 2,
    name: '华为Mate 60',
    number: 'HUAWEI-M60-512',
    spec: '512GB 雅川青',
    brand: 'Huawei',
    code: '6921734976029',
    categoryId: 1,
    categoryData: {
      id: '1',
      name: '智能手机',
      sort: 1
    },
    unit: '台',
    remark: '华为旗舰机型',
    totalStock: 200,
    threshold: 20,
    protect: 365,
    batch: 1,
    batches: [
      {
        id: 201,
        batchNumber: 'BATCH202410003',
        totalStock: 120,
        warehouses: [
          {
            warehouseId: 'warehouse_001',
            warehouseName: '主仓库',
            stockNum: 80,
            goodsId: '2'
          },
          {
            warehouseId: 'warehouse_004',
            warehouseName: '电商仓',
            stockNum: 40,
            goodsId: '2'
          }
        ],
        batchDocuments: [
          {
            id: 2001,
            name: '采购入库',
            produceDate: '2024-10-10',
            expireDate: '2025-10-10',
            protect: 365,
            totalStock: 80,
            batch: 201
          }
        ]
      }
    ],
    warehouses: [
      {
        warehouseId: 'warehouse_001',
        warehouseName: '主仓库',
        stockNum: 120,
        goodsId: '2'
      },
      {
        warehouseId: 'warehouse_004',
        warehouseName: '电商仓',
        stockNum: 80,
        goodsId: '2'
      }
    ]
  },
  {
    id: 3,
    name: 'MacBook Air M2',
    number: 'APPLE-MBA-M2-256',
    spec: '13寸 M2芯片 8G 256G',
    brand: 'Apple',
    code: '6921734976043',
    categoryId: 2,
    categoryData: {
      id: '2',
      name: '笔记本电脑',
      sort: 2
    },
    unit: '台',
    remark: '轻薄办公本',
    totalStock: 80,
    threshold: 5,
    protect: 730,
    batch: 1,
    batches: [
      {
        id: 301,
        batchNumber: 'BATCH202410004',
        totalStock: 50,
        warehouses: [
          {
            warehouseId: 'warehouse_001',
            warehouseName: '主仓库',
            stockNum: 30,
            goodsId: '3'
          },
          {
            warehouseId: 'warehouse_004',
            warehouseName: '电商仓',
            stockNum: 20,
            goodsId: '3'
          }
        ],
        batchDocuments: [
          {
            id: 3001,
            name: '采购入库',
            produceDate: '2024-10-15',
            expireDate: '2026-10-15',
            protect: 730,
            totalStock: 30,
            batch: 301
          }
        ]
      }
    ],
    warehouses: [
      {
        warehouseId: 'warehouse_001',
        warehouseName: '主仓库',
        stockNum: 50,
        goodsId: '3'
      },
      {
        warehouseId: 'warehouse_004',
        warehouseName: '电商仓',
        stockNum: 30,
        goodsId: '3'
      }
    ]
  },
  {
    id: 4,
    name: 'AirPods Pro 2',
    number: 'APPLE-APP2',
    spec: '二代 降噪耳机',
    brand: 'Apple',
    code: '6921734976067',
    categoryId: 3,
    categoryData: {
      id: '3',
      name: '耳机',
      sort: 3
    },
    unit: '副',
    remark: '主动降噪蓝牙耳机',
    totalStock: 500,
    threshold: 50,
    protect: 365,
    batch: 1,
    batches: [
      {
        id: 401,
        batchNumber: 'BATCH202410005',
        totalStock: 300,
        warehouses: [
          {
            warehouseId: 'warehouse_001',
            warehouseName: '主仓库',
            stockNum: 150,
            goodsId: '4'
          },
          {
            warehouseId: 'warehouse_002',
            warehouseName: '分仓A',
            stockNum: 100,
            goodsId: '4'
          },
          {
            warehouseId: 'warehouse_004',
            warehouseName: '电商仓',
            stockNum: 50,
            goodsId: '4'
          }
        ],
        batchDocuments: [
          {
            id: 4001,
            name: '采购入库',
            produceDate: '2024-10-20',
            expireDate: '2025-10-20',
            protect: 365,
            totalStock: 150,
            batch: 401
          }
        ]
      }
    ],
    warehouses: [
      {
        warehouseId: 'warehouse_001',
        warehouseName: '主仓库',
        stockNum: 200,
        goodsId: '4'
      },
      {
        warehouseId: 'warehouse_002',
        warehouseName: '分仓A',
        stockNum: 150,
        goodsId: '4'
      },
      {
        warehouseId: 'warehouse_004',
        warehouseName: '电商仓',
        stockNum: 150,
        goodsId: '4'
      }
    ]
  },
  {
    id: 5,
    name: '联想小新Pro16',
    number: 'LENOVO-XP16-512',
    spec: 'i7 16G 512G RTX4050',
    brand: 'Lenovo',
    code: '6921734976050',
    categoryId: 2,
    categoryData: {
      id: '2',
      name: '笔记本电脑',
      sort: 2
    },
    unit: '台',
    remark: '高性能游戏本',
    totalStock: 45,
    threshold: 10,
    protect: 730,
    batch: 1,
    batches: [
      {
        id: 501,
        batchNumber: 'BATCH202410006',
        totalStock: 25,
        warehouses: [
          {
            warehouseId: 'warehouse_001',
            warehouseName: '主仓库',
            stockNum: 15,
            goodsId: '5'
          },
          {
            warehouseId: 'warehouse_003',
            warehouseName: '分仓B',
            stockNum: 10,
            goodsId: '5'
          }
        ],
        batchDocuments: [
          {
            id: 5001,
            name: '采购入库',
            produceDate: '2024-10-25',
            expireDate: '2026-10-25',
            protect: 730,
            totalStock: 15,
            batch: 501
          }
        ]
      }
    ],
    warehouses: [
      {
        warehouseId: 'warehouse_001',
        warehouseName: '主仓库',
        stockNum: 25,
        goodsId: '5'
      },
      {
        warehouseId: 'warehouse_003',
        warehouseName: '分仓B',
        stockNum: 20,
        goodsId: '5'
      }
    ]
  }
]

// 模拟批次详情数据
const mockBatchDetailData: BatchDetailDTO[] = [
  {
    pid: '101',
    frame: '总部仓库',
    info: '入库',
    number: 'PO20241001001',
    nums: 50,
    time: new Date('2024-10-01 10:30:00'),
    type: 'buy'
  },
  {
    pid: '101',
    frame: '总部仓库',
    info: '出库',
    number: 'SO20241002001',
    nums: -20,
    time: new Date('2024-10-02 14:15:00'),
    type: 'sell'
  },
  {
    pid: '101',
    frame: '分仓A',
    info: '入库',
    number: 'TR20241003001',
    nums: 30,
    time: new Date('2024-10-03 09:45:00'),
    type: 'swapEnter'
  },
  {
    pid: '102',
    frame: '总部仓库',
    info: '入库',
    number: 'PO20241005001',
    nums: 30,
    time: new Date('2024-10-05 11:10:00'),
    type: 'buy'
  },
  {
    pid: '102',
    frame: '分仓B',
    info: '入库',
    number: 'TR20241006001',
    nums: 40,
    time: new Date('2024-10-06 13:30:00'),
    type: 'swapEnter'
  },
  {
    pid: '201',
    frame: '总部仓库',
    info: '入库',
    number: 'PO20241010001',
    nums: 80,
    time: new Date('2024-10-10 09:15:00'),
    type: 'buy'
  },
  {
    pid: '201',
    frame: '电商仓',
    info: '入库',
    number: 'TR20241011001',
    nums: 40,
    time: new Date('2024-10-11 16:20:00'),
    type: 'swapEnter'
  },
  {
    pid: '301',
    frame: '总部仓库',
    info: '入库',
    number: 'PO20241015001',
    nums: 30,
    time: new Date('2024-10-15 14:00:00'),
    type: 'buy'
  },
  {
    pid: '301',
    frame: '电商仓',
    info: '入库',
    number: 'TR20241016001',
    nums: 20,
    time: new Date('2024-10-16 11:30:00'),
    type: 'swapEnter'
  },
  {
    pid: '401',
    frame: '总部仓库',
    info: '入库',
    number: 'PO20241020001',
    nums: 150,
    time: new Date('2024-10-20 08:45:00'),
    type: 'buy'
  }
]

// 生成更多批次详情测试数据
for (let i = 11; i <= 50; i++) {
  const pids = ['101', '102', '201', '301', '401', '501']
  const frames = ['总部仓库', '分仓A', '分仓B', '电商仓']
  const types = ['buy', 'sell', 'bre', 'sre', 'swapOut', 'swapEnter', 'entry', 'extry']
  const infos = ['入库', '出库']

  const pid = pids[Math.floor(Math.random() * pids.length)]
  const frame = frames[Math.floor(Math.random() * frames.length)]
  const type = types[Math.floor(Math.random() * types.length)]
  const info = infos[Math.floor(Math.random() * infos.length)]

  const baseDate = new Date('2024-10-01')
  const randomDays = Math.floor(Math.random() * 30)
  const randomDate = new Date(baseDate)
  randomDate.setDate(baseDate.getDate() + randomDays)

  // 随机时间
  const hours = Math.floor(Math.random() * 8) + 8
  const minutes = Math.floor(Math.random() * 60)
  randomDate.setHours(hours, minutes, 0, 0)

  mockBatchDetailData.push({
    pid,
    frame,
    info,
    number: `${getDocumentPrefix(type)}202410${randomDays.toString().padStart(2, '0')}${i.toString().padStart(3, '0')}`,
    nums:
      info === '入库' ? Math.floor(Math.random() * 100) + 1 : -(Math.floor(Math.random() * 50) + 1),
    time: randomDate,
    type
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
