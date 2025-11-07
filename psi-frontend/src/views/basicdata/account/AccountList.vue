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
          <div v-if="dropdownVisible" class="dropdown-content" @click.stop>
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
        <el-button
          :type="'primary'"
          style="background-color: white; color: #409eff; border-color: #dcdfe6"
          @click="handleAdd"
          class="action-btn"
        >
          <el-icon><Plus /></el-icon>
          新增
        </el-button>
        <el-button
          style="background-color: white; border-color: #dcdfe6"
          @click="handleRefresh"
          class="action-btn"
        >
          <el-icon><Refresh /></el-icon>
          刷新
        </el-button>
      </div>
    </div>

    <el-divider class="custom-divider" />

    <!-- 主内容区域：表格 -->
    <div class="main-content">
      <!-- 数据表格 -->
      <div class="table-section">
        <!-- 表格容器 - 添加滚动条 -->
        <div class="table-container">
          <NormalTable
            :tabdata="tablePageData"
            :tabdatacolumns="tabdatacolumns"
            :taboperbtns="taboperbtns"
            :istabmultiple="true"
            @selection-change="handleSelectionChange"
            @taboper-click="handleTableOperClick"
            @page-change="handlePageChange"
            :tabattr="tableAttr"
          >
            <!-- 自定义单元格内容 -->
            <template #customercell="{ column, prop, row }">
              <!-- 账户余额显示 -->
              <template v-if="prop === 'balance'">
                {{ formatPrice(row.balance) }}
              </template>
              <!-- 操作按钮显示 -->
              <template v-else-if="prop === 'operate'">
                <div class="operate-buttons">
                  <el-button
                    :type="'primary'"
                    size="small"
                    @click="handleTableOperClick(0, row, 'view')"
                    style="
                      background-color: white;
                      color: #409eff;
                      border-color: #dcdfe6;
                      margin-right: 4px;
                    "
                  >
                    详情
                  </el-button>
                  <el-button
                    :type="'danger'"
                    size="small"
                    @click="handleTableOperClick(0, row, 'delete')"
                    style="background-color: white; color: #f56c6c; border-color: #dcdfe6"
                  >
                    删除
                  </el-button>
                </div>
              </template>
              <!-- 默认显示 -->
              <template v-else>
                {{ row[prop] || '-' }}
              </template>
            </template>
          </NormalTable>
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
          <el-select 
            v-model="accountForm.org" 
            placeholder="请选择所属组织"
            filterable
            remote
            :remote-method="handleOrgRemoteSearch"
            @visible-change="handleOrgVisibleChange"
            ref="orgSelectRef"
            class="org-select"
            popper-class="org-select-popper"
          >
            <template #default>
              <div class="search-tip">
                🔍 F1 输入内容回车搜索
              </div>
              <div v-for="org in filteredOrgList" :key="org" class="user-select-item">
                <el-option :label="org" :value="org" />
              </div>
              <div class="pagination-container">
                <el-button 
                  size="small" 
                  :disabled="orgPageData.currentPage === 1"
                  @click="handleOrgPageChange(-1)"
                >
                  <i>←</i>
                </el-button>
                <span class="pagination-info">共{{ orgPageData.total }}条</span>
                <el-button 
                  size="small" 
                  :disabled="orgPageData.currentPage >= orgPageData.totalPages"
                  @click="handleOrgPageChange(1)"
                >
                  <i>→</i>
                </el-button>
              </div>
            </template>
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
        <el-button style="background-color: white; border-color: #dcdfe6" @click="handleDialogClose"
          >取消</el-button
        >
        <el-button
          :type="'primary'"
          style="background-color: white; color: #409eff; border-color: #dcdfe6"
          @click="handleSave"
          >保存</el-button
        >
      </div>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import '../styles/common-styles.css'
