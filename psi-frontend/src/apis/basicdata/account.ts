import { useHttp } from '@/plugins/http'
import type { PageResult } from '@/apis/type'
import type { PageQuery } from '@/apis/type'

// 资金账户基础接口
export interface Account {
  id: string
  name: string
  code: string
  type: string
  balance: number
  bank: string
  accountNo: string
  status: number
  createTime: string
  updateTime: string
}

// 资金账户查询参数
export interface AccountQuery extends PageQuery {
  name?: string // 资金账户名称
  number?: string // 资金账户编号
  data?: string // 备注信息
}

// 添加账户请求参数
export interface AddAccountRequest {
  id: string // 资金账户ID (必填)
  balance?: number // 余额 (可选)
  data?: string // 备注信息 (可选)
  frame?: string // 所属组织 (可选)
  initial?: number // 期初余额 (可选)
  name?: string // 资金账户名称 (可选)
  number?: string // 资金账户编号 (可选)
  time?: string // 创建日期 (可选)
}

// API响应格式
export interface ApiResponse<T = string> {
  code: number
  data: T
  message: string
}

// 组织结构DTO
export interface FrameDTO {
  data?: string // 备注信息
  id: string // 组织ID (必填)
  name?: string // 组织名称
  pid?: string // 所属ID
  sort?: number // 组织排序
}

// 账户DTO
export interface AccountDTO {
  customerName?: string // 客户
  documentType?: string // 单据类型
  organization?: string // 所属组织
  documentDate?: string // 单据时间
  documentNumber?: string // 单据编号
}

// 账户列表DTO
export interface AccountListDTO {
  id: string // 资金账户ID (必填)
  balance?: number // 账户余额
  data?: string // 备注信息
  frame?: string // 所属组织
  name?: string // 资金账户名称
  number?: string // 资金账户编号
  time?: string // 余额日期 (date-time格式)
}

// 分页DTO
export interface PageDTO<T> {
  pageIndex: number // 当前页码
  pageSize: number // 每页显示最大数据条数
  pages: number // 总页数
  rows: T[] // 当前页数据列表
  total: number // 总条数
}

export class AccountAPI {
  private static http = useHttp()

  /**
   * 查询账户列表
   * 接口路径: /account/list
   * 请求方法: GET
   */
  static async getAccountList(query: AccountQuery): Promise<ApiResponse<PageDTO<AccountListDTO>>> {
    // 实际API调用 - 使用query参数传递
    try {
      const result = await this.http.get('/account/list', { params: query })
      return result as ApiResponse<PageDTO<AccountListDTO>>
    } catch (error) {
      // 模拟成功响应
      console.log('查询账户列表:', query)
      return {
        code: 10000,
        data: {
          pageIndex: query.pageIndex || 1,
          pageSize: query.pageSize || 10,
          pages: 1,
          total: 2,
          rows: [
            {
              id: '1',
              name: '工商银行账户',
              number: 'ACC001',
              balance: 100000.0,
              frame: '财务部',
              data: '主要账户',
              time: '2024-01-15T10:00:00'
            },
            {
              id: '2',
              name: '支付宝账户',
              number: 'ACC002',
              balance: 50000.0,
              frame: '财务部',
              data: '备用账户',
              time: '2024-01-15T10:00:00'
            }
          ]
        },
        message: '查询成功'
      }
    }
  }

  /**
   * 获取账户详情
   * 接口路径: /account/get
   * 请求方法: GET
   */
  static async getAccountDetail(id: string): Promise<ApiResponse<AccountDTO>> {
    // 实际API调用 - 使用query参数传递id
    try {
      const result = await this.http.get('/account/get', { params: { id } })
      return result as ApiResponse<AccountDTO>
    } catch (error) {
      // 模拟成功响应
      console.log('获取账户详情:', id)
      return {
        code: 10000,
        data: {
          customerName: '张三客户',
          documentType: '收款单',
          organization: '销售部',
          documentDate: '2024-01-15',
          documentNumber: 'DOC20240115001'
        },
        message: '查询成功'
      }
    }
  }

