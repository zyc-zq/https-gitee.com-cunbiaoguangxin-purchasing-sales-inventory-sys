<template>
  <div class="warehouse-management">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>仓库管理</span>
        </div>
      </template>

      <!-- 使用自定义搜索组件 -->
      <MySearch
        :model="searchForm"
        :items="searchItems"
        formtitle="仓库搜索"
        @search="handleSearch"
        @reset="handleReset"
      />

      <!-- 操作按钮区域 -->
      <div class="action-buttons">
        <el-button type="primary" @click="handleAdd">新增仓库</el-button>
        <el-button type="danger" @click="handleBatchDelete" :disabled="!hasSelection">批量删除</el-button>
      </div>

      <!-- 使用自定义表格组件 -->
      <MyTable
        v-loading="loading"
        :columns="tableColumns"
        :data="warehouseList"
        :pagination="pagination"
        @selection-change="handleSelectionChange"
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
      >
        <template #default="{ column, row }">
          <template v-if="column.prop === 'status'">
            <el-tag :type="row.status === 1 ? 'success' : 'danger'">
              {{ row.status === 1 ? '启用' : '禁用' }}
            </el-tag>
          </template>
          <template v-else-if="column.prop === 'action'">
            <el-button size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button size="small" type="danger" @click="handleDelete(row)">删除</el-button>
          </template>
        </template>
      </MyTable>
    </el-card>

    <!-- 使用自定义表单对话框组件 -->
    <MyFormDialog
      ref="dialogRef"
      :data="formData"
      :title="dialogTitle"
      :width="600"
      :formitems="formItems"
      :rules="formRules"
      @submit="handleSubmit"
    />
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, computed } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { WarehouseAPI, type Warehouse, type WarehouseQuery } from '@/apis/basicdata/warehouse'
import { useCommonStore } from '@/stores/common'
import MySearch from '@/components/mysearch/MySearch.vue'
import MyTable, { type MyTableColumn } from '@/components/mytable/MyTable.vue'
import MyFormDialog from '@/components/mydialog/MyFormDialog.vue'
import type { MyFormItemAttr } from '@/components/myform/type'

const commonStore = useCommonStore()

// 搜索表单
const searchForm = reactive<WarehouseQuery>({
  name: '',
  code: '',
  contactPerson: '',
  status: undefined
})

// 搜索项配置
const searchItems = ref<MyFormItemAttr[]>([
  {
    label: '仓库名称',
    prop: 'name',
    type: 'input',
    options: {
      placeholder: '请输入仓库名称',
      clearable: true
    }
  },
  {
    label: '仓库编码',
    prop: 'code',
    type: 'input',
    options: {
      placeholder: '请输入仓库编码',
      clearable: true
    }
  },
  {
    label: '联系人',
    prop: 'contactPerson',
    type: 'input',
    options: {
      placeholder: '请输入联系人',
      clearable: true
    }
  },
  {
    label: '状态',
    prop: 'status',
    type: 'select',
    options: {
      placeholder: '请选择状态',
      clearable: true,
      options: [
        { label: '启用', value: 1 },
        { label: '禁用', value: 0 }
      ]
    }
  }
])

// 表格列配置
const tableColumns = ref<MyTableColumn[]>([
  {
    type: 'selection',
    width: 55
  },
  {
    prop: 'code',
    label: '仓库编码',
    width: 120
  },
  {
    prop: 'name',
    label: '仓库名称',
    showOverflowTooltip: true
  },
  {
    prop: 'contactPerson',
    label: '联系人',
    width: 100
  },
  {
    prop: 'phone',
    label: '联系电话',
    width: 120
  },
  {
    prop: 'address',
    label: '仓库地址',
    showOverflowTooltip: true
  },
  {
    prop: 'capacity',
    label: '仓库容量',
    width: 120
  },
  {
    prop: 'status',
    label: '状态',
    width: 80
  },
  {
    prop: 'createTime',
    label: '创建时间',
    width: 180
  },
  {
    prop: 'action',
    label: '操作',
    width: 150,
    fixed: 'right'
  }
])

// 分页数据
const pagination = reactive({
  current: 1,
  size: 10,
  total: 0
})

// 表格数据
const warehouseList = ref<Warehouse[]>([])
const loading = ref(false)
const selectedRows = ref<Warehouse[]>([])

// 弹窗相关
const dialogRef = ref()
const dialogType = ref<'add' | 'edit'>('add')
const dialogTitle = computed(() => {
  return dialogType.value === 'add' ? '新增仓库' : '编辑仓库'
})
const formData = reactive<Partial<Warehouse>>({
  id: '',
  name: '',
  code: '',
  contactPerson: '',
  phone: '',
  address: '',
  capacity: 1000,
  status: 1
})

