<template>
  <div class="layout">
    <SearchPopover v-model="searchFrom" @search="handleSearch(1)" @reset="handleReset" />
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
import { ref, onMounted, type Ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import NormalTable from '@/components/normaltable/NormalTable.vue'
import type { MyTableColumn, MyTableOperationsBtn, PageDTO } from '@/components/normaltable/type'
import CreateDialog from './CreateDialog.vue'
import SearchPopover, { type SearchForm } from './SearchPopover.vue'
import {
  getDictionaryTypeList,
  addDictionaryType,
  updateDictionaryType,
  deleteDictionaryType,
  type TypeRequest,
  type TypePageRequest
} from '@/apis/sysmanage/dictionary/index'

// 定义字典类型数据结构接口
interface DictionaryTypeItem extends TypeRequest {
  id: string | number
}

// 响应式数据
const tableData: Ref<DictionaryTypeItem[]> = ref([]) // 表格数据
const dictionaryTypes: Ref<DictionaryTypeItem[]> = ref([]) // 字典类型名称列表
const dialogVisible = ref(false)
const dialogMode = ref<'add' | 'edit'>('add')
const currentFormData = ref<TypeRequest>()

// 搜索表单
const searchFrom = ref<SearchForm>({
  name: '',
  code: '',
  remark: ''
})

// 表格分页数据
const tablePageData = ref<PageDTO<DictionaryTypeItem>>({
  rows: [],
  total: 0,
  pageIndex: 1,
  pageSize: 30
})

// 表格列配置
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

// 方法：获取字典类型数据
async function fetchDictionaryData(): Promise<void> {
  try {
    const params: TypePageRequest = {
      pageIndex: tablePageData.value.pageIndex,
      pageSize: tablePageData.value.pageSize,
      name: searchFrom.value.name || undefined
    }

    // 调用接口（使用回调函数方式处理响应）
    getDictionaryTypeList(
      params,
      (data) => {
        // 成功回调：处理分页数据
        tablePageData.value.rows = data.rows || []
        tablePageData.value.total = data.total || 0
        tableData.value = data.rows || []
      },
      (error) => {
        // 失败回调：显示错误信息
        ElMessage({
          type: 'warning',
          message: error instanceof Error ? error.message : '获取数据失败'
        })
        console.error('获取字典类型数据失败:', error)
      }
    )
  } catch (error) {
    ElMessage({
      type: 'error',
      message: '服务器响应超时!'
    })
    console.error('Error fetching dictionary type data:', error)
  }
}

// 加载字典类型列表（用于弹窗）
async function loadDictionaryTypes(): Promise<void> {
  try {
    getDictionaryTypeList(
      {},
      (data) => {
        dictionaryTypes.value = data.rows || []
      },
      (error) => {
        console.error('加载字典类型失败:', error)
      }
    )
  } catch (error) {
    console.error('Error loading dictionary types:', error)
  }
}

// 搜索方法
function handleSearch(currentPage?: number) {
  if (currentPage) {
    tablePageData.value.pageIndex = currentPage
  }
  fetchDictionaryData()
}

// 重置搜索
function handleReset() {
  searchFrom.value = {
    name: '',
    code: '',
    remark: ''
  }
  tablePageData.value.pageIndex = 1
  fetchDictionaryData()
  ElMessage({
    type: 'success',
    message: '搜索条件已重置!'
  })
}

// 分页变化处理
function handlePageChange(data: PageDTO<DictionaryTypeItem>) {
  tablePageData.value.pageIndex = data.pageIndex
  tablePageData.value.pageSize = data.pageSize
  fetchDictionaryData()
}

// NormalTable 操作按钮点击处理
function handleTableOperClick(index: number, row: TableDataItem, evtname: string) {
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

function handleAdd() {
  dialogMode.value = 'add'
  currentFormData.value = undefined
  dialogVisible.value = true
}

async function handleEdit(id: string): Promise<void> {
  dialogMode.value = 'edit'

  // 从列表数据中查找字典类型
  const dictionaryType = tableData.value.find((item) => item.id === id)
  if (dictionaryType) {
    // 将 字典类型查询数据对象 转换为 TypeRequest 类型
    currentFormData.value = {
      code: dictionaryType.code || '',
      name: dictionaryType.name || '',
      remark: dictionaryType.remark
    }
    dialogVisible.value = true
  } else {
    ElMessage({
      type: 'warning',
      message: '未找到字典类型信息'
    })
  }
}

async function handleSave(formData: TypeRequest): Promise<void> {
  try {
    let result
    if (dialogMode.value === 'add') {
      // 新增字典类型
      result = await addDictionaryType(formData)
    } else {
      // 修改字典类型 - 需要找到对应的ID
      const dictionaryType = tableData.value.find(
        (item) => item.name === formData.name && item.code === formData.code
      )
      if (dictionaryType && dictionaryType.id) {
        result = await updateDictionaryType(Number(dictionaryType.id), formData)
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

async function handleDelete(id: string): Promise<void> {
  try {
    await ElMessageBox.confirm('您确定要删除该字典类型吗?', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    const result = await deleteDictionaryType(Number(id))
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

function handleReload() {
  fetchDictionaryData()
  ElMessage({
    type: 'success',
    message: '页面刷新成功!'
  })
}

function handleDialogCancel() {
  dialogVisible.value = false
  currentFormData.value = undefined
}

// 生命周期
onMounted(() => {
  fetchDictionaryData()
  loadDictionaryTypes()
})
</script>

<style scoped>
.layout {
  display: flex;
  justify-content: space-between;
}
</style>
