<template>
  <div class="sys area">
    <!-- 操作按钮区域 -->
    <div class="operation-bar">
      <div class="operation-left">
        <!-- 搜索按钮和弹框 -->
        <el-popover
          placement="bottom-start"
          :width="350"
          trigger="click"
          v-model:visible="searchPopoverVisible"
        >
          <template #reference>
            <el-button class="search-btn">
              <el-icon><MoreFilled /></el-icon>
            </el-button>
          </template>
          <div class="search-popover">
            <div class="search-form">
              <!-- 条码名称输入框 -->
              <div class="form-item">
                <label class="form-label">条码名称</label>
                <el-input
                  v-model="searchForm.name"
                  placeholder="请输入条码名称"
                  clearable
                  @clear="handleClearInput('name')"
                />
              </div>
              
              <!-- 条码内容输入框 -->
              <div class="form-item">
                <label class="form-label">条码内容</label>
                <el-input
                  v-model="searchForm.content"
                  placeholder="请输入条码内容"
                  clearable
                  @clear="handleClearInput('content')"
                />
              </div>
              
              <!-- 条码类型下拉框 -->
              <div class="form-item">
                <label class="form-label">条码类型</label>
                <el-select
                  v-model="searchForm.type"
                  placeholder="请选择条码类型"
                  clearable
                  @clear="handleClearInput('type')"
                  :style="{ width: '100%' }"
                >
                  <el-option label="二维码" value="二维码" />
                  <el-option label="条形码" value="条形码" />
                </el-select>
              </div>
              
              <!-- 备注信息输入框 -->
              <div class="form-item">
                <label class="form-label">备注信息</label>
                <el-input
                  v-model="searchForm.information"
                  placeholder="请输入备注信息"
                  clearable
                  @clear="handleClearInput('information')"
                />
              </div>
              
              <!-- 搜索按钮 -->
              <div class="form-actions">
                <el-button type="primary" @click="handleSearch" class="search-action-btn">
                  <el-icon><Search /></el-icon>
                  搜索
                </el-button>
                <el-button @click="handleResetSearch" class="reset-action-btn">
                  重置
                </el-button>
              </div>
            </div>
          </div>
        </el-popover>
      </div>
      
      <div class="operation-right">
        <!-- 自定义按钮组 -->
        <div class="custom-buttons">
          <el-button type="primary" @click="handleAdd" class="action-btn">
            <el-icon><Plus /></el-icon>
            新增
          </el-button>
          <!-- 自定义批量按钮 -->
          <el-button type="warning" @click="handleBatch" class="action-btn batch-btn">
            <el-icon><Document /></el-icon>
            批量
          </el-button>
          <el-button type="info" @click="handleRefresh" class="action-btn">
            <el-icon><Refresh /></el-icon>
            刷新
          </el-button>
        </div>
      </div>
    </div>

    <el-divider class="custom-divider" />

    <!-- 表格区域 - 占据主要空间 -->
    <div class="table-container">
      <!-- 如果表格组件有问题，显示备用表格 -->
      <div v-if="tableComponentAvailable">
        <ReportButtonTable
          :columns="columns"
          :data="filteredTableData"
          :total="filteredTableData.length"
          :current-page="currentPage"
          :page-size="pageSize"
          :show-selection="true"  
          :show-operations="true"
          :loading="loading"
          @delete="handleDelete"
          @page-change="handlePageChange"
          @selection-change="handleSelectionChange"
          @view="handleNoop"
        >
          <!-- 自定义操作列插槽 -->
          <template #operations="{ row }">
            <div class="operation-buttons">
              <div class="button-group">
                <!-- 查看按钮 -->
                <button 
                  class="view-btn"
                  @click="handleViewDetail(row)"
                >
                  查看
                </button>
                <!-- 详情按钮 -->
                <button 
                  class="detail-btn"
                  @click="handleView(row)"
                >
                  详情
                </button>
                <!-- 删除按钮 -->
                <button 
                  class="delete-btn"
                  @click="handleDelete([row])"
                >
                  删除
                </button>
              </div>
            </div>
          </template>
        </ReportButtonTable>
      </div>
      <div v-else class="fallback-table">
        <el-table
          :data="filteredTableData"
          style="width: 100%"
          border
          @selection-change="handleSelectionChange"
        >
          <el-table-column type="selection" width="55" />
          <el-table-column prop="name" label="条码名称" width="120" />
          <el-table-column prop="content" label="条码内容" width="150" />
          <el-table-column prop="type" label="条码类型" width="100" />
          <el-table-column prop="information" label="备注信息" width="150" />
          <el-table-column label="操作" width="200" fixed="right">
            <template #default="scope">
              <el-button size="small" @click="handleViewDetail(scope.row)">查看</el-button>
              <el-button size="small" type="primary" @click="handleView(scope.row)">详情</el-button>
              <el-button size="small" type="danger" @click="handleDelete([scope.row])">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
        <div class="pagination-container">
          <el-pagination
            v-model:current-page="currentPage"
            v-model:page-size="pageSize"
            :page-sizes="[10, 20, 30, 50]"
            :total="filteredTableData.length"
            layout="total, sizes, prev, pager, next, jumper"
            @size-change="handlePageChange(currentPage, $event)"
            @current-change="handlePageChange($event, pageSize)"
          />
        </div>
      </div>
    </div>

    <!-- 批量操作弹窗 -->
    <el-dialog
      v-model="batchDialogVisible"
      title="批量操作"
      width="600px"
      :before-close="handleCloseBatchDialog"
    >
      <div class="batch-operation">
        <div class="operation-section">
          <h3>数据导入</h3>
          <div class="import-info">
            <div class="info-list">
              <div class="info-item">
                <el-icon><InfoFilled /></el-icon>
                <span>该功能适用于批量导入数据。</span>
              </div>
              <div class="info-item">
                <el-icon><InfoFilled /></el-icon>
                <span>您需要下载数据模板后使用Excel录入数据。</span>
              </div>
              <div class="info-item">
                <el-icon><InfoFilled /></el-icon>
                <span>录入数据时，请勿修改首行数据标题以及排序。</span>
              </div>
              <div class="info-item">
                <el-icon><InfoFilled /></el-icon>
                <span>请查阅使用文档获取字段格式内容以及相关导入须知。</span>
              </div>
              <div class="info-item">
                <el-icon><InfoFilled /></el-icon>
                <span>点击下方上传模板，选择您编辑好的模板文件即可。</span>
              </div>
            </div>
          </div>
          <div class="import-actions">
            <el-button 
              type="primary" 
              @click="handleDownloadTemplate"
              class="download-btn"
              :loading="downloadLoading"
            >
              <el-icon><Download /></el-icon>
              下载导入模板
            </el-button>
            <el-upload
              class="upload-demo"
              :action="uploadAction"
              :before-upload="beforeUpload"
              :on-success="handleUploadSuccess"
              :on-error="handleUploadError"
              :show-file-list="false"
              accept=".xlsx,.xls,.csv"
              :disabled="uploadLoading"
            >
              <el-button 
                type="success" 
                class="upload-btn"
                :loading="uploadLoading"
              >
                <el-icon><Upload /></el-icon>
                {{ uploadLoading ? '上传中...' : '上传数据文件' }}
              </el-button>
            </el-upload>
          </div>
          <p class="import-tips">
            支持 .xlsx, .xls, .csv 格式文件，文件大小不超过 10MB
          </p>
        </div>

        <el-divider />

        <div class="operation-section">
          <h3>数据导出</h3>
          <div class="export-actions">
            <el-button 
              type="warning" 
              @click="handleExportSelected"
              :disabled="selectedRows.length === 0 || exportLoading"
              class="export-selected-btn"
            >
              <el-icon><Document /></el-icon>
              导出选中数据 ({{ selectedRows.length }})
            </el-button>
            <el-button 
              type="success" 
              @click="handleExportAll"
              :disabled="exportLoading"
              class="export-all-btn"
            >
              <el-icon><Finished /></el-icon>
              导出全部数据 ({{ filteredTableData.length }})
            </el-button>
          </div>
          <p class="export-tips">
            导出的数据将包含当前筛选条件下的所有记录
          </p>
        </div>
      </div>

      <template #footer>
        <span class="dialog-footer">
          <el-button @click="handleCloseBatchDialog">关闭</el-button>
        </span>
      </template>
    </el-dialog>

    <!-- 详情/编辑弹框 -->
    <el-dialog
      v-model="detailDialogVisible"
      :title="isEditing ? '编辑条码' : '条码详情'"
      width="500px"
      :before-close="handleCloseDetailDialog"
    >
      <el-form
        ref="detailFormRef"
        :model="detailForm"
        :rules="formRules"
        label-width="80px"
      >
        <el-form-item label="条码名称" prop="name">
          <el-input
            v-model="detailForm.name"
            placeholder="请输入条码名称"
            :disabled="!isEditing"
          />
        </el-form-item>

        <el-form-item label="条码内容" prop="content">
          <el-input
            v-model="detailForm.content"
            placeholder="请输入条码内容"
            :disabled="!isEditing"
          />
        </el-form-item>

        <el-form-item label="条码类型" prop="type">
          <el-select
            v-model="detailForm.type"
            placeholder="请选择条码类型"
            :style="{ width: '100%' }"
            :disabled="!isEditing"
          >
            <el-option label="二维码" value="二维码" />
            <el-option label="条形码" value="条形码" />
          </el-select>
        </el-form-item>

        <el-form-item label="备注信息">
          <el-input
            v-model="detailForm.information"
            type="textarea"
            :rows="3"
            placeholder="请输入备注信息"
            :disabled="!isEditing"
          />
        </el-form-item>
      </el-form>

      <template #footer>
        <span class="dialog-footer">
          <el-button @click="handleCloseDetailDialog">取消</el-button>
          <el-button 
            v-if="isEditing" 
            type="primary" 
            @click="handleSaveDetail"
            :loading="saveLoading"
          >
            保存
          </el-button>
          <el-button 
            v-else 
            type="primary" 
            @click="handleEditDetail"
          >
            编辑
          </el-button>
        </span>
      </template>
    </el-dialog>

    <!-- 新增弹框 -->
    <el-dialog
      v-model="addDialogVisible"
      title="新增条码"
      width="500px"
      :before-close="handleCloseAddDialog"
    >
      <el-form
        ref="addFormRef"
        :model="addForm"
        :rules="formRules"
        label-width="80px"
      >
        <el-form-item label="条码名称" prop="name">
          <el-input
            v-model="addForm.name"
            placeholder="请输入条码名称"
          />
        </el-form-item>

        <el-form-item label="条码内容" prop="content">
          <el-input
            v-model="addForm.content"
            placeholder="请输入条码内容"
          />
        </el-form-item>

        <el-form-item label="条码类型" prop="type">
          <el-select
            v-model="addForm.type"
            placeholder="请选择条码类型"
            :style="{ width: '100%' }"
          >
            <el-option label="二维码" value="二维码" />
            <el-option label="条形码" value="条形码" />
          </el-select>
        </el-form-item>

        <el-form-item label="备注信息">
          <el-input
            v-model="addForm.information"
            type="textarea"
            :rows="3"
            placeholder="请输入备注信息"
          />
        </el-form-item>
      </el-form>

      <template #footer>
        <span class="dialog-footer">
          <el-button @click="handleCloseAddDialog">取消</el-button>
          <el-button 
            type="primary" 
            @click="handleSaveAdd"
            :loading="saveLoading"
          >
            保存
          </el-button>
        </span>
      </template>
    </el-dialog>

    <!-- 查看条码弹框 -->
    <el-dialog
      v-model="viewDialogVisible"
      title="查看条码"
      width="500px"
      :before-close="handleCloseViewDialog"
    >
      <div class="barcode-view">
        <div class="barcode-info">
          <div class="info-item">
            <span class="label">条码名称：</span>
            <span class="value">{{ viewForm.name }}</span>
          </div>
          <div class="info-item">
            <span class="label">条码内容：</span>
            <span class="value">{{ viewForm.content }}</span>
          </div>
          <div class="info-item">
            <span class="label">条码类型：</span>
            <span class="value">{{ viewForm.type }}</span>
          </div>
          <div class="info-item">
            <span class="label">备注信息：</span>
            <span class="value">{{ viewForm.information || '无' }}</span>
          </div>
        </div>
        <div class="barcode-preview">
          <div class="preview-title">条码预览</div>
          <div class="preview-content">
            <!-- 这里可以放置条码生成组件 -->
            <div class="barcode-placeholder">
              {{ viewForm.type === '二维码' ? '二维码图像' : '条形码图像' }}
            </div>
          </div>
        </div>
      </div>
      
      <template #footer>
        <span class="dialog-footer">
          <el-button type="primary" @click="handleCloseViewDialog">关闭</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref, computed, nextTick, onMounted, defineAsyncComponent } from 'vue'
