/**
 * 单据编号管理
 */
  
  // 单据记录实体
  export interface DocumentNumberRecord {
    id: number;                    // 主键ID
    number_type: DocumentType;     // 单据类型
    number: number;                // 流水号数字
    create_time: string;           // 创建时间
    document_number?: string;      // 完整单据编号（前端显示用）
  }
  
  // 生成单据编号请求参数
  export interface GenerateDocumentNumberRequest {
    number_type: DocumentType;     // 单据类型
  }
  
  // 生成单据编号响应数据
  export interface GenerateDocumentNumberResponse {
    id: number;                    // 记录ID
    document_number: string;       // 生成的完整单据编号
    number_type: DocumentType;     // 单据类型
    number: number;                // 流水号
    create_time: string;           // 创建时间
  }
  
  // 查询单据记录请求参数
  export interface QueryDocumentRecordsRequest {
    number_type?: DocumentType;    // 单据类型（可选）
    page?: number;                 // 页码
    size?: number;                 // 每页大小
  }
  
  // 查询单据记录响应数据
  export interface QueryDocumentRecordsResponse {
    total: number;                 // 总记录数
    page: number;                  // 当前页码
    size: number;                  // 每页大小
    records: DocumentNumberRecord[]; // 记录列表
  }
  
  // 删除单据记录请求参数
  export interface DeleteDocumentRecordRequest {
    id: number;                    // 记录ID
  }
  
  // 删除单据记录响应数据
  export interface DeleteDocumentRecordResponse {
    success: boolean;              // 删除是否成功
    message?: string;              // 提示信息
  }
  
  // API响应基础结构
  export interface BaseResponse<T = any> {
    code: number;                  // 状态码
    message: string;               // 消息
    data?: T;                      // 数据
  }
  
  // 分页参数
  export interface PaginationParams {
    page: number;                  // 页码
    size: number;                  // 每页大小
  }
  
  // 单据类型选项
  export interface DocumentTypeOption {
    label: string;                 // 显示标签
    value: DocumentType;           // 值
  }
  
  // 单据类型分组
  export interface DocumentTypeGroup {
    label: string;                 // 分组标签
    children: DocumentTypeOption[]; // 分组下的选项
  }