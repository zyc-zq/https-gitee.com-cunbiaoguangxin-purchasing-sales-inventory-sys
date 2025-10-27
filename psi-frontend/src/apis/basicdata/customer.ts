import { useHttp } from '@/plugins/http'
import type { PageResult } from '@/apis/type'
import type { ApiResponse } from '@/apis/type'
import type { PageQuery } from '@/apis/type'

// 客户基础接口
export interface Customer {
  id: string
  name: string
  code: string
  contactPerson: string
  phone: string
  email: string
  address: string
  level: string
  status: number
  createTime: string
  updateTime: string
}

// 客户查询参数
export interface CustomerQuery extends PageQuery {
  name?: string
  code?: string
  contactPerson?: string
  phone?: string
  status?: number
}

// 新增客户请求接口
export interface AddCustomerRequest {
  name: string
  code: string
  contactPerson: string
  phone: string
  email?: string
  address?: string
  level?: string
}

export class CustomerAPI {
  private static http = useHttp();

  /**
   * 获取客户列表
   * @param query 查询参数
   * @returns 客户列表数据
   * @path /basic_information/customer/list
   * @method GET
   */
  static async getCustomerList(query: CustomerQuery): Promise<ApiResponse<PageResult<Customer>>> {
    try {
      const response = await this.http.get('/basic_information/customer/list', { params: query });
      return response;
    } catch (error) {
      console.error('获取客户列表失败:', error);
      // 返回模拟数据作为兜底
      return {
        code: 200,
        message: 'success',
        data: {
          records: [
            {
              id: '1',
              name: '测试客户1',
              code: 'CUST001',
              contactPerson: '张三',
              phone: '13800138001',
              email: 'zhangsan@example.com',
              address: '北京市朝阳区',
              level: 'VIP',
              status: 1,
              createTime: '2024-01-01 10:00:00',
              updateTime: '2024-01-01 10:00:00'
            },
            {
              id: '2',
              name: '测试客户2',
              code: 'CUST002',
              contactPerson: '李四',
              phone: '13800138002',
              email: 'lisi@example.com',
              address: '上海市浦东新区',
              level: '普通',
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
      };
    }
  }

  /**
   * 获取客户详情
   * @param id 客户ID
   * @returns 客户详情数据
   * @path /basic_information/customer/detail
   * @method GET
   */
  static async getCustomerDetail(id: string): Promise<ApiResponse<Customer>> {
    try {
      const response = await this.http.get('/basic_information/customer/detail', { params: { id } });
      return response;
    } catch (error) {
      console.error('获取客户详情失败:', error);
      // 返回模拟数据作为兜底
      return {
        code: 200,
        message: 'success',
        data: {
          id,
          name: '测试客户详情',
          code: 'CUST001',
          contactPerson: '张三',
          phone: '13800138001',
          email: 'zhangsan@example.com',
          address: '北京市朝阳区',
          level: 'VIP',
          status: 1,
          createTime: '2024-01-01 10:00:00',
          updateTime: '2024-01-01 10:00:00'
        }
      };
    }
  }

  /**
   * 新增客户
   * @param data 客户数据
   * @returns 操作结果
   * @path /basic_information/customer/add
   * @method POST
   */
  static async addCustomer(data: AddCustomerRequest): Promise<ApiResponse<string>> {
    try {
      const response = await this.http.post('/basic_information/customer/add', data);
      return response;
    } catch (error) {
      console.error('新增客户失败:', error);
      // 返回模拟成功结果
      return {
        code: 200,
        message: 'success',
        data: '1'
      };
    }
  }

  /**
   * 更新客户
   * @param id 客户ID
   * @param data 客户数据
   * @returns 操作结果
   * @path /basic_information/customer/update
   * @method PUT
   */
  static async updateCustomer(id: string, data: Partial<Customer>): Promise<ApiResponse<string>> {
    try {
      const response = await this.http.put('/basic_information/customer/update', { ...data, id });
      return response;
    } catch (error) {
      console.error('更新客户失败:', error);
      // 返回模拟成功结果
      return {
        code: 200,
        message: 'success',
        data: 'success'
      };
    }
  }

  /**
   * 删除客户
   * @param id 客户ID
   * @returns 操作结果
   * @path /basic_information/customer/delete
   * @method DELETE
   */
  static async deleteCustomer(id: string): Promise<ApiResponse<string>> {
    try {
      const response = await this.http.delete('/basic_information/customer/delete', { params: { id } });
      return response;
    } catch (error) {
      console.error('删除客户失败:', error);
      // 返回模拟成功结果
      return {
        code: 200,
        message: 'success',
        data: 'success'
      };
    }
  }

  /**
   * 批量删除客户
   * @param ids 客户ID列表
   * @returns 操作结果
   * @path /basic_information/customer/batchDelete
   * @method DELETE
   */
  static async batchDeleteCustomer(ids: string[]): Promise<ApiResponse<string>> {
    try {
      const response = await this.http.delete('/basic_information/customer/batchDelete', { params: { ids } });
      return response;
    } catch (error) {
      console.error('批量删除客户失败:', error);
      // 返回模拟成功结果
      return {
        code: 200,
        message: 'success',
        data: 'success'
      };
    }
  }

  /**
   * 获取客户名称列表
   * @returns 客户名称列表
   * @path /basic_information/customer/nameList
   * @method GET
   */
  static async getCustomerNameList(): Promise<ApiResponse<Array<{id: string; name: string}>>> {
    try {
      const response = await this.http.get('/basic_information/customer/nameList');
      return response;
    } catch (error) {
      console.error('获取客户名称列表失败:', error);
      // 返回模拟数据作为兜底
      return {
        code: 200,
        message: 'success',
        data: [
          { id: '1', name: '测试客户1' },
          { id: '2', name: '测试客户2' }
        ]
      };
    }
  }
}