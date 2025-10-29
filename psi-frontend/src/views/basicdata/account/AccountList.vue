<template>
  <div class="account-management">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>资金账户</span>
        </div>
      </template>

      <!-- 搜索区域 -->
      <el-form :model="searchForm" :inline="true" class="search-form">
        <el-form-item label="账户名称">
          <el-input v-model="searchForm.name" placeholder="请输入账户名称" clearable />
        </el-form-item>
        <el-form-item label="账户编码">
          <el-input v-model="searchForm.code" placeholder="请输入账户编码" clearable />
        </el-form-item>
        <el-form-item label="账户类型">
          <el-select v-model="searchForm.type" placeholder="请选择账户类型" clearable>
            <el-option label="银行账户" value="银行账户" />
            <el-option label="第三方支付" value="第三方支付" />
            <el-option label="现金账户" value="现金账户" />
          </el-select>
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
        <el-button type="primary" @click="handleAdd">新增账户</el-button>
        <el-button type="danger" @click="handleBatchDelete" :disabled="!hasSelection">批量删除</el-button>
      </div>

      <!-- 数据表格 -->
      <el-table
        v-loading="loading"
        :data="accountList"
        style="width: 100%"
        @selection-change="handleSelectionChange"
      >
        <el-table-column type="selection" width="55" />
        <el-table-column prop="code" label="账户编码" width="120" />
        <el-table-column prop="name" label="账户名称" show-overflow-tooltip />
        <el-table-column prop="type" label="账户类型" width="120" />
        <el-table-column prop="balance" label="账户余额" width="120">
          <template #default="scope">
            {{ formatPrice(scope.row.balance) }}
          </template>
        </el-table-column>
        <el-table-column prop="bank" label="开户银行" width="120" show-overflow-tooltip />
        <el-table-column prop="accountNo" label="账户号码" width="180" show-overflow-tooltip />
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
      :title="dialogType === 'add' ? '新增账户' : '编辑账户'"
      width="600px"
      destroy-on-close
    >
      <el-form
        ref="formRef"
        :model="formData"
        :rules="formRules"
        label-width="100px"
      >
        <el-form-item label="账户名称" prop="name">
          <el-input v-model="formData.name" placeholder="请输入账户名称" />
        </el-form-item>
        <el-form-item label="账户编码" prop="code">
          <el-input v-model="formData.code" placeholder="请输入账户编码" />
        </el-form-item>
        <el-form-item label="账户类型" prop="type">
          <el-select v-model="formData.type" placeholder="请选择账户类型">
            <el-option label="银行账户" value="银行账户" />
            <el-option label="第三方支付" value="第三方支付" />
            <el-option label="现金账户" value="现金账户" />
          </el-select>
        </el-form-item>
        <el-form-item label="初始余额" prop="balance">
          <el-input-number
            v-model="formData.balance"
            :min="0"
            :precision="2"
            placeholder="请输入初始余额"
          />
        </el-form-item>
        <el-form-item label="开户银行" prop="bank">
          <el-input v-model="formData.bank" placeholder="请输入开户银行" />
        </el-form-item>
        <el-form-item label="账户号码" prop="accountNo">
          <el-input v-model="formData.accountNo" placeholder="请输入账户号码" />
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
import { AccountAPI, type Account, type AccountQuery } from '@/apis/basicdata/account'

// 搜索表单
const searchForm = reactive<AccountQuery>({
  name: '',
  code: '',
  type: '',
  status: undefined
})

// 分页数据
const pagination = reactive({
  current: 1,
  size: 10,
  total: 0
})

// 表格数据
const accountList = ref<Account[]>([])
const loading = ref(false)
const selectedRows = ref<Account[]>([])

// 弹窗相关
const dialogVisible = ref(false)
const dialogType = ref<'add' | 'edit'>('add')
const formRef = ref()
const formData = reactive<Partial<Account>>({
  name: '',
  code: '',
  type: '银行账户',
  balance: 0,
  bank: '',
  accountNo: '',
  status: 1
})

