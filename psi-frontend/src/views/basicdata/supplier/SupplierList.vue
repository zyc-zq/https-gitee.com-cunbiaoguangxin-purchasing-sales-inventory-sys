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
                <el-cascader
                  v-model="searchForm.orgName"
                  :options="organizationOptions"
                  placeholder="请选择所属组织"
                  clearable
                  size="large"
                  class="form-select"
                  :props="{ expandTrigger: 'hover', multiple: false }"
                  @change="handleOrgNameChange"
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

    <!-- 主内容区域：表格 -->
    <div class="main-content">
      <!-- 数据表格 -->
      <div class="table-section">
        <!-- 表格容器 -->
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

  <!-- 供应商编辑对话框 -->
  <el-dialog
    v-model="dialogVisible"
    :title="dialogType === 'add' ? '新增供应商' : '供应商详情'"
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
              <el-input v-model="supplierForm.name" placeholder="请输入供应商名称" :disabled="dialogType === 'view'" />
            </div>
            <div class="form-item">
              <label class="required">供应商编号</label>
              <el-input v-model="supplierForm.code" placeholder="请输入供应商编号" :disabled="dialogType === 'view'" />
            </div>
          </div>
          <div class="form-grid">
            <div class="form-item">
              <label class="required">所属组织</label>
              <el-cascader
                v-model="supplierForm.orgName"
                :options="organizationOptions"
                placeholder="请选择所属组织"
                clearable
                :props="{ expandTrigger: 'hover', multiple: false }"
                :disabled="dialogType === 'view'"
              />
            </div>
            <div class="form-item">
              <label class="required">所属用户</label>
              <el-select 
                v-model="supplierForm.belongUser" 
                placeholder="请选择所属用户"
                filterable
                remote
                :remote-method="handleUserRemoteSearch"
                @visible-change="handleUserVisibleChange"
                ref="userSelectRef"
                class="user-select"
                popper-class="user-select-popper"
                :disabled="dialogType === 'view'"
              >
                <template #default>
                  <div class="search-tip">
                    🔍 F1 输入内容回车搜索
                  </div>
                  <div v-for="user in filteredUserList" :key="user" class="user-select-item">
                    <el-option :label="user" :value="user" />
                  </div>
                  <div class="pagination-container">
                    <el-button 
                      size="small" 
                      :disabled="userPageData.currentPage === 1"
                      @click="handleUserPageChange(-1)"
                    >
                      <i>←</i>
                    </el-button>
                    <span class="pagination-info">共{{ userPageData.total }}条</span>
                    <el-button 
                      size="small" 
                      :disabled="userPageData.currentPage >= userPageData.totalPages"
                      @click="handleUserPageChange(1)"
                    >
                      <i>→</i>
                    </el-button>
                  </div>
                </template>
              </el-select>
            </div>
          </div>
          <div class="form-grid">
            <div class="form-item">
              <label>供应商类别</label>
              <el-select v-model="supplierForm.category" placeholder="请选择供应商类别" :disabled="dialogType === 'view'">
                <el-option label="常规类别" value="常规类别" />
                <el-option label="特殊类别" value="特殊类别" />
              </el-select>
            </div>
            <div class="form-item">
              <label>应付款余额</label>
              <el-input v-model.number="supplierForm.应付余额" placeholder="0" type="number" :disabled="dialogType === 'view'" />
            </div>
          </div>
          <div class="form-grid">
            <div class="form-item">
              <label>开户银行</label>
              <el-input v-model="supplierForm.bank" placeholder="请输入开户银行" :disabled="dialogType === 'view'" />
            </div>
            <div class="form-item">
              <label>银行账号</label>
              <el-input v-model="supplierForm.account" placeholder="请输入银行账号" :disabled="dialogType === 'view'" />
            </div>
          </div>
          <div class="form-grid">
            <div class="form-item">
              <label>纳税号码</label>
              <el-input v-model="supplierForm.taxNo" placeholder="请输入纳税人识别号" :disabled="dialogType === 'view'" />
            </div>
            <div class="form-item">
              <label>备注信息</label>
              <el-input v-model="supplierForm.remark" placeholder="请输入备注信息" :disabled="dialogType === 'view'" />
            </div>
          </div>
        </div>
      </el-tab-pane>

      <!-- 联系资料标签页 -->
      <el-tab-pane label="联系资料" name="contact">
        <div class="form-content">
          <div class="contact-section">
            <div class="section-header">
              <span>联系人信息</span>
            </div>
            <div class="contact-table-container">
              <NormalTable
                :tabdata="{ rows: contactList, total: contactList.length, pageIndex: 1, pageSize: 10 }"
                :tabdatacolumns="contactTableColumns"
                :taboperbtns="contactTableOperBtns"
                :istabmultiple="false"
                @taboper-click="handleContactTableOperClick"
                :tabattr="{
                  'header-cell-style': {
                    textAlign: 'center',
                    backgroundColor: '#f5f7fa',
                    fontWeight: 600
                  },
                  'cell-style': {
                    textAlign: 'center',
                    padding: '12px 0'
                  }
                }"
              >
                <template #header>
                  <el-button v-if="dialogType !== 'view'" size="small" type="primary" icon="Plus" @click="handleAddContact">
                    新增
                  </el-button>
                </template>
              </NormalTable>
              <div v-if="contactList.length === 0" class="no-data">暂无数据</div>
            </div>
          </div>
        </div>
      </el-tab-pane>
    </el-tabs>

    <template #footer>
      <div style="display: flex; justify-content: flex-end; gap: 10px">
        <el-button @click="handleDialogClose">取消</el-button>
          <el-button v-if="dialogType !== 'view'" type="primary" @click="handleSave">保存</el-button>
      </div>
    </template>
  </el-dialog>

  <!-- 联系资料编辑对话框 -->
  <el-dialog
    v-model="contactDialogVisible"
    title="联系资料"
    width="600px"
    @close="handleContactDialogClose"
  >
    <div class="contact-form-content">
      <!-- 主联系人开关 -->
      <div style="margin-bottom: 20px">
        <el-switch
          v-model="contactForm.isMain"
          active-text="主联系人"
          @change="handleMainContactChange"
        />
      </div>

      <!-- 垂直排列的表单项 -->
      <div class="form-item">
        <label class="required">联系人员</label>
        <el-input v-model="contactForm.name" placeholder="请输入联系人员" />
      </div>

      <div class="form-item">
        <label class="required">联系号码</label>
        <el-input v-model="contactForm.phone" placeholder="请输入联系号码" />
      </div>

      <div class="form-item">
        <label>联系地址</label>
        <el-input v-model="contactForm.address" placeholder="请输入联系地址" />
      </div>

      <div class="form-item">
        <label>备注信息</label>
        <el-input v-model="contactForm.remark" placeholder="请输入备注信息" />
      </div>
    </div>

    <template #footer>
      <div style="display: flex; justify-content: flex-end; gap: 10px">
        <el-button @click="handleContactDialogClose">取消</el-button>
        <el-button type="primary" @click="handleSaveContact">保存</el-button>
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
            <el-button type="primary" @click="handleUploadTemplate">上传模板</el-button>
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
import '../styles/common-styles.css'
import { ref, reactive, computed, onMounted, onUnmounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import type { CascaderValue } from 'element-plus'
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
interface Supplier {
  id: string
  name: string
  code: string
  category: string
 应付余额?: number
  orgName: string | string[]
  belongUser: string
  bank?: string
  account?: string
  taxNo?: string
  remark?: string
}

interface SupplierContact {
  id: string
  name: string
  phone: string
  address: string
  remark?: string
  isMain: boolean
}

// 响应式数据
const dropdownVisible = ref(false)
const supplierList = ref<Supplier[]>([
  {
    id: '1',
    name: '测试供应商有限公司',
    code: 'S001',
    category: '常规类别',
    应付余额: 10000.00,
    orgName: '默认组织',
    belongUser: '管理员',
    remark: '测试供应商'
  },
  {
    id: '2',
    name: '示例公司',
    code: 'S002',
    category: '特殊类别',
    应付余额: 5000.50,
    orgName: '默认组织',
    belongUser: '管理员',
    remark: '示例数据'
  }
])

const dialogVisible = ref(false)
const batchDialogVisible = ref(false)
const activeTab = ref('basic')
const batchActiveTab = ref('import')
const dialogType = ref<'add' | 'edit' | 'view'>('add')
const currentSupplierId = ref('')
const selectedSuppliers = ref<Supplier[]>([])

// 用户列表数据
const userList = ref<string[]>([
  '管理员',
  '操作员',
  '张三',
  '李四',
  '王五',
  '赵六',
  '钱七',
  '孙八',
  '周九',
  '吴十',
  '郑十一',
  '王十二',
  '李十三',
  '赵十四',
  '钱十五'
])

// 用户分页数据
const userPageData = reactive({
  currentPage: 1,
  pageSize: 6,
  total: 0,
  totalPages: 0
})

// 用户搜索关键词
const userSearchQuery = ref('')

// 用户选择框引用
const userSelectRef = ref<InstanceType<typeof import('element-plus')['ElSelect']>>()

// 分页数据
const tablePageData = ref<PageDTO<Supplier>>(createPageDTO())

// 表格列配置
const tabdatacolumns: MyTableColumn[] = [
  { prop: 'name', label: '供应商名称', width: 180 },
  { prop: 'code', label: '供应商编号', width: 120 },
  { prop: 'category', label: '供应商类别', width: 100 },
  { prop: '应付余额', label: '应付款余额', width: 120 },
  { 
    prop: 'orgName', 
    label: '所属组织', 
    width: 150,
    formatter: (row: Supplier): string => {
      if (Array.isArray(row.orgName) && row.orgName.length > 0) {
        return row.orgName[row.orgName.length - 1]
      }
      return (typeof row.orgName === 'string' ? row.orgName : '') || ''
    }
  },
  { prop: 'belongUser', label: '所属用户', width: 120 },
  { prop: 'remark', label: '备注信息' },
  { prop: 'operate', label: '相关操作', width: 150, fixed: 'right' }
]

// 表格操作按钮配置
const taboperbtns = computed<MyTableOperationsBtn[]>(() => {
  // 如果有数据，显示详情和删除按钮；如果没有数据，则不显示操作按钮
  if (supplierList.value.length > 0) {
    return [
      {
        text: '详情',
        attr: { 
          size: 'small',
          type: 'primary' as const,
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
          type: 'danger' as const,
          style: {
            backgroundColor: 'white',
            color: '#f56c6c',
            borderColor: '#dcdfe6'
          }
        },
        evtname: 'delete'
      }
    ]
  }
  return []
})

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
const searchForm = reactive<{
  name: string
  code: string
  category: string
  belongUser: string
  remark: string
  orgName: string[]
}>({
  name: '',
  code: '',
  category: '',
  belongUser: '',
  remark: '',
  orgName: []
})

// 处理组织选择变化（用于搜索表单）
const handleOrgNameChange = (value: CascaderValue | null | undefined) => {
  searchForm.orgName = Array.isArray(value) ? value as string[] : []
}

// 用户下拉框可见性变化处理
const handleUserVisibleChange = (visible: boolean) => {
  if (visible) {
    // 重置搜索和分页状态
    userSearchQuery.value = ''
    userPageData.currentPage = 1
    
    // 添加键盘事件监听
    setTimeout(() => {
      const input = document.querySelector('.user-select .el-input__inner')
      if (input) {
        input.addEventListener('keydown', handleUserInputKeydown as EventListener)
      }
    }, 0)
  } else {
    // 移除键盘事件监听
    const input = document.querySelector('.user-select .el-input__inner')
    if (input) {
      input.removeEventListener('keydown', handleUserInputKeydown as EventListener)
    }
  }
}

// 用户输入框键盘事件处理
const handleUserInputKeydown = (event: KeyboardEvent) => {
  if (event.key === 'Enter') {
    handleUserRemoteSearch((event.target as HTMLInputElement).value)
  }
}

// 用户远程搜索处理
const handleUserRemoteSearch = (query: string) => {
  // 模拟远程搜索延迟
  setTimeout(() => {
    userSearchQuery.value = query
    userPageData.currentPage = 1
  }, 300)
}

// 用户分页变化处理
const handleUserPageChange = (direction: number) => {
  userPageData.currentPage += direction
  // 滚动到顶部
  setTimeout(() => {
    const popper = document.querySelector('.user-select-popper .el-select-dropdown__wrap')
    if (popper) {
      popper.scrollTop = 0
    }
  }, 0)
}

// 供应商表单
const supplierForm = reactive<Partial<Supplier>>({
  name: '',
  code: '',
  orgName: ['默认组织'],
  belongUser: '管理员',
  category: '常规类别',
  应付余额: 0,
  bank: '',
  account: '',
  taxNo: '',
  remark: ''
})

// 联系人列表
const contactList = ref<SupplierContact[]>([
  {
    id: Date.now().toString(),
    name: '',
    phone: '',
    address: '',
    remark: '',
    isMain: true
  }
])

// 联系资料编辑弹窗相关
const contactDialogVisible = ref(false)
const contactDialogType = ref<'add' | 'edit'>('add')
const currentContactIndex = ref(-1)
const contactForm = reactive<Partial<SupplierContact>>({
  name: '',
  phone: '',
  address: '',
  remark: '',
  isMain: false
})

// 联系人表格列配置
const contactTableColumns = ref<MyTableColumn[]>([
  { prop: 'name', label: '联系人员', width: 150 },
  { prop: 'phone', label: '联系号码', width: 150 },
  { prop: 'address', label: '联系地址', width: 200 },
  { prop: 'remark', label: '备注信息', width: 200 },
  {
    prop: 'operate',
    label: '相关操作',
    width: 180,
    fixed: 'right'
  }
])

// 联系人表格操作按钮
const contactTableOperBtns = computed<MyTableOperationsBtn[]>(() => {
  // 检查是否有有效的联系人数据且不是只读模式
  const hasValidContacts = contactList.value.length > 0 && 
    contactList.value.some(contact => contact.name || contact.phone || contact.address);
    
  if (hasValidContacts && dialogType.value !== 'view') {
    return [
      {
        text: '详情',
        attr: {
          size: 'small',
          type: 'primary' as const,
          style: {
            backgroundColor: 'white',
            color: '#409eff',
            borderColor: '#dcdfe6',
            marginRight: '4px'
          }
        },
        evtname: 'detail'
      },
      {
        text: '删除',
        attr: {
          size: 'small',
          type: 'danger' as const,
          style: {
            backgroundColor: 'white',
            color: '#f56c6c',
            borderColor: '#dcdfe6'
          }
        },
        evtname: 'delete'
      }
    ]
  }
  return []
})

// 计算属性
const filteredSuppliers = computed(() => {
  return supplierList.value.filter((supplier) => {
    const nameMatch =
      !searchForm.name || supplier.name.toLowerCase().includes(searchForm.name.toLowerCase())
    const codeMatch =
      !searchForm.code || supplier.code.toLowerCase().includes(searchForm.code.toLowerCase())
    const categoryMatch = !searchForm.category || supplier.category === searchForm.category
    const belongUserMatch =
      !searchForm.belongUser || supplier.belongUser.includes(searchForm.belongUser)
    const remarkMatch =
      !searchForm.remark || (supplier.remark && supplier.remark.includes(searchForm.remark))
    
    // 处理组织过滤
    const orgNameMatch = !searchForm.orgName || searchForm.orgName.length === 0 || 
      (Array.isArray(searchForm.orgName) && searchForm.orgName.length > 0 && 
       (Array.isArray(supplier.orgName) && supplier.orgName.some(item => searchForm.orgName!.includes(item)) || 
        supplier.orgName === searchForm.orgName[searchForm.orgName.length - 1]))

    return (
      nameMatch &&
      codeMatch &&
      categoryMatch &&
      belongUserMatch &&
      remarkMatch &&
      orgNameMatch
    )
  })
})

// 计算属性 - 过滤后的用户列表
const filteredUserList = computed(() => {
  const filtered = userSearchQuery.value
    ? userList.value.filter(user => 
        user.toLowerCase().includes(userSearchQuery.value.toLowerCase())
      )
    : userList.value
  
  // 更新总数和总页数
  userPageData.total = filtered.length
  userPageData.totalPages = Math.ceil(filtered.length / userPageData.pageSize)
  
  // 确保当前页不超过总页数
  if (userPageData.currentPage > userPageData.totalPages && userPageData.totalPages > 0) {
    userPageData.currentPage = userPageData.totalPages
  }
  
  // 返回当前页的数据
  const startIndex = (userPageData.currentPage - 1) * userPageData.pageSize
  const endIndex = startIndex + userPageData.pageSize
  return filtered.slice(startIndex, endIndex)
})

// 更新表格数据
const updateTableData = () => {
  const filtered = filteredSuppliers.value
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
    category: '',
    belongUser: '',
    remark: '',
    orgName: []
  })
  tablePageData.value.pageIndex = 1
  updateTableData()
}

