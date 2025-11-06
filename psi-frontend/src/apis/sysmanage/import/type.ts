/**
 * 导入模板分页请求参数
 */
export interface PageRequest {
  /**
   * 查询页码
   */
  pageIndex?: number
  /**
   * 查询条数
   */
  pageSize?: number
  /**
   * 文件存储方式（字典值）
   */
  saveType?: string
  /**
   * 状态：0=未使用，1=使用中
   */
  status?: number
  /**
   * 模板编码
   */
  templateCode?: string
  /**
   * 模板名称关键词，模糊匹配
   */
  templateName?: string
  [property: string]: any
}

/**
 * 导入模板返回参数
 */
export interface ImportTemplateList {
  /**
   * 模板ID
   */
  id?: number
  /**
   * 备注
   */
  remark?: string
  /**
   * 文件存储方式
   */
  saveType?: string
  /**
   * 状态：0=未使用，1=使用中
   */
  status?: number
  /**
   * 模板编码
   */
  templateCode?: string
  /**
   * 模板名称
   */
  templateName?: string
  [property: string]: any
}

/**
 * 导入模板表单数据
 */
export interface ImportTemplateForm {
  /**
   * 数据状态
   */
  status?: number
  /**
   * 模板名称
   */
  templateName?: string
  /**
   * 模板编码
   */
  templateCode?: string
  /**
   * 文件存储方式
   */
  saveType?: string
  /**
   * 备注
   */
  remark?: string
  /**
   * 文件
   */
  file?: string
  [property: string]: any
}

/**
 * 导入模板下载响应数据
 */
export interface ImportTemplateDetail {
  /**
   * 下载URL
   */
  downloadUrl?: string
  /**
   * 模板ID
   */
  id?: string
  /**
   * 文件存储方式
   */
  saveType?: string
  /**
   * 模板编码
   */
  templateCode?: string
  /**
   * 模板名称
   */
  templateName?: string
  [property: string]: any
}
