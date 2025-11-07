<!--
 * @Author: f1-duanhong 1271736670@qq.com
 * @Date: 2025-10-25 13:25:14
 * @LastEditors: f1-duanhong 1271736670@qq.com
 * @LastEditTime: 2025-10-26 00:29:21
 * @FilePath: \psi-frontend\src\views\sysmanage\import\Import.vue
 * @Description: 系统配置-导入模板主页面
-->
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
            <el-button @click="row.id !== undefined && handleDetail(row.id)" size="small">详情</el-button>
            <el-button @click="row.id !== undefined && handleEdit(row.id)" size="small">编辑</el-button>
            <el-button
              @click="handleToggleStatus(row)"
              :style="row.status === 1 ? 'color: #F56C6C;' : 'color: #67C23A;'"
              size="small"
              plain
            >
              {{ row.status === 1 ? '停用' : '启用' }}
            </el-button>
            <el-button @click="handleDelete(row.savePath)" size="small">删除</el-button>
          </el-button-group>
        </template>
        <template v-else-if="prop === 'saveType'">
          {{ getStorageTypeText(row.saveType) }}
        </template>
        <template v-else-if="prop === 'status'">
          <el-tag :type="row.status === 1 ? 'success' : 'info'">
            {{ getDataStatusText(row.status) }}
          </el-tag>
        </template>
        <template v-else>
          {{ row[prop] }}
        </template>
      </template>
    </NormalTable>

    <!-- 新增/编辑弹窗 -->
    <CreateDialog
      v-model:visible="createDialogVisible"
      :form-data="currentFormData"
      :tree-data="treeData"
      :mode="dialogMode"
      @save="handleSave"
      @cancel="handleDialogCancel"
    />

    <!-- 详情弹窗 -->
    <DetailDialog
      v-model:visible="detailDialogVisible"
      :form-data="currentDetailData"
      @close="handleDetailClose"
    />
  </div>
</template>