import { ref, reactive, computed, onMounted, onUnmounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Search, Plus, Refresh } from '@element-plus/icons-vue'
import NormalTable from '@/components/normaltable/NormalTable.vue'
import {
  type PageDTO,
  createPageDTO,
  type MyTableColumn,
  type MyTableOperationsBtn
} from '@/components/normaltable/type'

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
const selectedAccounts = ref<Account[]>([])

// 组织列表数据
const orgList = ref<string[]>([
  '默认组织',
  '四川',
  '达利西亚',
  '华北区域',
  '华东区域',
  '华南区域',
  '西南区域',
  '西北区域',
  '东北区域',
  '总部',
  '研发中心',
  '销售中心',
  '财务部',
  '人力资源部'
])

// 组织分页数据
const orgPageData = reactive({
  currentPage: 1,
  pageSize: 6,
  total: 0,
  totalPages: 0
})

// 组织搜索关键词
const orgSearchQuery = ref('')

// 组织选择框引用
const orgSelectRef = ref<InstanceType<typeof import('element-plus')['ElSelect']>>()

// 分页数据 - 使用 NormalTable 的 PageDTO 格式
const tablePageData = ref<PageDTO<Account>>(createPageDTO())

// 表格列配置
const tabdatacolumns: MyTableColumn[] = [
  { prop: 'name', label: '账户名称', width: 180 },
  { prop: 'code', label: '账户编号', width: 150 },
  { prop: 'org', label: '所属组织', width: 120 },
  { prop: 'balance', label: '账户余额', width: 150 },
  { prop: 'remark', label: '备注信息' },
  { prop: 'operate', label: '相关操作', width: 150, fixed: 'right' }
]

// 表格操作按钮配置
const taboperbtns: MyTableOperationsBtn[] = [
  {
    text: '详情',
    attr: { size: 'small', type: 'primary' },
    evtname: 'view'
  },
  {
    text: '删除',
    attr: { size: 'small', type: 'danger' },
    evtname: 'delete'
  }
]

// 表格属性配置
const tableAttr = reactive({
  'header-cell-style': {
    textAlign: 'center',
    backgroundColor: '#f5f7fa',
    fontWeight: 600
  },
  'cell-style': {
    textAlign: 'center',
    padding: '12px 0'
  }
})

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
  return accountList.value.filter((account) => {
    const nameMatch =
      !searchForm.name || account.name.toLowerCase().includes(searchForm.name.toLowerCase())
    const codeMatch =
      !searchForm.code || account.code.toLowerCase().includes(searchForm.code.toLowerCase())
    const remarkMatch =
      !searchForm.remark || account.remark.toLowerCase().includes(searchForm.remark.toLowerCase())
    return nameMatch && codeMatch && remarkMatch
  })
})

// 更新表格数据
const updateTableData = () => {
  const filtered = filteredAccounts.value
  tablePageData.value = {
    ...tablePageData.value,
    rows: filtered.slice(
      (tablePageData.value.pageIndex - 1) * tablePageData.value.pageSize,
      tablePageData.value.pageIndex * tablePageData.value.pageSize
    ),
    total: filtered.length
  }
}

// 生命周期
onMounted(() => {
  updateTableData()
  document.addEventListener('click', handleDocumentClick)
})

onUnmounted(() => {
  document.removeEventListener('click', handleDocumentClick)
})

// 计算属性 - 过滤后的组织列表
const filteredOrgList = computed(() => {
  const filtered = orgSearchQuery.value
    ? orgList.value.filter(org => 
        org.toLowerCase().includes(orgSearchQuery.value.toLowerCase())
      )
    : orgList.value
  
  // 更新总数和总页数
  orgPageData.total = filtered.length
  orgPageData.totalPages = Math.ceil(filtered.length / orgPageData.pageSize)
  
  // 确保当前页不超过总页数
  if (orgPageData.currentPage > orgPageData.totalPages && orgPageData.totalPages > 0) {
    orgPageData.currentPage = orgPageData.totalPages
  }
  
  // 返回当前页的数据
  const startIndex = (orgPageData.currentPage - 1) * orgPageData.pageSize
  const endIndex = startIndex + orgPageData.pageSize
  return filtered.slice(startIndex, endIndex)
})