// 处理选中项变化
const handleSelectionChange = (val: Supplier[]) => {
  selectedSuppliers.value = val
}

// 分页处理函数
const handlePageChange = (data: PageDTO<Supplier>) => {
  tablePageData.value = data
  updateTableData()
}

// 表格操作处理函数
const handleTableOperClick = (index: number, row: Supplier, evtname: string) => {
  if (evtname === 'view') {
    handleView(row)
  } else if (evtname === 'delete') {
    handleDelete(row)
  }
}

function handleAdd() {
  dialogType.value = 'add'
  currentSupplierId.value = ''
  Object.assign(supplierForm, {
    name: '',
    code: '',
    orgName: ['默认组织'],
    belongUser: '管理员',
    category: '常规类别',
    应付余额: 0,
    bank: '',
    account: '',
    taxNo: '',
    remark: ''
  })
  contactList.value = [
    {
      id: Date.now().toString(),
      name: '',
      phone: '',
      address: '',
      remark: '',
      isMain: true
    }
  ]
  activeTab.value = 'basic'
  dialogVisible.value = true
}

function handleView(row: Supplier) {
  dialogType.value = 'view'
  currentSupplierId.value = row.id
  // 确保orgName是数组格式
  const orgNameValue = Array.isArray(row.orgName) ? row.orgName : [row.orgName]
  Object.assign(supplierForm, {
    name: row.name,
    code: row.code,
    orgName: orgNameValue,
    belongUser: row.belongUser,
    category: row.category,
    应付余额: row.应付余额 || 0,
    bank: row.bank || '',
    account: row.account || '',
    taxNo: row.taxNo || '',
    remark: row.remark || ''
  })
  // 模拟联系人数据
  contactList.value = [
    {
      id: Date.now().toString(),
      name: '',
      phone: '',
      address: '',
      remark: '',
      isMain: true
    }
  ]
  activeTab.value = 'basic'
  dialogVisible.value = true
}