import { ElMessage, ElMessageBox, type FormInstance, type FormRules } from 'element-plus'
import { MoreFilled, Search, Plus, Refresh, Download, Upload, Document, Finished, InfoFilled } from '@element-plus/icons-vue'

// 组件可用性状态
const tableComponentAvailable = ref(false)

// 使用 defineAsyncComponent 异步加载表格组件
const ReportButtonTable = defineAsyncComponent(() =>
  import('@/components/report/reportButtonTable.vue')
    .then(module => {
      tableComponentAvailable.value = true
      return module.default || module
    })
    .catch(error => {
      console.warn('ReportButtonTable 组件加载失败，使用备用表格', error)
      tableComponentAvailable.value = false
      // 返回一个空的组件作为占位符
      return {
        template: '<div></div>',
        props: [],
        setup: () => ({})
      }
    })
)

const formsearch = ref(false);
const Openformsearch = () => {
  formsearch.value = true;
};

// 搜索弹框显示状态
const searchPopoverVisible = ref(false)

// 批量操作弹窗显示状态
const batchDialogVisible = ref(false)

// 加载状态
const downloadLoading = ref(false)
const uploadLoading = ref(false)
const exportLoading = ref(false)

// 上传地址
const uploadAction = ref('/api/upload') // 根据实际情况修改