<script lang="ts" setup>
import { ref, computed, onMounted, type Ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import NormalTable from '@/components/normaltable/NormalTable.vue'
import type { MyTableColumn, MyTableOperationsBtn, PageDTO } from '@/components/normaltable/type'
import CreateDialog from './CreateDialog.vue'
import DetailDialog from './DetailDialog.vue'  // 导入详情弹窗
import SearchPopover, { type SearchForm } from './SearchPopover.vue'
import { getTemplateList,
  importTemplate,
  downloadTemplate,
  updateTemplate,
  deleteTemplate,
  type Request
} from '@/apis/sysmanage/import/index'
import type { ImportTemplateList } from '@/apis/sysmanage/import/type'

// 响应式数据
const tableData: Ref<ImportTemplateList[]> = ref([])
const createDialogVisible = ref(false)  // 新增/编辑弹窗显示状态
const detailDialogVisible = ref(false)  // 详情弹窗显示状态
const dialogMode = ref<'add' | 'edit'>('add')
const currentFormData = ref<ImportTemplateList>()  // 编辑表单数据
const currentDetailData = ref<ImportTemplateList>()  // 详情数据

// 搜索表单 - 根据接口字段结构调整
const searchFrom = ref<SearchForm>({
  templateName: "",
  templateCode: "",
  saveType: undefined,
  status: undefined
})

// 表格分页数据
const tablePageData = ref<PageDTO<ImportTemplateList>>({
  rows: [],
  total: 0,
  pageIndex: 1,
  pageSize: 30
})

// 表格列配置 - 使用接口字段名
const tableColumns = ref<MyTableColumn[]>([
  { prop: 'templateName', label: '模板名称', 'min-width': '120px', align: 'center' },
  { prop: 'templateCode', label: '模板编码', 'min-width': '120px', align: 'center' },
  { prop: 'saveType', label: '存储方式', 'min-width': '120px', align: 'center' },
  { prop: 'status', label: '数据状态', 'min-width': '120px', align: 'center' },
  { prop: 'createTime', label: '创建时间', 'min-width': '120px', align: 'center' },
  { prop: 'operate', label: '操作', 'min-width': '220px', align: 'center' }  // 增加宽度以容纳更多按钮
])

// 表格操作按钮配置
const tableOperBtns = ref<MyTableOperationsBtn[]>([
  { text: '详情', evtname: 'detail', attr: { size: 'small', type: 'primary' } },
  { text: '编辑', evtname: 'edit', attr: { size: 'small', type: 'warning' } },
  { text: '删除', evtname: 'delete', attr: { size: 'small', type: 'danger' } },
])

// 计算属性
const treeData = computed(() => [{
  id: 0,
  templateName: '默认模板',
  templateCode: 'DEFAULT',
  saveType: 'local',
  status: 1,
  createTime: new Date().toISOString()
}])

// 方法
const fetchMenuData = async (): Promise<void> => {
  try {
    // 构建请求参数 - 使用接口字段名
    const params: Record<string, any> = {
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

    const result = await getTemplateList(params) as { code: number; message?: string; data?: ImportTemplateList[]; total?: number }
    if (result.code === 200 && result.data) {
      tableData.value = result.data
      // 更新 NormalTable 的数据
      tablePageData.value.rows = result.data
      tablePageData.value.total = result.data.length || 0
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
const handlePageChange = (data: PageDTO<ImportTemplateList>): void => {
  tablePageData.value = data
  fetchMenuData()
}

// NormalTable 操作按钮点击处理
const handleTableOperClick = (index: number, row: ImportTemplateList, evtname: string): void => {
  switch (evtname) {
    case 'detail':
      if (row.id !== undefined) {
        handleDetail(row.id)
      }
      break
    case 'edit':
      if (row.id !== undefined) {
        handleEdit(row.id)
      }
      break
    case 'delete':
      handleDelete(row.savePath || '')
      break
    default:
      console.warn('未知的操作类型:', evtname)
  }
}

// 存储方式文本转换
const getStorageTypeText = (saveType: string): string => {
  const storageTypeMap: { [key: string]: string } = {
    'local': '本地存储',
    'cloud': '云存储',
    'database': '数据库存储',
    'filesystem': '文件系统'
  }
  return storageTypeMap[saveType] || saveType || '未知'
}

// 数据状态文本转换
const getDataStatusText = (status: number): string => {
  const dataStatusMap: { [key: number]: string } = {
    0: '未使用',
    1: '使用中',
  }
  return dataStatusMap[status] || '未知'
}

// 启用/停用模板
const handleToggleStatus = async (row: ImportTemplateList): Promise<void> => {
  try {
    const newStatus = row.status === 1 ? 0 : 1
    const actionText = newStatus === 1 ? '启用' : '停用'

    await ElMessageBox.confirm(
      `您确定要${actionText}该模板吗?`,
      '提示',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }
    )

    const requestData: Request = {
      templateName: row.templateName,
      templateCode: row.templateCode,
      saveType: row.saveType,
      status: newStatus,
      remark: row.remark,
      savePath: row.savePath
    }

    if (row.id === undefined) {
      ElMessage({
        type: 'warning',
        message: '模板ID不存在'
      })
      return
    }

    const result = await updateTemplate(row.id, requestData) as { code: number; message?: string }
    if (result.code === 200) {
      await fetchMenuData()
      ElMessage({
        type: 'success',
        message: `${actionText}成功!`
      })
    } else {
      ElMessage({
        type: 'warning',
        message: result.message || `${actionText}失败`
      })
    }
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage({
        type: 'error',
        message: '操作失败，请重试!'
      })
      console.error('Error toggling template status:', error)
    }
  }
}

// 新增模板
const handleAdd = (): void => {
  dialogMode.value = 'add'
  currentFormData.value = undefined
  createDialogVisible.value = true
}

// 编辑模板
const handleEdit = async (id: number): Promise<void> => {
  dialogMode.value = 'edit'
  const template = tableData.value.find(item => item.id === id)
  if (template) {
    currentFormData.value = { ...template }
    createDialogVisible.value = true
  } else {
    ElMessage({
      type: 'warning',
      message: '未找到模板信息'
    })
  }
}

// 查看详情
const handleDetail = async (id: number): Promise<void> => {
  const template = tableData.value.find(item => item.id === id)
  if (template) {
    currentDetailData.value = { ...template }
    detailDialogVisible.value = true
  } else {
    ElMessage({
      type: 'warning',
      message: '未找到模板信息'
    })
  }
}

// 详情弹窗关闭处理
const handleDetailClose = (): void => {
  detailDialogVisible.value = false
  currentDetailData.value = undefined
}

// 保存模板（新增/编辑）
const handleSave = async (formData: any): Promise<void> => {
  try {
    let result
    if (dialogMode.value === 'add') {
      // 新增模板
      const requestData: Request = {
        templateName: formData.templateName,
        templateCode: formData.templateCode || `TEMP_${Date.now()}`,
        saveType: formData.saveType || 'local',
        status: formData.status || 1,
        remark: formData.remark,
        savePath: formData.file ? `/templates/${formData.file.name}` : ''
      }
      result = await importTemplate(requestData) as { code: number; message?: string }
    } else {
      // 修改模板
      const requestData: Request = {
        templateName: formData.templateName,
        templateCode: formData.templateCode,
        saveType: formData.saveType,
        status: formData.status,
        remark: formData.remark,
        savePath: formData.savePath
      }
      if (formData.id === undefined) {
        ElMessage({
          type: 'warning',
          message: '模板ID不存在'
        })
        return
      }
      result = await updateTemplate(formData.id, requestData) as { code: number; message?: string }
    }

    if (result.code === 200) {
      await fetchMenuData()
      createDialogVisible.value = false
      ElMessage({
        type: 'success',
        message: `模板${dialogMode.value === 'add' ? '新增' : '编辑'}成功!`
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

const handleDelete = async (savePath: string): Promise<void> => {
  try {
    await ElMessageBox.confirm('您确定要删除该模板吗?', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    const result = await deleteTemplate(savePath) as { code: number; message?: string }
    if (result.code === 200) {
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
  createDialogVisible.value = false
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
