<template>
  <div class="sys-area">
    <!-- 操作按钮区域 -->
    <div class="operation-bar">
      <div class="operation-left">
        <!-- 三点下拉菜单 -->
        <div class="dropdown-menu">
          <button class="dropdown-button" @click="dropdownVisible = !dropdownVisible">
            <span class="dots-menu">•••</span>
          </button>
          <div
            v-if="dropdownVisible"
            class="dropdown-content"
            @click.stop
          >
            <!-- 搜索表单 -->
            <div class="search-form">
              <div class="form-row">
                <el-input
                  v-model="searchForm.name"
                  placeholder="请输入账户名称"
                  clearable
                  size="large"
                  class="form-input"
                />
                <el-input
                  v-model="searchForm.code"
                  placeholder="请输入账户编号"
                  clearable
                  size="large"
                  class="form-input"
                />
              </div>
              <div class="form-row">
                <el-input
                  v-model="searchForm.remark"
                  placeholder="请输入备注信息"
                  clearable
                  size="large"
                  class="form-input"
                />
              </div>
              <div class="form-row search-button-row">
                <el-button circle @click="handleSearch">
                  <el-icon><Search /></el-icon>
                </el-button>
                <el-button @click="handleResetSearch">重置</el-button>
              </div>
            </div>
          </div>
        </div>
      </div>

      <div class="operation-right">
        <el-button type="primary" @click="handleAdd" class="action-btn">
          <el-icon><Plus /></el-icon>
          新增
        </el-button>
        <el-button @click="handleRefresh" class="action-btn">
          <el-icon><Refresh /></el-icon>
          刷新
        </el-button>
      </div>
    </div>

    <el-divider class="custom-divider" />

    <!-- 主内容区域：表格和右侧操作栏 -->
    <div class="main-content">
      <!-- 数据表格 -->
      <div class="table-section">
        <!-- 表格容器 - 添加滚动条 -->
        <div class="table-container">
          <el-table
            :data="paginatedAccounts"
            style="width: 100%"
            border
            highlight-current-row
          >
            <el-table-column prop="name" label="账户名称" width="180" />
            <el-table-column prop="code" label="账户编号" width="150" />
            <el-table-column prop="org" label="所属组织" width="120" />
            <el-table-column prop="balance" label="账户余额" width="150" :formatter="formatPrice" />
            <el-table-column prop="remark" label="备注信息" />
            <el-table-column label="相关操作" width="120" fixed="right">
              <template #default="{ row }">
                <el-button-group>
                  <el-button size="small" @click="handleView(row)">详情</el-button>
                  <el-button type="danger" size="small" @click="handleDelete(row)">删除</el-button>
                </el-button-group>
              </template>
            </el-table-column>
          </el-table>
        </div>

        <!-- 分页 -->
        <div class="pagination">
          <el-pagination
            v-model:current-page="currentPage"
            v-model:page-size="pageSize"
            :page-sizes="[10, 20, 50, 100]"
            layout="total, sizes, prev, pager, next, jumper"
            :total="filteredAccounts.length"
            @size-change="handleSizeChange"
            @current-change="handleCurrentChange"
          />
        </div>
      </div>
    </div>
  </div>

  <!-- 账户详情对话框 -->
  <el-dialog
    v-model="dialogVisible"
    :title="dialogType === 'add' ? '新增账户' : '账户详情'"
    width="720px"
    :before-close="handleDialogClose"
  >
    <div class="form-content">
      <div class="form-grid">
        <div class="form-item">
          <label class="required">账户名称</label>
          <el-input v-model="accountForm.name" placeholder="请输入账户名称" />
        </div>
        <div class="form-item">
          <label class="required">账户编号</label>
          <el-input v-model="accountForm.code" placeholder="请输入账户编号" />
        </div>
      </div>
      <div class="form-grid">
        <div class="form-item">
          <label class="required">所属组织</label>
          <el-select v-model="accountForm.org" placeholder="请选择所属组织">
            <el-option label="默认组织" value="默认组织" />
            <el-option label="四川" value="四川" />
            <el-option label="达利西亚" value="达利西亚" />
          </el-select>
        </div>
        <div class="form-item">
          <label class="required">余额日期</label>
          <el-date-picker
            v-model="accountForm.balanceDate"
            type="date"
            placeholder="请输入余额日期"
            style="width: 100%"
          />
        </div>
      </div>
      <div class="form-grid">
        <div class="form-item">
          <label class="required">期初余额</label>
          <el-input-number
            v-model="accountForm.balance"
            :precision="2"
            :step="0.01"
            :min="0"
            style="width: 100%"
          />
        </div>
      </div>
      <div class="form-item full-width">
        <label>备注信息</label>
        <el-input
          v-model="accountForm.remark"
          placeholder="请输入备注信息"
          type="textarea"
          :rows="3"
        />
      </div>
    </div>

    <template #footer>
      <div style="display: flex; justify-content: flex-end; gap: 10px">
        <el-button @click="handleDialogClose">取消</el-button>
        <el-button type="primary" @click="handleSave">保存</el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import '../styles/common-styles.css';
