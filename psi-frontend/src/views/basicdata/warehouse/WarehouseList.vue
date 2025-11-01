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
                  placeholder="请输入仓库名称"
                  clearable
                  size="large"
                  class="form-input"
                />
                <el-input
                  v-model="searchForm.code"
                  placeholder="请输入仓库编号"
                  clearable
                  size="large"
                  class="form-input"
                />
              </div>
              <div class="form-row">
                <el-input
                  v-model="searchForm.contactPerson"
                  placeholder="请输入联系人员"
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
                <el-input
                  v-model="searchForm.address"
                  placeholder="请输入仓库地址"
                  clearable
                  size="large"
                  class="form-input"
                />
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
            :data="paginatedWarehouses"
            style="width: 100%"
            @selection-change="handleSelectionChange"
            border
            highlight-current-row
          >
            <el-table-column type="selection" width="55" />
            <el-table-column prop="name" label="仓库名称" width="180" />
            <el-table-column prop="code" label="仓库编号" width="120" />
            <el-table-column prop="deptName" label="所属组织" width="120" />
            <el-table-column prop="remark" label="备注信息" />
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
            :total="filteredWarehouses.length"
            @size-change="handleSizeChange"
            @current-change="handleCurrentChange"
          />
        </div>
      </div>
    </div>
  </div>

  <!-- 仓库详情对话框 -->
  <el-dialog
    v-model="dialogVisible"
    :title="dialogType === 'add' ? '新增仓库' : '仓库详情'"
    width="720px"
    :before-close="handleDialogClose"
  >
    <el-tabs v-model="activeTab" type="card">
      <!-- 基础资料标签页 -->
      <el-tab-pane label="基础资料" name="basic">
        <div class="form-content">
          <div class="form-grid">
            <div class="form-item">
              <label class="required">仓库名称</label>
              <el-input v-model="warehouseForm.name" placeholder="请输入仓库名称" />
            </div>
            <div class="form-item">
              <label class="required">仓库编号</label>
              <el-input v-model="warehouseForm.code" placeholder="请输入仓库编号" />
            </div>
          </div>
          <div class="form-grid">
            <div class="form-item">
              <label class="required">所属组织</label>
              <el-select v-model="warehouseForm.deptName" placeholder="请选择所属组织">
                <el-option label="默认组织" value="默认组织" />
                <el-option label="法师贰" value="法师贰" />
              </el-select>
            </div>
            <div class="form-item">
              <label>联系人员</label>
              <el-input v-model="warehouseForm.contactPerson" placeholder="请输入联系人员" />
            </div>
          </div>
          <div class="form-grid">
            <div class="form-item">
              <label>联系电话</label>
              <el-input v-model="warehouseForm.phone" placeholder="请输入联系电话" />
            </div>
            <div class="form-item">
              <label>仓库地址</label>
              <el-input v-model="warehouseForm.address" placeholder="请输入仓库地址" />
            </div>
          </div>
          <div class="form-item full-width">
            <label>备注信息</label>
            <el-input v-model="warehouseForm.remark" placeholder="请输入备注信息" type="textarea" :rows="3" />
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
          <ol class="import-instructions">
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
              <el-icon class="upload-icon"><Upload /></el-icon>
              <div class="upload-text">将文件拖到此处，或<em>点击上传</em></div>
              <div class="upload-tip">仅支持 xlsx/xls 格式文件</div>
            </el-upload>
            <el-button v-if="uploadFile" type="success" @click="handleImportData">确认导入</el-button>
          </div>
        </div>
      </el-tab-pane>

      <!-- 导出数据标签页 -->
      <el-tab-pane label="导出数据" name="export">
        <div class="export-content">
          <p>导出说明：</p>
          <p style="color: #606266; margin-top: 10px;">根据当前搜索条件导出仓库数据</p>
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
import { ref, reactive, onMounted, computed } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { WarehouseAPI, type Warehouse, type WarehouseQuery } from '@/apis/basicdata/warehouse'
import { useCommonStore } from '@/stores/common'
import { Search, Plus, Collection, Refresh, Upload } from '@element-plus/icons-vue'

const commonStore = useCommonStore()

// 搜索表单
const searchForm = reactive<Record<string, string>>({
  name: '',
  code: '',
  contactPerson: '',
  phone: '',
  address: '',
  remark: ''
})

// 下拉菜单状态
const dropdownVisible = ref(false)

// 批量操作对话框
const batchDialogVisible = ref(false)
const batchActiveTab = ref('import')
const uploadFile = ref<File | null>(null)

// 分页相关
const currentPage = ref(1)
const pageSize = ref(10)

