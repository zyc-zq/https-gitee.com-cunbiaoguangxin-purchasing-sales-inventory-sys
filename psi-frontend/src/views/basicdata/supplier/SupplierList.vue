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
                  placeholder="请输入供应商名称"
                  clearable
                  size="large"
                  class="form-input"
                />
                <el-input
                  v-model="searchForm.code"
                  placeholder="请输入供应商编号"
                  clearable
                  size="large"
                  class="form-input"
                />
              </div>
              <div class="form-row">
                <el-select
                  v-model="searchForm.category"
                  placeholder="请选择供应商类别"
                  clearable
                  size="large"
                  class="form-select"
                >
                  <el-option label="常规类别" value="常规类别" />
                  <el-option label="特殊类别" value="特殊类别" />
                </el-select>
                <el-input
                  v-model="searchForm.contactPerson"
                  placeholder="请输入联系人员"
                  clearable
                  size="large"
                  class="form-input"
                />
              </div>
              <div class="form-row">
                <el-input
                  v-model="searchForm.phone"
                  placeholder="请输入联系电话"
                  clearable
                  size="large"
                  class="form-input"
                />
                <el-select
                  v-model="searchForm.belongUser"
                  placeholder="请选择所属用户"
                  clearable
                  size="large"
                  class="form-select"
                >
                  <el-option label="管理员" value="管理员" />
                  <el-option label="操作员" value="操作员" />
                </el-select>
              </div>
              <div class="form-row">
                <el-input
                  v-model="searchForm.remark"
                  placeholder="请输入备注信息"
                  clearable
                  size="large"
                  class="form-input"
                  style="width: calc(100% - 100px)"
                />
                <el-button circle @click="handleSearch">
                  <el-icon><Search /></el-icon>
                </el-button>
              </div>
              <div class="form-row search-button-row">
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
            v-loading="loading"
            :data="paginatedSuppliers"
            style="width: 100%"
            border
            highlight-current-row
            @selection-change="handleSelectionChange"
          >
            <el-table-column type="selection" width="55" />
            <el-table-column prop="name" label="供应商名称" width="180" />
            <el-table-column prop="code" label="供应商编号" width="120" />
            <el-table-column prop="category" label="供应商类别" width="100" />
            <el-table-column prop="contactPerson" label="联系人员" width="100" />
            <el-table-column prop="phone" label="联系电话" width="120" />
            <el-table-column prop="email" label="电子邮箱" width="150" />
            <el-table-column prop="taxRate" label="增值税率" width="100" />
            <el-table-column prop="remark" label="备注" />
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
            :total="filteredSuppliers.length"
            @size-change="handleSizeChange"
            @current-change="handleCurrentChange"
          />
        </div>
      </div>
    </div>
  </div>

  <!-- 供应商编辑对话框 -->
  <el-dialog
    v-model="dialogVisible"
    title="详情"
    width="800px"
    :before-close="handleDialogClose"
  >
    <el-tabs v-model="activeTab" type="card">
      <!-- 基础资料标签页 -->
      <el-tab-pane label="基础资料" name="basic">
        <div class="form-content">
          <div class="form-grid">
            <div class="form-item">
              <label class="required">供应商名称</label>
              <el-input v-model="supplierForm.name" placeholder="请输入供应商名称" />
            </div>
            <div class="form-item">
              <label class="required">供应商编号</label>
              <el-input v-model="supplierForm.code" placeholder="请输入供应商编号" />
            </div>
          </div>
          <div class="form-grid">
            <div class="form-item">
              <label class="required">所属组织</label>
              <el-input v-model="supplierForm.orgName" placeholder="默认组织" readonly />
            </div>
            <div class="form-item">
              <label class="required">所属用户</label>
              <el-input v-model="supplierForm.belongUser" placeholder="管理员" readonly />
            </div>
          </div>
          <div class="form-grid">
            <div class="form-item">
              <label>供应商类别</label>
              <el-select v-model="supplierForm.category" placeholder="请选择供应商类别">
                <el-option label="常规类别" value="常规类别" />
                <el-option label="特殊类别" value="特殊类别" />
              </el-select>
            </div>
            <div class="form-item">
              <label class="required">增值税率</label>
              <div class="rate-input-wrapper">
                <el-input
                  v-model.number="supplierForm.taxRate"
                  placeholder="0"
                  type="number"
                />
                <span class="rate-unit">%</span>
              </div>
            </div>
          </div>
          <div class="form-grid">
            <div class="form-item">
              <label>开户银行</label>
              <el-input v-model="supplierForm.bank" placeholder="请输入开户银行" />
            </div>
            <div class="form-item">
              <label>银行账号</label>
              <el-input v-model="supplierForm.account" placeholder="请输入银行账号" />
            </div>
          </div>
          <div class="form-grid">
            <div class="form-item">
              <label>纳税号码</label>
              <el-input v-model="supplierForm.taxNo" placeholder="请输入纳税人识别号" />
            </div>
            <div class="form-item">
              <label>备注信息</label>
              <el-input v-model="supplierForm.remark" placeholder="请输入备注信息" />
            </div>
          </div>
        </div>
      </el-tab-pane>

      <!-- 联系资料标签页 -->
      <el-tab-pane label="联系资料" name="contact">
        <div class="contact-container">
          <div class="contact-header">
            <span>主联系人</span>
            <span>联系人员</span>
            <span>联系号码</span>
            <span>联系地址</span>
            <span>相关操作</span>
          </div>
          <div class="contact-content table-responsive">
            <div v-if="contactList.length === 0" class="empty-data">
              暂无数据
            </div>
            <div v-else v-for="(item, index) in contactList" :key="index" class="contact-item">
              <el-checkbox v-model="item.isMain" :disabled="index !== 0"></el-checkbox>
              <el-input v-model="item.contactPerson" placeholder="联系人" />
              <el-input v-model="item.phone" placeholder="联系电话" />
              <el-input v-model="item.address" placeholder="联系地址" />
              <div class="contact-actions">
                <el-button size="small" type="text" @click="handleEditContact(index)">编辑</el-button>
                <el-button size="small" type="text" danger @click="handleDeleteContact(index)">删除</el-button>
              </div>
            </div>
          </div>
          <div class="contact-footer">
            <el-button type="primary" size="small" @click="handleAddContact">
              <el-icon><Plus /></el-icon> 新增联系人
            </el-button>
          </div>
        </div>
      </el-tab-pane>
    </el-tabs>

    <template #footer>
      <div style="display: flex; justify-content: flex-end; gap: 10px">
        <el-button @click="handleDialogClose">取消</el-button>
        <el-button type="primary" @click="handleSubmit">保存</el-button>
      </div>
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
          <ol>
            <li>下载导入模板，按照模板格式填写数据</li>
            <li>确保数据格式正确，避免导入失败</li>
            <li>导入数据会覆盖已存在的相同编码记录</li>
          </ol>
          <div class="import-actions">
            <el-button type="primary" @click="handleDownloadTemplate">下载模板</el-button>
            <el-upload
              class="upload-demo"
              drag
              action=""
              :auto-upload="false"
              :on-change="handleFileChange"
              accept=".xlsx,.xls"
            >
              <i class="el-icon-upload"></i>
              <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
              <div class="el-upload__tip">仅支持 xlsx/xls 格式文件</div>
            </el-upload>
            <el-button v-if="uploadFile" type="success" @click="handleImportData">确认导入</el-button>
          </div>
        </div>
      </el-tab-pane>

      <!-- 导出数据标签页 -->
      <el-tab-pane label="导出数据" name="export">
        <div class="export-content">
          <p>导出说明：</p>
          <p style="color: #606266; margin-top: 10px;">根据当前搜索条件导出供应商数据</p>
          <div class="export-button-container">
            <el-button type="primary" @click="handleExportData">导出数据</el-button>
          </div>
        </div>
      </el-tab-pane>
    </el-tabs>
  </el-dialog>
