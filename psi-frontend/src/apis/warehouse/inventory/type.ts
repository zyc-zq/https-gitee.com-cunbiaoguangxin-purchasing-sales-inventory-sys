/**
 * PageDTO«库存列表对象»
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
  rows?: InventoryList[]
  /**
   * 总条数
   */
  total?: number
  [property: string]: any
}

/**
 * 库存列表对象
 */
export interface InventoryList {
  /**
   * 商品辅助属性信息
   */
  attrs?: CommodityAttributeDto[]
  /**
   * 商品品牌
   */
  brand?: string
  /**
   * 商品分类
   */
  categoryData?: CommodityType
  /**
   * 商品条码
   */
  code?: string
  /**
   * 商品ID
   */
  id?: string
  /**
   * 商品名称
   */
  name?: string
  /**
   * 商品编号
   */
  number?: string
  /**
   * 商品备注
   */
  remark?: string
  /**
   * 规格型号
   */
  spec?: string
  /**
   * 预警阈值
   */
  threshold?: number
  /**
   * 商品总库存数量
   */
  totalStock?: number
  /**
   * 商品单位
   */
  unit?: string
  /**
   * 仓库库存明细信息（没有辅助属性时）
   */
  warehouses?: WarehouseDto[]
  [property: string]: any
}

/**
 * 商品辅助属性对象
 */
export interface CommodityAttributeDto {
  /**
   * 商品属性条形码
   */
  attrCode?: string
  /**
   * 商品辅助属性ID（内部使用）
   */
  attrId?: string
  /**
   * 商品属性名称
   */
  attrName?: string
  /**
   * 所属商品ID（内部使用）
   */
  pid?: string
  /**
   * 该商品属性的总库存
   */
  totalStock?: number
  /**
   * 辅助属性的仓库库存明细
   */
  warehouses?: WarehouseDto[]
  [property: string]: any
}

/**
 * 存储信息对象
 */
export interface WarehouseDto {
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
export interface CommodityType {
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
 * PageDTO«商品库存详情数据对象»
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
  rows?: InventoryDetailDTO[]
  /**
   * 总条数
   */
  total?: number
  [property: string]: any
}

/**
 * 商品库存详情数据对象
 */
export interface InventoryDetailDTO {
  /**
   * 单据信息
   */
  costData?: DocumentInformation
  /**
   * 操作类型[0:减少|1:增加]
   */
  direction?: number
  /**
   * 仓储详情id
   */
  id?: string
  /**
   * 操作数量
   */
  nums?: number
  /**
   * 操作时间
   */
  time?: Date
  /**
   * 单据类型
   */
  type?: string
  [property: string]: any
}

/**
 * 单据信息
 */
export interface DocumentInformation {
  frameData?: Organization
  /**
   * 单据ID
   */
  id?: string
  /**
   * 单据编号
   */
  number?: string
  [property: string]: any
}

/**
 * 组织信息
 */
export interface Organization {
  /**
   * 组织ID
   */
  id?: string
  /**
   * 组织名称
   */
  name?: string
  [property: string]: any
}