function handleDelete(row: Supplier) {
  ElMessageBox.confirm(`确定要删除供应商「${row.name}」吗？`, '删除确认', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  })
    .then(() => {
      supplierList.value = supplierList.value.filter((supplier) => supplier.id !== row.id)
      ElMessage.success('删除成功')
      updateTableData()
    })
    .catch(() => {
      // 取消删除
    })
}

// 处理联系人表格操作点击
const handleContactTableOperClick = (index: number, row: SupplierContact, evtname: string) => {
  if (evtname === 'detail') {
    handleEditContact(row, index)
  } else if (evtname === 'delete') {
    handleDeleteContact(index)
  }
}

function handleAddContact() {
  contactDialogType.value = 'add'
  currentContactIndex.value = -1
  // 重置表单
  Object.assign(contactForm, {
    name: '',
    phone: '',
    address: '',
    remark: '',
    isMain: false
  })
  contactDialogVisible.value = true
}

function handleEditContact(contact: SupplierContact, index: number) {
  contactDialogType.value = 'edit'
  currentContactIndex.value = index
  // 填充表单数据
  Object.assign(contactForm, contact)
  contactDialogVisible.value = true
}

function handleDeleteContact(index: number) {
  if (contactList.value.length <= 1) {
    ElMessage.warning('至少保留一个联系人')
    return
  }
  ElMessageBox.confirm('确定要删除该联系人吗？', '删除确认', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  })
    .then(() => {
      contactList.value.splice(index, 1)
      ElMessage.success('删除成功')
    })
    .catch(() => {
      ElMessage.info('已取消删除')
    })
}