import { ref, reactive, computed, onMounted, onUnmounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Search, Plus, Refresh } from '@element-plus/icons-vue'

// 接口定义
interface Account {
  id: string
  name: string
  code: string
  org: string
  balance: number
  balanceDate?: string
  remark: string
}

interface AccountQuery {
  name: string
  code: string
  remark: string
}

// 响应式数据
const dropdownVisible = ref(false)
const currentPage = ref(1)
const pageSize = ref(10)
const accountList = ref<Account[]>([
  { id: '1', name: '111', code: '222', org: '默认组织', balance: -702, remark: '' },
  { id: '2', name: '四川账户', code: '4523423', org: '四川', balance: -1339871.27, remark: '' },
  { id: '3', name: '让让让', code: 'qweqwe', org: '默认组织', balance: 809306790, remark: '' },
  { id: '4', name: 'qwe', code: 'qwe', org: '达利西亚', balance: 651164523, remark: '' },
  { id: '5', name: '中国现金', code: '111', org: '默认组织', balance: 605841123.56, remark: '' },
  { id: '6', name: '1', code: '1', org: '默认组织', balance: 11359430, remark: '' }
])
const dialogVisible = ref(false)
const dialogType = ref<'add' | 'edit'>('add')
const currentAccount = ref<Account | null>(null)

// 表单数据
const searchForm = reactive<AccountQuery>({
  name: '',
  code: '',
  remark: ''
})

const accountForm = reactive<Partial<Account>>({
  name: '',
  code: '',
  org: '默认组织',
  balance: 0,
  balanceDate: new Date().toISOString().split('T')[0],
  remark: ''
})

// 计算属性
const filteredAccounts = computed(() => {
  return accountList.value.filter(account => {
    const nameMatch = !searchForm.name || account.name.toLowerCase().includes(searchForm.name.toLowerCase())
    const codeMatch = !searchForm.code || account.code.toLowerCase().includes(searchForm.code.toLowerCase())
    const remarkMatch = !searchForm.remark || account.remark.toLowerCase().includes(searchForm.remark.toLowerCase())
    return nameMatch && codeMatch && remarkMatch
  })
})

const paginatedAccounts = computed(() => {
  const start = (currentPage.value - 1) * pageSize.value
  const end = start + pageSize.value
  return filteredAccounts.value.slice(start, end)
})

// 生命周期
onMounted(() => {
  document.addEventListener('click', handleDocumentClick)
})

onUnmounted(() => {
  document.removeEventListener('click', handleDocumentClick)
})

// 事件处理函数
function handleDocumentClick(event: MouseEvent) {
  const target = event.target as HTMLElement
  if (!target.closest('.dropdown-menu')) {
    dropdownVisible.value = false
  }
}

function handleSearch() {
  currentPage.value = 1
  dropdownVisible.value = false
  console.log('搜索条件:', searchForm)
}

function handleResetSearch() {
  searchForm.name = ''
  searchForm.code = ''
  searchForm.remark = ''
  currentPage.value = 1
}

function handleSizeChange(val: number) {
  pageSize.value = val
  currentPage.value = 1
}

function handleCurrentChange(val: number) {
  currentPage.value = val
}

function handleAdd() {
  dialogType.value = 'add'
  currentAccount.value = null
  Object.assign(accountForm, {
    name: '',
    code: '',
    org: '默认组织',
    balance: 0,
    balanceDate: new Date().toISOString().split('T')[0],
    remark: ''
  })
  dialogVisible.value = true
}

function handleView(row: Account) {
  dialogType.value = 'edit'
  currentAccount.value = row
  Object.assign(accountForm, {
    name: row.name,
    code: row.code,
    org: row.org,
    balance: row.balance,
    balanceDate: row.balanceDate || new Date().toISOString().split('T')[0],
    remark: row.remark
  })
  dialogVisible.value = true
}

function handleDelete(row: Account) {
  ElMessageBox.confirm(`确定要删除账户「${row.name}」吗？`, '删除确认', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    accountList.value = accountList.value.filter(account => account.id !== row.id)
    ElMessage.success('删除成功')
  }).catch(() => {
    // 取消删除
  })
}

