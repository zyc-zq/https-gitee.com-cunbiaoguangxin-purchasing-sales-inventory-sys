<template>
  <div class="supplier-management">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>供应商管理</span>
        </div>
      </template>

      <!-- 使用自定义搜索组件 -->
      <MySearch
        :model="searchForm"
        :items="searchItems"
        formtitle="供应商搜索"
        @search="handleSearch"
        @reset="handleReset"
      />

      <!-- 操作按钮区域 -->
      <div class="action-buttons">
        <el-button type="primary" @click="handleAdd">新增供应商</el-button>
        <el-button type="danger" @click="handleBatchDelete" :disabled="!hasSelection">批量删除</el-button>
      </div>

      <!-- 使用自定义表格组件 -->
      <MyTable
        v-loading="loading"
        :columns="tableColumns"
        :data="supplierList"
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
import { SupplierAPI, type Supplier, type SupplierQuery } from '@/apis/basicdata/supplier'
import MySearch from '@/components/mysearch/MySearch.vue'
import MyTable, { type MyTableColumn } from '@/components/mytable/MyTable.vue'
import MyFormDialog from '@/components/mydialog/MyFormDialog.vue'
import type { MyFormItemAttr } from '@/components/myform/type'

// 搜索表单
const searchForm = reactive<SupplierQuery>({
  name: '',
  code: '',
  contactPerson: '',
  phone: '',
  status: undefined
})

