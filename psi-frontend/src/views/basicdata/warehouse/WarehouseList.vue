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
            <!-- 搜索表单（移除联系人员、电话、地址） -->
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
                  v-model="searchForm.contactPhone"
                  placeholder="请输入联系电话"
                  clearable
                  size="large"
                  class="form-input"
                />
                <el-input
                  v-model="searchForm.address"
                  placeholder="请输入仓库地址"
                  clearable
                  size="large"
                  class="form-input"
                />
                <el-cascader
                  v-model="searchForm.deptName"
                  :options="organizationOptions"
                  placeholder="请选择所属组织"
                  clearable
                  size="large"
                  class="form-input"
                  :props="{ expandTrigger: 'hover', multiple: false }"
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

    <!-- 主内容区域：表格（移除联系人员、电话、地址列） -->
    <div class="main-content">
      <div class="table-section">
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
              <el-cascader
                v-model="warehouseForm.deptName"
                :options="organizationOptions"
                placeholder="请选择所属组织"
                clearable
                :props="{ expandTrigger: 'hover', multiple: false }"
                style="width: 100%"
              />
            </div>
            <div class="form-item">
              <label>&nbsp;</label>
              <div></div>
            </div>
          </div>
          <div class="form-grid">
            <div class="form-item">
              <label>联系人员</label>
              <el-input v-model="warehouseForm.contactPerson" placeholder="请输入联系人员" />
            </div>
            <div class="form-item">
              <label>联系电话</label>
              <el-input v-model="warehouseForm.contactPhone" placeholder="请输入联系电话" />
            </div>
          </div>
          <div class="form-grid">
            <div class="form-item">
              <label>仓库地址</label>
              <el-input v-model="warehouseForm.address" placeholder="请输入仓库地址" />
            </div>
            <div class="form-item">
              <label>&nbsp;</label>
              <div></div>
            </div>
          </div>
          <div class="form-item full-width">
            <label>备注信息</label>
            <el-input
              v-model="warehouseForm.remark"
              placeholder="请输入备注信息"
              type="textarea"
              :rows="3"
            />
          </div>
        </div>
      </el-tab-pane>
    </el-tabs>

    <template #footer>
      <div style="display: flex; justify-content: flex-end; gap: 10px">
        <el-button @click="handleDialogClose">取消</el-button>
        <el-button type="primary" @click="handleSave">保存</el-button>
      </div>
    </template>
  </el-dialog>

  <!-- 批量操作对话框 -->
  <el-dialog
    v-model="batchDialogVisible"
    title="批量操作"
    width="400px"
    @close="handleBatchDialogClose"
    :close-on-click-modal="false"
    :close-on-press-escape="false"
  >
    <el-tabs v-model="batchActiveTab" class="batch-tabs">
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
            <el-button type="primary" @click="handleUploadTemplate">上传模板</el-button>
          </div>
        </div>
      </el-tab-pane>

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
import '../styles/common-styles.css'
import { ref, reactive, computed, onMounted, onUnmounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Search, Plus, Collection, Refresh } from '@element-plus/icons-vue'
import NormalTable from '@/components/normaltable/NormalTable.vue'
import {
  type PageDTO,
  createPageDTO,
  type MyTableColumn,
  type MyTableOperationsBtn
} from '@/components/normaltable/type'

// 组织树形数据
const organizationOptions = ref([
  {
    value: '默认组织',
    label: '默认组织',
    children: [
      { value: '公司1', label: '公司1' },
      { value: '法师', label: '法师' },
      { value: '超级管理员', label: '超级管理员' },
      { value: '四川', label: '四川' },
      { value: '二', label: '二', children: [
        { value: 'NTJK', label: 'NTJK' },
        { value: 'SCS', label: 'SCS' }
      ]}
    ]
  },
  {
    value: '其他组织',
    label: '其他组织',
    children: [
      { value: '子组织1', label: '子组织1' },
      { value: '子组织2', label: '子组织2' }
    ]
  }
])

// 接口定义
interface Warehouse {
  id: string
  name: string
  code: string
  deptName: string | string[]
  contactPerson?: string
  contactPhone?: string
  address?: string
  remark?: string
}

// 响应式数据
const dropdownVisible = ref(false)
const warehouseList = ref<Warehouse[]>([
  { id: '1', name: '1', code: '2', deptName: '法师贰', remark: '', contactPerson: '', contactPhone: '', address: '' },
  { id: '2', name: '23', code: '13212', deptName: '默认组织', remark: '', contactPerson: '', contactPhone: '', address: '' }
])

