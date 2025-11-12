import { defineStore } from 'pinia'
import type { Menu, Oauth2TokenDTO, UserInfo } from '@/apis/login/type'
import { DataUpType, useHttp } from '@/plugins/http'

export const useUserStore = defineStore('user', {
  state: () => ({
    // 记录token
    token: null as string | null,
    // 记录refreshToken
    refreshToken: null as string | null,
    // 保存一个标识信息，指示登陆后需要加载的初始化数据是否完成
    loaded: false,
    // 保存当前用户
    user: null as UserInfo | null,
    // 菜单数据 - 静态菜单配置
    menus: [
      {
        id: 'sysmanage',
        text: '系统配置',
        icon: 'IconSetting',
        children: [
          {
            id: 'sysmanage-1',
            text: '字典管理',
            icon: 'IconBook',
            href: '/sysmanage/dictionary',
            hideReport: true
          },
          {
            id: 'sysmanage-2',
            text: '导入模板',
            icon: 'IconUpload',
            href: '/sysmanage/import',
            hideReport: true
          },
          {
            id: 'sysmanage-3',
            text: '菜单管理',
            icon: 'IconMenu',
            href: '/sysmanage/menu',
            hideReport: true
          }
        ]
      },
      {
        id: 'sysparams',
        text: '系统参数',
        icon: 'IconFiles',
        children: [
          {
            id: 'sysparams-auxiliary',
            text: '辅助资料',
            icon: 'IconFolder',
            children: [
              {
                id: 'sysparams-auxiliary-1',
                text: '收支类别',
                icon: 'IconDocument',
                href: '/income-expense-category'
              },
              {
                id: 'sysparams-auxiliary-2',
                text: '商品类别',
                icon: 'IconDocument',
                href: '/product-category'
              },
              {
                id: 'sysparams-auxiliary-3',
                text: '条码管理',
                icon: 'IconDocument',
                href: '/memo-manage'
              },
              {
                id: 'sysparams-auxiliary-4',
                text: '辅助属性',
                icon: 'IconDocument',
                href: '/auxiliary-property'
              },
              {
                id: 'sysparams-auxiliary-5',
                text: '常用功能',
                icon: 'IconDocument',
                href: '/attachment-manage'
              },
              {
                id: 'sysparams-auxiliary-6',
                text: '附件管理',
                icon: 'IconDocument',
                href: '/file-manage'
              }
            ]
          },
          {
            id: 'sysparams-basic',
            text: '基础资料',
            icon: 'IconFolder',
            children: [
              {
                id: 'sysparams-basic-1',
                text: '商品管理',
                icon: 'IconDocument',
                href: '/product-manage'
              },
              {
                id: 'sysparams-basic-2',
                text: '客户管理',
                icon: 'IconDocument',
                href: '/customer-manage'
              },
              {
                id: 'sysparams-basic-3',
                text: '供应商管理',
                icon: 'IconDocument',
                href: '/supplier-manage'
              },
              {
                id: 'sysparams-basic-4',
                text: '仓库管理',
                icon: 'IconDocument',
                href: '/warehouse-manage'
              },
              {
                id: 'sysparams-basic-5',
                text: '资金账户',
                icon: 'IconDocument',
                href: '/fund-account'
              }
            ]
          },
          {
            id: 'sysparams-advanced',
            text: '高级设置',
            icon: 'IconTools',
            children: [
              {
                id: 'sysparams-advanced-1',
                text: '系统设置',
                icon: 'IconSettings',
                href: '/system-settings'
              },
              {
                id: 'sysparams-advanced-2',
                text: '组织结构',
                icon: 'IconSitemap',
                href: '/org-structure'
              },
              {
                id: 'sysparams-advanced-3',
                text: '用户角色',
                icon: 'IconUserGroup',
                href: '/user-role'
              },
              {
                id: 'sysparams-advanced-4',
                text: '用户管理',
                icon: 'IconUser',
                href: '/user-manage'
              },
              {
                id: 'sysparams-advanced-5',
                text: '人员管理',
                icon: 'IconIdcard',
                href: '/staff-manage'
              },
              {
                id: 'sysparams-advanced-6',
                text: '操作日志',
                icon: 'IconHistory',
                href: '/operation-log'
              },
              {
                id: 'sysparams-advanced-7',
                text: '结账管理',
                icon: 'IconCheckCircle',
                href: '/account-manage'
              },
              {
                id: 'sysparams-advanced-8',
                text: '单据编号',
                icon: 'IconOrderedList',
                href: '/doc-numbering'
              }
            ]
          }
        ]
      },
      {
        id: 'purchase',
        text: '采购管理',
        icon: 'IconShoppingCart',
        children: [
          {
            id: 'purchase-1',
            text: '采购订单',
            icon: 'IconDocument',
            href: '/purchase-booking',
            hasReport: true
          },
          {
            id: 'purchase-2',
            text: '采购单',
            icon: 'IconDocument',
            href: '/purchase-order',
            hasReport: true
          },
          {
            id: 'purchase-3',
            text: '采购退货单',
            icon: 'IconDocument',
            href: '/purchase-return',
            hasReport: true
          }
        ]
      },
      {
        id: 'sales',
        text: '销售管理',
        icon: 'IconSell',
        children: [
          {
            id: 'sales-1',
            text: '销售订单',
            icon: 'IconDocument',
            href: '/sales-booking',
            hasReport: true
          },
          {
            id: 'sales-2',
            text: '销售单',
            icon: 'IconDocument',
            href: '/sales-order',
            hasReport: true
          },
          {
            id: 'sales-3',
            text: '销售退货单',
            icon: 'IconDocument',
            href: '/sales-return',
            hasReport: true
          }
        ]
      },
      {
        id: 'warehouse',
        text: '仓库管理',
        icon: 'IconOfficeBuilding',
        children: [
          {
            id: 'warehouse-1',
            text: '库存查询',
            icon: 'IconSearch',
            href: '/inventory-query'
          },
          {
            id: 'warehouse-2',
            text: '批次查询',
            icon: 'IconSearch',
            href: '/batch-query'
          },
          {
            id: 'warehouse-3',
            text: '库存盘点',
            icon: 'IconDocument',
            href: '/inventory-check'
          },
          {
            id: 'warehouse-4',
            text: '其他入库单',
            icon: 'IconDocument',
            href: '/other-inbound',
            hasReport: true
          },
          {
            id: 'warehouse-5',
            text: '其他出库单',
            icon: 'IconDocument',
            href: '/other-outbound',
            hasReport: true
          },
          {
            id: 'warehouse-6',
            text: '调拨单',
            icon: 'IconDocument',
            href: '/transfer-order',
            hasReport: true
          }
        ]
      },
      {
        id: 'finance',
        text: '资金管理',
        icon: 'IconCoin',
        children: [
          {
            id: 'finance-1',
            text: '收款单',
            icon: 'IconDocument',
            href: '/receipt-order',
            hasReport: true
          },
          {
            id: 'finance-2',
            text: '付款单',
            icon: 'IconDocument',
            href: '/payment-order',
            hasReport: true
          },
          {
            id: 'finance-3',
            text: '核销单',
            icon: 'IconDocument',
            href: '/writeoff-order',
            hasReport: true
          },
          {
            id: 'finance-4',
            text: '转账单',
            icon: 'IconDocument',
            href: '/transfer-account',
            hasReport: true
          },
          {
            id: 'finance-5',
            text: '其它收入单',
            icon: 'IconDocument',
            href: '/other-income',
            hasReport: true
          },
          {
            id: 'finance-6',
            text: '其它支出单',
            icon: 'IconDocument',
            href: '/other-expense',
            hasReport: true
          },
          {
            id: 'finance-7',
            text: '购销费用',
            icon: 'IconDocument',
            href: '/purchase-sales-cost',
            hasReport: true
          },
          {
            id: 'finance-8',
            text: '购销发票',
            icon: 'IconDocument',
            href: '/purchase-sales-invoice',
            hasReport: true
          }
        ]
      },
      {
        id: 'report',
        text: '报表管理',
        icon: 'IconDataAnalysis',
        children: [
          {
            id: 'report-purchase',
            text: '采购报表',
            icon: 'IconTrendCharts',
            href: '/purchase-report',
            children: [
              {
                id: 'report-purchase-1',
                text: '采购订单跟踪表',
                icon: 'IconDocumentCopy',
                href: '/report/purchase/order-followup'
              },
              {
                id: 'report-purchase-2',
                text: '采购明细表',
                icon: 'IconDocumentCopy',
                href: '/report/purchase/detail'
              },
              {
                id: 'report-purchase-3',
                text: '采购汇总表',
                icon: 'IconDocumentCopy',
                href: '/report/purchase/summary'
              },
              {
                id: 'report-purchase-4',
                text: '采购付款表',
                icon: 'IconDocumentCopy',
                href: '/report/purchase/payment'
              },
              {
                id: 'report-purchase-5',
                text: '采购排行表',
                icon: 'IconDocumentCopy',
                href: '/report/purchase/ranking'
              }
            ]
          },
          {
            id: 'report-sales',
            text: '销售报表',
            icon: 'IconTrendCharts',
            href: '/sales-report',
            children: [
              {
                id: 'report-sales-1',
                text: '销售订单跟踪表',
                icon: 'IconDocumentCopy',
                href: '/report/sales/order-followup'
              },
              {
                id: 'report-sales-2',
                text: '销售明细表',
                icon: 'IconDocumentCopy',
                href: '/report/sales/detail'
              },
              {
                id: 'report-sales-3',
                text: '销售汇总表',
                icon: 'IconDocumentCopy',
                href: '/report/sales/summary'
              },
              {
                id: 'report-sales-4',
                text: '销售收款表',
                icon: 'IconDocumentCopy',
                href: '/report/sales/receipt'
              },
              {
                id: 'report-sales-5',
                text: '销售排行表',
                icon: 'IconDocumentCopy',
                href: '/report/sales/ranking'
              },
              {
                id: 'report-sales-6',
                text: '销售利润表',
                icon: 'IconDocumentCopy',
                href: '/report/sales/profit'
              }
            ]
          },
          {
            id: 'report-warehouse',
            text: '仓库报表',
            icon: 'IconTrendCharts',
            href: '/warehouse-report',
            children: [
              {
                id: 'report-warehouse-1',
                text: '商品库存余额表',
                icon: 'IconDocumentCopy',
                href: '/report/warehouse/inventory-summary'
              },
              {
                id: 'report-warehouse-2',
                text: '商品收发明细表',
                icon: 'IconDocumentCopy',
                href: '/report/warehouse/receipt-detail'
              },
              {
                id: 'report-warehouse-3',
                text: '商品收发汇总表',
                icon: 'IconDocumentCopy',
                href: '/report/warehouse/receipt-summary'
              }
            ]
          },
          {
            id: 'report-fund',
            text: '资金报表',
            icon: 'IconTrendCharts',
            href: '/fund-report',
            children: [
              {
                id: 'report-fund-1',
                text: '现金银行报表',
                icon: 'IconDocumentCopy',
                href: '/report/fund/current-account'
              },
              {
                id: 'report-fund-2',
                text: '应收款明细表',
                icon: 'IconDocumentCopy',
                href: '/report/fund/receivable-detail'
              },
              {
                id: 'report-fund-3',
                text: '应付款明细表',
                icon: 'IconDocumentCopy',
                href: '/report/fund/payable-detail'
              },
              {
                id: 'report-fund-4',
                text: '其他收支明细表',
                icon: 'IconDocumentCopy',
                href: '/report/fund/other-receipt-detail'
              },
              {
                id: 'report-fund-5',
                text: '客户对账单',
                icon: 'IconDocumentCopy',
                href: '/report/fund/customer-statement'
              },
              {
                id: 'report-fund-6',
                text: '供应商对账单',
                icon: 'IconDocumentCopy',
                href: '/report/fund/supplier-statement'
              },
              {
                id: 'report-fund-7',
                text: '利润表',
                icon: 'IconDocumentCopy',
                href: '/report/fund/profit-statement'
              },
              {
                id: 'report-fund-8',
                text: '往来单位欠款表',
                icon: 'IconDocumentCopy',
                href: '/report/fund/debt-age-analysis'
              }
            ]
          }
        ]
      }
    ] as Array<Menu>
  }),
  getters: {
    // 获取token
    getToken: (state) => state.token || localStorage.getItem('token'),
    // 是否已加载
    isLoaded: (state) => state.loaded,
    // 获取当前用户
    getUser: (state) => state.user,
    // 获取菜单
    getMenus: (state) => state.menus
  },
  actions: {
    // 加载用户
    async loadUser() {
      // 发送获取当前用户信息请求
      const data = await useHttp().get<UserInfo>('/login/current-user')
      if (data.data) this.user = data.data
      if (!this.user?.avatar) {
        this.user = {
          avatar: 'https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png',
          ...this.user
        } as UserInfo
      }
    },
    // 加载菜单
    async loadMenus() {
      // 发送获取菜单请求
      const data = await useHttp().get<Array<Menu>>('/login/get-menus')
      if (data.data) this.menus = data.data
    },
    // 加载刷新凭证
    loadRefreshToken() {
      if (!this.refreshToken) this.refreshToken = localStorage.getItem('refreshToken')
    },
    // 刷新token
    async reloadToken() {
      // 先加载刷新凭证
      this.loadRefreshToken()
      // 发送刷新凭证请求
      const data = await useHttp().post<Oauth2TokenDTO>(
        '/login/refresh-token',
        {
          refreshToken: this.refreshToken,
          token: this.token
        },
        {
          upType: DataUpType.form
        }
      )
      //设置Token相关属性
      this.setToken(data.data)
    },
    // 设置是否加载完成
    setLoaded(loaded: boolean) {
      this.loaded = loaded
    },
    // 设置token
    setToken(data: any) {
      this.token = data.token
      this.refreshToken = data.refreshToken
      if (this.token) localStorage.setItem('token', this.token)
      if (this.refreshToken) localStorage.setItem('refreshToken', this.refreshToken)
    },
    // 重置数据
    resetSaveData() {
      this.loaded = false
      this.user = null
      this.token = null
      this.refreshToken = null
      localStorage.removeItem('token')
      localStorage.removeItem('refreshToken')
    }
  }
})