// 处理主联系人状态变化
const handleMainContactChange = () => {
  if (contactForm.isMain) {
    // 如果当前联系人设为主联系人，将其他联系人设为非主联系人
    contactList.value.forEach((contact) => {
      contact.isMain = false
    })
  }
}

// 处理保存联系人
const handleSaveContact = () => {
  // 验证必填项
  if (!contactForm.name || !contactForm.phone) {
    ElMessage.error('请填写必填项（联系人员和联系号码）')
    return
  }

  if (contactDialogType.value === 'add') {
    // 添加新联系人
    const newContact: SupplierContact = {
      id: Date.now().toString(),
      name: contactForm.name!,
      phone: contactForm.phone!,
      address: contactForm.address || '',
      remark: contactForm.remark,
      isMain: contactForm.isMain ?? false
    }

    // 如果新联系人设为主联系人，将其他联系人设为非主联系人
    if (newContact.isMain) {
      contactList.value.forEach((contact) => {
        contact.isMain = false
      })
    }

    contactList.value.push(newContact)
    ElMessage.success('添加成功')
  } else {
    // 编辑现有联系人
    if (currentContactIndex.value !== -1) {
      const updatedContact: SupplierContact = {
        ...contactList.value[currentContactIndex.value],
        name: contactForm.name!,
        phone: contactForm.phone!,
        address: contactForm.address || '',
        remark: contactForm.remark,
        isMain: contactForm.isMain ?? false
      }

      // 如果更新后的联系人设为主联系人，将其他联系人设为非主联系人
      if (updatedContact.isMain) {
        contactList.value.forEach((contact, index) => {
          if (index !== currentContactIndex.value) {
            contact.isMain = false
          }
        })
      }

      contactList.value[currentContactIndex.value] = updatedContact
      ElMessage.success('更新成功')
    }
  }

  contactDialogVisible.value = false
}