// 表格数据
const warehouseList = ref<Warehouse[]>([
  { id: '1', name: '1', code: '2', deptName: '法师贰', remark: '' },
  { id: '2', name: '23', code: '13212', deptName: '默认组织', remark: '' }
])
const selectedRows = ref<Warehouse[]>([])

// 对话框相关
const dialogVisible = ref(false)
const dialogType = ref<'add' | 'edit'>('add')
const activeTab = ref('basic')
const warehouseForm = reactive<Partial<Warehouse>>({
  id: '',
  name: '',
  code: '',
  contactPerson: '',
  phone: '',
  address: '',
  remark: '',
  deptName: '默认组织'
})

// 计算属性 - 过滤后的仓库数据
const filteredWarehouses = computed(() => {
  return warehouseList.value.filter(warehouse => {
    return (
      (searchForm.name ? warehouse.name?.includes(searchForm.name!) : true) &&
      (searchForm.code ? warehouse.code?.includes(searchForm.code!) : true) &&
      (searchForm.contactPerson ? warehouse.contactPerson?.includes(searchForm.contactPerson!) : true) &&
      (searchForm.phone ? warehouse.phone?.includes(searchForm.phone!) : true) &&
      (searchForm.address ? warehouse.address?.includes(searchForm.address!) : true) &&
      (searchForm.remark ? warehouse.remark?.includes(searchForm.remark!) : true)
    )
  })
})

// 计算属性 - 分页后的仓库数据
const paginatedWarehouses = computed(() => {
  const startIndex = (currentPage.value - 1) * pageSize.value
  const endIndex = startIndex + pageSize.value
  return filteredWarehouses.value.slice(startIndex, endIndex)
})

// 生命周期
onMounted(() => {
  // 点击其他区域关闭下拉菜单
  document.addEventListener('click', handleClickOutside)
})

// 点击其他区域关闭下拉菜单
function handleClickOutside(event: MouseEvent) {
  const target = event.target as HTMLElement
  if (!target.closest('.dropdown-menu')) {
    dropdownVisible.value = false
  }
}

// 加载仓库列表
async function loadWarehouseList() {

  try {
    // 调用API获取数据，这里使用模拟数据
    const res = await WarehouseAPI.getWarehouseList({})
    warehouseList.value = res.data.records || []
    
    // 添加模拟数据以确保有数据显示
    if (warehouseList.value.length === 0) {
      warehouseList.value = [
        {
          id: '1',
          name: '1',
          code: '2',
          deptName: '法师贰',
          remark: '',
          contactPerson: '张三',
          phone: '13800138000',
          address: '北京市朝阳区'
        },
        {
          id: '2',
          name: '23',
          code: '13212',
          deptName: '默认组织',
          remark: '',
          contactPerson: '李四',
          phone: '13900139000',
          address: '上海市浦东新区'
        }
      ]
    }
  } catch (error) {
    ElMessage.error('加载仓库列表失败')
    console.error('加载仓库列表失败:', error)
    // 出错时也显示模拟数据
    warehouseList.value = [
      {
        id: '1',
        name: '1',
        code: '2',
        deptName: '法师贰',
        remark: '',
        contactPerson: '张三',
        phone: '13800138000',
        address: '北京市朝阳区'
      },
      {
        id: '2',
        name: '23',
        code: '13212',
        deptName: '默认组织',
        remark: '',
        contactPerson: '李四',
        phone: '13900139000',
        address: '上海市浦东新区'
      }
    ]
  } finally {
    loading.value = false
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
    contactPerson: '',
    phone: '',
    address: '',
    remark: ''
  })
  currentPage.value = 1
}

// 刷新
function handleRefresh() {
  handleResetSearch()
  loadWarehouseList()
}

// 选择变化
function handleSelectionChange(val: Warehouse[]) {
  selectedRows.value = val
}

// 批量操作
function handleBatch() {
  batchDialogVisible.value = true
}

// 关闭批量操作对话框
function handleBatchDialogClose() {
  uploadFile.value = null
}

// 下载模板
function handleDownloadTemplate() {
  WarehouseAPI.downloadTemplate().then(res => {
    const url = window.URL.createObjectURL(new Blob([res]))
    const link = document.createElement('a')
    link.style.display = 'none'
    link.href = url
    link.setAttribute('download', `仓库导入模板_${new Date().getTime()}.xlsx`)
    document.body.appendChild(link)
    link.click()
    document.body.removeChild(link)
  }).catch(() => {
    ElMessage.error('下载模板失败')
  })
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
  
  const formData = new FormData()
  formData.append('file', uploadFile.value)
  
  loading.value = true
  WarehouseAPI.importData(formData).then(() => {
    ElMessage.success('导入成功')
    batchDialogVisible.value = false
    uploadFile.value = null
    loadWarehouseList()
  }).catch(() => {
    ElMessage.error('导入失败')
  }).finally(() => {
    loading.value = false
  })
}