// 搜索表单数据
const searchForm = reactive({
  name: '',
  content: '',
  type: '',
  information: ''
})

// 弹框相关状态
const detailDialogVisible = ref(false)
const addDialogVisible = ref(false)
const viewDialogVisible = ref(false)
const isEditing = ref(false)
const saveLoading = ref(false)

// 表单引用
const detailFormRef = ref<FormInstance>()
const addFormRef = ref<FormInstance>()

// 当前操作的行数据
const currentRow = ref<any>(null)

// 选中的行数据
const selectedRows = ref<any[]>([])

// 详情表单数据
const detailForm = reactive({
  name: '',
  content: '',
  type: '',
  information: ''
})

// 新增表单数据
const addForm = reactive({
  name: '',
  content: '',
  type: '',
  information: ''
})

// 查看表单数据
const viewForm = reactive({
  name: '',
  content: '',
  type: '',
  information: ''
})

// 表单验证规则
const formRules: FormRules = {
  name: [
    { required: true, message: '请输入条码名称', trigger: 'blur' }
  ],
  content: [
    { required: true, message: '请输入条码内容', trigger: 'blur' }
  ],
  type: [
    { required: true, message: '请选择条码类型', trigger: 'change' }
  ]
}

// 原始数据 - 条码数据
const originalTableData = ref([
  {
    id: 1,
    name: '产品二维码',
    content: 'PROD-001-2024',
    type: '二维码',
    information: '产品标识二维码'
  },
  {
    id: 2,
    name: '仓库条码',
    content: 'WH-001-001',
    type: '条形码',
    information: '仓库货架标识'
  },
  {
    id: 3,
    name: '订单二维码',
    content: 'ORD-20240115-001',
    type: '二维码',
    information: '订单跟踪二维码'
  },
  {
    id: 4,
    name: '资产标签',
    content: 'AST-2024-001',
    type: '条形码',
    information: '固定资产标识'
  },
  {
    id: 5,
    name: '员工工牌',
    content: 'EMP-001',
    type: '二维码',
    information: '员工身份识别'
  }
])