const dialogVisible = ref(false)
const batchDialogVisible = ref(false)
const activeTab = ref('basic')
const batchActiveTab = ref('import')
const dialogType = ref<'add' | 'edit'>('add')
const currentWarehouseId = ref('')
const selectedWarehouses = ref<Warehouse[]>([])

// 分页数据
const tablePageData = ref<PageDTO<Warehouse>>(createPageDTO())

// 表格列配置
const tabdatacolumns: MyTableColumn[] = [
  { prop: 'name', label: '仓库名称', width: 180 },
  { prop: 'code', label: '仓库编号', width: 120 },
  { 
    prop: 'deptName', 
    label: '所属组织', 
    width: 150,
    formatter: (row: any) => {
      if (Array.isArray(row.deptName) && row.deptName.length > 0) {
        return row.deptName[row.deptName.length - 1]
      }
      return row.deptName || ''
    }
  },
  { prop: 'contactPerson', label: '联系人员', width: 120 },
  { prop: 'contactPhone', label: '联系电话', width: 120 },
  { prop: 'address', label: '仓库地址', width: 200 },
  { prop: 'remark', label: '备注信息' },
  { prop: 'operate', label: '相关操作', width: 150, fixed: 'right' }
]

// 表格操作按钮配置
const taboperbtns: MyTableOperationsBtn[] = [
  {
    text: '详情',
    attr: {
      size: 'small',
      type: 'primary',
      style: {
        backgroundColor: 'white',
        color: '#409eff',
        borderColor: '#dcdfe6',
        marginRight: '4px'
      }
    },
    evtname: 'view'
  },
  {
    text: '删除',
    attr: {
      size: 'small',
      type: 'danger',
      style: {
        backgroundColor: 'white',
        color: '#f56c6c',
        borderColor: '#dcdfe6'
      }
    },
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

// 搜索表单
const searchForm = reactive({
  name: '',
  code: '',
  deptName: [] as string[],
  contactPerson: '',
  contactPhone: '',
  address: '',
  remark: ''
})

// 仓库表单
const warehouseForm = reactive<Partial<Warehouse>>({
  name: '',
  code: '',
  deptName: ['默认组织'],
  contactPerson: '',
  contactPhone: '',
  address: '',
  remark: ''
})

// 过滤函数
const filteredWarehouses = computed(() => {
  return warehouseList.value.filter((warehouse) => {
    const nameMatch =
      !searchForm.name || warehouse.name.toLowerCase().includes(searchForm.name.toLowerCase())
    const codeMatch =
      !searchForm.code || warehouse.code.toLowerCase().includes(searchForm.code.toLowerCase())
    const contactPersonMatch = !searchForm.contactPerson || 
      (warehouse.contactPerson && warehouse.contactPerson.includes(searchForm.contactPerson))
    const contactPhoneMatch = !searchForm.contactPhone || 
      (warehouse.contactPhone && warehouse.contactPhone.includes(searchForm.contactPhone))
    const addressMatch = !searchForm.address || 
      (warehouse.address && warehouse.address.includes(searchForm.address))
    const remarkMatch =
      !searchForm.remark || (warehouse.remark && warehouse.remark.includes(searchForm.remark))
    
    // 处理组织过滤
    const deptNameMatch = !searchForm.deptName || searchForm.deptName.length === 0 || 
      (Array.isArray(searchForm.deptName) && searchForm.deptName.length > 0 && 
       (Array.isArray(warehouse.deptName) && warehouse.deptName.some(item => searchForm.deptName!.includes(item)) || 
        warehouse.deptName === searchForm.deptName[searchForm.deptName.length - 1]))

    return nameMatch && codeMatch && contactPersonMatch && contactPhoneMatch && 
           addressMatch && remarkMatch && deptNameMatch
  })
})

// 更新表格数据
const updateTableData = () => {
  const filtered = filteredWarehouses.value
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
  Object.assign(searchForm, {
    name: '',
    code: '',
    deptName: [],
    contactPerson: '',
    contactPhone: '',
    address: '',
    remark: ''
  })
  tablePageData.value.pageIndex = 1
  updateTableData()
}

const handleSelectionChange = (val: any[]) => {
  selectedWarehouses.value = val
}

const handlePageChange = (data: PageDTO<any>) => {
  tablePageData.value = data
  updateTableData()
}

const handleTableOperClick = (index: number, row: any, evtname: string) => {
  if (evtname === 'view') {
    handleView(row)
  } else if (evtname === 'delete') {
    handleDelete(row)
  }
}

function handleAdd() {
  dialogType.value = 'add'
  currentWarehouseId.value = ''
  Object.assign(warehouseForm, {
    name: '',
    code: '',
    deptName: ['默认组织'],
    contactPerson: '',
    contactPhone: '',
    address: '',
    remark: ''
  })
  activeTab.value = 'basic'
  dialogVisible.value = true
}

function handleView(row: Warehouse) {
  dialogType.value = 'edit'
  currentWarehouseId.value = row.id
  // 确保deptName是数组格式
  const deptNameValue = Array.isArray(row.deptName) ? row.deptName : [row.deptName]
  Object.assign(warehouseForm, {
    name: row.name,
    code: row.code,
    deptName: deptNameValue,
    contactPerson: row.contactPerson || '',
    contactPhone: row.contactPhone || '',
    address: row.address || '',
    remark: row.remark || ''
  })
  activeTab.value = 'basic'
  dialogVisible.value = true
}

function handleDelete(row: Warehouse) {
  ElMessageBox.confirm(`确定要删除仓库「${row.name}」吗？`, '删除确认', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  })
    .then(() => {
      warehouseList.value = warehouseList.value.filter((warehouse) => warehouse.id !== row.id)
      ElMessage.success('删除成功')
      updateTableData()
    })
    .catch(() => {
      // 取消删除
    })
}

function handleSave() {
  if (!warehouseForm.name || !warehouseForm.code || !warehouseForm.deptName) {
    ElMessage.error('请填写必填项')
    return
  }

  if (dialogType.value === 'add') {
    const newWarehouse: Warehouse = {
      id: Date.now().toString(),
      name: warehouseForm.name!,
      code: warehouseForm.code!,
      deptName: warehouseForm.deptName!,
      contactPerson: warehouseForm.contactPerson,
      contactPhone: warehouseForm.contactPhone,
      address: warehouseForm.address,
      remark: warehouseForm.remark
    }
    warehouseList.value.unshift(newWarehouse)
    ElMessage.success('新增成功')
  } else {
    const index = warehouseList.value.findIndex(
      (warehouse) => warehouse.id === currentWarehouseId.value
    )
    if (index !== -1) {
      warehouseList.value[index] = {
        ...warehouseList.value[index],
        name: warehouseForm.name!,
        code: warehouseForm.code!,
        deptName: warehouseForm.deptName!,
        contactPerson: warehouseForm.contactPerson,
        contactPhone: warehouseForm.contactPhone,
        address: warehouseForm.address,
        remark: warehouseForm.remark
      }
      ElMessage.success('更新成功')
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

function handleBatch() {
  batchDialogVisible.value = true
}

function handleBatchDialogClose() {
  batchDialogVisible.value = false
}

function handleDownloadTemplate() {
  ElMessage.success('模板下载中...')
}

function handleUploadTemplate() {
  const fileInput = document.createElement('input')
  fileInput.type = 'file'
  fileInput.accept = '.xlsx,.xls'
  fileInput.onchange = (event) => {
    const files = (event.target as HTMLInputElement).files
    if (files && files.length > 0) {
      const selectedFile = files[0]
      ElMessage.success(`已选择文件: ${selectedFile.name}`)
      setTimeout(() => {
        ElMessage.success('文件上传成功')
      }, 1000)
    }
  }
  fileInput.click()
}

function handleExportData() {
  if (selectedWarehouses.value.length === 0) {
    ElMessage.warning('请先选择要导出的仓库')
    return
  }
  ElMessage.success(`正在导出${selectedWarehouses.value.length}条数据...`)
  setTimeout(() => {
    ElMessage.success('数据导出成功')
  }, 1000)
}
</script>

<style scoped>
/* 样式保持不变，无需修改 */
.sys-area {
  padding: 20px;
  background-color: #f0f2f5;
  min-height: 100vh;
}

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

.custom-divider {
  margin: 16px 0;
}

.main-content {
  display: flex;
  gap: 16px;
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
  margin-bottom: 0;
}

/* 确保表单控件占满整个父容器宽度 */
.form-item .el-input,
.form-item .el-cascader {
  width: 100%;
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

.batch-tabs .el-tabs__content {
  padding: 20px 0;
}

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
}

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
  transform: rotate(180deg);
}

.export-text {
  font-size: 14px;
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

:deep(.el-table__row .el-checkbox__inner) {
  margin: 0 auto;
  display: block;
}

:deep(.el-table .el-button--small) {
  padding: 6px 12px;
  font-size: 13px;
}
</style>