// 组织下拉框可见性变化处理
const handleOrgVisibleChange = (visible: boolean) => {
  if (visible) {
    // 重置搜索和分页状态
    orgSearchQuery.value = ''
    orgPageData.currentPage = 1
    
    // 添加键盘事件监听
    setTimeout(() => {
      const input = document.querySelector('.org-select .el-input__inner')
      if (input) {
        input.addEventListener('keydown', handleOrgInputKeydown as EventListener)
      }
    }, 0)
  } else {
    // 移除键盘事件监听
    const input = document.querySelector('.org-select .el-input__inner')
    if (input) {
      input.removeEventListener('keydown', handleOrgInputKeydown as EventListener)
    }
  }
}

// 组织输入框键盘事件处理
const handleOrgInputKeydown = (event: Event) => {
  const keyboardEvent = event as KeyboardEvent
  if (keyboardEvent.key === 'Enter') {
    handleOrgRemoteSearch((keyboardEvent.target as HTMLInputElement).value)
  }
}

// 组织远程搜索处理
const handleOrgRemoteSearch = (query: string) => {
  // 模拟远程搜索延迟
  setTimeout(() => {
    orgSearchQuery.value = query
    orgPageData.currentPage = 1
  }, 300)
}

// 组织分页变化处理
const handleOrgPageChange = (direction: number) => {
  orgPageData.currentPage += direction
  // 滚动到顶部
  setTimeout(() => {
    const popper = document.querySelector('.org-select-popper .el-select-dropdown__wrap')
    if (popper) {
      popper.scrollTop = 0
    }
  }, 0)
}

// 事件处理函数
function handleDocumentClick(event: MouseEvent) {
  const target = event.target as HTMLElement
  if (!target.closest('.dropdown-menu')) {
    dropdownVisible.value = false
  }
}

function handleSearch() {
  tablePageData.value.pageIndex = 1
  dropdownVisible.value = false
  updateTableData()
}

function handleResetSearch() {
  searchForm.name = ''
  searchForm.code = ''
  searchForm.remark = ''
  tablePageData.value.pageIndex = 1
  updateTableData()
}

// 处理选中项变化
const handleSelectionChange = (val: Account[]) => {
  selectedAccounts.value = val
}

// 分页处理函数
const handlePageChange = (data: PageDTO<Account>) => {
  tablePageData.value = data
  updateTableData()
}

// 表格操作处理函数
const handleTableOperClick = (index: number, row: Account, evtname: string) => {
  if (evtname === 'view') {
    handleView(row)
  } else if (evtname === 'delete') {
    handleDelete(row)
  }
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
  })
    .then(() => {
      accountList.value = accountList.value.filter((account) => account.id !== row.id)
      ElMessage.success('删除成功')
      updateTableData()
    })
    .catch(() => {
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
      const index = accountList.value.findIndex((acc) => acc.id === currentAccount.value!.id)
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
  updateTableData()
}

function handleDialogClose() {
  dialogVisible.value = false
}

function handleRefresh() {
  ElMessage.info('正在刷新数据...')
  setTimeout(() => {
    ElMessage.success('数据刷新成功')
    updateTableData()
  }, 500)
}

function formatPrice(price: number) {
  return new Intl.NumberFormat('zh-CN', {
    minimumFractionDigits: 2,
    maximumFractionDigits: 2
  }).format(price)
}
</script>

<style scoped>
.sys-area {
  padding: 20px;
  background-color: #f0f2f5;
  min-height: 100vh;
}

/* 操作栏样式 */
.operation-bar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background: white;
  padding: 15px 20px;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  margin-bottom: 16px;
}

.operation-left {
  display: flex;
  align-items: center;
}

.operation-right {
  display: flex;
  gap: 10px;
}

.action-btn {
  min-width: 80px;
  font-size: 14px;
}

/* 三点下拉菜单样式 */
.dropdown-menu {
  position: relative;
  display: inline-block;
}

