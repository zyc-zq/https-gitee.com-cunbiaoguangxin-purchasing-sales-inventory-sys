/*
 * @Author: f1-duanhong 1271736670@qq.com
 * @Date: 2025-10-22 21:12:28
 * @LastEditors: f1-duanhong 1271736670@qq.com
 * @LastEditTime: 2025-10-23 15:43:20
 * @FilePath: \psi-frontend\src\router\main\sysmanage\index.ts
 * @Description: 系统配置的路由
 */
const routes = [
  {
    path: '/un-1',
    name: 'UN1',
    meta: {
      label: '字典管理'
    },
    component: () => import('@/views/status/403.vue')
  },
  {
    path: '/un-2',
    name: 'UN2',
    meta: {
      label: '导入模板'
    },
    component: () => import('@/views/status/500.vue')
  },
  {
    path: '/menu',
    name: 'menu',
    meta: {
      label: '菜单管理'
    },
    component: () => import('@/views/sysmanage/menu/Menu.vue')
  },
]

export default routes