// 表单验证规则
const formRules = {
  name: [{ required: true, message: '请输入账户名称', trigger: 'blur' }],
  code: [{ required: true, message: '请输入账户编码', trigger: 'blur' }],
  type: [{ required: true, message: '请选择账户类型', trigger: 'change' }],
  balance: [{ required: true, message: '请输入初始余额', trigger: 'blur' }],
  bank: [
    {
      required: (rule: any, value: any, callback: any) => {
        // 如果不是现金账户，则需要填写银行信息
        if (formData.type !== '现金账户' && !value) {
          callback(new Error('请输入开户银行'))
        } else {
          callback()
        }
      },
      trigger: 'blur'
    }
  ],
  accountNo: [
    {
      required: (rule: any, value: any, callback: any) => {
        // 如果不是现金账户，则需要填写账户号码
        if (formData.type !== '现金账户' && !value) {
          callback(new Error('请输入账户号码'))
        } else {
          callback()
        }
      },
      trigger: 'blur'
    }
  ]
}

// 计算属性
const hasSelection = computed(() => selectedRows.value.length > 0)

// 生命周期
onMounted(() => {
  loadAccountList()
})

// 加载账户列表
async function loadAccountList() {
  loading.value = true
  try {
    const params = {
      ...searchForm,
      current: pagination.current,
      size: pagination.size
    }
    const res = await AccountAPI.getAccountList(params)
    accountList.value = res.data.records
    pagination.total = res.data.total
  } catch (error) {
    ElMessage.error('加载账户列表失败')
    console.error('加载账户列表失败:', error)
  } finally {
    loading.value = false
  }
}

// 查询
function handleSearch() {
  pagination.current = 1
  loadAccountList()
}

// 重置
function handleReset() {
  Object.assign(searchForm, {
    name: '',
    code: '',
    type: '',
    status: undefined
  })
}

// 选择变化
function handleSelectionChange(val: Account[]) {
  selectedRows.value = val
}

// 分页大小变化
function handleSizeChange(val: number) {
  pagination.size = val
  loadAccountList()
}

// 页码变化
function handleCurrentChange(val: number) {
  pagination.current = val
  loadAccountList()
}

// 新增
function handleAdd() {
  dialogType.value = 'add'
  // 清空表单数据
  Object.assign(formData, {
    name: '',
    code: '',
    type: '银行账户',
    balance: 0,
    bank: '',
    accountNo: '',
    status: 1
  })
  // 打开弹窗
  dialogVisible.value = true
}

// 编辑
function handleEdit(row: Account) {
  dialogType.value = 'edit'
  // 复制数据到表单
  Object.assign(formData, row)
  // 打开弹窗
  dialogVisible.value = true
}

// 删除
function handleDelete(row: Account) {
  ElMessageBox.confirm(`确定要删除账户「${row.name}」吗？`, '删除确认', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      await AccountAPI.deleteAccount(row.id)
      ElMessage.success('删除成功')
      loadAccountList()
    } catch (error) {
      ElMessage.error('删除失败')
    }
  })
}

// 批量删除
function handleBatchDelete() {
  if (selectedRows.value.length === 0) {
    ElMessage.warning('请选择要删除的账户')
    return
  }

  ElMessageBox.confirm(`确定要删除选中的 ${selectedRows.value.length} 个账户吗？`, '删除确认', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      const ids = selectedRows.value.map(row => row.id)
      await AccountAPI.batchDeleteAccount(ids)
      ElMessage.success('删除成功')
      loadAccountList()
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
      await AccountAPI.addAccount(formData)
      ElMessage.success('新增成功')
    } else {
      await AccountAPI.updateAccount(formData.id!, formData)
      ElMessage.success('更新成功')
    }
    
    dialogVisible.value = false
    loadAccountList()
  } catch (error: any) {
    if (error === false) {
      // 表单验证失败
      return
    }
    ElMessage.error(dialogType.value === 'add' ? '新增失败' : '更新失败')
  }
}

// 格式化价格
function formatPrice(price: number) {
  return price.toFixed(2)
}
</script>

<style scoped>
.account-management {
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
