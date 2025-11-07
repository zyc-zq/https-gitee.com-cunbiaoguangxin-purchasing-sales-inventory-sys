<template>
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
          <el-button @click="handleEdit(row.id)" size="small">编辑</el-button>
          <el-button @click="handleDelete(row.id)" size="small">删除</el-button>
        </el-button-group>
      </template>
    </template>
  </NormalTable>

  <!-- 弹窗组件 -->
  <CreateDialog
    v-model:visible="dialogVisible"
    :form-data="currentFormData"
    :dictionary-types="dictionaryTypes"
    :mode="dialogMode"
    @save="handleSave"
    @cancel="handleDialogCancel"
  />
</template>

<script lang="ts" setup>
import { ref, computed, onMounted, type Ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import NormalTable from '@/components/normaltable/NormalTable.vue'
import type { MyTableColumn, MyTableOperationsBtn, PageDTO } from '@/components/normaltable/type'
import CreateDialog from './CreateDialog.vue'
import SearchPopover, { type SearchForm } from './SearchPopover.vue'
import {
  getDictionaryTypeList,
  addDictionaryType,
  updateDictionaryType,
  deleteDictionaryType
} from '@/apis/sysmanage/dictionary/index'
import type { 字典类型查询数据对象, TypeRequest, TypePageRequest, DictionaryType } from '@/apis/sysmanage/dictionary/type'

// 使用字典类型数据模型作为表格数据类型
type TableDataItem = DictionaryType;

// 响应式数据
const tableData: Ref<TableDataItem[]> = ref([])
const dictionaryTypes: Ref<DictionaryType[]> = ref([]) // 字典类型列表
const dialogVisible = ref(false)
const dialogMode = ref<'add' | 'edit'>('add')
const currentFormData = ref<(TypeRequest & { id?: number }) | undefined>()

// 搜索表单 - 调整为字典类型搜索字段
const searchFrom = ref<SearchForm>({
  name: "",
  code: "",
  remark: ""
})

// 表格分页数据
const tablePageData = ref<PageDTO<TableDataItem>>({
  rows: [],
  total: 0,
  pageIndex: 1,
  pageSize: 30
})

// 表格列配置 - 调整为字典类型字段
const tableColumns = ref<MyTableColumn[]>([
  { prop: 'name', label: '字典类型名称', 'min-width': '200px', align: 'left' },
  { prop: 'code', label: '字典类型编码', 'min-width': '150px', align: 'center' },
  { prop: 'remark', label: '备注', 'min-width': '250px', align: 'center' },
  { prop: 'operate', label: '相关操作', 'min-width': '160px', align: 'center' }
])

// 表格操作按钮配置
const tableOperBtns = ref<MyTableOperationsBtn[]>([
  { text: '编辑', evtname: 'edit', attr: { size: 'small', type: 'primary' } },
  { text: '删除', evtname: 'delete', attr: { size: 'small', type: 'danger' } }
])

// 计算属性 - 移除不需要的树形数据
const treeData = computed(() => [])

// 方法
const fetchDictionaryData = async (): Promise<void> => {
  try {
    // 构建请求参数
    const params: Record<string, any> = {
      pageIndex: tablePageData.value.pageIndex.toString(),
      pageSize: tablePageData.value.pageSize.toString(),
      ...searchFrom.value
    }

    // 清理空值参数
    Object.keys(params).forEach(key => {
      if (params[key] === '' || params[key] === null || params[key] === undefined) {
        delete params[key]
      }
    })

    const result = await getDictionaryTypeList(params as TypePageRequest) as { code: number; message?: string; data?: any[]; total?: number }
    if (result.code === 200 && result.data) {
      tableData.value = result.data as TableDataItem[]
      // 更新 NormalTable 的数据
      tablePageData.value.rows = result.data as TableDataItem[]
      tablePageData.value.total = result.total || result.data.length || 0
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
    console.error('Error fetching dictionary type data:', error)
  }
}

// 加载字典类型（用于弹窗中的字典类型选择，这里可以复用表格数据）
const loadDictionaryTypes = async (): Promise<void> => {
  try {
    const result = await getDictionaryTypeList() as { code: number; message?: string; data?: DictionaryType[] }
    if (result.code === 200 && result.data) {
      dictionaryTypes.value = result.data
    }
  } catch (error) {
    console.error('Error loading dictionary types:', error)
  }
}

// 搜索方法
const handleSearch = (currentPage?: number): void => {
  if (currentPage) {
    tablePageData.value.pageIndex = currentPage
  }
  fetchDictionaryData()
}

// 重置搜索
const handleReset = (): void => {
  tablePageData.value.pageIndex = 1
  fetchDictionaryData()
  ElMessage({
    type: 'success',
    message: '搜索条件已重置!'
  })
}

// NormalTable 分页变化处理
const handlePageChange = (data: PageDTO<TableDataItem>): void => {
  tablePageData.value = data
  fetchDictionaryData()
}

// NormalTable 操作按钮点击处理
const handleTableOperClick = (index: number, row: TableDataItem, evtname: string): void => {
  switch (evtname) {
    case 'edit':
      handleEdit(row.id)
      break
    case 'delete':
      handleDelete(row.id)
      break
    default:
      console.warn('未知的操作类型:', evtname)
  }
}

const handleAdd = (): void => {
  dialogMode.value = 'add'
  currentFormData.value = undefined
  dialogVisible.value = true
}

const handleEdit = async (id: number): Promise<void> => {
  dialogMode.value = 'edit'

  // 从列表数据中查找字典类型
  const dictionaryType = tableData.value.find(item => item.id === id)
  if (dictionaryType) {
    // 将 DictionaryType 转换为 TypeRequest 类型
    currentFormData.value = {
      code: dictionaryType.code || '',
      name: dictionaryType.name || '',
      remark: dictionaryType.remark,
      id: dictionaryType.id
    }
    dialogVisible.value = true
  } else {
    ElMessage({
      type: 'warning',
      message: '未找到字典类型信息'
    })
  }
}

const handleSave = async (formData: Partial<TypeRequest> & { id?: number }): Promise<void> => {
  try {
    let result: { code: number; message?: string }
    if (dialogMode.value === 'add') {
      // 新增字典类型
      result = await addDictionaryType(formData as TypeRequest) as { code: number; message?: string }
    } else {
      // 修改字典类型 - 需要找到对应的ID
      const dictionaryType = tableData.value.find(item =>
        item.name === formData.name &&
        item.code === formData.code
      )
      if (dictionaryType && dictionaryType.id) {
        result = await updateDictionaryType(dictionaryType.id, formData as TypeRequest) as { code: number; message?: string }
      } else {
        ElMessage({
          type: 'warning',
          message: '未找到要修改的字典类型'
        })
        return
      }
    }

    if (result.code === 200) {
      await fetchDictionaryData()
      dialogVisible.value = false
      ElMessage({
        type: 'success',
        message: `字典类型${dialogMode.value === 'add' ? '新增' : '编辑'}成功!`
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
    console.error('Error saving dictionary type:', error)
  }
}

const handleDelete = async (id: number): Promise<void> => {
  try {
    await ElMessageBox.confirm('您确定要删除该字典类型吗?', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    const result = await deleteDictionaryType(id) as { code: number; message?: string }
    if (result.code === 200) {
      await fetchDictionaryData()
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
      console.error('Error deleting dictionary type:', error)
    }
  }
}

const handleReload = (): void => {
  fetchDictionaryData()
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
  fetchDictionaryData()
  loadDictionaryTypes() // 加载字典类型
})
</script>

<style scoped>
.layout {
  display: flex;
  justify-content: space-between;
}
</style>
