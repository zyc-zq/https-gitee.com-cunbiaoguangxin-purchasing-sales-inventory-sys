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
                  placeholder="请输入客户名称"
                  clearable
                  size="large"
                  class="form-input"
                />
                <el-input
                  v-model="searchForm.code"
                  placeholder="请输入客户编号"
                  clearable
                  size="large"
                  class="form-input"
                />
              </div>
              <div class="form-row">
                <el-select
                  v-model="searchForm.category"
                  placeholder="请选择客户类别"
                  clearable
                  size="large"
                  class="form-select"
                >
                  <el-option label="常规类别" value="常规类别" />
                  <el-option label="特殊类别" value="特殊类别" />
                </el-select>
                <el-select
                  v-model="searchForm.level"
                  placeholder="请选择客户等级"
                  clearable
                  size="large"
                  class="form-select"
                >
                  <el-option label="常规等级" value="常规等级" />
                  <el-option label="VIP等级" value="VIP等级" />
                </el-select>
              </div>
              <div class="form-row">
                <el-input
                  v-model="searchForm.contactPerson"
                  placeholder="请输入联系人"
                  clearable
                  size="large"
                  class="form-input"
                />
                <el-input
                  v-model="searchForm.phone"
                  placeholder="请输入联系电话"
                  clearable
                  size="large"
                  class="form-input"
                />
              </div>
              <div class="form-row">
                <el-select
                  v-model="searchForm.ownerUser"
                  placeholder="请选择所属用户"
                  clearable
                  size="large"
                  class="form-select"
                >
                  <el-option label="管理员" value="管理员" />
                  <el-option label="张三" value="张三" />
                </el-select>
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
        <el-button @click="handleBatch" class="action-btn">
          <el-icon><Collection /></el-icon>
          批量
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
            :data="paginatedCustomers"
            style="width: 100%"
            border
            highlight-current-row
            @selection-change="handleSelectionChange"
          >
            <el-table-column type="selection" width="55" />
            <el-table-column prop="name" label="客户名称" width="180" />
            <el-table-column prop="code" label="客户编号" width="120" />
            <el-table-column prop="category" label="客户类别" width="100" />
            <el-table-column prop="level" label="客户等级" width="100" />
            <el-table-column prop="balance" label="账户余额" width="100" />
            <el-table-column prop="organization" label="所属组织" width="120" />
            <el-table-column prop="ownerUser" label="所属用户" width="120" />
            <el-table-column prop="creator" label="创建人员" width="120" />
            <el-table-column label="相关操作" width="150" fixed="right">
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
            :total="filteredCustomers.length"
            @size-change="handleSizeChange"
            @current-change="handleCurrentChange"
          />
        </div>
      </div>
    </div>
  </div>

  <!-- 客户编辑对话框 -->
  <el-dialog
    v-model="dialogVisible"
    title="客户详情"
    width="800px"
    :before-close="handleDialogClose"
  >
    <el-tabs v-model="activeTab" type="card">
      <!-- 基础信息标签页 -->
      <el-tab-pane label="基础资料" name="basic">
        <div class="form-content">
          <div class="form-grid">
            <div class="form-item">
              <label class="required">客户名称</label>
              <el-input v-model="customerForm.name" placeholder="请输入客户名称" />
            </div>
            <div class="form-item">
              <label class="required">客户编号</label>
              <el-input v-model="customerForm.code" placeholder="请输入客户编号" />
            </div>
          </div>
          <div class="form-grid">
            <div class="form-item">
              <label class="required">所属组织</label>
              <el-input v-model="customerForm.organization" placeholder="默认组织" disabled />
            </div>
            <div class="form-item">
              <label class="required">所属用户</label>
              <el-input v-model="customerForm.ownerUser" placeholder="管理员" disabled />
            </div>
          </div>
          <div class="form-grid">
            <div class="form-item">
              <label>客户类别</label>
              <el-select v-model="customerForm.category" placeholder="请选择客户类别">
                <el-option label="常规类别" value="常规类别" />
                <el-option label="特殊类别" value="特殊类别" />
              </el-select>
            </div>
            <div class="form-item">
              <label>客户等级</label>
              <el-select v-model="customerForm.level" placeholder="请选择客户等级">
                <el-option label="常规等级" value="常规等级" />
                <el-option label="VIP等级" value="VIP等级" />
              </el-select>
            </div>
          </div>
          <div class="form-grid">
            <div class="form-item">
              <label>开户银行</label>
              <el-input v-model="customerForm.bank" placeholder="请输入开户银行" />
            </div>
            <div class="form-item">
              <label>银行账号</label>
              <el-input v-model="customerForm.bankAccount" placeholder="请输入银行账号" />
            </div>
          </div>
          <div class="form-grid">
            <div class="form-item">
              <label>纳税号码</label>
              <el-input v-model="customerForm.taxNumber" placeholder="请输入纳税人识别号" />
            </div>
            <div class="form-item">
              <label>备注信息</label>
              <el-input v-model="customerForm.remark" placeholder="请输入备注信息" />
            </div>
          </div>
        </div>
      </el-tab-pane>
      
      <!-- 联系资料标签页 -->
      <el-tab-pane label="联系资料" name="contact">
        <div class="form-content">
          <div class="contact-table">
            <el-table :data="contactList" style="width: 100%">
              <el-table-column prop="isMain" label="主联系人" width="100" />
              <el-table-column prop="name" label="联系人员" width="120" />
              <el-table-column prop="phone" label="联系号码" width="150" />
              <el-table-column prop="address" label="联系地址" />
              <el-table-column label="相关操作" width="100">
                <template #default>
                  <el-button size="small" type="primary" link>编辑</el-button>
                </template>
              </el-table-column>
            </el-table>
            <div v-if="contactList.length === 0" class="no-data">
              暂无数据
            </div>
          </div>
        </div>
      </el-tab-pane>
    </el-tabs>
    
    <template #footer>
      <span class="dialog-footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSave">保存</el-button>
      </span>
    </template>
  </el-dialog>

  <!-- 批量操作对话框 -->
  <el-dialog
    v-model="batchDialogVisible"
    title="批量"
    width="400px"
    @close="handleBatchDialogClose"
    :close-on-click-modal="false"
    :close-on-press-escape="false"
  >
    <el-tabs v-model="batchActiveTab" class="batch-tabs">
      <!-- 导入数据标签页 -->
      <el-tab-pane label="导入数据" name="import">
        <div class="import-content">
          <ol class="import-instructions">
            <li>该功能适用于批量导入数据。</li>
            <li>您需要下载数据模板后使用Excel录入数据。</li>
            <li>录入数据时，请勿修改首行数据标题以及排序。</li>
            <li>请查询使用文档获取字段格式内容以及相关导入须知。</li>
            <li>点击下方上传模板，选择您编辑好的模板文件即可。</li>
          </ol>
          <div class="import-actions">
            <el-button @click="handleDownloadTemplate">下载模板</el-button>
            <el-button type="primary" @click="handleUploadTemplate" :disabled="uploadDisabled">
              上传模板
            </el-button>
          </div>
        </div>
      </el-tab-pane>

      <!-- 导出数据标签页 -->
      <el-tab-pane label="导出数据" name="export">
        <div class="export-content" @click="handleExportData">
          <div class="export-button-container">
            <el-icon class="export-icon"><Refresh /></el-icon>
            <span class="export-text">导出数据</span>
          </div>
        </div>
      </el-tab-pane>
    </el-tabs>
  </el-dialog>