// 处理联系资料对话框关闭
const handleContactDialogClose = () => {
  contactDialogVisible.value = false
}

function handleSave() {
  if (
    !supplierForm.name ||
    !supplierForm.code ||
    !supplierForm.orgName ||
    !supplierForm.belongUser
  ) {
    ElMessage.error('请填写必填项')
    return
  }

  if (dialogType.value === 'add') {
    const newSupplier: Supplier = {
      id: Date.now().toString(),
      name: supplierForm.name!,
      code: supplierForm.code!,
      category: supplierForm.category || '常规类别',
      应付余额: supplierForm.应付余额 || 0,
      orgName: supplierForm.orgName!,
      belongUser: supplierForm.belongUser!,
      bank: supplierForm.bank,
      account: supplierForm.account,
      taxNo: supplierForm.taxNo,
      remark: supplierForm.remark
    }
    supplierList.value.unshift(newSupplier)
    ElMessage.success('新增成功')
  }
  // 移除编辑功能，只保留新增功能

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

// 批量操作相关函数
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
      // 模拟上传过程
      setTimeout(() => {
        ElMessage.success('文件上传成功')
      }, 1000)
    }
  }
  fileInput.click()
}

function handleExportData() {
  if (selectedSuppliers.value.length === 0) {
    ElMessage.warning('请先选择要导出的供应商')
    return
  }
  ElMessage.success(`正在导出${selectedSuppliers.value.length}条数据...`)
  setTimeout(() => {
    ElMessage.success('数据导出成功')
  }, 1000)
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
  margin: 16px 0;
}

