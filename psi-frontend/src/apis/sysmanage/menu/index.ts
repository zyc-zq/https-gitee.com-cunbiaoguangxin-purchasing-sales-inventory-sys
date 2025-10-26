
/*
 * @Author: f1-duanhong 1271736670@qq.com
 * @Date: 2025-10-23 22:55:27
 * @LastEditors: f1-duanhong 1271736670@qq.com
 * @LastEditTime: 2025-10-26 01:26:29
 * @FilePath: \psi-frontend\src\apis\sysmanage\menu\index.ts
 * @Description: 系统配置-菜单管理相关接口
 */

import { useHttp } from '@/plugins/http'

/**
 * 菜单新增数据对象
 */
export interface Request {
    /**
     * 备注信息
     */
    data: string;
    /**
     * 菜单图标
     */
    ico: string;
    /**
     * 菜单标识
     */
    key: string;
    /**
     * 菜单模式
     */
    model: number;
    /**
     * 菜单名称
     */
    name: string;
    /**
     * 父菜单id
     */
    pid: number;
    /**
     * 菜单地址
     */
    resource: string;
    /**
     * 权限标识
     */
    root: string;
    /**
     * 菜单排序
     */
    sort?: number;
    /**
     * 菜单类型
     */
    type: number;
    [property: string]: any;
}

// 菜单类型枚举
export const MenuType = {
  TAB: 1, // 标签模式
} as const;

// 菜单模式枚举
export const MenuModel = {
  INDEPENDENT: 1, // 独立菜单
  AFFILIATED: 2, // 附属菜单
} as const;

// 模拟菜单列表数据
const mockMenuList = [
  {
    id: 1,
    name: '首页',
    key: 'home',
    type: MenuType.TAB,
    model: MenuModel.INDEPENDENT,
    resource: '/home',
    sort: 0,
    data: '主页',
    pid: 0,
    ico: '',
    root: ''
  },
  {
    id: 2,
    name: '采购',
    key: 'purchase',
    type: MenuType.TAB,
    model: MenuModel.INDEPENDENT,
    resource: '#group',
    sort: 1,
    data: '采购组',
    pid: 0,
    ico: '',
    root: '',
    children: [
      {
        id: 3,
        name: '采购订单',
        key: 'bor',
        type: MenuType.TAB,
        model: MenuModel.INDEPENDENT,
        resource: '/purchase/bor',
        sort: 0,
        data: '',
        pid: 2,
        ico: '',
        root: ''
      },
      {
        id: 4,
        name: '报表采购订单报表',
        key: 'borForm',
        type: MenuType.TAB,
        model: MenuModel.AFFILIATED,
        resource: '/purchase/borForm',
        sort: 0,
        data: '',
        pid: 2,
        ico: '',
        root: ''
      },
      {
        id: 5,
        name: '采购单',
        key: 'buy',
        type: MenuType.TAB,
        model: MenuModel.INDEPENDENT,
        resource: '/purchase/buy',
        sort: 1,
        data: '',
        pid: 2,
        ico: '',
        root: ''
      },
      {
        id: 6,
        name: '采购退货单',
        key: 'bre',
        type: MenuType.TAB,
        model: MenuModel.INDEPENDENT,
        resource: '/purchase/bre',
        sort: 2,
        data: '',
        pid: 2,
        ico: '',
        root: ''
      }
    ]
  },
  {
    id: 7,
    name: '销售',
    key: 'sale',
    type: MenuType.TAB,
    model: MenuModel.INDEPENDENT,
    resource: '#group',
    sort: 2,
    data: '销售组',
    pid: 0,
    ico: '',
    root: ''
  },
  {
    id: 8,
    name: '仓库',
    key: 'room',
    type: MenuType.TAB,
    model: MenuModel.INDEPENDENT,
    resource: '#group',
    sort: 4,
    data: '仓库组',
    pid: 0,
    ico: '',
    root: ''
  },
  {
    id: 9,
    name: '资金',
    key: 'fund',
    type: MenuType.TAB,
    model: MenuModel.INDEPENDENT,
    resource: '#group',
    sort: 5,
    data: '资金组',
    pid: 0,
    ico: '',
    root: ''
  },
  {
    id: 10,
    name: '报表',
    key: 'sheet',
    type: MenuType.TAB,
    model: MenuModel.INDEPENDENT,
    resource: '#group',
    sort: 6,
    data: '报表组',
    pid: 0,
    ico: '',
    root: ''
  },
  {
    id: 11,
    name: '系统参数',
    key: 'system',
    type: MenuType.TAB,
    model: MenuModel.INDEPENDENT,
    resource: '#group',
    sort: 7,
    data: '系统设置组',
    pid: 0,
    ico: '',
    root: ''
  },
  {
    id: 12,
    name: '系统配置',
    key: 'develop',
    type: MenuType.TAB,
    model: MenuModel.INDEPENDENT,
    resource: '#group',
    sort: 8,
    data: '开发工具组',
    pid: 0,
    ico: '',
    root: ''
  }
];