</template>

<script setup lang="ts">
import '../styles/common-styles.css';
import { ref, computed, onMounted, onUnmounted } from 'vue'
import { Search, Plus, Collection, Refresh } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'

// 下拉菜单可见性
const dropdownVisible = ref(false)

// 点击文档其他地方关闭下拉菜单
const handleDocumentClick = (event) => {
  const dropdownMenu = document.querySelector('.dropdown-menu')
  const dropdownContent = document.querySelector('.dropdown-content')
  const dropdownButton = document.querySelector('.dropdown-button')
  
  // 如果点击的不是下拉菜单区域，则关闭下拉菜单
  if (dropdownMenu && 
      !dropdownMenu.contains(event.target) && 
      !dropdownContent.contains(event.target) && 
      !dropdownButton.contains(event.target)) {
    dropdownVisible.value = false
  }
}

// 搜索表单
const searchForm = ref({
  name: '',
  code: '',
  category: '',
  level: '',
  contactPerson: '',
  phone: '',
  ownerUser: '',
  remark: ''
})

// 客户列表数据（模拟数据）
const customerList = ref([
  { id: '1', name: 'OPE', code: 'OPE1', category: '常规类别', level: '常规级别', balance: 0, organization: '默认组织', ownerUser: '管理员', creator: 'OPE' },
  { id: '2', name: '测试客户5', code: 'BH0005', category: '常规类别', level: '常规级别', balance: 1800.00, organization: '默认组织', ownerUser: '管理员', creator: '批量导入' },
  { id: '3', name: '测试客户3', code: 'BH0003', category: '常规类别', level: '常规级别', balance: -12, organization: '默认组织', ownerUser: '管理员', creator: '批量导入' },
  { id: '4', name: '测试客户4', code: 'BH0004', category: '常规类别', level: '常规级别', balance: 0, organization: '默认组织', ownerUser: '管理员', creator: '批量导入' },
  { id: '5', name: '测试客户2', code: 'BH0002', category: '常规类别', level: '常规级别', balance: 0, organization: '默认组织', ownerUser: '管理员', creator: '批量导入' },
  { id: '6', name: '林可可', code: 'BH0001', category: '常规类别', level: '常规级别', balance: -303332, organization: '默认组织', ownerUser: '管理员', creator: '批量导入' },
  { id: '7', name: '001', code: '00001', category: '常规类别', level: '常规级别', balance: 5069.2, organization: '默认组织', ownerUser: 'lx00001@163.com', creator: '管理员' },
  { id: '8', name: '雷明', code: '005', category: '常规类别', level: '常规级别', balance: -218, organization: '默认组织', ownerUser: '管理员', creator: '管理员' },
  { id: '9', name: '1234567890', code: '1', category: '常规类别', level: '常规级别', balance: -11, organization: '默认组织', ownerUser: '管理员', creator: '管理员' },
  { id: '10', name: '西湖001', code: '22022', category: '常规类别', level: '常规级别', balance: 50.99, organization: '默认组织', ownerUser: '管理员', creator: '管理员' }
])

