<template>
  <div class="sys area">
    <!-- 操作按钮区域 -->
    <div class="operation-bar">
      <div class="operation-left">
        <!-- 搜索按钮和弹框 -->
        <el-popover
          placement="bottom-start"
          :width="300"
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
              <!-- 属性名称输入框 -->
              <div class="form-item">
                <label class="form-label">属性名称</label>
                <el-input
                  v-model="searchForm.name"
                  placeholder="请输入属性名称"
                  clearable
                  @clear="handleClearInput('name')"
                />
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
        <el-button type="primary" @click="handleAdd" class="action-btn">
          <el-icon><Plus /></el-icon>
          新增
        </el-button>
        <el-button type="info" @click="handleRefresh" class="action-btn">
          <el-icon><Refresh /></el-icon>
          刷新
        </el-button>
      </div>
    </div>

    <el-divider class="custom-divider" />

    <!-- 表格区域 - 占据主要空间 -->
    <div class="table-container">
      <ReportButtonTable
        :columns="columns"
        :data="filteredTableData"
        :total="filteredTableData.length"
        :current-page="currentPage"
        :page-size="pageSize"
        :show-selection="false" 
        :show-operations="true"
        :loading="loading"
        @view="handleView"
        @delete="handleDelete"
        @page-change="handlePageChange"
      />
    </div>

    <!-- 详情/编辑弹框 -->
    <el-dialog
      v-model="detailDialogVisible"
      :title="isEditing ? '编辑属性' : '属性详情'"
      width="600px"
      :before-close="handleCloseDetailDialog"
    >
      <el-form
        ref="detailFormRef"
        :model="detailForm"
        :rules="formRules"
        label-width="80px"
      >
        <el-form-item label="属性名称" prop="name">
          <el-input
            v-model="detailForm.name"
            placeholder="请输入属性名称"
            :disabled="!isEditing"
          />
        </el-form-item>

        <el-form-item label="属性排序" prop="sort">
          <el-input
            v-model="detailForm.sort"
            placeholder="请输入排序数字"
            type="number"
            :disabled="!isEditing"
          />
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

        <!-- 属性内容管理区域 -->
        <el-form-item label="属性内容" v-if="isEditing">
          <div class="property-content-management">
            <div class="content-input-section">
              <el-input
                v-model="newPropertyContent"
                placeholder="请输入属性内容"
                style="width: calc(100% - 80px); margin-right: 10px;"
              />
              <el-button 
                type="primary" 
                @click="handleAddPropertyContent"
                :disabled="!newPropertyContent"
              >
                添加
              </el-button>
            </div>
            
            <!-- 属性内容表格 -->
            <div class="content-table-section">
              <el-table
                :data="detailForm.propertyContents"
                style="width: 100%; margin-top: 10px;"
                border
                size="small"
              >
                <el-table-column
                  prop="content"
                  label="属性内容"
                  min-width="200"
                />
                <el-table-column
                  label="操作"
                  width="80"
                  align="center"
                >
                  <template #default="scope">
                    <el-button
                      type="danger"
                      link
                      size="small"
                      @click="handleDeletePropertyContent(scope.$index)"
                    >
                      删除
                    </el-button>
                  </template>
                </el-table-column>
              </el-table>
            </div>
          </div>
        </el-form-item>

        <!-- 只读模式下显示属性内容 -->
        <el-form-item label="属性内容" v-else>
          <div class="property-content-readonly">
            <el-tag
              v-for="(content, index) in detailForm.propertyContents"
              :key="index"
              style="margin: 2px 4px;"
            >
              {{ content.content }}
            </el-tag>
            <div v-if="!detailForm.propertyContents || detailForm.propertyContents.length === 0" class="empty-tips">
              暂无属性内容
            </div>
          </div>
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
      title="新增属性"
      width="600px"
      :before-close="handleCloseAddDialog"
    >
      <el-form
        ref="addFormRef"
        :model="addForm"
        :rules="formRules"
        label-width="80px"
      >
        <el-form-item label="属性名称" prop="name">
          <el-input
            v-model="addForm.name"
            placeholder="请输入属性名称"
          />
        </el-form-item>

        <el-form-item label="属性排序" prop="sort">
          <el-input
            v-model="addForm.sort"
            placeholder="请输入排序数字"
            type="number"
          />
        </el-form-item>

        <el-form-item label="备注信息">
          <el-input
            v-model="addForm.information"
            type="textarea"
            :rows="3"
            placeholder="请输入备注信息"
          />
        </el-form-item>

        <!-- 属性内容管理区域 -->
        <el-form-item label="属性内容">
          <div class="property-content-management">
            <div class="content-input-section">
              <el-input
                v-model="newPropertyContentForAdd"
                placeholder="请输入属性内容"
                style="width: calc(100% - 80px); margin-right: 10px;"
              />
              <el-button 
                type="primary" 
                @click="handleAddPropertyContentForAdd"
                :disabled="!newPropertyContentForAdd"
              >
                添加
              </el-button>
            </div>
            
            <!-- 属性内容表格 -->
            <div class="content-table-section">
              <el-table
                :data="addForm.propertyContents"
                style="width: 100%; margin-top: 10px;"
                border
                size="small"
              >
                <el-table-column
                  prop="content"
                  label="属性内容"
                  min-width="200"
                />
                <el-table-column
                  label="操作"
                  width="80"
                  align="center"
                >
                  <template #default="scope">
                    <el-button
                      type="danger"
                      link
                      size="small"
                      @click="handleDeletePropertyContentForAdd(scope.$index)"
                    >
                      删除
                    </el-button>
                  </template>
                </el-table-column>
              </el-table>
            </div>
          </div>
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
  </div>
