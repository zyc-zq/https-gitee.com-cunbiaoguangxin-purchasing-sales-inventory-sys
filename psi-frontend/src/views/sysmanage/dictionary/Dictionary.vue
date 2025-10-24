<template>
  <div class="menu area">
    <div class="layout">
      <SearchPopover
        v-model="searchFrom"
        @search="handleSearch(1)"
        @reset="handleReset"
      />
      <el-button-group>
        <el-button @click="handleAdd">新增</el-button>
        <el-button @click="handleReload">刷新</el-button>
      </el-button-group>
    </div>
    <el-divider />

    <NormalTable
      :tabdatacolumns="tableColumns"
      :tabdata="tablePageData"
      :taboperbtns="tableOperBtns"
      @page-change="handlePageChange"
      @taboper-click="handleTableOperClick"
    >
      <!-- 自定义操作列插槽 -->
      <template #customercell="{ column, prop, row }">
        <template v-if="prop === 'operate'">
          <el-button-group>
            <el-button @click="handleEdit(row.id)" size="small">详情</el-button>
            <el-button @click="handleDelete(row.id)" size="small">删除</el-button>
          </el-button-group>
        </template>
        <template v-else-if="prop === 'extension.model'">
          {{ getModelText(row.extension?.model) }}
        </template>
        <template v-else-if="prop === 'extension.type'">
          {{ getTypeText(row.extension?.type) }}
        </template>
        <template v-else>
          {{ row[prop] }}
        </template>
      </template>
    </NormalTable>

    <!-- 弹窗组件 -->
    <TypeDialog
      v-model:visible="dialogVisible"
      :form-data="currentFormData"
      :tree-data="treeData"
      :mode="dialogMode"
      @save="handleSave"
      @cancel="handleDialogCancel"
    />
  </div>
</template>