</template>

<script setup lang="ts">
import '../styles/common-styles.css';
import { ref, reactive, computed, onMounted, onUnmounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Search, Plus, Collection, Refresh, Delete } from '@element-plus/icons-vue'
import { SupplierAPI, type Supplier, type SupplierQuery } from '@/apis/basicdata/supplier'

// 搜索表单
const searchForm = reactive({
  name: '',
  code: '',
  category: '',
  contactPerson: '',
  phone: '',
  belongUser: '',
  remark: ''
})

// 下拉菜单状态
const dropdownVisible = ref(false)

// 批量操作对话框
const batchDialogVisible = ref(false)
const batchActiveTab = ref('import')
const uploadFile = ref<File | null>(null)

// 分页数据
const currentPage = ref(1)
const pageSize = ref(10)

// 表格数据 - 模拟数据
const supplierList = ref([
  {
    id: '1',
    name: '测试供应商有限公司',
    code: 'S001',
    category: '常规类别',
    contactPerson: '张三',
    phone: '13800138001',
    email: 'test@example.com',
    taxRate: 13,
    remark: '测试供应商'
  },
  {
    id: '2',
    name: '示例公司',
    code: 'S002',
    category: '特殊类别',
    contactPerson: '李四',
    phone: '13900139002',
    email: 'example@demo.com',
    taxRate: 9,
    remark: '示例数据'
  },
  {
    id: '3',
    name: 'ABC贸易公司',
    code: 'S003',
    category: '常规类别',
    contactPerson: '王五',
    phone: '13700137003',
    email: 'abc@trade.com',
    taxRate: 13,
    remark: ''
  },
  {
    id: '4',
    name: 'XYZ供应商',
    code: 'S004',
    category: '常规类别',
    contactPerson: '赵六',
    phone: '13600136004',
    email: 'xyz@supplier.com',
    taxRate: 6,
    remark: '长期合作供应商'
  },
  {
    id: '5',
    name: '供应商测试',
    code: 'S005',
    category: '特殊类别',
    contactPerson: '孙七',
    phone: '13500135005',
    email: 'test@supplier.com',
    taxRate: 0,
    remark: '测试账号'
  }
])