</template>

<script setup lang="ts">
import { reactive, ref, computed, nextTick } from 'vue'
import { ElMessage, ElMessageBox, type FormInstance, type FormRules } from 'element-plus'
import { MoreFilled, Plus, Refresh, Search } from '@element-plus/icons-vue'
import InputList from '@/components/inputList/InputList.vue'
import ReportButtonTable from '@/components/report/reportButtonTable.vue'

const formsearch = ref(false);
const Openformsearch = () => {
  formsearch.value = true;
};

// 搜索弹框显示状态
const searchPopoverVisible = ref(false)

// 搜索表单数据
const searchForm = reactive({
  name: '',
  information: ''
})

// 弹框相关状态
const detailDialogVisible = ref(false)
const addDialogVisible = ref(false)
const isEditing = ref(false)
const saveLoading = ref(false)

// 属性内容输入框
const newPropertyContent = ref('')
const newPropertyContentForAdd = ref('')

// 表单引用
const detailFormRef = ref<FormInstance>()
const addFormRef = ref<FormInstance>()

// 当前操作的行数据
const currentRow = ref<any>(null)

// 详情表单数据
const detailForm = reactive({
  name: '',
  sort: '',
  information: '',
  propertyContents: [] as Array<{ content: string }>
})

// 新增表单数据
const addForm = reactive({
  name: '',
  sort: '',
  information: '',
  propertyContents: [] as Array<{ content: string }>
})

// 表单验证规则
const formRules: FormRules = {
  name: [
    { required: true, message: '请输入属性名称', trigger: 'blur' }
  ],
  sort: [
    { required: true, message: '请输入属性排序', trigger: 'blur' },
    { pattern: /^[1-9]\d*$/, message: '排序必须为正整数', trigger: 'blur' }
  ]
}

// 原始数据
const originalTableData = ref([
  {
    id: 1,
    name: '颜色',
    sort: '1',
    information: '商品颜色属性',
    propertyContents: [
      { content: '红色' },
      { content: '蓝色' },
      { content: '绿色' }
    ]
  },
  {
    id: 2,
    name: '尺寸',
    sort: '2',
    information: '商品尺寸属性',
    propertyContents: [
      { content: 'S' },
      { content: 'M' },
      { content: 'L' },
      { content: 'XL' }
    ]
  },
  {
    id: 3,
    name: '材质',
    sort: '3',
    information: '商品材质属性',
    propertyContents: [
      { content: '棉' },
      { content: '涤纶' },
      { content: '丝绸' }
    ]
  },
  {
    id: 4,
    name: '品牌',
    sort: '4',
    information: '商品品牌属性',
    propertyContents: [
      { content: '耐克' },
      { content: '阿迪达斯' },
      { content: '李宁' }
    ]
  },
  {
    id: 5,
    name: '季节',
    sort: '5',
    information: '适用季节属性',
    propertyContents: [
      { content: '春季' },
      { content: '夏季' },
      { content: '秋季' },
      { content: '冬季' }
    ]
  }
])