function handleSave() {
  if (!accountForm.name || !accountForm.code || !accountForm.org) {
    ElMessage.error('请填写必填项')
    return
  }

  if (dialogType.value === 'add') {
    const newAccount: Account = {
      id: Date.now().toString(),
      name: accountForm.name!,
      code: accountForm.code!,
      org: accountForm.org!,
      balance: accountForm.balance || 0,
      balanceDate: accountForm.balanceDate,
      remark: accountForm.remark || ''
    }
    accountList.value.unshift(newAccount)
    ElMessage.success('新增成功')
  } else {
    if (currentAccount.value) {
      const index = accountList.value.findIndex(acc => acc.id === currentAccount.value!.id)
      if (index !== -1) {
        accountList.value[index] = {
          ...accountList.value[index],
          name: accountForm.name!,
          code: accountForm.code!,
          org: accountForm.org!,
          balance: accountForm.balance || 0,
          balanceDate: accountForm.balanceDate,
          remark: accountForm.remark || ''
        }
        ElMessage.success('更新成功')
      }
    }
  }
  
  dialogVisible.value = false
}

function handleDialogClose() {
  dialogVisible.value = false
}

function handleRefresh() {
  // 模拟刷新数据
  ElMessage.success('数据已刷新')
  console.log('刷新数据')
}

function formatPrice(price: number) {
  return price.toFixed(2)
}
</script>

<style scoped>
.sys-area {
  padding: 20px;
}

.operation-bar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
}

.operation-left {
  display: flex;
  align-items: center;
}

.operation-right {
  display: flex;
  align-items: center;
  gap: 10px;
}

.action-btn {
  margin-left: 8px;
}

.custom-divider {
  margin: 16px 0;
}

.main-content {
  display: flex;
  gap: 16px;
}

.table-section {
  flex: 1;
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

.table-container {
  padding: 20px;
  max-height: calc(100vh - 240px);
  overflow-y: auto;
  font-size: 14px;
}

.pagination {
  padding: 16px 20px;
  border-top: 1px solid #ebeef5;
  background: #fafafa;
}

.dropdown-menu {
  position: relative;
  display: inline-block;
}

.dropdown-button {
  background: none;
  border: none;
  font-size: 24px;
  cursor: pointer;
  padding: 5px 10px;
  color: #606266;
}

.dots-menu {
  font-size: 18px;
  letter-spacing: 2px;
}

.dropdown-content {
  position: absolute;
  background-color: #f9f9f9;
  box-shadow: 0px 8px 16px 0px rgba(0,0,0,0.2);
  padding: 16px;
  z-index: 1000;
  border-radius: 4px;
  left: 0;
  top: 100%;
  margin-top: 4px;
  min-width: 800px;
  max-height: calc(100vh - 100px);
  overflow-y: auto;
}

.search-form {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.form-row {
  display: flex;
  gap: 16px;
}

.form-input,
.form-select {
  flex: 1;
}

.search-button-row {
  justify-content: flex-end;
  gap: 10px;
}

/* 确保搜索按钮没有背景色 */
.search-button-row .el-button {
  background-color: transparent !important;
  border: 1px solid #dcdfe6;
  color: #606266;
}

.search-button-row .el-button:hover {
  background-color: #ecf5ff;
  border-color: #c6e2ff;
  color: #409eff;
}

.form-content {
  padding: 10px 0;
}

.form-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 20px;
  margin-bottom: 20px;
}

.form-item {
  display: flex;
  flex-direction: column;
}

.form-item.full-width {
  grid-column: span 2;
}

.form-item label {
  margin-bottom: 8px;
  font-weight: 500;
}

.form-item .required::after {
  content: '*';
  color: #f56c6c;
  margin-left: 4px;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .main-content {
    flex-direction: column;
  }
}

@media (max-width: 768px) {
  .operation-bar {
    flex-direction: column;
    align-items: stretch;
    gap: 16px;
  }

  .operation-right {
    justify-content: center;
    flex-wrap: wrap;
  }

  .form-row,
  .form-grid {
    flex-direction: column;
    grid-template-columns: 1fr;
  }

  .form-item.full-width {
    grid-column: span 1;
  }
}

/* 滚动条样式优化 */
::-webkit-scrollbar {
  width: 8px;
  height: 8px;
}

::-webkit-scrollbar-track {
  background: #f1f1f1;
  border-radius: 4px;
}

::-webkit-scrollbar-thumb {
  background: #c1c1c1;
  border-radius: 4px;
}

::-webkit-scrollbar-thumb:hover {
  background: #a8a8a8;
}

/* 确保文字清晰可见的样式 */
:deep(.el-input__inner),
:deep(.el-select__input),
:deep(.el-button),
:deep(.el-table__header th),
:deep(.el-table__body td) {
  font-size: 14px;
  line-height: 1.5;
  color: #303133;
}

:deep(.el-table__header th) {
  font-weight: 600;
  background-color: #fafafa;
}
</style>