const loading = ref(false)
const selectedRows = ref<any[]>([])

// 对话框相关
const dialogVisible = ref(false)
const activeTab = ref('basic')
const supplierForm = reactive({
  id: '',
  name: '',
  code: '',
  orgName: '默认组织',
  belongUser: '管理员',
  category: '常规类别',
  taxRate: 0,
  bank: '',
  account: '',
  taxNo: '',
  remark: ''
})

// 联系资料列表
const contactList = ref([
  {
    id: '',
    supplierId: '',
    contactPerson: '',
    phone: '',
    email: '',
    address: '',
    isMain: true
  }
])

// 计算属性
const filteredSuppliers = computed(() => {
  return supplierList.value.filter(supplier => {
    return (
      (!searchForm.name || supplier.name.includes(searchForm.name)) &&
      (!searchForm.code || supplier.code.includes(searchForm.code)) &&
      (!searchForm.category || supplier.category === searchForm.category) &&
      (!searchForm.contactPerson || supplier.contactPerson.includes(searchForm.contactPerson)) &&
      (!searchForm.phone || supplier.phone.includes(searchForm.phone)) &&
      (!searchForm.belongUser || supplier.belongUser?.includes(searchForm.belongUser)) &&
      (!searchForm.remark || supplier.remark?.includes(searchForm.remark))
    )
  })
})

const paginatedSuppliers = computed(() => {
  const start = (currentPage.value - 1) * pageSize.value
  const end = start + pageSize.value
  return filteredSuppliers.value.slice(start, end)
})

// 生命周期
onMounted(() => {
  loadSupplierList()
  document.addEventListener('click', handleDocumentClick)
})

onUnmounted(() => {
  document.removeEventListener('click', handleDocumentClick)
})

// 加载供应商列表
async function loadSupplierList() {
  loading.value = true
  try {
    // 实际项目中应该调用API获取数据
    // const params = {
    //   ...searchForm,
    //   current: currentPage.value,
    //   size: pageSize.value
    // }
    // const res = await SupplierAPI.getSupplierList(params)
    // supplierList.value = res.data.records
    // pagination.total = res.data.total
    
    // 使用模拟数据
    await new Promise(resolve => setTimeout(resolve, 500))
  } catch (error) {
    ElMessage.error('加载供应商列表失败')
    console.error('加载供应商列表失败:', error)
  } finally {
    loading.value = false
  }
}

// 点击文档其他区域关闭下拉菜单
function handleDocumentClick(event: MouseEvent) {
  const target = event.target as HTMLElement
  if (!target.closest('.dropdown-menu')) {
    dropdownVisible.value = false
  }
}

// 查询
function handleSearch() {
  currentPage.value = 1
  dropdownVisible.value = false
}

// 重置搜索
function handleResetSearch() {
  Object.assign(searchForm, {
    name: '',
    code: '',
    category: '',
    contactPerson: '',
    phone: '',
    belongUser: '',
    remark: ''
  })
  currentPage.value = 1
}

// 刷新
function handleRefresh() {
  handleResetSearch()
  loadSupplierList()
}

