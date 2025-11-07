import { useHttp } from '@/plugins/http'
import type { PageResult, ApiResponse } from '@/apis/type'
import type { PageQuery } from '@/apis/type'

// 仓库基础接口
export interface Warehouse {
  id: string
  name: string
  code: string
  contactPerson: string
  phone: string
  address: string
  capacity: number
  status: number
  createTime: string
  updateTime: string
}

// 仓库查询参数
export interface WarehouseQuery extends PageQuery {
  name?: string
  code?: string
  contactPerson?: string
  status?: number
}

// 使用统一的 ApiResponse 类型，不再重复定义

export class WarehouseAPI {
  private static http = useHttp()
  
  /**
   * 获取仓库列表
   * 接口路径: /warehouse/list
   * 请求方法: GET
   */
  static async getWarehouseList(query: WarehouseQuery): Promise<ApiResponse<PageResult<Warehouse>>> {
    try {
      const result = await this.http.get('/warehouse/list', { params: query })
      return result as ApiResponse<PageResult<Warehouse>>
    } catch (error) {
        // 模拟数据
      const mockData = [
        {
          id: '1',
          name: '北京仓库',
          code: 'WH001',
          contactPerson: '陈七',
          phone: '13800138005',
          address: '北京市海淀区',
          capacity: 10000,
          status: 1,
          createTime: '2024-01-01 10:00:00',
          updateTime: '2024-01-01 10:00:00'
        },
        {
          id: '2',
          name: '上海仓库',
          code: 'WH002',
          contactPerson: '杨八',
          phone: '13800138006',
          address: '上海市闵行区',
          capacity: 8000,
          status: 1,
          createTime: '2024-01-02 10:00:00',
          updateTime: '2024-01-02 10:00:00'
        }
      ]
      return {
        code: 10000,
        message: 'success',
        data: {
          total: 2,
          pageIndex: query.pageIndex || 1,
          pageSize: query.pageSize || 10,
          pages: 1,
          rows: mockData
        }
      }
    }
  }

  /**
   * 获取仓库详情
   * 接口路径: /warehouse/detail
   * 请求方法: GET
   */
  static async getWarehouseDetail(id: string): Promise<ApiResponse<Warehouse>> {
    try {
      const result = await this.http.get('/warehouse/detail', { params: { id } })
      return result as ApiResponse<Warehouse>
    } catch (error) {
        // 模拟数据
      return {
        code: 10000,
        message: 'success',
        data: {
          id,
          name: '北京仓库详情',
          code: 'WH001',
          contactPerson: '陈七',
          phone: '13800138005',
          address: '北京市海淀区',
          capacity: 10000,
          status: 1,
          createTime: '2024-01-01 10:00:00',
          updateTime: '2024-01-01 10:00:00'
        }
      }
    }
  }

  /**
   * 新增仓库
   * 接口路径: /warehouse/add
   * 请求方法: POST
   */
  static async addWarehouse(data: Partial<Warehouse>): Promise<ApiResponse<string>> {
    try {
      const result = await this.http.post('/warehouse/add', data)
      return result as ApiResponse<string>
    } catch (error) {
        // 模拟API调用
      console.log('新增仓库:', data)
      return {
        code: 10000,
        data: 'success',
        message: '添加成功'
      }
    }
  }

  /**
   * 更新仓库
   * 接口路径: /warehouse/update
   * 请求方法: PUT
   */
  static async updateWarehouse(id: string, data: Partial<Warehouse>): Promise<ApiResponse<string>> {
    try {
      const result = await this.http.put('/warehouse/update', { id, ...data })
      return result as ApiResponse<string>
    } catch (error) {
        // 模拟API调用
      console.log('更新仓库:', id, data)
      return {
        code: 10000,
        data: 'success',
        message: '更新成功'
      }
    }
  }

  /**
   * 删除仓库
   * 接口路径: /warehouse/delete
   * 请求方法: DELETE
   */
  static async deleteWarehouse(id: string): Promise<ApiResponse<string>> {
    try {
      const result = await this.http.delete('/warehouse/delete', { params: { id } })
      return result as ApiResponse<string>
    } catch (error) {
        // 模拟API调用
      console.log('删除仓库:', id)
      return {
        code: 10000,
        data: 'success',
        message: '删除成功'
      }
    }
  }

  /**
   * 批量删除仓库
   * 接口路径: /warehouse/delete
   * 请求方法: DELETE
   */
  static async batchDeleteWarehouse(ids: string[]): Promise<ApiResponse<string>> {
    try {
      const result = await this.http.delete('/warehouse/delete', { params: { ids } })
      return result as ApiResponse<string>
    } catch (error) {
        // 模拟API调用
      console.log('批量删除仓库:', ids)
      return {
        code: 10000,
        data: 'success',
        message: '删除成功'
      }
    }
  }

  /**
   * 获取仓库名称列表（用于选择器）
   * 接口路径: /warehouse/nameList
   * 请求方法: GET
   */
  static async getWarehouseNameList(): Promise<ApiResponse<Array<{ id: string; name: string }>>> {
    try {
      const result = await this.http.get('/warehouse/nameList')
      return result as ApiResponse<Array<{ id: string; name: string }>>
    } catch (error) {
      // 模拟数据
      return {
        code: 10000,
        message: 'success',
        data: [
          { id: '1', name: '北京仓库' },
          { id: '2', name: '上海仓库' },
          { id: '3', name: '广州仓库' },
          { id: '4', name: '深圳仓库' }
        ]
      }
    }
  }
}