// 模拟菜单名称树数据
const mockMenuTree = [
  {
    id: 1,
    name: '首页',
    pid: 0
  },
  {
    id: 2,
    name: '采购',
    pid: 0,
    children: [
      {
        id: 3,
        name: '采购订单',
        pid: 2
      },
      {
        id: 4,
        name: '报表采购订单报表',
        pid: 2
      },
      {
        id: 5,
        name: '采购单',
        pid: 2
      },
      {
        id: 6,
        name: '采购退货单',
        pid: 2
      }
    ]
  },
  {
    id: 7,
    name: '销售',
    pid: 0
  },
  {
    id: 8,
    name: '仓库',
    pid: 0
  },
  {
    id: 9,
    name: '资金',
    pid: 0
  },
  {
    id: 10,
    name: '报表',
    pid: 0
  },
  {
    id: 11,
    name: '系统参数',
    pid: 0
  },
  {
    id: 12,
    name: '系统配置',
    pid: 0
  }
];

// 模拟菜单详情数据
const mockMenuDetail = {
  id: 1,
  name: '首页',
  key: 'home',
  type: MenuType.TAB,
  model: MenuModel.INDEPENDENT,
  resource: '/home',
  sort: 0,
  data: '主页',
  pid: 0,
  ico: 'el-icon-house',
  root: 'home'
};

/**
 * @description 获取菜单列表
 */
export function getMenuList() {
  // 开发环境使用模拟数据，生产环境使用真实接口
  if (import.meta.env.DEV) {
    return Promise.resolve({
      code: 200,
      message: 'success',
      data: mockMenuList
    });
  }
  const http = useHttp();
  return http.get('/menu-manager/query-menuList');
}

/**
 * @description 获取菜单名称树
 */
export function getMenuTree() {
  // 开发环境使用模拟数据，生产环境使用真实接口
  if (import.meta.env.DEV) {
    return Promise.resolve({
      code: 200,
      message: 'success',
      data: mockMenuTree
    });
  }
  const http = useHttp();
  return http.get('/menu-manager/query-menuTree');
}

/**
 * @description 新增菜单
 * @param params 菜单数据对象
 */
export function addMenu(params: Request) {
  // 开发环境使用模拟数据，生产环境使用真实接口
  if (import.meta.env.DEV) {
    console.log('新增菜单参数:', params);
    return Promise.resolve({
      code: 200,
      message: '新增菜单成功',
      data: null
    });
  }
  const http = useHttp();
  return http.post('/menu-manager/add-menu', params);
}

/**
 * @description 获取指定菜单详情
 * @param id 菜单ID
 */
export function getMenuDetail(id: number) {
  // 开发环境使用模拟数据，生产环境使用真实接口
  if (import.meta.env.DEV) {
    const menu = mockMenuList.find(item => item.id === id) || mockMenuDetail;
    return Promise.resolve({
      code: 200,
      message: 'success',
      data: menu
    });
  }
  const http = useHttp();
  return http.get(`/menu-manager/get-by-id/${id}`);
}

/**
 * @description 修改指定菜单
 * @param id 菜单ID
 * @param params 菜单数据对象
 */
export function updateMenu(id: number, params: Request) {
  // 开发环境使用模拟数据，生产环境使用真实接口
  if (import.meta.env.DEV) {
    console.log(`修改菜单 ${id} 参数:`, params);
    return Promise.resolve({
      code: 200,
      message: '更新菜单成功',
      data: null
    });
  }
  const http = useHttp();
  return http.put(`/menu-manager/modify-menu/${id}`, params);
}

/**
 * @description 删除指定菜单
 * @param id 菜单ID
 */
export function deleteMenu(id: number) {
  // 开发环境使用模拟数据，生产环境使用真实接口
  if (import.meta.env.DEV) {
    console.log(`删除菜单: ${id}`);
    return Promise.resolve({
      code: 200,
      message: '删除菜单成功',
      data: null
    });
  }
  const http = useHttp();
  return http.delete(`/menu-manager/delete-menu/${id}`);
}