// 过滤后的表格数据
const filteredTableData = computed(() => {
  let result = [...originalTableData.value]
  
  // 根据属性名称过滤
  if (searchForm.name) {
    result = result.filter(item => 
      item.name.includes(searchForm.name)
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

// 事件处理函数
const handleAdd = () => {
  // 重置新增表单
  Object.assign(addForm, {
    name: '',
    sort: '',
    information: '',
    propertyContents: []
  })
  
  // 重置属性内容输入框
  newPropertyContentForAdd.value = ''
  
  // 清除表单验证
  nextTick(() => {
    addFormRef.value?.clearValidate()
  })
  
  addDialogVisible.value = true
}

const handleRefresh = () => {
  ElMessage.info('执行刷新操作')
  // 重置搜索条件
  handleResetSearch()
}

// 搜索处理
const handleSearch = () => {
  searchPopoverVisible.value = false
  ElMessage.success('搜索完成')
}

// 重置搜索
const handleResetSearch = () => {
  searchForm.name = ''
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
  
  // 填充表单数据
  Object.assign(detailForm, {
    name: row.name,
    sort: row.sort,
    information: row.information,
    propertyContents: [...row.propertyContents]
  })
  
  // 重置属性内容输入框
  newPropertyContent.value = ''
  
  detailDialogVisible.value = true
}

// 编辑详情
const handleEditDetail = () => {
  isEditing.value = true
}

// 添加属性内容（详情弹窗）
const handleAddPropertyContent = () => {
  if (newPropertyContent.value.trim()) {
    detailForm.propertyContents.push({
      content: newPropertyContent.value.trim()
    })
    newPropertyContent.value = ''
  }
}

// 删除属性内容（详情弹窗）
const handleDeletePropertyContent = (index: number) => {
  detailForm.propertyContents.splice(index, 1)
}

// 添加属性内容（新增弹窗）
const handleAddPropertyContentForAdd = () => {
  if (newPropertyContentForAdd.value.trim()) {
    addForm.propertyContents.push({
      content: newPropertyContentForAdd.value.trim()
    })
    newPropertyContentForAdd.value = ''
  }
}

// 删除属性内容（新增弹窗）
const handleDeletePropertyContentForAdd = (index: number) => {
  addForm.propertyContents.splice(index, 1)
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
          name: detailForm.name,
          sort: detailForm.sort,
          information: detailForm.information,
          propertyContents: [...detailForm.propertyContents]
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
      sort: addForm.sort,
      information: addForm.information,
      propertyContents: [...addForm.propertyContents]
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

// 关闭详情弹框
const handleCloseDetailDialog = () => {
  detailDialogVisible.value = false
  isEditing.value = false
  currentRow.value = null
  newPropertyContent.value = ''
}

// 关闭新增弹框
const handleCloseAddDialog = () => {
  addDialogVisible.value = false
  newPropertyContentForAdd.value = ''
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
    label: '属性名称', 
    width: '120', 
    align: 'center',
  },
  { 
    prop: 'sort', 
    label: '属性排序', 
    width: '100',
    sortable: true 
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

// 删除数据函数 - 直接删除，不在页面层添加确认对话框
const handleDelete = (rows: any[]) => {
  if (rows.length === 0) {
    ElMessage.warning('请选择要删除的数据')
    return
  }

  // 直接执行删除操作，不添加确认对话框
  // 因为 ReportButtonTable 组件内部已经有确认对话框了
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
}

const handlePageChange = (page: number, size: number) => {
  currentPage.value = page
  pageSize.value = size
}
</script>

<style scoped>
.sys.area {
  position: relative;
  padding: 16px;
  height: calc(100vh - 32px); /* 减去padding */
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

.search-btn,
.action-btn {
  display: flex;
  align-items: center;
  gap: 4px;
}

.more-actions .el-button {
  justify-content: flex-start;
  padding: 8px 16px;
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
  min-width: 60px;
}

/* 属性内容管理样式 */
.property-content-management {
  width: 100%;
}

.content-input-section {
  display: flex;
  align-items: center;
  margin-bottom: 10px;
}

.content-table-section {
  border: 1px solid #e4e7ed;
  border-radius: 4px;
}

.property-content-readonly {
  min-height: 40px;
  padding: 8px;
  border: 1px solid #e4e7ed;
  border-radius: 4px;
  background-color: #fafafa;
}

.empty-tips {
  color: #909399;
  font-size: 14px;
  text-align: center;
  padding: 10px;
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
  min-height: 0; /* 重要：防止flex item溢出 */
  background: white;
  border-radius: 6px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  overflow: hidden;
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
  
  .search-popover {
    width: 280px !important;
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