.dropdown-button {
  background: none;
  border: none;
  font-size: 20px;
  cursor: pointer;
  padding: 8px 12px;
  border-radius: 4px;
  transition: background-color 0.3s;
}

.dropdown-button:hover {
  background-color: #f5f5f5;
}

.dropdown-content {
  position: absolute;
  left: 0;
  top: 100%;
  background-color: white;
  min-width: 800px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
  border-radius: 8px;
  padding: 16px;
  z-index: 1000;
  margin-top: 4px;
  max-height: calc(100vh - 100px);
  overflow-y: auto;
}

/* 搜索表单样式 */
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

/* 确保搜索按钮为白色 */
.search-button-row .el-button {
  background-color: white !important;
  border: 1px solid #dcdfe6;
  color: #606266;
}

.search-button-row .el-button:hover {
  background-color: #ecf5ff;
  border-color: #c6e2ff;
  color: #409eff;
}

/* 分割线样式 */
.custom-divider {
  margin: 16px 0;
}

/* 主内容区域样式 */
.main-content {
  /* 移除flex布局，避免左侧空白过大 */
}

.table-section {
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

/* 表格容器样式 */
.table-container {
  padding: 0;
  max-height: calc(100vh - 240px);
  overflow-y: auto;
  font-size: 14px;
}

/* 表单样式 */
.form-content {
  padding: 20px 0;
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
  gap: 5px;
}

.form-item.full-width {
  grid-column: span 2;
}

.form-item label {
  font-size: 14px;
  color: #606266;
}

.form-item label.required::before {
  content: '*';
  color: #f56c6c;
  margin-right: 4px;
}

/* 响应式设计 */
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

  .form-row {
    flex-direction: column;
  }

  .form-grid {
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
  background-color: #f5f7fa;
}

:deep(.el-table) {
  border: 1px solid #ebeef5;
}

:deep(.el-table__header th) {
  text-align: center;
  background-color: #f5f7fa;
  padding: 12px 0;
  font-size: 14px;
  font-weight: 600;
  color: #303133;
}

:deep(.el-table__body td) {
  text-align: center;
  padding: 12px 0;
  font-size: 14px;
  color: #606266;
  border-bottom: 1px solid #ebeef5;
}

:deep(.el-table__body tr:hover > td) {
  background-color: #f5f7fa;
}

/* 确保选择框居中 */
:deep(.el-table__row .el-checkbox__inner) {
  margin: 0 auto;
  display: block;
}

/* 操作按钮样式 */
:deep(.el-table .el-button--small) {
  padding: 6px 12px;
  font-size: 13px;
}

/* 操作按钮间距 */
:deep(.el-table__body .el-button--small) {
  margin: 0 4px;
}

/* 操作列居中 */
:deep(.el-table__column--fixed-right) {
  text-align: center;
}

/* 组织选择下拉框样式 */
.org-select-popper {
  width: 280px !important;
  padding: 8px 0;
}

.org-select-popper .search-tip {
  padding: 10px 15px;
  font-size: 12px;
  color: #909399;
  border-bottom: 1px solid #ebeef5;
  margin-bottom: 5px;
}

.org-select-popper .search-tip::before {
  content: '🔍 ';
  margin-right: 4px;
}

.org-select-popper .user-select-item {
  padding: 0 15px;
}

.org-select-popper .user-select-item:hover {
  background-color: #f5f7fa;
}

.org-select-popper .pagination-container {
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 10px 15px;
  border-top: 1px solid #ebeef5;
  margin-top: 5px;
  gap: 10px;
}

.org-select-popper .pagination-info {
  font-size: 12px;
  color: #909399;
}

.org-select-popper .pagination-container .el-button {
  padding: 4px 8px;
  min-width: 32px;
  height: 28px;
  font-size: 12px;
  line-height: 1;
}

.org-select-popper .pagination-container .el-button i {
  font-style: normal;
  font-size: 12px;
}
</style>