// 选择变化
function handleSelectionChange(val: any[]) {
  selectedRows.value = val
}

// 批量操作
function handleBatch() {
  batchDialogVisible.value = true
}

// 下载模板
function handleDownloadTemplate() {
  // 实际项目中应该调用API下载模板
  ElMessage.success('模板下载成功')
}

// 文件变化
function handleFileChange(file: any) {
  uploadFile.value = file.raw
}

// 导入数据
function handleImportData() {
  if (!uploadFile.value) {
    ElMessage.warning('请选择要导入的文件')
    return
  }
  
  loading.value = true
  // 实际项目中应该调用API导入数据
  setTimeout(() => {
    ElMessage.success('导入成功')
    batchDialogVisible.value = false
    uploadFile.value = null
    loadSupplierList()
    loading.value = false
  }, 1000)
}

// 导出数据
function handleExportData() {
  // 实际项目中应该调用API导出数据
  ElMessage.success('导出成功')
  batchDialogVisible.value = false
}

// 分页大小变化
function handleSizeChange(val: number) {
  pageSize.value = val
  currentPage.value = 1
}

// 页码变化
function handleCurrentChange(val: number) {
  currentPage.value = val
}

// 新增
function handleAdd() {
  // 清空表单数据
  Object.assign(supplierForm, {
    id: '',
    name: '',
    code: '',
    orgName: '默认组织',
    belongUser: '管理员',
    category: '常规类别',
    taxRate: 0,
    bank: '',
    account: '',
    taxNo: '',
    remark: ''
  })
  
  // 清空联系资料
  contactList.value = [{
    id: '',
    supplierId: '',
    contactPerson: '',
    phone: '',
    email: '',
    address: '',
    isMain: true
  }]
  
  activeTab.value = 'basic'
  dialogVisible.value = true
}

// 查看详情
function handleView(row: any) {
  // 复制数据到表单
  Object.assign(supplierForm, row)
  
  // 模拟联系资料数据
  contactList.value = [{
    id: '1',
    supplierId: row.id,
    contactPerson: row.contactPerson,
    phone: row.phone,
    email: row.email,
    address: '',
    isMain: true
  }]
  
  activeTab.value = 'basic'
  dialogVisible.value = true
}

// 关闭对话框
function handleDialogClose() {
  dialogVisible.value = false
}

// 批量对话框关闭
function handleBatchDialogClose() {
  batchActiveTab.value = 'import'
  uploadFile.value = null
}

// 删除
function handleDelete(row: any) {
  ElMessageBox.confirm(`确定要删除供应商「${row.name}」吗？`, '删除确认', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      // 实际项目中应该调用API删除数据
      supplierList.value = supplierList.value.filter(item => item.id !== row.id)
      ElMessage.success('删除成功')
    } catch (error) {
      ElMessage.error('删除失败')
    }
  })
}

// 提交表单
async function handleSubmit() {
  try {
    // 表单验证
    if (!supplierForm.name || !supplierForm.code) {
      ElMessage.warning('请填写必填项')
      return
    }
    
    // 实际项目中应该调用API保存数据
    if (!supplierForm.id) {
      // 新增
      const newSupplier = {
        ...supplierForm,
        id: Date.now().toString(),
        contactPerson: contactList.value[0]?.contactPerson || '',
        phone: contactList.value[0]?.phone || '',
        email: contactList.value[0]?.email || ''
      }
      supplierList.value.unshift(newSupplier)
      ElMessage.success('新增成功')
    } else {
      // 编辑
      const index = supplierList.value.findIndex(item => item.id === supplierForm.id)
      if (index !== -1) {
        supplierList.value[index] = {
          ...supplierList.value[index],
          ...supplierForm,
          contactPerson: contactList.value[0]?.contactPerson || '',
          phone: contactList.value[0]?.phone || '',
          email: contactList.value[0]?.email || ''
        }
        ElMessage.success('更新成功')
      }
    }
    
    dialogVisible.value = false
  } catch (error) {
    ElMessage.error('保存失败')
  }
}

// 新增联系人
function handleAddContact() {
  contactList.value.push({
    id: '',
    supplierId: supplierForm.id,
    contactPerson: '',
    phone: '',
    email: '',
    address: '',
    isMain: false
  })
}

// 编辑联系人
function handleEditContact(index: number) {
  // 可以在这里打开编辑联系人的对话框
  ElMessage.info('编辑联系人功能待实现')
}