// 表格列配置
const tableColumns = [
  { prop: 'name', label: '条码名称', width: 120 },
  { prop: 'content', label: '条码内容', width: 150 },
  { prop: 'type', label: '条码类型', width: 100 },
  { prop: 'information', label: '备注信息', width: 150 }
]

// 过滤后的表格数据
const filteredTableData = computed(() => {
  let result = [...originalTableData.value]
  
  // 根据条码名称过滤
  if (searchForm.name) {
    result = result.filter(item => 
      item.name.includes(searchForm.name)
    )
  }
  
  // 根据条码内容过滤
  if (searchForm.content) {
    result = result.filter(item => 
      item.content.includes(searchForm.content)
    )
  }
  
  // 根据条码类型过滤
  if (searchForm.type) {
    result = result.filter(item => 
      item.type === searchForm.type
    )
  }
  
  // 根据备注信息过滤
  if (searchForm.information) {
    result = result.filter(item => 
      item.information.includes(searchForm.information)
    )
  }
  
  return result
})

// 空操作函数 - 用于处理不需要的操作
const handleNoop = () => {
  // 什么都不做
}

// 事件处理函数
const handleAdd = () => {
  // 确保其他弹框关闭
  detailDialogVisible.value = false
  viewDialogVisible.value = false
  isEditing.value = false
  
  // 重置新增表单
  Object.assign(addForm, {
    name: '',
    content: '',
    type: '',
    information: ''
  })
  
  // 清除表单验证
  nextTick(() => {
    addFormRef.value?.clearValidate()
  })
  
  addDialogVisible.value = true
}

// 批量操作
const handleBatch = () => {
  batchDialogVisible.value = true
}

const handleRefresh = () => {
  ElMessage.info('数据已刷新')
  // 重置搜索条件
  handleResetSearch()
}

