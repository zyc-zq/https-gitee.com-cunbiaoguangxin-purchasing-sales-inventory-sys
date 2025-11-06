/*
 * @Author: f1-duanhong 1271736670@qq.com
 * @Date: 2025-10-22 21:12:28
 * @LastEditors: f1-duanhong 1271736670@qq.com
 * @LastEditTime: 2025-11-06 22:08:46
 * @FilePath: \psi-frontend\src\router\main\sysmanage\index.ts
 * @Description: 系统配置的路由
 */
const routes = [
  {
    path: '/sysmanage/dictionary',
    name: 'DICTIONARY',
    meta: {
      label: '字典管理'
    },
    component: () => import('@/views/sysmanage/dictionary/Index.vue')
  },
  {
    path: '/sysmanage/import',
    name: 'IMPORT',
    meta: {
      label: '导入模板'
    },
    component: () => import('@/views/sysmanage/import/Index.vue')
  },
  {
    path: '/sysmanage/menu',
    name: 'MenuManage',
    meta: {
      label: '菜单管理'
    },
    component: () => import('@/views/sysmanage/menu/Index.vue')
  }
]

export default routes
