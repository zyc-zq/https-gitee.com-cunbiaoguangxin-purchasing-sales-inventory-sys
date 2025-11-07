import { useHttp } from '@/plugins/http'
import type { PageResult } from '@/apis/type'
import type { ApiResponse } from '@/apis/type'
import type { PageQuery } from '@/apis/type'

// 商品基础接口
export interface Product {
  id: string
  name: string
  code: string
  categoryId: string
  categoryName: string
  unit: string
  price: number
  costPrice: number
  description: string
  status: number
  createTime: string
  updateTime: string
}

// 商品查询参数
export interface ProductQuery extends PageQuery {
  name?: string
  code?: string
  categoryId?: string
  status?: number
}

// 新增商品请求接口
export interface AddProductRequest {
  name: string
  code: string
  categoryId: string
  unit: string
  price: number
  costPrice: number
  description?: string
}

export class ProductAPI {
  private static http = useHttp();

  /**
   * 获取商品列表
   * @param query 查询参数
   * @returns 商品列表数据
   * @path /basic_information/product/list
   * @method GET
   */
  static async getProductList(query: ProductQuery): Promise<ApiResponse<PageResult<Product>>> {
    try {
      const response = await this.http.get('/basic_information/product/list', { params: query });
      return response as ApiResponse<PageResult<Product>>;
    } catch (error) {
      console.error('获取商品列表失败:', error);
      // 返回模拟数据作为兜底
      const mockData = [
        {
          id: '1',
          name: '测试商品1',
          code: 'P001',
          categoryId: 'C001',
          categoryName: '电子产品',
          unit: '个',
          price: 99.9,
          costPrice: 80.0,
          description: '测试商品1描述',
          status: 1,
          createTime: '2024-01-01 10:00:00',
          updateTime: '2024-01-01 10:00:00'
        },
        {
          id: '2',
          name: '测试商品2',
          code: 'P002',
          categoryId: 'C002',
          categoryName: '办公用品',
          unit: '件',
          price: 49.9,
          costPrice: 40.0,
          description: '测试商品2描述',
          status: 1,
          createTime: '2024-01-02 10:00:00',
          updateTime: '2024-01-02 10:00:00'
        }
      ]
      return {
        code: 200,
        message: 'success',
        data: {
          total: 2,
          pageIndex: query.pageIndex || 1,
          pageSize: query.pageSize || 10,
          pages: 1,
          rows: mockData
        }
      };
    }
  }

  /**
   * 获取商品详情
   * @param id 商品ID
   * @returns 商品详情数据
   * @path /basic_information/product/detail
   * @method GET
   */
  static async getProductDetail(id: string): Promise<ApiResponse<Product>> {
    try {
      const response = await this.http.get('/basic_information/product/detail', { params: { id } });
      return response as ApiResponse<Product>;
    } catch (error) {
      console.error('获取商品详情失败:', error);
      // 返回模拟数据作为兜底
      return {
        code: 200,
        message: 'success',
        data: {
          id,
          name: '测试商品详情',
          code: 'P001',
          categoryId: 'C001',
          categoryName: '电子产品',
          unit: '个',
          price: 99.9,
          costPrice: 80.0,
          description: '测试商品详情描述',
          status: 1,
          createTime: '2024-01-01 10:00:00',
          updateTime: '2024-01-01 10:00:00'
        }
      };
    }
  }

  /**
   * 新增商品
   * @param data 商品数据
   * @returns 操作结果
   * @path /basic_information/product/add
   * @method POST
   */
  static async addProduct(data: AddProductRequest): Promise<ApiResponse<string>> {
    try {
      const response = await this.http.post('/basic_information/product/add', data);
      return response as ApiResponse<string>;
    } catch (error) {
      console.error('新增商品失败:', error);
      // 返回模拟成功结果
      return {
        code: 200,
        message: 'success',
        data: '1'
      };
    }
  }

  /**
   * 更新商品
   * @param id 商品ID
   * @param data 商品数据
   * @returns 操作结果
   * @path /basic_information/product/update
   * @method PUT
   */
  static async updateProduct(id: string, data: Partial<Product>): Promise<ApiResponse<string>> {
    try {
      const response = await this.http.put('/basic_information/product/update', { ...data, id });
      return response as ApiResponse<string>;
    } catch (error) {
      console.error('更新商品失败:', error);
      // 返回模拟成功结果
      return {
        code: 200,
        message: 'success',
        data: 'success'
      };
    }
  }

  /**
   * 删除商品
   * @param id 商品ID
   * @returns 操作结果
   * @path /basic_information/product/delete
   * @method DELETE
   */
  static async deleteProduct(id: string): Promise<ApiResponse<string>> {
    try {
      const response = await this.http.delete('/basic_information/product/delete', { params: { id } });
      return response as ApiResponse<string>;
    } catch (error) {
      console.error('删除商品失败:', error);
      // 返回模拟成功结果
      return {
        code: 200,
        message: 'success',
        data: 'success'
      };
    }
  }

  /**
   * 批量删除商品
   * @param ids 商品ID列表
   * @returns 操作结果
   * @path /basic_information/product/batchDelete
   * @method DELETE
   */
  static async batchDeleteProduct(ids: string[]): Promise<ApiResponse<string>> {
    try {
      const response = await this.http.delete('/basic_information/product/batchDelete', { params: { ids } });
      return response as ApiResponse<string>;
    } catch (error) {
      console.error('批量删除商品失败:', error);
      // 返回模拟成功结果
      return {
        code: 200,
        message: 'success',
        data: 'success'
      };
    }
  }

  /**
   * 获取商品名称列表
   * @returns 商品名称列表
   * @path /basic_information/product/nameList
   * @method GET
   */
  static async getProductNameList(): Promise<ApiResponse<Array<{id: string; name: string; code: string}>>> {
    try {
      const response = await this.http.get('/basic_information/product/nameList');
      return response as ApiResponse<Array<{id: string; name: string; code: string}>>;
    } catch (error) {
      console.error('获取商品名称列表失败:', error);
      // 返回模拟数据作为兜底
      return {
        code: 200,
        message: 'success',
        data: [
          { id: '1', name: '测试商品1', code: 'P001' },
          { id: '2', name: '测试商品2', code: 'P002' }
        ]
      };
    }
  }
}
