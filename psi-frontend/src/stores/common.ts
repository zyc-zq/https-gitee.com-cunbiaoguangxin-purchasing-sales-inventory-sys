import { defineStore } from 'pinia'
import type {
  Dict,
  OrgTreeNode,
  PaymentCategory,
  ProductCategory,
  ProductListItem,
  UserListItem,
  Warehouse,
  PersonnelListItem,
  SupplierListItem,
  AccountListItem,
  CustomerListItem
} from '@/apis/common/type'
import { useHttp } from '@/plugins/http'
import {
  getOrgTree,
  getPaymentCategories,
  getProductCategories,
  getProductList,
  getUserList,
  getWarehouseList,
  getPersonnelList,
  getSupplierList,
  getAccountList,
  getCustomerList
} from '@/apis/common'

/**
 * 存放通用数据，如字典数据、组织结构、类别等
 */
export const useCommonStore = defineStore('common', {
  state: () => ({
    /** 字典数据 */
    dicts: {} as Record<string, Dict>,
    /** 组织结构树 */
    orgTree: [] as OrgTreeNode[],
    /** 收支类别列表 */
    paymentCategories: [] as PaymentCategory[],
    /** 商品类别列表 */
    productCategories: [] as ProductCategory[],
    /** 商品列表（用于缓存） */
    products: [] as ProductListItem[],
    /** 用户列表（用于缓存） */
    users: [] as UserListItem[],
    /** 仓库列表 */
    warehouses: [] as Warehouse[],
    /** 人员列表（用于缓存） */
    personnel: [] as PersonnelListItem[],
    /** 供应商列表（用于缓存） */
    suppliers: [] as SupplierListItem[],
    /** 账户列表（用于缓存） */
    accounts: [] as AccountListItem[],
    /** 客户列表（用于缓存） */
    customers: [] as CustomerListItem[]
  }),
  getters: {
    /** 通过类型编码获取字典数据 */
    getDicts: (state) => {
      return (code: string) => state.dicts[code]
    },
    /** 获取组织结构树 */
    getOrgTree: (state) => state.orgTree,
    /** 获取收支类别列表 */
    getPaymentCategories: (state) => state.paymentCategories,
    /** 获取商品类别列表 */
    getProductCategories: (state) => state.productCategories,
    /** 获取仓库列表 */
    getWarehouses: (state) => state.warehouses,
    /** 获取缓存的商品列表 */
    getProducts: (state) => state.products,
    /** 获取缓存的用户列表 */
    getUsers: (state) => state.users,
    /** 获取缓存的人员列表 */
    getPersonnel: (state) => state.personnel,
    /** 获取缓存的供应商列表 */
    getSuppliers: (state) => state.suppliers,
    /** 获取缓存的账户列表 */
    getAccounts: (state) => state.accounts,
    /** 获取缓存的客户列表 */
    getCustomers: (state) => state.customers
  },
  actions: {
    /**
     * 加载指定编码字典数据
     * @param code 字典编码
     * @param force 是否强制刷新
     */
    async loadDict(code: string, force: boolean = false) {
      // 已经加载过数据就不在加载
      if (this.dicts[code] && !force) {
        return
      }
      // 访问网络获取字典数据
      const data = await useHttp().get<Dict>('/dict', { code })
      // 数据存储到状态中
      if (data.data) this.dicts[code] = data.data
    },
    /**
     * 移除指定编码的字典
     * @param code 字典编码
     */
    remDict(code: string) {
      delete this.dicts[code]
    },

    /**
     * 加载组织结构树
     * @param force 是否强制刷新
     */
    async loadOrgTree(force: boolean = false) {
      if (this.orgTree.length > 0 && !force) {
        return
      }
      const data = await getOrgTree()
      this.orgTree = data
    },

    /**
     * 加载收支类别列表
     * @param params 查询条件
     * @param force 是否强制刷新
     */
    async loadPaymentCategories(
      params?: { type?: 'income' | 'expense'; keyword?: string },
      force: boolean = false
    ) {
      if (this.paymentCategories.length > 0 && !force) {
        return
      }
      const data = await getPaymentCategories(params)
      this.paymentCategories = data
    },

    /**
     * 加载商品类别列表
     * @param force 是否强制刷新
     */
    async loadProductCategories(force: boolean = false) {
      if (this.productCategories.length > 0 && !force) {
        return
      }
      const data = await getProductCategories()
      this.productCategories = data
    },

    /**
     * 加载商品列表（带分页）
     * @param params 分页参数和查询条件
     * @returns 分页结果
     */
    async loadProductList(params: { pageIndex: number; pageSize: number; [key: string]: any }) {
      const result = await getProductList(params)
      // 缓存数据（可选：将较小的数据量缓存到 store）
      if (params.pageSize <= 100) {
        this.products = result.rows
      }
      return result
    },

    /**
     * 加载用户列表（带分页）
     * @param params 分页参数和查询条件
     * @returns 分页结果
     */
    async loadUserList(params: { pageIndex: number; pageSize: number; [key: string]: any }) {
      const result = await getUserList(params)
      // 缓存数据（可选：将较小的数据量缓存到 store）
      if (params.pageSize <= 100) {
        this.users = result.rows
      }
      return result
    },

    /**
     * 加载仓库列表
     * @param force 是否强制刷新
     */
    async loadWarehouseList(force: boolean = false) {
      if (this.warehouses.length > 0 && !force) {
        return
      }
      const data = await getWarehouseList()
      this.warehouses = data
    },

    /**
     * 加载人员列表（带分页）
     * @param params 分页参数和查询条件
     * @returns 分页结果
     */
    async loadPersonnelList(params: { pageIndex: number; pageSize: number; [key: string]: any }) {
      const result = await getPersonnelList(params)
      // 缓存数据（可选：将较小的数据量缓存到 store）
      if (params.pageSize <= 100) {
        this.personnel = result.rows
      }
      return result
    },

    /**
     * 加载供应商列表（带分页）
     * @param params 分页参数和查询条件
     * @returns 分页结果
     */
    async loadSupplierList(params: { pageIndex: number; pageSize: number; [key: string]: any }) {
      const result = await getSupplierList(params)
      // 缓存数据（可选：将较小的数据量缓存到 store）
      if (params.pageSize <= 100) {
        this.suppliers = result.rows
      }
      return result
    },

    /**
     * 加载账户列表（带分页）
     * @param params 分页参数和查询条件
     * @returns 分页结果
     */
    async loadAccountList(params: { pageIndex: number; pageSize: number; [key: string]: any }) {
      const result = await getAccountList(params)
      // 缓存数据（可选：将较小的数据量缓存到 store）
      if (params.pageSize <= 100) {
        this.accounts = result.rows
      }
      return result
    },

    /**
     * 加载客户列表（带分页）
     * @param params 分页参数和查询条件
     * @returns 分页结果
     */
    async loadCustomerList(params: { pageIndex: number; pageSize: number; [key: string]: any }) {
      const result = await getCustomerList(params)
      // 缓存数据（可选：将较小的数据量缓存到 store）
      if (params.pageSize <= 100) {
        this.customers = result.rows
      }
      return result
    },

    /** 重置所有数据 */
    reset() {
      this.dicts = {}
      this.orgTree = []
      this.paymentCategories = []
      this.productCategories = []
      this.products = []
      this.users = []
      this.warehouses = []
      this.personnel = []
      this.suppliers = []
      this.accounts = []
      this.customers = []
    }
  }
})
