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
        <template v-else-if="prop === 'storageType'">
          {{ getStorageTypeText(row.storageType) }}
        </template>
        <template v-else-if="prop === 'dataStatus'">
          {{ getDataStatusText(row.dataStatus) }}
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
import SearchPopover, { type SearchForm } from './SearchPopover.vue'

// 定义接口 - 根据新的表格列调整
interface TemplateItem {
  id: number
  templateName: string
  templateCode: string
  storageType: number
  dataStatus: number
  createTime: string
  remark?: string
  // 保留原有字段用于兼容
  name?: string
  type_name?: string
  value?: string
}

// 模拟API
const api = {
  record: async (params?: any) => {
    // 模拟API调用 - 返回符合新字段结构的数据
    return new Promise((resolve) => {
      setTimeout(() => {
        // 模拟数据
        const mockData: TemplateItem[] = [
          {
            id: 1,
            templateName: '用户信息模板',
            templateCode: 'USER_TEMPLATE_001',
            storageType: 1,
            dataStatus: 1,
            createTime: '2024-01-15 10:30:00'
          },
          {
            id: 2,
            templateName: '订单数据模板',
            templateCode: 'ORDER_TEMPLATE_001',
            storageType: 2,
            dataStatus: 0,
            createTime: '2024-01-16 14:20:00'
          }
        ]

        resolve({
          state: 'success',
          info: mockData,
          count: mockData.length
        })
      }, 500)
    })
  },
  get: async (id: number) => {
    return new Promise((resolve) => {
      setTimeout(() => {
        resolve({
          state: 'success',
          info: {
            id,
            templateName: '测试模板',
            templateCode: 'TEST_001',
            storageType: 1,
            dataStatus: 1,
            createTime: '2024-01-15 10:30:00',
            remark: '备注信息'
          }
        })
      }, 500)
    })
  },
  save: async (data: TemplateItem) => {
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
const tableData: Ref<TemplateItem[]> = ref([])
const dialogVisible = ref(false)
const dialogMode = ref<'add' | 'edit'>('add')
const currentFormData = ref<TemplateItem>()

// 搜索表单 - 根据新的字段结构调整
const searchFrom = ref<SearchForm>({
  templateName: "",
  templateCode: "",
  storageType: null,
  dataStatus: null
})

// 表格分页数据
const tablePageData = ref<PageDTO<TemplateItem>>({
  rows: [],
  total: 0,
  pageIndex: 1,
  pageSize: 30
})

// 表格列配置 - 使用新的字段名
const tableColumns = ref<MyTableColumn[]>([
  { prop: 'templateName', label: '模板名称', 'min-width': '220px', align: 'center' },
  { prop: 'templateCode', label: '模板编码', 'min-width': '120px', align: 'center' },
  { prop: 'storageType', label: '存储方式', 'min-width': '120px', align: 'center' },
  { prop: 'dataStatus', label: '数据状态', 'min-width': '120px', align: 'center' },
  { prop: 'createTime', label: '创建时间', 'min-width': '120px', align: 'center' },
  { prop: 'operate', label: '操作', 'min-width': '120px', align: 'center' }
])

// 表格操作按钮配置
const tableOperBtns = ref<MyTableOperationsBtn[]>([
  { text: '详情', evtname: 'detail', attr: { size: 'small', type: 'primary' } },
  { text: '编辑', evtname: 'edit', attr: { size: 'small', type: 'primary' } },
  { text: '删除', evtname: 'delete', attr: { size: 'small', type: 'danger' } },
  { text: '停用', evtname: 'edit', attr: { size: 'small', type: 'primary' } },
])

// 计算属性 - 根据新的数据结构调整
const treeData = computed(() => [{
  id: 0,
  templateName: '默认模板',
  templateCode: 'DEFAULT',
  storageType: 1,
  dataStatus: 1,
  createTime: new Date().toISOString()
}])

// 方法
const fetchMenuData = async (): Promise<void> => {
  try {
    // 构建请求参数 - 使用新的字段名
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
    console.error('Error fetching template data:', error)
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
  tablePageData.value.pageIndex = 1
  fetchMenuData()
  ElMessage({
    type: 'success',
    message: '搜索条件已重置!'
  })
}

// NormalTable 分页变化处理
const handlePageChange = (data: PageDTO<TemplateItem>): void => {
  tablePageData.value = data
  fetchMenuData()
}

// NormalTable 操作按钮点击处理
const handleTableOperClick = (index: number, row: TemplateItem, evtname: string): void => {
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

// 存储方式文本转换
const getStorageTypeText = (storageType: number): string => {
  const storageTypeMap: { [key: number]: string } = {
    1: '本地存储',
    2: '云存储',
    3: '数据库存储',
    4: '文件系统'
  }
  return storageTypeMap[storageType] || '未知'
}

// 数据状态文本转换
const getDataStatusText = (dataStatus: number): string => {
  const dataStatusMap: { [key: number]: string } = {
    0: '禁用',
    1: '启用',
    2: '草稿',
    3: '归档'
  }
  return dataStatusMap[dataStatus] || '未知'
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
    console.error('Error fetching template detail:', error)
  }
}

const handleSave = async (formData: TemplateItem): Promise<void> => {
  try {
    const result: any = await api.save(formData)
    if (result.state === 'success') {
      await fetchMenuData()
      dialogVisible.value = false
      ElMessage({
        type: 'success',
        message: '模板保存成功!'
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
    console.error('Error saving template:', error)
  }
}

const handleDelete = async (id: number): Promise<void> => {
  try {
    await ElMessageBox.confirm('您确定要删除该模板吗?', '提示', {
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
      console.error('Error deleting template:', error)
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