// 批量操作相关方法
const handleDownloadTemplate = async () => {
  downloadLoading.value = true
  try {
    // 模拟下载延迟
    await new Promise(resolve => setTimeout(resolve, 1000))
    
    // 创建模板数据
    const templateData = [
      ['条码名称', '条码内容', '条码类型', '备注信息'],
      ['产品二维码', 'PROD-001-2024', '二维码', '产品标识二维码'],
      ['仓库条码', 'WH-001-001', '条形码', '仓库货架标识']
    ]
    
    // 转换为CSV格式
    const csvContent = templateData.map(row => 
      row.map(cell => `"${cell}"`).join(',')
    ).join('\n')
    
    // 创建Blob对象并下载
    const blob = new Blob(['\uFEFF' + csvContent], { type: 'text/csv;charset=utf-8;' })
    const link = document.createElement('a')
    const url = URL.createObjectURL(blob)
    link.setAttribute('href', url)
    link.setAttribute('download', '条码数据导入模板.csv')
    link.style.visibility = 'hidden'
    document.body.appendChild(link)
    link.click()
    document.body.removeChild(link)
    
    ElMessage.success('模板下载成功')
  } catch (error) {
    ElMessage.error('模板下载失败')
    console.error('下载模板失败:', error)
  } finally {
    downloadLoading.value = false
  }
}

const beforeUpload = (file: File) => {
  const isExcel = file.type === 'application/vnd.ms-excel' || 
                  file.type === 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' ||
                  file.name.endsWith('.csv')
  const isLt10M = file.size / 1024 / 1024 < 10

  if (!isExcel) {
    ElMessage.error('只能上传Excel或CSV文件!')
    return false
  }
  if (!isLt10M) {
    ElMessage.error('文件大小不能超过10MB!')
    return false
  }
  
  uploadLoading.value = true
  return true
}

const handleUploadSuccess = (response: any, file: any) => {
  uploadLoading.value = false
  ElMessage.success('文件上传成功，数据已导入')
  
  // 模拟导入数据
  const newData = [
    {
      id: Date.now(),
      name: '导入条码1',
      content: 'IMPORT-001',
      type: '二维码',
      information: '导入的数据示例1'
    },
    {
      id: Date.now() + 1,
      name: '导入条码2',
      content: 'IMPORT-002',
      type: '条形码',
      information: '导入的数据示例2'
    }
  ]
  
  // 添加到数据列表
  originalTableData.value.push(...newData)
  
  // 关闭弹窗
  batchDialogVisible.value = false
}

const handleUploadError = (error: any, file: any) => {
  uploadLoading.value = false
  ElMessage.error('文件上传失败')
  console.error('上传失败:', error, file)
}

const handleExportSelected = async () => {
  if (selectedRows.value.length === 0) {
    ElMessage.warning('请先选择要导出的数据')
    return
  }
  
  exportLoading.value = true
  try {
    // 模拟导出延迟
    await new Promise(resolve => setTimeout(resolve, 1000))
    
    // 创建导出数据
    const exportData = selectedRows.value.map(row => ({
      '条码名称': row.name,
      '条码内容': row.content,
      '条码类型': row.type,
      '备注信息': row.information
    }))
    
    // 转换为CSV格式 - 修复这里的错误
    const headers = Object.keys(exportData[0])
    const csvContent = [
      headers.join(','),
      ...exportData.map(row => 
        headers.map(header => {
          const value = row[header as keyof typeof row];
          return `"${value || ''}"`;
        }).join(',')
      )
    ].join('\n')
    
    // 创建Blob对象并下载
    const blob = new Blob(['\uFEFF' + csvContent], { type: 'text/csv;charset=utf-8;' })
    const link = document.createElement('a')
    const url = URL.createObjectURL(blob)
    link.setAttribute('href', url)
    link.setAttribute('download', `条码数据_选中${selectedRows.value.length}条_${new Date().getTime()}.csv`)
    link.style.visibility = 'hidden'
    document.body.appendChild(link)
    link.click()
    document.body.removeChild(link)
    
    ElMessage.success(`成功导出 ${selectedRows.value.length} 条选中的数据`)
  } catch (error) {
    ElMessage.error('导出失败')
    console.error('导出失败:', error)
  } finally {
    exportLoading.value = false
  }
}