// 删除联系人
function handleDeleteContact(index: number) {
  if (contactList.value.length <= 1) {
    ElMessage.warning('至少保留一个联系人')
    return
  }
  contactList.value.splice(index, 1)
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
  margin-bottom: 20px;
  position: relative;
  z-index: 10;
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
  display: flex;
  align-items: center;
  gap: 5px;
}

/* 确保新增按钮使用与 CustomerList.vue 相同的背景色 */
.operation-right .el-button--primary {
  background-color: #409eff !important;
  border-color: #409eff !important;
  color: white !important;
}

.custom-divider {
  margin: 10px 0 20px 0;
}

.main-content {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.table-section {
  background-color: #ffffff;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.table-container {
  margin-bottom: 20px;
  overflow-x: auto;
}

.pagination {
  display: flex;
  justify-content: flex-end;
}

/* 下拉菜单样式 */
.dropdown-menu {
  position: relative;
}

.dropdown-button {
  background: none;
  border: none;
  cursor: pointer;
  font-size: 20px;
  padding: 8px;
  color: #606266;
  transition: color 0.3s;
}

.dropdown-button:hover {
  color: #409eff;
}

.dots-menu {
  letter-spacing: 2px;
}

.dropdown-content {
  position: absolute;
  top: 100%;
  left: 0;
  z-index: 1000;
  background-color: #ffffff;
  border: 1px solid #ebeef5;
  border-radius: 4px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  padding: 16px;
  margin-top: 4px;
  min-width: 800px;
  max-height: calc(100vh - 100px);
  overflow-y: auto;
}

.search-form {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.form-row {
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

.form-row {
  display: flex;
  gap: 15px;
  flex-wrap: wrap;
  justify-content: flex-start;
}

.form-input,
.form-select {
  flex: 1;
  min-width: 200px;
}

/* 批量操作对话框样式 */
.batch-tabs .el-tabs__content {
  padding: 20px;
  background-color: #f5f7fa;
  border-radius: 4px;
}

.import-content {
  background-color: #ffffff;
  padding: 20px;
  border-radius: 4px;
}

.import-content ol {
  margin: 0 0 20px 20px;
  color: #606266;
}

.import-content li {
  margin-bottom: 8px;
}

.import-actions {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.upload-demo {
  border: 2px dashed #c0ccda;
  border-radius: 6px;
  padding: 40px 20px;
  text-align: center;
  background-color: #fafafa;
  transition: all 0.3s;
}

.upload-demo:hover {
  border-color: #409eff;
}

.export-content {
  background-color: #ffffff;
  padding: 20px;
  border-radius: 4px;
}

.export-button-container {
  margin-top: 30px;
  display: flex;
  justify-content: center;
}

/* 表单样式 */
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
  gap: 8px;
  position: relative;
}

.form-item label {
  font-weight: 500;
  color: #606266;
}

.form-item label.required::before {
  content: '*';
  color: #f56c6c;
  margin-right: 4px;
}

.rate-input-wrapper {
  display: flex;
  align-items: center;
}

.rate-unit {
  margin-left: 8px;
  color: #606266;
}

/* 联系资料样式 */
.contact-container {
  border: 1px solid #ebeef5;
  border-radius: 4px;
}

.contact-header {
  display: grid;
  grid-template-columns: 80px 120px 120px 1fr 100px;
  padding: 12px 16px;
  background-color: #f5f7fa;
  font-weight: 500;
  color: #606266;
  border-bottom: 1px solid #ebeef5;
}

.contact-content {
  max-height: 400px;
  overflow-y: auto;
}

.contact-item {
  display: grid;
  grid-template-columns: 80px 120px 120px 1fr 100px;
  padding: 12px 16px;
  border-bottom: 1px solid #ebeef5;
  align-items: center;
  gap: 8px;
}

.contact-item:last-child {
  border-bottom: none;
}

.contact-item .el-input {
  width: 100%;
}

.contact-actions {
  display: flex;
  gap: 5px;
}

.contact-footer {
  padding: 12px 16px;
  text-align: right;
  border-top: 1px solid #ebeef5;
}

.empty-data {
  text-align: center;
  padding: 40px;
  color: #909399;
}

/* 表格样式 */
:deep(.el-table__header th) {
  background-color: #f5f7fa;
  font-weight: 500;
}

:deep(.el-table__body td) {
  padding: 12px 0;
}
</style>