// 选中的客户
const selectedCustomers = ref([])

// 分页相关
const currentPage = ref(1)
const pageSize = ref(10)

// 对话框相关
const dialogVisible = ref(false)
const activeTab = ref('basic')
const editingCustomerId = ref('')

// 批量操作对话框相关
const batchDialogVisible = ref(false)
const batchActiveTab = ref('import')
const uploadDisabled = ref(false)

// 客户表单
const customerForm = ref({
  name: '',
  code: '',
  organization: '默认组织',
  ownerUser: '管理员',
  category: '常规类别',
  level: '常规等级',
  bank: '',
  bankAccount: '',
  taxNumber: '',
  remark: ''
})

// 联系人列表
const contactList = ref([])

// 过滤后的客户列表
const filteredCustomers = computed(() => {
  let result = [...customerList.value]
  
  // 根据搜索条件过滤
  if (searchForm.value.name) {
    result = result.filter(customer => 
      customer.name.toLowerCase().includes(searchForm.value.name.toLowerCase())
    )
  }
  if (searchForm.value.code) {
    result = result.filter(customer => 
      customer.code.toLowerCase().includes(searchForm.value.code.toLowerCase())
    )
  }
  if (searchForm.value.category) {
    result = result.filter(customer => customer.category === searchForm.value.category)
  }
  if (searchForm.value.level) {
    result = result.filter(customer => customer.level === searchForm.value.level)
  }
  
  return result
})

// 分页后的客户列表
const paginatedCustomers = computed(() => {
  const start = (currentPage.value - 1) * pageSize.value
  const end = start + pageSize.value
  return filteredCustomers.value.slice(start, end)
})

// 处理选择变化
const handleSelectionChange = (selection) => {
  selectedCustomers.value = selection
}

// 处理搜索
const handleSearch = () => {
  currentPage.value = 1
  // 搜索后保持下拉菜单可见，允许用户继续修改搜索条件
  // 不关闭下拉菜单，用户可以点击其他地方关闭
}

// 重置搜索
const handleResetSearch = () => {
  searchForm.value = {
    name: '',
    code: '',
    category: '',
    level: '',
    contactPerson: '',
    phone: '',
    ownerUser: '',
    remark: ''
  }
  currentPage.value = 1
}

// 处理新增
const handleAdd = () => {
  editingCustomerId.value = ''
  customerForm.value = {
    name: '',
    code: '',
    organization: '默认组织',
    ownerUser: '管理员',
    category: '常规类别',
    level: '常规等级',
    bank: '',
    bankAccount: '',
    taxNumber: '',
    remark: ''
  }
  contactList.value = []
  dialogVisible.value = true
}

