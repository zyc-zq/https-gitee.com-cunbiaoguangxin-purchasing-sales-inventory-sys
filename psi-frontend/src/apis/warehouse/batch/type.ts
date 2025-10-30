/**
 * PageDTO«批次列表数据对象»
 */
export interface PageDTO {
  /**
   * 当前页码
   */
  pageIndex?: number
  /**
   * 总页数
   */
  pages?: number
  /**
   * 每页显示最大数据条数
   */
  pageSize?: number
  /**
   * 当前页数据列表
   */
  rows?: BatchDTO[]
  /**
   * 总条数
   */
  total?: number
  [property: string]: any
}

/**
 * 批次列表数据对象
 */
export interface BatchDTO {
  /**
   * 批次产品[0:关闭|1:启用]
   */
  batch?: number
  /**
   * 批次号列表
   */
  batches?: BatchNumber[]
  /**
   * 商品品牌
   */
  brand?: string
  /**
   * 商品类别
   */
  categoryData?: Type
  /**
   * 商品类别id（内部使用）
   */
  categoryId?: number
  /**
   * 商品条码
   */
  code?: string
  /**
   * 商品id（内部使用）
   */
  id?: number
  /**
   * 商品名称
   */
  name?: string
  /**
   * 商品编号
   */
  number?: string
  /**
   * 保质期（天）
   */
  protect?: number
  /**
   * 商品备注
   */
  remark?: string
  /**
   * 规格型号
   */
  spec?: string
  /**
   * 库存阈值
   */
  threshold?: number
  /**
   * 库存数量
   */
  totalStock?: number
  /**
   * 商品单位
   */
  unit?: string
  /**
   * 仓库库存信息（非批次产品使用）
   */
  warehouses?: WarehouseDTO[]
  [property: string]: any
}

/**
 * 批次号对象
 */
export interface BatchNumber {
  /**
   * 批次单据信息列表
   */
  batchDocuments?: BatchDocumentInfo[]
  /**
   * 批次号
   */
  batchNumber?: string
  /**
   * 批次号ID
   */
  id?: number
  /**
   * 库存数量
   */
  totalStock?: number
  /**
   * 仓库库存明细
   */
  warehouses?: WarehouseDTO[]
  [property: string]: any
}

/**
 * 批次单据信息
 */
export interface BatchDocumentInfo {
  /**
   * 批次号
   */
  batch?: number
  /**
   * 到期日期
   */
  expireDate?: string
  /**
   * 批次单据ID
   */
  id?: number
  /**
   * 名称
   */
  name?: string
  /**
   * 生产日期
   */
  produceDate?: string
  /**
   * 保质期
   */
  protect?: number
  /**
   * 总库存数量
   */
  totalStock?: number
  /**
   * 仓库库存明细
   */
  warehouses?: WarehouseDTO[]
  [property: string]: any
}

/**
 * 存储信息对象
 */
export interface WarehouseDTO {
  /**
   * 商品辅助属性ID（内部使用）
   */
  attrId?: string
  /**
   * 所属商品ID（内部使用）
   */
  goodsId?: string
  /**
   * 库存数量
   */
  stockNum?: number
  /**
   * 所属存储ID
   */
  storedRecordId?: string
  /**
   * 所属仓库ID
   */
  warehouseId?: string
  /**
   * 所属仓库名称
   */
  warehouseName?: string
  [property: string]: any
}

/**
 * 商品类别
 */
export interface Type {
  /**
   * 备注信息
   */
  data?: string
  /**
   * 商品类别id
   */
  id?: string
  /**
   * 类别名称
   */
  name?: string
  /**
   * 所属类别
   */
  pid?: string
  /**
   * 类别排序
   */
  sort?: number
  [property: string]: any
}

/**
 * 详情
 */

/**
 * PageDTO«批次查询详情数据对象»
 */
export interface DetailPageDTO {
  /**
   * 当前页码
   */
  pageIndex?: number
  /**
   * 总页数
   */
  pages?: number
  /**
   * 每页显示最大数据条数
   */
  pageSize?: number
  /**
   * 当前页数据列表
   */
  rows?: BatchDetailDTO[]
  /**
   * 总条数
   */
  total?: number
  [property: string]: any
}

/**
 * 批次查询详情数据对象
 */
export interface BatchDetailDTO {
  /**
   * 所属组织
   */
  frame?: string
  /**
   * 操作类型
   */
  info?: string
  /**
   * 单据编号
   */
  number?: string
  /**
   * 操作数量
   */
  nums?: number
  /**
   * pid所属批次id(查询使用)
   */
  pid?: string
  /**
   * 操作时间（毫秒时间戳）
   */
  time?: Date
  /**
   * 单据类型
   */
  type?: string
  [property: string]: any
}