// 表单项配置
const formItems = ref<MyFormItemAttr[]>([
  {
    label: '仓库名称',
    prop: 'name',
    type: 'input',
    options: {
      placeholder: '请输入仓库名称'
    }
  },
  {
    label: '仓库编码',
    prop: 'code',
    type: 'input',
    options: {
      placeholder: '请输入仓库编码'
    }
  },
  {
    label: '联系人',
    prop: 'contactPerson',
    type: 'input',
    options: {
      placeholder: '请输入联系人'
    }
  },
  {
    label: '联系电话',
    prop: 'phone',
    type: 'input',
    options: {
      placeholder: '请输入联系电话'
    }
  },
  {
    label: '仓库地址',
    prop: 'address',
    type: 'textarea',
    options: {
      placeholder: '请输入仓库地址',
      rows: 2
    }
  },
  {
    label: '仓库容量',
    prop: 'capacity',
    type: 'number',
    options: {
      placeholder: '请输入仓库容量',
      min: 1
    }
  },
  {
    label: '状态',
    prop: 'status',
    type: 'switch',
    options: {
      activeValue: 1,
      inactiveValue: 0
    }
  }
])

// 表单验证规则
const formRules = {
  name: [{ required: true, message: '请输入仓库名称', trigger: 'blur' }],
  code: [{ required: true, message: '请输入仓库编码', trigger: 'blur' }],
  contactPerson: [{ required: true, message: '请输入联系人', trigger: 'blur' }],
  phone: [
    { required: true, message: '请输入联系电话', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  address: [{ required: true, message: '请输入仓库地址', trigger: 'blur' }],
  capacity: [{ required: true, message: '请输入仓库容量', trigger: 'blur' }]
}

// 计算属性
const hasSelection = computed(() => selectedRows.value.length > 0)

// 生命周期
onMounted(() => {
  initData()
})

// 初始化数据
async function initData() {
  // 加载仓库列表
  await loadWarehouseList()
  // 同时也加载到公共store中供其他地方使用
  await commonStore.loadWarehouseList()
}

// 加载仓库列表
async function loadWarehouseList() {
  loading.value = true
  try {
    const params = {
      ...searchForm,
      current: pagination.current,
      size: pagination.size
    }
    const res = await WarehouseAPI.getWarehouseList(params)
    warehouseList.value = res.data.records
    pagination.total = res.data.total
  } catch (error) {
    ElMessage.error('加载仓库列表失败')
    console.error('加载仓库列表失败:', error)
  } finally {
    loading.value = false
  }
}

// 查询
function handleSearch() {
  pagination.current = 1
  loadWarehouseList()
}

// 重置
function handleReset() {
  Object.assign(searchForm, {
    name: '',
    code: '',
    contactPerson: '',
    status: undefined
  })
}

// 选择变化
function handleSelectionChange(val: Warehouse[]) {
  selectedRows.value = val
}

// 分页大小变化
function handleSizeChange(val: number) {
  pagination.size = val
  loadWarehouseList()
}

// 页码变化
function handleCurrentChange(val: number) {
  pagination.current = val
  loadWarehouseList()
}

// 新增
function handleAdd() {
  dialogType.value = 'add'
  // 清空表单数据
  Object.assign(formData, {
    id: '',
    name: '',
    code: '',
    contactPerson: '',
    phone: '',
    address: '',
    capacity: 1000,
    status: 1
  })
  // 打开自定义对话框
  if (dialogRef.value) {
    dialogRef.value.openDialog()
  }
}

// 编辑
function handleEdit(row: Warehouse) {
  dialogType.value = 'edit'
  // 复制数据到表单
  Object.assign(formData, row)
  // 打开自定义对话框
  if (dialogRef.value) {
    dialogRef.value.openDialog()
  }
}

// 删除
function handleDelete(row: Warehouse) {
  ElMessageBox.confirm(`确定要删除仓库「${row.name}」吗？`, '删除确认', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      await WarehouseAPI.deleteWarehouse(row.id)
      ElMessage.success('删除成功')
      // 重新加载列表和公共store
      await loadWarehouseList()
      await commonStore.loadWarehouseList(true)
    } catch (error) {
      ElMessage.error('删除失败')
    }
  })
}

// 批量删除
function handleBatchDelete() {
  if (selectedRows.value.length === 0) {
    ElMessage.warning('请选择要删除的仓库')
    return
  }

  ElMessageBox.confirm(`确定要删除选中的 ${selectedRows.value.length} 个仓库吗？`, '删除确认', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      const ids = selectedRows.value.map(row => row.id)
      await WarehouseAPI.batchDeleteWarehouse(ids)
      ElMessage.success('删除成功')
      // 重新加载列表和公共store
      await loadWarehouseList()
      await commonStore.loadWarehouseList(true)
      selectedRows.value = []
    } catch (error) {
      ElMessage.error('删除失败')
    }
  })
}

// 提交表单
async function handleSubmit() {
  try {
    if (dialogType.value === 'add') {
      await WarehouseAPI.addWarehouse(formData)
      ElMessage.success('新增成功')
    } else {
      await WarehouseAPI.updateWarehouse(formData.id!, formData)
      ElMessage.success('更新成功')
    }
    
    // 关闭自定义对话框
    if (dialogRef.value) {
      dialogRef.value.closeDialog()
    }
    // 重新加载列表和公共store
    await loadWarehouseList()
    await commonStore.loadWarehouseList(true)
  } catch (error) {
    ElMessage.error(dialogType.value === 'add' ? '新增失败' : '更新失败')
  }
}
</script>

<style scoped>
.warehouse-management {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.search-form {
  margin-bottom: 20px;
}

.action-buttons {
  margin-bottom: 20px;
  display: flex;
  gap: 10px;
}

.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style>