// 处理查看详情
const handleView = (row) => {
  editingCustomerId.value = row.id
  // 模拟填充表单数据
  customerForm.value = {
    name: row.name,
    code: row.code,
    organization: row.organization || '默认组织',
    ownerUser: row.ownerUser || '管理员',
    category: row.category || '常规类别',
    level: row.level || '常规等级',
    bank: '',
    bankAccount: '',
    taxNumber: '',
    remark: ''
  }
  contactList.value = [] // 模拟暂无联系人数据
  dialogVisible.value = true
}

// 处理删除
const handleDelete = (row) => {
  // 实际项目中应该调用API删除数据
  const index = customerList.value.findIndex(c => c.id === row.id)
  if (index > -1) {
    customerList.value.splice(index, 1)
  }
}

// 处理批量操作
const handleBatch = () => {
  // 打开批量操作对话框
  batchDialogVisible.value = true
  // 默认显示导入数据标签页
  batchActiveTab.value = 'import'
}

// 下载模板
const handleDownloadTemplate = () => {
  ElMessage.success('模板下载中...')
  // 这里应该调用后端API下载模板文件
}

// 上传模板
const handleUploadTemplate = () => {
  // 创建一个隐藏的文件输入框
  const fileInput = document.createElement('input')
  fileInput.type = 'file'
  fileInput.accept = '.xlsx,.xls'

  // 监听文件选择事件
  fileInput.onchange = (event) => {
    const files = (event.target as HTMLInputElement).files
    if (files && files.length > 0) {
      const selectedFile = files[0]
      ElMessage.success(`已选择文件: ${selectedFile.name}`)

      // 这里应该实现文件上传的实际逻辑
      // 例如使用FormData和fetch/axios上传文件
      const formData = new FormData()
      formData.append('file', selectedFile)

      // 模拟上传过程
      uploadDisabled.value = true
      setTimeout(() => {
        ElMessage.success('文件上传成功')
        uploadDisabled.value = false
      }, 1000)
    }
  }

  // 触发文件选择对话框
  fileInput.click()
}

// 导出数据
const handleExportData = () => {
  if (selectedCustomers.value.length === 0) {
    ElMessage.warning('请先选择要导出的客户')
    return
  }

  ElMessage.success(`正在导出${selectedCustomers.value.length}条数据...`)

  // 这里应该实现数据导出的实际逻辑
  // 例如调用后端API获取Excel文件，或者在前端生成Excel文件

  // 模拟导出过程
  setTimeout(() => {
    ElMessage.success('数据导出成功')

    // 模拟文件下载（实际项目中应该由后端提供下载链接或前端生成文件）
    // 这里创建一个简单的CSV内容作为示例
    const csvContent = 
      '客户ID,客户名称,客户编号,客户类别,客户等级,账户余额,所属组织,所属用户,创建人员\n' +
      selectedCustomers.value
        .map((c) => `${c.id},${c.name},${c.code},${c.category},${c.level},${c.balance},${c.organization},${c.ownerUser},${c.creator}`)
        .join('\n')

    // 创建下载链接
    const blob = new Blob([csvContent], { type: 'text/csv;charset=utf-8;' })
    const url = URL.createObjectURL(blob)
    const link = document.createElement('a')
    link.setAttribute('href', url)
    link.setAttribute('download', `客户数据_${new Date().getTime()}.csv`)
    link.style.display = 'none'
    document.body.appendChild(link)
    link.click()
    document.body.removeChild(link)
  }, 1000)
}

// 关闭批量操作对话框
const handleBatchDialogClose = () => {
  batchDialogVisible.value = false
}

// 处理刷新
const handleRefresh = () => {
  // 模拟重新加载数据的效果
  ElMessage.info('正在刷新数据...')
  
  // 重置搜索条件
  handleResetSearch()
  
  // 重置页码
  currentPage.value = 1
  
  // 模拟数据重新加载的延迟效果
  setTimeout(() => {
    ElMessage.success('数据刷新成功')
  }, 500)
}

// 处理分页大小变化
const handleSizeChange = (newSize) => {
  pageSize.value = newSize
  currentPage.value = 1
}

// 处理页码变化
const handleCurrentChange = (newPage) => {
  currentPage.value = newPage
}

// 处理对话框关闭
const handleDialogClose = () => {
  dialogVisible.value = false
}

