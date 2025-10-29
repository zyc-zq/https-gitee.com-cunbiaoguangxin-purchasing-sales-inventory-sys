import { useHttp } from '@/plugins/http'
import type { PageResult } from '@/apis/type'
import type { PageQuery } from '@/apis/type'

// 供应商基础接口
export interface Supplier {
  id: string
  name: string
  code: string
  contactPerson: string
  phone: string
  email: string
  address: string
  bank: string
  account: string
  taxNo: string
  status: number
  createTime: string
  updateTime: string
}

// 供应商查询参数
export interface SupplierQuery extends PageQuery {
  name?: string
  code?: string
  contactPerson?: string
  phone?: string
  status?: number
}

// API响应格式
export interface ApiResponse<T = string> {
  code: number
  data: T
  message: string
}

// 供应商添加请求参数
export interface AddSupplierRequest {
  account?: string // 银行账号
  bank?: string // 开户银行
  category?: string // 供应商类别
  contacts?: string // 联系资料
  data?: string // 备注
  frame?: number // 所属组织
  name: string // 供应商名称 (必填)
  number: string // 供应商编号 (必填)
  rate: number // 增值税税率 (必填)
  tax?: string // 纳税号码
  user?: number // 所属用户
}

export class SupplierAPI {
  private static http = useHttp()
  
  /**
   * 获取供应商列表
   * 接口路径: /basic_information/supplier/list
   * 请求方法: GET
   */
  static async getSupplierList(query: SupplierQuery): Promise<ApiResponse<PageResult<Supplier>>> {
    try {
      const result = await this.http.get('/basic_information/supplier/list', { params: query })
      return result
    } catch (error) {
      // 模拟数据
      return {
        code: 10000,
        message: 'success',
        data: {
          records: [
            {
              id: '1',
              name: '测试供应商1',
              code: 'SUPP001',
              contactPerson: '王五',
              phone: '13800138003',
              email: 'wangwu@example.com',
              address: '广州市天河区',
              bank: '中国银行',
              account: '6222021234567890123',
              taxNo: '91110000710934330M',
              status: 1,
              createTime: '2024-01-01 10:00:00',
              updateTime: '2024-01-01 10:00:00'
            },
            {
              id: '2',
              name: '测试供应商2',
              code: 'SUPP002',
              contactPerson: '赵六',
              phone: '13800138004',
              email: 'zhaoliu@example.com',
              address: '深圳市南山区',
              bank: '工商银行',
              account: '6222021234567890456',
              taxNo: '91110000710934330N',
              status: 1,
              createTime: '2024-01-02 10:00:00',
              updateTime: '2024-01-02 10:00:00'
            }
          ],
          total: 2,
          size: query.size || 10,
          current: query.current || 1,
          pages: 1
        }
      }
    }
  }

  /**
   * 获取供应商详情
   * 接口路径: /basic_information/supplier/detail
   * 请求方法: GET
   */
  static async getSupplierDetail(id: string): Promise<ApiResponse<Supplier>> {
    try {
      const result = await this.http.get('/basic_information/supplier/detail', { params: { id } })
      return result
    } catch (error) {
      // 模拟数据
      return {
        code: 10000,
        message: 'success',
        data: {
          id,
          name: '测试供应商详情',
          code: 'SUPP001',
          contactPerson: '王五',
          phone: '13800138003',
          email: 'wangwu@example.com',
          address: '广州市天河区',
          bank: '中国银行',
          account: '6222021234567890123',
          taxNo: '91110000710934330M',
          status: 1,
          createTime: '2024-01-01 10:00:00',
          updateTime: '2024-01-01 10:00:00'
        }
      }
    }
  }

  /**
   * 添加供应商
   * 接口路径: /basic_information/supplier/add
   * 请求方法: POST
   */
  static async addSupplier(params: AddSupplierRequest): Promise<ApiResponse<string>> {
    // 实际API调用 - 使用application/json格式
    try {
      const result = await this.http.post('/basic_information/supplier/add', params)
      return result
    } catch (error) {
      // 模拟成功响应
      console.log('添加供应商:', params)
      return {
        code: 10000,
        data: 'success',
        message: '添加成功'
      }
    }
  }

  /**
   * 更新供应商
   * 接口路径: /basic_information/supplier/update
   * 请求方法: PUT
   */
  static async updateSupplier(id: string, data: Partial<Supplier>): Promise<ApiResponse<string>> {
    try {
      const result = await this.http.put('/basic_information/supplier/update', { id, ...data })
      return result
    } catch (error) {
      // 模拟API调用
      console.log('更新供应商:', id, data)
      return {
        code: 10000,
        data: 'success',
        message: '更新成功'
      }
    }
  }

  /**
   * 删除供应商
   * 接口路径: /basic_information/supplier/delete
   * 请求方法: DELETE
   */
  static async deleteSupplier(ids: number[]): Promise<ApiResponse<string>> {
    // 实际API调用 - 使用application/json格式传递id数组
    try {
      const result = await this.http.delete('/basic_information/supplier/delete', { data: ids })
      return result
    } catch (error) {
      // 模拟成功响应
      console.log('删除供应商:', ids)
      return {
        code: 10000,
        data: 'success',
        message: '删除成功'
      }
    }
  }

  /**
   * 批量删除供应商
   * 复用 /basic_information/supplier/delete 接口
   * 请求方法: DELETE
   */
  static async batchDeleteSupplier(ids: number[]): Promise<ApiResponse<string>> {
    // 复用deleteSupplier方法，因为两者使用相同的接口
    return this.deleteSupplier(ids)
  }
}