/**
 * 单据编号管理API接口
 */
import { useHttp } from '@/plugins/http';
import type { 
  BaseResponse,
  GenerateDocumentNumberRequest,
  GenerateDocumentNumberResponse,
  QueryDocumentRecordsRequest,
  QueryDocumentRecordsResponse,
  DeleteDocumentRecordRequest,
  DeleteDocumentRecordResponse,
  DocumentTypeGroup
} from './type';

/**
 * 单据编号管理API
 */
export const documentNumberApi = {
  /**
   * 生成单据编号
   * @param params 生成参数
   * @returns 生成的单据编号信息
   */
  generateDocumentNumber: (params: GenerateDocumentNumberRequest): Promise<BaseResponse<GenerateDocumentNumberResponse>> => {
    return useHttp().post('/numbertype/getnumber', params);
  },

  /**
   * 查询单据记录
   * @param params 查询参数
   * @returns 单据记录列表
   */
  queryDocumentRecords: (params: QueryDocumentRecordsRequest): Promise<BaseResponse<QueryDocumentRecordsResponse>> => {
    return useHttp().get('/numbertype/query-all', params);
  },

  /**
   * 删除单据记录
   * @param params 删除参数
   * @returns 删除结果
   */
  deleteDocumentRecord: (params: DeleteDocumentRecordRequest): Promise<BaseResponse<DeleteDocumentRecordResponse>> => {
    return useHttp().delete('/numbertype/removenumber', params);
  }
};

// 导出默认API对象
export default documentNumberApi;

// 为了方便使用，也单独导出每个方法
export const {
  generateDocumentNumber,
  queryDocumentRecords,
  deleteDocumentRecord,
} = documentNumberApi;