<script lang="ts" setup>
import { ref, computed, onMounted, type Ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import NormalTable from '@/components/normaltable/NormalTable.vue'
import type { MyTableColumn, MyTableOperationsBtn, PageDTO } from '@/components/normaltable/type'
import TypeDialog from './TypeDialog.vue'
import SearchPopover, { type SearchForm } from './SearchPopover.vue' // 导入 SearchPopover 组件和类型

// 定义接口
interface MenuItem {
  id: number
  name: string
  key: string
  resource: string
  sort: number
  data: string
  extension: {
    model: number
    type: number
  }
  sub?: MenuItem[]
}

// 模拟API
const api = {
  record: async (params?: any) => {
    // 模拟API调用
    return new Promise((resolve) => {
      setTimeout(() => {
        // 这里应该是实际的后端响应
        resolve({
          state: 'success',
          info: [], // 实际数据
          count: 0 // 实际总数
        })
      }, 500)
    })
  },
  get: async (id: number) => {
    return new Promise((resolve) => {
      setTimeout(() => {
        resolve({
          state: 'success',
          info: {}
        })
      }, 500)
    })
  },
  save: async (data: MenuItem) => {
    return new Promise((resolve) => {
      setTimeout(() => {
        resolve({
          state: 'success'
        })
      }, 500)
    })
  },
  del: async (id: number) => {
    return new Promise((resolve) => {
      setTimeout(() => {
        resolve({
          state: 'success'
        })
      }, 500)
    })
  }
}

// 响应式数据
const tableData: Ref<MenuItem[]> = ref([])
const dialogVisible = ref(false)
const dialogMode = ref<'add' | 'edit'>('add')
const currentFormData = ref<MenuItem>()

// 搜索表单 - 使用 SearchForm 接口
const searchFrom = ref<SearchForm>({
  name: "",
  key: "",
  resource: "",
  model: null,
  type: null,
  state: 0
})

// 表格分页数据 - 适配 NormalTable 的数据结构
const tablePageData = ref<PageDTO<MenuItem>>({
  rows: [],
  total: 0,
  pageIndex: 1,
  pageSize: 30
})

// 表格列配置
const tableColumns = ref<MyTableColumn[]>([
  { prop: 'name', label: '菜单名称', width: '220px', align: 'left' },
  { prop: 'key', label: '菜单标识', width: '120px', align: 'center' },
  { prop: 'extension.model', label: '菜单模式', width: '120px', align: 'center' },
  { prop: 'extension.type', label: '菜单类型', width: '120px', align: 'center' },
  { prop: 'resource', label: '菜单地址', width: '160px', align: 'center' },
  { prop: 'sort', label: '菜单排序', width: '90px', align: 'center' },
  { prop: 'data', label: '备注信息', width: '160px', align: 'center' },
  { prop: 'operate', label: '相关操作', width: '160px', align: 'center' }
])

// 表格操作按钮配置
const tableOperBtns = ref<MyTableOperationsBtn[]>([
  { text: '详情', evtname: 'detail', attr: { size: 'small', type: 'primary' } },
  { text: '删除', evtname: 'delete', attr: { size: 'small', type: 'danger' } }
])

// 计算属性
const treeData = computed(() => [{
  id: 0,
  name: '默认菜单',
  sub: tableData.value,
  extension: { model: 0, type: 0 }
}])

// 方法
const fetchMenuData = async (): Promise<void> => {
  try {
    // 构建请求参数
    const params = {
      page: tablePageData.value.pageIndex,
      limit: tablePageData.value.pageSize,
      ...searchFrom.value
    }

    // 清理空值参数
    Object.keys(params).forEach(key => {
      if (params[key] === '' || params[key] === null || params[key] === undefined) {
        delete params[key]
      }
    })

    const result: any = await api.record(params)
    if (result.state === 'success') {
      tableData.value = result.info
      // 更新 NormalTable 的数据
      tablePageData.value.rows = result.info
      tablePageData.value.total = result.count || 0
    } else {
      ElMessage({
        type: 'warning',
        message: result.message || '获取数据失败'
      })
    }
  } catch (error) {
    ElMessage({
      type: 'error',
      message: '服务器响应超时!'
    })
    console.error('Error fetching menu data:', error)
  }
}

// 搜索方法
const handleSearch = (currentPage?: number): void => {
  if (currentPage) {
    tablePageData.value.pageIndex = currentPage
  }
  fetchMenuData()
}

// 重置搜索
const handleReset = (): void => {
  // 这里不需要再重置 searchFrom，因为 SearchPopover 组件内部已经处理了
  tablePageData.value.pageIndex = 1
  fetchMenuData()
  ElMessage({
    type: 'success',
    message: '搜索条件已重置!'
  })
}

// NormalTable 分页变化处理
const handlePageChange = (data: PageDTO<MenuItem>): void => {
  tablePageData.value = data
  fetchMenuData()
}

// NormalTable 操作按钮点击处理
const handleTableOperClick = (index: number, row: MenuItem, evtname: string): void => {
  switch (evtname) {
    case 'detail':
      handleEdit(row.id)
      break
    case 'delete':
      handleDelete(row.id)
      break
    default:
      console.warn('未知的操作类型:', evtname)
  }
}

// 菜单模式文本转换
const getModelText = (model: number): string => {
  const modelMap: { [key: number]: string } = {
    0: '目录',
    1: '菜单',
    2: '按钮'
  }
  return modelMap[model] || '未知'
}

// 菜单类型文本转换
const getTypeText = (type: number): string => {
  const typeMap: { [key: number]: string } = {
    0: '系统菜单',
    1: '业务菜单'
  }
  return typeMap[type] || '未知'
}

const handleAdd = (): void => {
  dialogMode.value = 'add'
  currentFormData.value = undefined
  dialogVisible.value = true
}

const handleEdit = async (id: number): Promise<void> => {
  dialogMode.value = 'edit'

  try {
    const result: any = await api.get(id)
    if (result.state === 'success') {
      currentFormData.value = result.info
      dialogVisible.value = true
    } else {
      ElMessage({
        type: 'warning',
        message: result.message || '获取详情失败'
      })
    }
  } catch (error) {
    ElMessage({
      type: 'error',
      message: '服务器响应超时!'
    })
    console.error('Error fetching menu detail:', error)
  }
}

const handleSave = async (formData: MenuItem): Promise<void> => {
  try {
    const result: any = await api.save(formData)
    if (result.state === 'success') {
      await fetchMenuData()
      dialogVisible.value = false
      ElMessage({
        type: 'success',
        message: '详情保存成功!'
      })
    } else {
      ElMessage({
        type: 'warning',
        message: result.message || '保存失败'
      })
    }
  } catch (error) {
    ElMessage({
      type: 'error',
      message: '服务器响应超时!'
    })
    console.error('Error saving menu:', error)
  }
}

const handleDelete = async (id: number): Promise<void> => {
  try {
    await ElMessageBox.confirm('您确定要删除该数据吗?', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    const result: any = await api.del(id)
    if (result.state === 'success') {
      await fetchMenuData()
      ElMessage({
        type: 'success',
        message: '删除成功!'
      })
    } else {
      ElMessage({
        type: 'warning',
        message: result.message || '删除失败'
      })
    }
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage({
        type: 'error',
        message: '服务器响应超时!'
      })
      console.error('Error deleting menu:', error)
    }
  }
}

const handleReload = (): void => {
  fetchMenuData()
  ElMessage({
    type: 'success',
    message: '页面刷新成功!'
  })
}

const handleDialogCancel = (): void => {
  dialogVisible.value = false
  currentFormData.value = undefined
}

// 生命周期
onMounted(() => {
  fetchMenuData()
})
</script>

<style scoped>
.layout {
  display: flex;
  justify-content: space-between;
}
</style>
