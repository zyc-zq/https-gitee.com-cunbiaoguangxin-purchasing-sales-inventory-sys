import { defineStore } from 'pinia'
import type { Menu, MenuTreeVO, Oauth2TokenDTO, UserInfo } from '@/apis/login/type'
import { DataUpType, useHttp } from '@/plugins/http'
import { logout } from '@/apis/login'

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
    // 菜单数据 - 从后端动态加载
    menus: [] as Array<Menu>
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
      try {
        // 发送获取菜单请求
        const response = await useHttp().get<Array<MenuTreeVO>>('/login/get-menus')
        // 开发环境下输出调试信息
        if (import.meta.env.DEV) {
          console.log('[加载菜单] API响应:', response)
          console.log('[加载菜单] 原始数据:', response.data)
        }
        if (response.data) {
          // 将后端返回的 MenuTreeVO 转换为前端需要的 Menu 格式
          const transformedMenus = this.transformMenuTree(response.data)
          if (import.meta.env.DEV) {
            console.log('[加载菜单] 转换后的菜单数据:', transformedMenus)
          }
          this.menus = transformedMenus
        } else {
          if (import.meta.env.DEV) {
            console.warn('[加载菜单] 响应数据为空，菜单数组将被清空')
          }
          this.menus = []
        }
      } catch (error) {
        if (import.meta.env.DEV) {
          console.error('[加载菜单] 请求失败:', error)
        }
        // 请求失败时清空菜单，避免显示旧数据
        this.menus = []
        throw error
      }
    },
    // 将后端菜单树转换为前端菜单格式
    transformMenuTree(menuTree: Array<MenuTreeVO>): Array<Menu> {
      return menuTree.map((item) => {
        const menu: Menu = {
          id: String(item.id),
          text: item.name || '',
          icon: item.icon || 'IconMenu', // 默认图标，如果后端没有提供
          href: item.href || item.resource || undefined, // 优先使用 href，其次 resource
          pid: item.pid ? String(item.pid) : undefined,
          hideReport: item.hideReport || false
        }
        
        // 递归转换子菜单
        if (item.children && item.children.length > 0) {
          menu.children = this.transformMenuTree(item.children)
        }
        
        return menu
      })
    },
    // 加载刷新凭证
    loadRefreshToken() {
      if (!this.refreshToken) this.refreshToken = localStorage.getItem('refreshToken')
    },
    // 加载token
    loadToken() {
      if (!this.token) this.token = localStorage.getItem('token')
    },
    // 刷新token
    async reloadToken() {
      // 先加载token和刷新凭证
      this.loadToken()
      this.loadRefreshToken()
      
      // 验证token和refreshToken是否存在
      if (!this.token || !this.refreshToken) {
        throw new Error('Token或RefreshToken不存在，请重新登录')
      }
      
      // 验证token格式（JWT应该包含两个点分隔符）
      if (this.token.split('.').length !== 3) {
        throw new Error('Token格式不正确，请重新登录')
      }
      
      if (this.refreshToken.split('.').length !== 3) {
        throw new Error('RefreshToken格式不正确，请重新登录')
      }
      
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
    // 重置数据（退出登录）
    async resetSaveData() {
      // 先调用后端退出登录接口
      try {
        await logout()
      } catch (err) {
        // 退出登录接口调用失败不影响前端清理数据
        if (import.meta.env.DEV) {
          console.warn('[退出登录] 后端接口调用失败，但继续清理前端数据:', err)
        }
      }
      // 清理前端数据
      this.loaded = false
      this.user = null
      this.token = null
      this.refreshToken = null
      localStorage.removeItem('token')
      localStorage.removeItem('refreshToken')
    }
  }
})