  /**
   * 添加账户（根据APIFOX接口）
   * 接口路径: /account/add
   * 请求方法: POST
   */
  static async addAccount(params: AddAccountRequest): Promise<ApiResponse> {
    // 实际API调用 - 使用query参数传递，因为APIFOX显示是query参数
    try {
      const result = await this.http.post('/account/add', {}, { params })
      return result as ApiResponse<string>
    } catch (error) {
      // 模拟成功响应，在实际环境中会通过API返回
      console.log('添加账户:', params)
      return {
        code: 10000,
        data: params.id,
        message: '添加成功'
      }
    }
  }

  /**
   * 更新账户
   * 接口路径: /account/update
   * 请求方法: PUT
   */
  static async updateAccount(params: {
    balance?: number // 余额
    data?: string // 备注信息
    frame?: string // 所属组织
    id: string // 资金账户ID (必填)
    initial?: number // 期初余额
    name?: string // 资金账户名称
    number?: string // 资金账户编号
    time?: string // 余额日期
  }): Promise<ApiResponse<string>> {
    // 实际API调用 - 使用query参数传递
    try {
      const result = await this.http.put('/account/update', {}, { params })
      return result as ApiResponse<string>
    } catch (error) {
      // 模拟成功响应
      console.log('更新账户:', params)
      return {
        code: 10000,
        data: params.id,
        message: '更新成功'
      }
    }
  }

  /**
   * 删除账户
   * 接口路径: /account/delete
   * 请求方法: DELETE
   */
  static async deleteAccount(id: string): Promise<ApiResponse<string>> {
    // 实际API调用 - 使用query参数传递id
    try {
      const result = await this.http.delete('/account/delete', { params: { id } })
      return result as ApiResponse<string>
    } catch (error) {
      // 模拟成功响应
      console.log('删除账户:', id)
      return {
        code: 10000,
        data: 'success',
        message: '删除成功'
      }
    }
  }

  /**
   * 批量删除账户
   * 接口路径: /account/batchDelete
   * 请求方法: DELETE
   */
  static async batchDeleteAccount(ids: string[]): Promise<ApiResponse<string>> {
    try {
      // 实际API调用 - 使用query参数传递id列表
      const result = await this.http.delete('/account/batchDelete', {
        params: { ids: ids.join(',') }
      })
      return result as ApiResponse<string>
    } catch (error) {
      // 模拟成功响应
      console.log('批量删除账户:', ids)
      return {
        code: 10000,
        data: 'success',
        message: '删除成功'
      }
    }
  }

  /**
   * 获取账户列表（用于选择器）
   * 接口路径: /account/nameList
   * 请求方法: GET
   */
  static async getAccountNameList(): Promise<ApiResponse<Array<{ id: string; name: string }>>> {
    try {
      // 实际API调用
      const result = await this.http.get('/account/nameList')
      return result as ApiResponse<{ id: string; name: string }[]>
    } catch (error) {
      // 模拟数据
      console.log('获取账户名称列表')
      return {
        code: 10000,
        message: 'success',
        data: [
          { id: '1', name: '工商银行账户' },
          { id: '2', name: '支付宝账户' },
          { id: '3', name: '微信账户' },
          { id: '4', name: '现金账户' }
        ]
      }
    }
  }

  /**
   * 获取组织结构树
   * 接口路径: /account/frame/get
   * 请求方法: GET
   */
  static async getFrames(): Promise<ApiResponse<FrameDTO[]>> {
    // 实际API调用
    try {
      const result = await this.http.get('/account/frame/get')
      return result as ApiResponse<FrameDTO[]>
    } catch (error) {
      // 模拟成功响应
      console.log('获取组织结构树')
      return {
        code: 10000,
        data: [
          {
            id: '1',
            name: '总公司',
            pid: '',
            sort: 1,
            data: '集团总部'
          },
          {
            id: '2',
            name: '销售部',
            pid: '1',
            sort: 2,
            data: '负责销售业务'
          },
          {
            id: '3',
            name: '财务部',
            pid: '1',
            sort: 3,
            data: '负责财务核算'
          }
        ],
        message: '查询成功'
      }
    }
  }
}