// 导出数据
function handleExportData() {
  const params = { ...searchForm }
  WarehouseAPI.exportData(params).then(res => {
    const url = window.URL.createObjectURL(new Blob([res]))
    const link = document.createElement('a')
    link.style.display = 'none'
    link.href = url
    link.setAttribute('download', `仓库数据_${new Date().getTime()}.xlsx`)
    document.body.appendChild(link)
    link.click()
    document.body.removeChild(link)
  }).catch(() => {
    ElMessage.error('导出失败')
  })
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
  dialogType.value = 'add'
  // 清空表单数据
  Object.assign(warehouseForm, {
    id: '',
    name: '',
    code: '',
    contactPerson: '',
    phone: '',
    address: '',
    remark: '',
    deptName: '默认组织'
  })
  dialogVisible.value = true
}

// 查看/编辑
function handleView(row: Warehouse) {
  dialogType.value = 'edit'
  // 复制数据到表单
  Object.assign(warehouseForm, {
    id: row.id,
    name: row.name,
    code: row.code,
    contactPerson: row.contactPerson,
    phone: row.phone,
    address: row.address,
    remark: row.remark,
    deptName: row.deptName || '默认组织'
  })
  dialogVisible.value = true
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
      // 重新加载列表
      await loadWarehouseList()
    } catch (error) {
      ElMessage.error('删除失败')
    }
  })
}

// 关闭对话框
function handleDialogClose() {
  dialogVisible.value = false
}

// 提交表单
async function handleSubmit() {
  try {
    // 表单验证
    if (!warehouseForm.name) {
      ElMessage.warning('请输入仓库名称')
      return
    }
    if (!warehouseForm.code) {
      ElMessage.warning('请输入仓库编号')
      return
    }
    
    if (dialogType.value === 'add') {
      await WarehouseAPI.addWarehouse(warehouseForm)
      ElMessage.success('新增成功')
    } else {
      await WarehouseAPI.updateWarehouse(warehouseForm.id!, warehouseForm)
      ElMessage.success('更新成功')
    }
    
    // 关闭对话框
    dialogVisible.value = false
    // 重新加载列表
    await loadWarehouseList()
  } catch (error) {
    ElMessage.error(dialogType.value === 'add' ? '新增失败' : '更新失败')
  }
}
</script>

<style scoped>
.sys-area {
  padding: 20px;
}

/* 操作栏样式 */
.operation-bar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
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

/* 下拉菜单样式 */
.dropdown-menu {
  position: relative;
}

.dropdown-button {
  background: none;
  border: none;
  font-size: 24px;
  cursor: pointer;
  padding: 5px 10px;
  border-radius: 4px;
  transition: background-color 0.3s;
}

.dropdown-button:hover {
  background-color: #f0f0f0;
}

.dots-menu {
  font-size: 20px;
  color: #606266;
}

.dropdown-content {
  position: absolute;
  top: 100%;
  left: 0;
  margin-top: 4px;
  background-color: #fff;
  border: 1px solid #ebeef5;
  border-radius: 4px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  z-index: 1000;
  padding: 16px;
  min-width: 800px;
  max-height: calc(100vh - 100px);
  overflow-y: auto;
}

/* 搜索表单样式 */
.search-form {
  width: 100%;
}

.form-row {
  display: flex;
  gap: 16px;
  margin-bottom: 16px;
  align-items: end;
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

/* 分割线样式 */
.custom-divider {
  margin: 0 0 20px 0;
}

/* 主内容区域样式 */
.main-content {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

/* 表格区域样式 */
.table-section {
  flex: 1;
}

.table-container {
  border: 1px solid #ebeef5;
  border-radius: 4px;
  overflow: hidden;
}

/* 分页样式 */
.pagination {
  margin-top: 16px;
  display: flex;
  justify-content: flex-end;
}

/* 表单内容样式 */
.form-content {
  padding: 20px 0;
}

.form-item {
  margin-bottom: 20px;
}

.form-item label {
  display: block;
  margin-bottom: 8px;
  font-weight: 500;
  color: #606266;
}

.form-item .required::before {
  content: '*';
  color: #f56c6c;
  margin-right: 4px;
}

.form-item .el-input,
.form-item .el-select {
  width: 100%;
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

.import-instructions {
  margin-bottom: 20px;
  padding: 15px;
  background-color: #f5f7fa;
  border-radius: 4px;
}

.import-instructions li {
  margin-bottom: 5px;
  color: #606266;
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

.upload-icon {
  font-size: 36px;
  color: #c0ccda;
  margin-bottom: 10px;
}

.upload-text {
  color: #606266;
}

.upload-tip {
  margin-top: 10px;
  color: #909399;
  font-size: 12px;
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
</style>
