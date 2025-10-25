/*
 * @Description: 系统参数的路由
 */
const routes = [
  {
    path: '/auxiliary-data',
    name: 'AuxiliaryData',
    meta: {
      label: '辅助资料'
    },
    component: () => import('@/views/status/404.vue')
  },
  {
    path: '/basic-data',
    name: 'BasicData',
    meta: {
      label: '基础资料'
    },
    component: () => import('@/views/status/404.vue')
  }
]

export default routes