// 搜索项配置
const searchItems = ref<MyFormItemAttr[]>([
  {
    label: '供应商名称',
    prop: 'name',
    type: 'input',
    options: {
      placeholder: '请输入供应商名称',
      clearable: true
    }
  },
  {
    label: '供应商编码',
    prop: 'code',
    type: 'input',
    options: {
      placeholder: '请输入供应商编码',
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
    label: '联系电话',
    prop: 'phone',
    type: 'input',
    options: {
      placeholder: '请输入联系电话',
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
    label: '供应商编码',
    width: 120
  },
  {
    prop: 'name',
    label: '供应商名称',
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
    prop: 'email',
    label: '电子邮箱',
    width: 180,
    showOverflowTooltip: true
  },
  {
    prop: 'bank',
    label: '开户银行',
    width: 120,
    showOverflowTooltip: true
  },
  {
    prop: 'taxNo',
    label: '税号',
    width: 180,
    showOverflowTooltip: true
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
const supplierList = ref<Supplier[]>([])
const loading = ref(false)
const selectedRows = ref<Supplier[]>([])

// 弹窗相关
const dialogRef = ref()
const dialogType = ref<'add' | 'edit'>('add')
const dialogTitle = computed(() => {
  return dialogType.value === 'add' ? '新增供应商' : '编辑供应商'
})
const formData = reactive<Partial<Supplier>>({
  id: '',
  name: '',
  code: '',
  contactPerson: '',
  phone: '',
  email: '',
  address: '',
  bank: '',
  account: '',
  taxNo: '',
  status: 1
})

// 表单项配置
const formItems = ref<MyFormItemAttr[]>([
  {
    label: '供应商名称',
    prop: 'name',
    type: 'input',
    options: {
      placeholder: '请输入供应商名称'
    }
  },
  {
    label: '供应商编码',
    prop: 'code',
    type: 'input',
    options: {
      placeholder: '请输入供应商编码'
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
    label: '电子邮箱',
    prop: 'email',
    type: 'input',
    options: {
      placeholder: '请输入电子邮箱'
    }
  },
  {
    label: '供应商地址',
    prop: 'address',
    type: 'textarea',
    options: {
      placeholder: '请输入供应商地址',
      rows: 2
    }
  },
  {
    label: '开户银行',
    prop: 'bank',
    type: 'input',
    options: {
      placeholder: '请输入开户银行'
    }
  },
  {
    label: '银行账号',
    prop: 'account',
    type: 'input',
    options: {
      placeholder: '请输入银行账号'
    }
  },
  {
    label: '税号',
    prop: 'taxNo',
    type: 'input',
    options: {
      placeholder: '请输入税号'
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
  name: [{ required: true, message: '请输入供应商名称', trigger: 'blur' }],
  code: [{ required: true, message: '请输入供应商编码', trigger: 'blur' }],
  contactPerson: [{ required: true, message: '请输入联系人', trigger: 'blur' }],
  phone: [
    { required: true, message: '请输入联系电话', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  email: [
    { required: true, message: '请输入电子邮箱', trigger: 'blur' },
    { type: 'email', message: '请输入正确的电子邮箱格式', trigger: 'blur' }
  ],
  bank: [{ required: true, message: '请输入开户银行', trigger: 'blur' }],
  account: [{ required: true, message: '请输入银行账号', trigger: 'blur' }],
  taxNo: [{ required: true, message: '请输入税号', trigger: 'blur' }]
}

// 计算属性
const hasSelection = computed(() => selectedRows.value.length > 0)

// 生命周期
onMounted(() => {
  loadSupplierList()
})

// 加载供应商列表
async function loadSupplierList() {
  loading.value = true
  try {
    const params = {
      ...searchForm,
      current: pagination.current,
      size: pagination.size
    }
    const res = await SupplierAPI.getSupplierList(params)
    supplierList.value = res.data.records
    pagination.total = res.data.total
  } catch (error) {
    ElMessage.error('加载供应商列表失败')
    console.error('加载供应商列表失败:', error)
  } finally {
    loading.value = false
  }
}

// 查询
function handleSearch() {
  pagination.current = 1
  loadSupplierList()
}

// 重置
function handleReset() {
  Object.assign(searchForm, {
    name: '',
    code: '',
    contactPerson: '',
    phone: '',
    status: undefined
  })
}

// 选择变化
function handleSelectionChange(val: Supplier[]) {
  selectedRows.value = val
}

// 分页大小变化
function handleSizeChange(val: number) {
  pagination.size = val
  loadSupplierList()
}

// 页码变化
function handleCurrentChange(val: number) {
  pagination.current = val
  loadSupplierList()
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
    email: '',
    address: '',
    bank: '',
    account: '',
    taxNo: '',
    status: 1
  })
  // 打开自定义对话框
  if (dialogRef.value) {
    dialogRef.value.openDialog()
  }
}

// 编辑
function handleEdit(row: Supplier) {
  dialogType.value = 'edit'
  // 复制数据到表单
  Object.assign(formData, row)
  // 打开自定义对话框
  if (dialogRef.value) {
    dialogRef.value.openDialog()
  }
}

// 删除
function handleDelete(row: Supplier) {
  ElMessageBox.confirm(`确定要删除供应商「${row.name}」吗？`, '删除确认', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      await SupplierAPI.deleteSupplier(row.id)
      ElMessage.success('删除成功')
      loadSupplierList()
    } catch (error) {
      ElMessage.error('删除失败')
    }
  })
}

// 批量删除
function handleBatchDelete() {
  if (selectedRows.value.length === 0) {
    ElMessage.warning('请选择要删除的供应商')
    return
  }

  ElMessageBox.confirm(`确定要删除选中的 ${selectedRows.value.length} 个供应商吗？`, '删除确认', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      const ids = selectedRows.value.map(row => row.id)
      await SupplierAPI.batchDeleteSupplier(ids)
      ElMessage.success('删除成功')
      loadSupplierList()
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
      await SupplierAPI.addSupplier(formData)
      ElMessage.success('新增成功')
    } else {
      await SupplierAPI.updateSupplier(formData.id!, formData)
      ElMessage.success('更新成功')
    }
    
    // 关闭自定义对话框
    if (dialogRef.value) {
      dialogRef.value.closeDialog()
    }
    loadSupplierList()
  } catch (error) {
    ElMessage.error(dialogType.value === 'add' ? '新增失败' : '更新失败')
  }
}
</script>

<style scoped>
.supplier-management {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.action-buttons {
  margin-bottom: 20px;
  display: flex;
  gap: 10px;
}
</style>