const handleExportAll = async () => {
  exportLoading.value = true
  try {
    // 模拟导出延迟
    await new Promise(resolve => setTimeout(resolve, 1000))
    
    // 创建导出数据
    const exportData = filteredTableData.value.map(row => ({
      '条码名称': row.name,
      '条码内容': row.content,
      '条码类型': row.type,
      '备注信息': row.information
    }))
    
    // 转换为CSV格式 - 修复这里的错误
    const headers = Object.keys(exportData[0])
    const csvContent = [
      headers.join(','),
      ...exportData.map(row => 
        headers.map(header => {
          const value = row[header as keyof typeof row];
          return `"${value || ''}"`;
        }).join(',')
      )
    ].join('\n')
    
    // 创建Blob对象并下载
    const blob = new Blob(['\uFEFF' + csvContent], { type: 'text/csv;charset=utf-8;' })
    const link = document.createElement('a')
    const url = URL.createObjectURL(blob)
    link.setAttribute('href', url)
    link.setAttribute('download', `条码数据_全部${filteredTableData.value.length}条_${new Date().getTime()}.csv`)
    link.style.visibility = 'hidden'
    document.body.appendChild(link)
    link.click()
    document.body.removeChild(link)
    
    ElMessage.success(`成功导出 ${filteredTableData.value.length} 条数据`)
  } catch (error) {
    ElMessage.error('导出失败')
    console.error('导出失败:', error)
  } finally {
    exportLoading.value = false
  }
}

const handleCloseBatchDialog = () => {
  batchDialogVisible.value = false
}

// 搜索处理
const handleSearch = () => {
  searchPopoverVisible.value = false
  ElMessage.success('搜索完成')
}

// 重置搜索
const handleResetSearch = () => {
  searchForm.name = ''
  searchForm.content = ''
  searchForm.type = ''
  searchForm.information = ''
  ElMessage.info('已重置搜索条件')
}

// 清空输入框
const handleClearInput = (field: string) => {
  (searchForm as any)[field] = ''
}

// 查看详情
const handleView = (row: any) => {
  currentRow.value = row
  isEditing.value = false
  
  // 确保其他弹框关闭
  addDialogVisible.value = false
  viewDialogVisible.value = false
  
  // 填充表单数据
  Object.assign(detailForm, {
    name: row.name,
    content: row.content,
    type: row.type,
    information: row.information
  })
  
  detailDialogVisible.value = true
}

// 查看条码
const handleViewDetail = (row: any) => {
  // 确保其他弹框关闭
  addDialogVisible.value = false
  detailDialogVisible.value = false
  
  // 填充查看表单数据
  Object.assign(viewForm, {
    name: row.name,
    content: row.content,
    type: row.type,
    information: row.information
  })
  
  viewDialogVisible.value = true
}

// 编辑详情
const handleEditDetail = () => {
  isEditing.value = true
}

// 保存详情（编辑）
const handleSaveDetail = async () => {
  if (!detailFormRef.value) return
  
  try {
    // 验证表单
    await detailFormRef.value.validate()
    
    saveLoading.value = true
    
    // 模拟保存延迟
    await new Promise(resolve => setTimeout(resolve, 500))
    
    // 更新数据
    if (currentRow.value) {
      const index = originalTableData.value.findIndex(item => item.id === currentRow.value.id)
      if (index !== -1) {
        originalTableData.value[index] = {
          ...originalTableData.value[index],
          ...detailForm
        }
      }
    }
    
    ElMessage.success('保存成功')
    detailDialogVisible.value = false
    isEditing.value = false
  } catch (error) {
    // 验证失败，不关闭弹框
    console.log('表单验证失败:', error)
  } finally {
    saveLoading.value = false
  }
}

// 保存新增
const handleSaveAdd = async () => {
  if (!addFormRef.value) return
  
  try {
    // 验证表单
    await addFormRef.value.validate()
    
    saveLoading.value = true
    
    // 模拟保存延迟
    await new Promise(resolve => setTimeout(resolve, 500))
    
    // 添加新数据
    const newItem = {
      id: Date.now(),
      name: addForm.name,
      content: addForm.content,
      type: addForm.type,
      information: addForm.information
    }
    
    originalTableData.value.push(newItem)
    ElMessage.success('新增成功')
    addDialogVisible.value = false
  } catch (error) {
    // 验证失败，不关闭弹框
    console.log('表单验证失败:', error)
  } finally {
    saveLoading.value = false
  }
}

// 选择变化处理
const handleSelectionChange = (selection: any[]) => {
  selectedRows.value = selection
}

// 关闭详情弹框
const handleCloseDetailDialog = () => {
  detailDialogVisible.value = false
  isEditing.value = false
  currentRow.value = null
}

// 关闭新增弹框
const handleCloseAddDialog = () => {
  addDialogVisible.value = false
}

// 关闭查看弹框
const handleCloseViewDialog = () => {
  viewDialogVisible.value = false
}

// 正确定义 columns 类型
interface TableColumn {
  prop: string
  label: string
  width?: string
  minWidth?: string
  sortable?: boolean
  align?: 'left' | 'center' | 'right'
  slot?: string
}

