<template>
  <div class="customer-management">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>客户管理</span>
        </div>
      </template>

      <!-- 搜索区域 -->
      <el-form :model="searchForm" :inline="true" class="search-form">
        <el-form-item label="客户名称">
          <el-input v-model="searchForm.name" placeholder="请输入客户名称" clearable />
        </el-form-item>
        <el-form-item label="客户编码">
          <el-input v-model="searchForm.code" placeholder="请输入客户编码" clearable />
        </el-form-item>
        <el-form-item label="联系人">
          <el-input v-model="searchForm.contactPerson" placeholder="请输入联系人" clearable />
        </el-form-item>
        <el-form-item label="联系电话">
          <el-input v-model="searchForm.phone" placeholder="请输入联系电话" clearable />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" placeholder="请选择状态" clearable>
            <el-option label="启用" :value="1" />
            <el-option label="禁用" :value="0" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

      <!-- 操作按钮区域 -->
      <div class="action-buttons">
        <el-button type="primary" @click="handleAdd">新增客户</el-button>
        <el-button type="danger" @click="handleBatchDelete" :disabled="!hasSelection">批量删除</el-button>
      </div>

      <!-- 数据表格 -->
      <el-table
        v-loading="loading"
        :data="customerList"
        style="width: 100%"
        @selection-change="handleSelectionChange"
      >
        <el-table-column type="selection" width="55" />
        <el-table-column prop="code" label="客户编码" width="120" />
        <el-table-column prop="name" label="客户名称" show-overflow-tooltip />
        <el-table-column prop="contactPerson" label="联系人" width="100" />
        <el-table-column prop="phone" label="联系电话" width="120" />
        <el-table-column prop="email" label="电子邮箱" width="180" show-overflow-tooltip />
        <el-table-column prop="level" label="客户等级" width="100" />
        <el-table-column prop="status" label="状态" width="80">
          <template #default="scope">
            <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">
              {{ scope.row.status === 1 ? '启用' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180" />
        <el-table-column label="操作" width="150" fixed="right">
          <template #default="scope">
            <el-button size="small" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button size="small" type="danger" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div class="pagination">
        <el-pagination
          v-model:current-page="pagination.current"
          v-model:page-size="pagination.size"
          :page-sizes="[10, 20, 50, 100]"
          layout="total, sizes, prev, pager, next, jumper"
          :total="pagination.total"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
        />
      </div>
    </el-card>

    <!-- 编辑弹窗 -->
    <el-dialog
      v-model="dialogVisible"
      :title="dialogType === 'add' ? '新增客户' : '编辑客户'"
      width="600px"
      destroy-on-close
    >
      <el-form
        ref="formRef"
        :model="formData"
        :rules="formRules"
        label-width="100px"
      >
        <el-form-item label="客户名称" prop="name">
          <el-input v-model="formData.name" placeholder="请输入客户名称" />
        </el-form-item>
        <el-form-item label="客户编码" prop="code">
          <el-input v-model="formData.code" placeholder="请输入客户编码" />
        </el-form-item>
        <el-form-item label="联系人" prop="contactPerson">
          <el-input v-model="formData.contactPerson" placeholder="请输入联系人" />
        </el-form-item>
        <el-form-item label="联系电话" prop="phone">
          <el-input v-model="formData.phone" placeholder="请输入联系电话" />
        </el-form-item>
        <el-form-item label="电子邮箱" prop="email">
          <el-input v-model="formData.email" placeholder="请输入电子邮箱" />
        </el-form-item>
        <el-form-item label="客户等级" prop="level">
          <el-select v-model="formData.level" placeholder="请选择客户等级">
            <el-option label="VIP" value="VIP" />
            <el-option label="普通" value="普通" />
            <el-option label="潜在" value="潜在" />
          </el-select>
        </el-form-item>
        <el-form-item label="客户地址" prop="address">
          <el-input
            v-model="formData.address"
            type="textarea"
            :rows="2"
            placeholder="请输入客户地址"
          />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-switch v-model="formData.status" :active-value="1" :inactive-value="0" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, computed } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { CustomerAPI, type Customer, type CustomerQuery } from '@/apis/basicdata/customer'

// 搜索表单
const searchForm = reactive<CustomerQuery>({
  name: '',
  code: '',
  contactPerson: '',
  phone: '',
  status: undefined
})

// 分页数据
const pagination = reactive({
  current: 1,
  size: 10,
  total: 0
})

// 表格数据
const customerList = ref<Customer[]>([])
const loading = ref(false)
const selectedRows = ref<Customer[]>([])

// 弹窗相关
const dialogVisible = ref(false)
const dialogType = ref<'add' | 'edit'>('add')
const formRef = ref()
const formData = reactive<Partial<Customer>>({
  name: '',
  code: '',
  contactPerson: '',
  phone: '',
  email: '',
  address: '',
  level: '普通',
  status: 1
})

// 表单验证规则
const formRules = {
  name: [{ required: true, message: '请输入客户名称', trigger: 'blur' }],
  code: [{ required: true, message: '请输入客户编码', trigger: 'blur' }],
  contactPerson: [{ required: true, message: '请输入联系人', trigger: 'blur' }],
  phone: [
    { required: true, message: '请输入联系电话', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  email: [
    { required: true, message: '请输入电子邮箱', trigger: 'blur' },
    { type: 'email', message: '请输入正确的电子邮箱格式', trigger: 'blur' }
  ],
  level: [{ required: true, message: '请选择客户等级', trigger: 'change' }]
}

// 计算属性
const hasSelection = computed(() => selectedRows.value.length > 0)

// 生命周期
onMounted(() => {
  loadCustomerList()
})

// 加载客户列表
async function loadCustomerList() {
  loading.value = true
  try {
    const params = {
      ...searchForm,
      current: pagination.current,
      size: pagination.size
    }
    const res = await CustomerAPI.getCustomerList(params)
    customerList.value = res.data.records
    pagination.total = res.data.total
  } catch (error) {
    ElMessage.error('加载客户列表失败')
    console.error('加载客户列表失败:', error)
  } finally {
    loading.value = false
  }
}

// 查询
function handleSearch() {
  pagination.current = 1
  loadCustomerList()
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
function handleSelectionChange(val: Customer[]) {
  selectedRows.value = val
}

// 分页大小变化
function handleSizeChange(val: number) {
  pagination.size = val
  loadCustomerList()
}

// 页码变化
function handleCurrentChange(val: number) {
  pagination.current = val
  loadCustomerList()
}

// 新增
function handleAdd() {
  dialogType.value = 'add'
  // 清空表单数据
  Object.assign(formData, {
    name: '',
    code: '',
    contactPerson: '',
    phone: '',
    email: '',
    address: '',
    level: '普通',
    status: 1
  })
  // 打开弹窗
  dialogVisible.value = true
}

// 编辑
function handleEdit(row: Customer) {
  dialogType.value = 'edit'
  // 复制数据到表单
  Object.assign(formData, row)
  // 打开弹窗
  dialogVisible.value = true
}

// 删除
function handleDelete(row: Customer) {
  ElMessageBox.confirm(`确定要删除客户「${row.name}」吗？`, '删除确认', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      await CustomerAPI.deleteCustomer(row.id)
      ElMessage.success('删除成功')
      loadCustomerList()
    } catch (error) {
      ElMessage.error('删除失败')
    }
  })
}

// 批量删除
function handleBatchDelete() {
  if (selectedRows.value.length === 0) {
    ElMessage.warning('请选择要删除的客户')
    return
  }

  ElMessageBox.confirm(`确定要删除选中的 ${selectedRows.value.length} 个客户吗？`, '删除确认', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      const ids = selectedRows.value.map(row => row.id)
      await CustomerAPI.batchDeleteCustomer(ids)
      ElMessage.success('删除成功')
      loadCustomerList()
      selectedRows.value = []
    } catch (error) {
      ElMessage.error('删除失败')
    }
  })
}

// 提交表单
async function handleSubmit() {
  if (!formRef.value) return
  
  try {
    await formRef.value.validate()
    
    if (dialogType.value === 'add') {
      await CustomerAPI.addCustomer(formData)
      ElMessage.success('新增成功')
    } else {
      await CustomerAPI.updateCustomer(formData.id!, formData)
      ElMessage.success('更新成功')
    }
    
    dialogVisible.value = false
    loadCustomerList()
  } catch (error: any) {
    if (error === false) {
      // 表单验证失败
      return
    }
    ElMessage.error(dialogType.value === 'add' ? '新增失败' : '更新失败')
  }
}
</script>

<style scoped>
.customer-management {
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