/* 主内容区域样式 */
.main-content {
  display: flex;
  gap: 16px;
}

.table-section {
  flex: 1;
  display: flex;
  flex-direction: column;
}

/* 表格容器样式 */
.table-container {
  flex: 1;
  overflow-x: auto;
  margin-bottom: 16px;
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

.form-item label {
  font-size: 14px;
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
  gap: 8px;
}

.rate-unit {
  color: #606266;
  font-size: 14px;
}

/* 联系人部分样式 */
.contact-section {
  margin-top: 10px;
}

/* 用户选择框样式 */
.user-select {
  width: 100%;
}

.user-select-item {
  padding: 5px 0;
}

.search-tip {
  padding: 10px;
  text-align: center;
  color: #909399;
  font-size: 14px;
  border-bottom: 1px solid #ebeef5;
}

.pagination-container {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 10px;
  padding: 10px;
  border-top: 1px solid #ebeef5;
  margin-top: 5px;
}

.pagination-info {
  color: #606266;
  font-size: 14px;
}

.user-select-popper .el-select-dropdown__wrap {
  max-height: 250px;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
  padding-bottom: 8px;
  border-bottom: 1px solid #ebeef5;
}

.contact-table-container {
  border: 1px solid #ebeef5;
  border-radius: 4px;
  overflow: hidden;
}

.no-data {
  text-align: center;
  padding: 40px;
  color: #909399;
  font-size: 14px;
}

/* 联系资料表单样式 */
.contact-form-content {
  padding: 20px 0;
}

/* 批量操作对话框样式 */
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
  transform: rotate(180deg);
}

.export-text {
  font-size: 14px;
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

  .contact-grid {
    grid-template-columns: 1fr;
  }
}

/* 表格样式 */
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
</style>