// 使用 ref 定义 columns
const columns = ref<TableColumn[]>([
  { 
    prop: 'name', 
    label: '条码名称', 
    width: '120', 
    align: 'center',
  },
  { 
    prop: 'content', 
    label: '条码内容', 
    width: '150',
  },
  { 
    prop: 'type', 
    label: '条码类型', 
    width: '100',
  },
  { 
    prop: 'information', 
    label: '备注信息', 
    width: '150' 
  },
])

const total = ref(originalTableData.value.length)
const currentPage = ref(1)
const pageSize = ref(10)
const loading = ref(false)

// 删除数据函数
const handleDelete = (rows: any[]) => {
  if (rows.length === 0) {
    ElMessage.warning('请选择要删除的数据')
    return
  }

  ElMessageBox.confirm('确定要删除选中的数据吗？', '提示', {
    type: 'warning',
    confirmButtonText: '确定',
    cancelButtonText: '取消'
  }).then(() => {
    if (rows.length === 1) {
      // 单条删除
      const rowToDelete = rows[0]
      const index = originalTableData.value.findIndex(item => item.id === rowToDelete.id)
      if (index !== -1) {
        originalTableData.value.splice(index, 1)
        ElMessage.success('删除成功')
      }
    } else {
      // 批量删除
      const idsToDelete = rows.map(row => row.id)
      originalTableData.value = originalTableData.value.filter(item => !idsToDelete.includes(item.id))
      ElMessage.success(`成功删除 ${rows.length} 条数据`)
    }
    
    // 如果删除后当前页没有数据且不是第一页，则跳转到上一页
    if (originalTableData.value.length === 0 && currentPage.value > 1) {
      currentPage.value = currentPage.value - 1
    }
  }).catch(() => {
    // 用户取消删除
  })
}

const handlePageChange = (page: number, size: number) => {
  currentPage.value = page
  pageSize.value = size
}

// 组件挂载后检查
onMounted(() => {
  console.log('页面已加载')
})
</script>

<style scoped>
.sys.area {
  position: relative;
  padding: 16px;
  height: calc(100vh - 32px);
  display: flex;
  flex-direction: column;
  background: #f5f7fa;
}

/* 操作栏样式 */
.operation-bar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 12px 0;
  background: white;
  border-radius: 6px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  margin-bottom: 0;
}

.operation-left,
.operation-right {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 0 16px;
}

.custom-buttons {
  display: flex;
  gap: 8px;
}

.search-btn,
.action-btn {
  display: flex;
  align-items: center;
  gap: 4px;
}

/* 批量按钮特殊样式 */
.batch-btn {
  background-color: #e6a23c;
  border-color: #e6a23c;
  color: white;
}

.batch-btn:hover {
  background-color: #d4882c;
  border-color: #d4882c;
}

/* 批量操作弹窗样式 */
.batch-operation {
  padding: 10px 0;
}

.operation-section {
  margin-bottom: 20px;
}

.operation-section h3 {
  margin: 0 0 15px 0;
  color: #303133;
  font-size: 16px;
  font-weight: 600;
}

/* 导入信息样式 */
.import-info {
  background-color: #f8f9fa;
  border-radius: 6px;
  padding: 16px;
  margin-bottom: 16px;
  border-left: 4px solid #409eff;
}

