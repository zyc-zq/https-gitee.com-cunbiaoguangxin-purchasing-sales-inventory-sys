// apis/sysmanage/import/index.ts
import type { PageRequest } from './type'

export interface Request {
    /**
     * 备注
     */
    remark?: string;
    /**
     * 模板存储路径
     */
    savePath?: string;
    /**
     * 文件存储方式
     */
    saveType?: string;
    /**
     * 数据状态
     */
    status?: number;
    /**
     * 模板编码
     */
    templateCode?: string;
    /**
     * 模板名称
     */
    templateName?: string;
    [property: string]: any;
}

// 模拟模板数据列表
const mockTemplates = [
  {
    id: 1,
    templateName: "销售合同模板",
    templateCode: "T1001",
    saveType: "cloud",
    status: 1,
    createTime: "2025-09-12 10:30:00",
    savePath: "/templates/sales-contract.docx",
    remark: "季度更新的标准销售合同"
  },
  {
    id: 2,
    templateName: "采购订单模板",
    templateCode: "T1002",
    saveType: "local",
    status: 0,
    createTime: "2025-08-24 15:15:00",
    savePath: "C:/templates/purchase-order.xlsx",
    remark: "旧版采购模板，已停用"
  },
  {
    id: 3,
    templateName: "人力资源协议",
    templateCode: "T1003",
    saveType: "database",
    status: 1,
    createTime: "2025-10-05 09:45:00",
    savePath: "db://hr-agreement-20251005",
    remark: "包含新员工入职所有协议"
  },
  {
    id: 4,
    templateName: "财务结算单",
    templateCode: "T1004",
    saveType: "cloud",
    status: 1,
    createTime: "2025-09-30 16:20:00",
    savePath: "/templates/finance-settlement.pdf",
    remark: "待审核的结算单模板"
  },
  {
    id: 5,
    templateName: "产品说明书",
    templateCode: "T1005",
    saveType: "local",
    status: 1,
    createTime: "2025-10-18 11:05:00",
    savePath: "D:/templates/product-manual.doc",
    remark: "V2.1版本产品说明"
  }
];

/**
 * @description 获取模板列表（条件+分页）
 * @param params 分页和搜索参数
 */
export function getTemplateList(params?: PageRequest) {
  return new Promise((resolve) => {
    setTimeout(() => {
      // 模拟搜索和分页
      let filteredData = [...mockTemplates];

      // 模拟搜索条件过滤
      if (params?.templateName) {
        filteredData = filteredData.filter(item =>
          item.templateName.includes(params.templateName!)
        );
      }
      if (params?.templateCode) {
        filteredData = filteredData.filter(item =>
          item.templateCode.includes(params.templateCode!)
        );
      }
      if (params?.saveType) {
        filteredData = filteredData.filter(item =>
          item.saveType === params.saveType
        );
      }
      if (params?.status !== undefined && params.status !== null) {
        filteredData = filteredData.filter(item =>
          item.status === params.status
        );
      }

      // 模拟分页
      const page = params?.page || 1;
      const limit = params?.limit || 10;
      const startIndex = (page - 1) * limit;
      const endIndex = startIndex + limit;
      const pagedData = filteredData.slice(startIndex, endIndex);

      resolve({
        code: 200,
        message: '成功',
        data: pagedData,
        total: filteredData.length
      });
    }, 500);
  });
}

/**
 * @description 导入模板
 * @param params 模板数据对象
 */
export function importTemplate(params: Request) {
  return new Promise((resolve) => {
    setTimeout(() => {
      const newTemplate = {
        id: mockTemplates.length + 1,
        templateName: params.templateName || '',
        templateCode: params.templateCode || '',
        saveType: params.saveType || 'local',
        status: params.status || 1,
        createTime: new Date().toLocaleString('zh-CN'),
        savePath: params.savePath || '',
        remark: params.remark || ''
      };

      mockTemplates.push(newTemplate);

      resolve({
        code: 200,
        message: '导入成功',
        data: newTemplate
      });
    }, 500);
  });
}

/**
 * @description 下载模板文件
 * @param id 模板ID
 */
export function downloadTemplate(id: number) {
  return new Promise((resolve) => {
    setTimeout(() => {
      const template = mockTemplates.find(item => item.id === id);
      if (template) {
        resolve({
          code: 200,
          message: '下载成功',
          data: {
            fileName: `${template.templateName}.docx`,
            filePath: template.savePath,
            content: '模拟文件内容'
          }
        });
      } else {
        resolve({
          code: 404,
          message: '模板不存在'
        });
      }
    }, 500);
  });
}

/**
 * @description 修改指定模板
 * @param id 模板ID
 * @param params 模板数据对象
 */
export function updateTemplate(id: number, params: Request) {
  return new Promise((resolve) => {
    setTimeout(() => {
      const index = mockTemplates.findIndex(item => item.id === id);
      if (index !== -1) {
        mockTemplates[index] = {
          ...mockTemplates[index],
          ...params,
          id: id // 确保ID不变
        };

        resolve({
          code: 200,
          message: '更新成功',
          data: mockTemplates[index]
        });
      } else {
        resolve({
          code: 404,
          message: '模板不存在'
        });
      }
    }, 500);
  });
}

/**
 * @description 删除指定模板
 * @param savePath 模板存储路径
 */
export function deleteTemplate(savePath: string) {
  return new Promise((resolve) => {
    setTimeout(() => {
      const index = mockTemplates.findIndex(item => item.savePath === savePath);
      if (index !== -1) {
        mockTemplates.splice(index, 1);
        resolve({
          code: 200,
          message: '删除成功'
        });
      } else {
        resolve({
          code: 404,
          message: '模板不存在'
        });
      }
    }, 500);
  });
}