// 处理保存
const handleSave = () => {
  if (editingCustomerId.value) {
    // 编辑模式
    const index = customerList.value.findIndex(c => c.id === editingCustomerId.value)
    if (index > -1) {
      customerList.value[index] = {
        ...customerList.value[index],
        name: customerForm.value.name,
        code: customerForm.value.code,
        category: customerForm.value.category,
        level: customerForm.value.level
      }
    }
  } else {
    // 新增模式
    const newCustomer = {
      id: Date.now().toString(),
      name: customerForm.value.name,
      code: customerForm.value.code,
      category: customerForm.value.category,
      level: customerForm.value.level,
      balance: 0,
      organization: customerForm.value.organization,
      ownerUser: customerForm.value.ownerUser,
      creator: '管理员'
    }
    customerList.value.unshift(newCustomer)
  }
  dialogVisible.value = false
}

// 生命周期钩子 - 组件挂载时添加点击事件监听
onMounted(() => {
  document.addEventListener('click', handleDocumentClick)
})

// 生命周期钩子 - 组件卸载时移除点击事件监听
onUnmounted(() => {
  document.removeEventListener('click', handleDocumentClick)
})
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
}

.action-btn {
  margin-left: 10px;
}

.dropdown-menu {
  position: relative;
  display: inline-block;
}

.dropdown-button {
  background: none;
  border: none;
  font-size: 20px;
  cursor: pointer;
  padding: 8px 16px;
}

.dropdown-content {
  position: absolute;
  background-color: #f9f9f9;
  min-width: 800px;
  box-shadow: 0px 8px 16px 0px rgba(0,0,0,0.2);
  z-index: 1000;
  padding: 16px;
  left: 0;
  top: 100%;
  margin-top: 4px;
  border-radius: 4px;
  max-height: calc(100vh - 100px);
  overflow-y: auto;
}

.search-form {
  display: flex;
  flex-direction: column;
}

.form-row {
  display: flex;
  gap: 16px;
  margin-bottom: 16px;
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

.form-input,
.form-select {
  flex: 1;
}

.custom-divider {
  margin: 16px 0;
}

.main-content {
  display: flex;
  flex-direction: column;
}

.table-section {
  flex: 1;
  display: flex;
  flex-direction: column;
}

.table-container {
  flex: 1;
  overflow-x: auto;
  margin-bottom: 16px;
}

.pagination {
  display: flex;
  justify-content: flex-end;
  margin-top: 16px;
}

.form-content {
  padding: 16px 0;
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

.form-item label {
  margin-bottom: 8px;
  font-weight: 500;
}

.form-item label.required::before {
  content: '*';
  color: #f56c6c;
  margin-right: 4px;
}

.contact-table {
  margin-top: 20px;
}

.no-data {
  text-align: center;
  padding: 40px 0;
  color: #909399;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
}

/* 下拉菜单按钮样式增强 */
.dropdown-button {
  background: #f5f7fa;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  transition: all 0.3s;
}

.dropdown-button:hover {
  background: #ecf5ff;
  border-color: #c6e2ff;
}

.dropdown-button:active {
  outline: none;
}

/* 搜索按钮样式调整 */
.search-button-row .el-button {
  min-width: 80px;
}

/* 确保搜索表单不会被表格遮挡 */
.operation-bar {
  position: relative;
  z-index: 10;
}

/* 批量操作对话框样式 */
.batch-tabs .el-tabs__content {
  padding: 20px 0;
  min-height: 200px;
}

/* 导入数据样式 */
.import-content {
  min-height: 200px;
}

.import-instructions {
  margin: 0 0 30px 0;
  padding-left: 20px;
  color: #606266;
  font-size: 14px;
  line-height: 28px;
}

.import-instructions li {
  margin-bottom: 8px;
}

.import-actions {
  display: flex;
  gap: 12px;
  justify-content: center;
  margin-top: 20px;
}

/* 导出数据样式 */
.export-content {
  display: flex;
  align-items: center;
  justify-content: center;
  min-height: 200px;
  cursor: pointer;
}

.export-button-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 20px;
  border: 1px dashed #dcdfe6;
  border-radius: 4px;
  width: 150px;
  transition: all 0.3s ease;
}

.export-button-container:hover {
  border-color: #409eff;
  color: #409eff;
}

.export-icon {
  font-size: 32px;
  margin-bottom: 10px;
}

.export-text {
  font-size: 14px;
}
</style>