.info-list {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.info-item {
  display: flex;
  align-items: flex-start;
  gap: 8px;
  font-size: 13px;
  color: #606266;
  line-height: 1.4;
}

.info-item .el-icon {
  color: #409eff;
  margin-top: 2px;
  flex-shrink: 0;
}

.import-actions,
.export-actions {
  display: flex;
  gap: 12px;
  margin-bottom: 10px;
}

.download-btn,
.upload-btn,
.export-selected-btn,
.export-all-btn {
  display: flex;
  align-items: center;
  gap: 6px;
}

.import-tips,
.export-tips {
  font-size: 12px;
  color: #909399;
  margin: 0;
  line-height: 1.4;
}

/* 搜索弹框样式 */
.search-popover {
  padding: 0;
}

.search-form {
  padding: 16px;
}

.form-item {
  margin-bottom: 16px;
}

.form-label {
  display: block;
  margin-bottom: 6px;
  font-size: 14px;
  color: #606266;
  font-weight: 500;
}

.form-actions {
  display: flex;
  justify-content: flex-end;
  gap: 8px;
  margin-top: 20px;
  padding-top: 16px;
  border-top: 1px solid #e4e7ed;
}

.search-action-btn,
.reset-action-btn {
  min-width: 80px;
}

/* 分割线样式 */
.custom-divider {
  margin: 8px 0;
  border-color: #e4e7ed;
}

/* 表格容器 - 占据剩余空间 */
.table-container {
  flex: 1;
  display: flex;
  flex-direction: column;
  min-height: 0;
  background: white;
  border-radius: 6px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

.fallback-table {
  padding: 16px;
  flex: 1;
  display: flex;
  flex-direction: column;
}

.pagination-container {
  margin-top: 16px;
  display: flex;
  justify-content: flex-end;
}

/* 确保表格组件内部也充分利用空间 */
:deep(.report-table-container) {
  height: 100%;
  display: flex;
  flex-direction: column;
}

:deep(.table-wrapper) {
  flex: 1;
  min-height: 0;
}

:deep(.el-table) {
  height: 100% !important;
}

:deep(.el-table__body-wrapper) {
  max-height: none !important;
}

/* 自定义操作按钮样式 */
.operation-buttons {
  display: flex;
  align-items: center;
  justify-content: center;
}

.button-group {
  display: flex;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  overflow: hidden;
  background: #fff;
}

.view-btn, .detail-btn, .delete-btn {
  width: 60px;
  height: 32px;
  padding: 0;
  font-size: 12px;
  background-color: #fff;
  border: none;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: background-color 0.3s;
  position: relative;
}

.view-btn {
  color: #67c23a;
}

.view-btn::after {
  content: '';
  position: absolute;
  right: 0;
  top: 0;
  bottom: 0;
  width: 1px;
  background-color: #dcdfe6;
}

.view-btn:hover {
  background-color: #f0f9eb;
}

.detail-btn {
  color: #409eff;
}

.detail-btn::after {
  content: '';
  position: absolute;
  right: 0;
  top: 0;
  bottom: 0;
  width: 1px;
  background-color: #dcdfe6;
}

.detail-btn:hover {
  background-color: #f5f7fa;
}

.delete-btn {
  color: #f56c6c;
}

.delete-btn:hover {
  background-color: #fef0f0;
}

/* 弹框样式优化 */
:deep(.el-dialog) {
  border-radius: 8px;
}

:deep(.el-dialog__header) {
  padding: 20px 20px 10px;
  border-bottom: 1px solid #e4e7ed;
  margin-right: 0;
}

:deep(.el-dialog__title) {
  font-size: 16px;
  font-weight: 600;
  color: #303133;
}

:deep(.el-dialog__body) {
  padding: 20px;
}

:deep(.el-form-item) {
  margin-bottom: 20px;
}

:deep(.el-form-item__label) {
  font-weight: 500;
  color: #606266;
}

:deep(.el-dialog__footer) {
  padding: 10px 20px 20px;
  border-top: 1px solid #e4e7ed;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
}

/* 查看条码弹框样式 */
.barcode-view {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.barcode-info {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.info-item {
  display: flex;
  align-items: center;
}

.info-item .label {
  width: 80px;
  font-weight: 500;
  color: #606266;
}

.info-item .value {
  flex: 1;
  color: #303133;
}

.barcode-preview {
  border: 1px solid #e4e7ed;
  border-radius: 4px;
  padding: 16px;
}

.preview-title {
  font-weight: 500;
  margin-bottom: 12px;
  color: #303133;
}

.preview-content {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 120px;
  background-color: #f9f9f9;
  border-radius: 4px;
}

.barcode-placeholder {
  color: #909399;
  font-size: 14px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .sys.area {
    padding: 8px;
    height: calc(100vh - 16px);
  }
  
  .operation-bar {
    flex-direction: column;
    gap: 12px;
    align-items: stretch;
  }
  
  .operation-left,
  .operation-right {
    justify-content: center;
  }
  
  .operation-left {
    border-bottom: 1px solid #e4e7ed;
    padding-bottom: 12px;
  }
  
  .custom-buttons {
    flex-wrap: wrap;
    justify-content: center;
  }
  
  .search-popover {
    width: 280px !important;
  }
  
  .import-actions,
  .export-actions {
    flex-direction: column;
  }
  
  :deep(.el-dialog) {
    width: 90% !important;
    max-width: 400px;
  }
}

/* 美化滚动条 */
:deep(.el-table__body-wrapper)::-webkit-scrollbar {
  width: 6px;
  height: 6px;
}

:deep(.el-table__body-wrapper)::-webkit-scrollbar-track {
  background: #f1f1f1;
  border-radius: 3px;
}

:deep(.el-table__body-wrapper)::-webkit-scrollbar-thumb {
  background: #c1c1c1;
  border-radius: 3px;
}

:deep(.el-table__body-wrapper)::-webkit-scrollbar-thumb:hover {
  background: #a8a8a8;
}
</style>