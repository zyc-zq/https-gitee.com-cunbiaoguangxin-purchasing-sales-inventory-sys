<template>
  <div class="sys area">
    <!-- 操作按钮区域 -->
    <div class="operation-bar">
      <div class="operation-left">
        <!-- 搜索按钮和弹框 -->
        <el-popover
          placement="bottom-start"
          :width="400"
          trigger="click"
          v-model:visible="searchPopoverVisible"
        >
          <template #reference>
            <el-button class="search-btn">
              <el-icon><Search /></el-icon>
              搜索
            </el-button>
          </template>
          <div class="search-popover">
            <div class="search-form">
              <!-- 筛选类型下拉框 -->
              <div class="form-item">
                <label class="form-label">筛选类型</label>
                <el-select
                  v-model="searchForm.filterType"
                  placeholder="请选择筛选类型"
                  clearable
                  style="width: 100%"
                  @change="handleFilterTypeChange"
                >
                  <el-option label="按商品" value="product" />
                  <el-option label="按供应商" value="supplier" />
                  <el-option label="按用户" value="user" />
                  <el-option label="按人员" value="person" />
                </el-select>
              </div>
              
              <!-- 动态筛选条件 -->
              <div class="form-item" v-if="searchForm.filterType === 'product'">
                <label class="form-label">商品名称</label>
                <el-input
                  v-model="searchForm.productName"
                  placeholder="请输入商品名称"
                  clearable
                />
              </div>
              
              <div class="form-item" v-if="searchForm.filterType === 'supplier'">
                <label class="form-label">供应商</label>
                <div class="supplier-select">
                  <el-input
                    v-model="searchForm.supplierName"
                    placeholder="请选择供应商"
                    readonly
                    style="width: 100%"
                  />
                  <el-button 
                    type="primary" 
                    @click="openSupplierDialog"
                    class="select-btn"
                  >
                    选择
                  </el-button>
                </div>
              </div>
              
              <div class="form-item" v-if="searchForm.filterType === 'user'">
                <label class="form-label">用户</label>
                <el-input
                  v-model="searchForm.userName"
                  placeholder="请输入用户名称"
                  clearable
                />
              </div>
              
              <div class="form-item" v-if="searchForm.filterType === 'person'">
                <label class="form-label">关联人员</label>
                <el-input
                  v-model="searchForm.personName"
                  placeholder="请输入关联人员"
                  clearable
                />
              </div>
              
              <!-- 仓库下拉框 -->
              <div class="form-item">
                <label class="form-label">仓库</label>
                <el-select
                  v-model="searchForm.warehouse"
                  placeholder="请选择仓库"
                  clearable
                  style="width: 100%"
                >
                  <el-option label="一号仓库" value="一号仓库" />
                  <el-option label="二号仓库" value="二号仓库" />
                </el-select>
              </div>
              
              <!-- 单据日期范围 -->
              <div class="form-item">
                <label class="form-label">单据日期</label>
                <div class="date-range">
                  <el-date-picker
                    v-model="searchForm.orderStartDate"
                    type="date"
                    placeholder="开始日期"
                    style="width: 48%"
                    value-format="YYYY-MM-DD"
                  />
                  <span class="date-separator">至</span>
                  <el-date-picker
                    v-model="searchForm.orderEndDate"
                    type="date"
                    placeholder="结束日期"
                    style="width: 48%"
                    value-format="YYYY-MM-DD"
                  />
                </div>
              </div>
              
              <!-- 搜索按钮 -->
              <div class="form-actions">
                <el-button type="primary" @click="handleSearch" class="search-action-btn">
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
        <el-button type="primary" @click="handleExport" class="action-btn">
          <el-icon><Download /></el-icon>
          导出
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
    <el-table
      :data="filteredTableData"
      style="width: 100%"
      v-loading="loading"
      border
      class="grid-table"
    >
       <!-- 关联人员列 -->
<el-table-column
  prop="personName"
  label="关联人员"
  width="120"
  align="center"
  v-if="showPersonColumn && !hideColumnsForProduct"
>
  <template #default="scope">
    {{ scope.row.personName }}
  </template>
</el-table-column>

<!-- 用户列 -->
<el-table-column
  prop="userName"
  label="用户"
  width="120"
  align="center"
  v-if="showUserColumn && !hideColumnsForProduct"
>
  <template #default="scope">
    {{ scope.row.userName }}
  </template>
</el-table-column>

<!-- 供应商列 -->
<el-table-column
  prop="supplierName"
  label="供应商"
  width="150"
  v-if="showSupplierColumn && !hideColumnsForProduct"
>
  <template #default="scope">
    {{ scope.row.supplierName }}
  </template>
</el-table-column>
        
        <!-- 商品名称 -->
        <el-table-column
          prop="productName"
          label="商品名称"
          width="150"
        >
          <template #default="scope">
            {{ scope.row.productName }}
          </template>
        </el-table-column>
        
        <!-- 辅助属性 -->
        <el-table-column
          prop="auxiliaryAttr"
          label="辅助属性"
          width="120"
        >
          <template #default="scope">
            {{ scope.row.auxiliaryAttr }}
          </template>
        </el-table-column>
        
        <!-- 仓库 -->
        <el-table-column
        prop="warehouse"
        label="仓库"
        width="100"
        align="center"
      >
        <template #default="scope">
          {{ scope.row.warehouse }}
        </template>
      </el-table-column>
        
        <!-- 单位 -->
        <el-table-column
          prop="unit"
          label="单位"
          width="80"
          align="center"
        >
          <template #default="scope">
            {{ scope.row.unit }}
          </template>
        </el-table-column>
        
        <!-- 采购单 -->
        <el-table-column label="采购单" align="center">
          <el-table-column
            prop="purchaseUnitPrice"
            label="单价"
            width="100"
            align="right"
          >
            <template #default="scope">
              {{ formatCurrency(scope.row.purchaseUnitPrice) }}
            </template>
          </el-table-column>
          
          <el-table-column
            prop="purchaseQuantity"
            label="数量"
            width="100"
            align="right"
          >
            <template #default="scope">
              {{ scope.row.purchaseQuantity }}
            </template>
          </el-table-column>
          
          <el-table-column
            prop="purchaseAmount"
            label="金额"
            width="120"
            align="right"
          >
            <template #default="scope">
              <span class="positive-amount">
                {{ formatCurrency(scope.row.purchaseAmount) }}
              </span>
            </template>
          </el-table-column>
        </el-table-column>
        
        <!-- 采购退货单 -->
        <el-table-column label="采购退货单" align="center">
          <el-table-column
            prop="returnUnitPrice"
            label="单价"
            width="100"
            align="right"
          >
            <template #default="scope">
              {{ formatCurrency(scope.row.returnUnitPrice) }}
            </template>
          </el-table-column>
          
          <el-table-column
            prop="returnQuantity"
            label="数量"
            width="100"
            align="right"
          >
            <template #default="scope">
              {{ scope.row.returnQuantity }}
            </template>
          </el-table-column>
          
          <el-table-column
            prop="returnAmount"
            label="金额"
            width="120"
            align="right"
          >
            <template #default="scope">
              <span class="negative-amount">
                {{ formatCurrency(scope.row.returnAmount) }}
              </span>
            </template>
          </el-table-column>
        </el-table-column>
        
        <!-- 汇总 -->
        <el-table-column label="汇总" align="center">
          <el-table-column
            prop="totalQuantity"
            label="数量"
            width="100"
            align="right"
          >
            <template #default="scope">
              {{ scope.row.totalQuantity }}
            </template>
          </el-table-column>
          
          <el-table-column
            prop="totalAmount"
            label="金额"
            width="120"
            align="right"
          >
            <template #default="scope">
              <span :class="getTotalAmountClass(scope.row)">
                {{ formatCurrency(scope.row.totalAmount) }}
              </span>
            </template>
          </el-table-column>
        </el-table-column>
      </el-table>
      
      <!-- 分页区域和金额统计 -->
      <div class="pagination-container">
        <div class="pagination-left">
          <el-pagination
            v-model:current-page="currentPage"
            v-model:page-size="pageSize"
            :page-sizes="[10, 20, 30, 50]"
            :total="total"
            layout="total, sizes, prev, pager, next, jumper"
            @size-change="handleSizeChange"
            @current-change="handleCurrentChange"
          />
        </div>
        <div class="amount-summary">
          <div class="amount-item">
            <span class="amount-label">采购总金额：</span>
            <span class="amount-value purchase-amount">{{ formatCurrency(purchaseTotalAmount) }}</span>
          </div>
          <div class="amount-item">
            <span class="amount-label">退货总金额：</span>
            <span class="amount-value return-amount">{{ formatCurrency(returnTotalAmount) }}</span>
          </div>
          <div class="amount-item">
            <span class="amount-label">汇总金额：</span>
            <span class="amount-value total-amount">{{ formatCurrency(totalAmount) }}</span>
          </div>
        </div>
      </div>
    </div>

    <!-- 供应商选择弹框 -->
    <el-dialog
      v-model="supplierDialogVisible"
      title="选择供应商"
      width="700px"
      :before-close="handleCloseSupplierDialog"
    >
      <div class="supplier-dialog-content">
        <!-- 供应商搜索 -->
        <div class="supplier-search">
          <el-input
            v-model="supplierSearchKeyword"
            placeholder="请输入供应商名称"
            style="width: 200px; margin-right: 10px"
          />
          <el-button type="primary" @click="handleSupplierSearch">搜索</el-button>
        </div>
        
        <!-- 供应商列表 -->
        <el-table
          :data="supplierList"
          highlight-current-row
          @current-change="handleSupplierSelect"
          style="width: 100%; margin-top: 15px"
          height="300"
        >
          <el-table-column prop="name" label="供应商名称" width="200" />
          <el-table-column prop="code" label="供应商编码" width="150" />
          <el-table-column prop="contact" label="联系人" width="120" />
          <el-table-column prop="phone" label="联系电话" />
        </el-table>
      </div>
      
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="handleCloseSupplierDialog">取消</el-button>
          <el-button type="primary" @click="handleConfirmSupplier">
            确定
          </el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref, computed, nextTick } from 'vue'
import { ElMessage, ElMessageBox, type FormInstance, type FormRules } from 'element-plus'
import { Search, Download, Refresh, CaretRight, CaretBottom } from '@element-plus/icons-vue'

// 搜索弹框显示状态
const searchPopoverVisible = ref(false)

// 搜索表单数据
const searchForm = reactive({
  filterType: '',
  supplierName: '',
  supplierId: '',
  productName: '',
  userName: '',
  personName: '',
  warehouse: '',
  orderStartDate: '',
  orderEndDate: ''
})

// 供应商选择弹框
const supplierDialogVisible = ref(false)
const supplierSearchKeyword = ref('')
const supplierList = ref([
  { id: 1, name: '上海供应商A', code: 'GYS001', contact: '张经理', phone: '13800138001' },
  { id: 2, name: '北京供应商B', code: 'GYS002', contact: '李经理', phone: '13800138002' },
  { id: 3, name: '广州供应商C', code: 'GYS003', contact: '王经理', phone: '13800138003' },
  { id: 4, name: '深圳供应商D', code: 'GYS004', contact: '赵经理', phone: '13800138004' },
  { id: 5, name: '杭州供应商E', code: 'GYS005', contact: '陈经理', phone: '13800138005' },
  { id: 6, name: '成都供应商F', code: 'GYS006', contact: '刘经理', phone: '13800138006' },
])
const selectedSupplier = ref<any>(null)

// 打开供应商选择弹框
const openSupplierDialog = () => {
  supplierDialogVisible.value = true
  supplierSearchKeyword.value = ''
  selectedSupplier.value = null
}

// 关闭供应商选择弹框
const handleCloseSupplierDialog = () => {
  supplierDialogVisible.value = false
}

// 供应商搜索
const handleSupplierSearch = () => {
  // 这里应该调用API搜索供应商
  ElMessage.info('执行供应商搜索')
}

// 供应商选择
const handleSupplierSelect = (currentRow: any) => {
  selectedSupplier.value = currentRow
}

// 确认选择供应商
const handleConfirmSupplier = () => {
  if (selectedSupplier.value) {
    searchForm.supplierName = selectedSupplier.value.name
    searchForm.supplierId = selectedSupplier.value.id
    supplierDialogVisible.value = false
  } else {
    ElMessage.warning('请选择一个供应商')
  }
}

// 筛选类型改变处理
const handleFilterTypeChange = (value: string) => {
  // 重置相关搜索条件
  searchForm.productName = ''
  searchForm.supplierName = ''
  searchForm.supplierId = ''
  searchForm.userName = ''
  searchForm.personName = ''
}

// 事件处理函数
const handleRefresh = () => {
  ElMessage.info('执行刷新操作')
  // 重置搜索条件
  handleResetSearch()
}

// 导出功能实现
const handleExport = () => {
  // 这里实现导出逻辑
  ElMessage.success('正在导出数据...')
  
  setTimeout(() => {
    const exportData = prepareExportData()
    downloadCSV(exportData)
    ElMessage.success('导出成功，已开始下载文件')
  }, 1000)
}

// 准备导出数据
const prepareExportData = () => {
  const flatData: any[] = []
  
  originalTableData.value.forEach(item => {
    flatData.push({
      关联人员: item.personName,
      用户: item.userName,
      供应商: item.supplierName,
      商品名称: item.productName,
      辅助属性: item.auxiliaryAttr,
      仓库: item.warehouse,
      单位: item.unit,
      采购单价: item.purchaseUnitPrice,
      采购数量: item.purchaseQuantity,
      采购金额: item.purchaseAmount,
      退货单价: item.returnUnitPrice,
      退货数量: item.returnQuantity,
      退货金额: item.returnAmount,
      汇总数量: item.totalQuantity,
      汇总金额: item.totalAmount
    })
  })
  
  return flatData
}

// 下载CSV文件
const downloadCSV = (data: any[]) => {
  const headers = Object.keys(data[0]).join(',')
  const rows = data.map(row => 
    Object.values(row).map(value => `"${value}"`).join(',')
  )
  
  const csvContent = [headers, ...rows].join('\n')
  const blob = new Blob([csvContent], { type: 'text/csv;charset=utf-8;' })
  const link = document.createElement('a')
  const url = URL.createObjectURL(blob)
  
  link.setAttribute('href', url)
  link.setAttribute('download', `采购汇总表_${new Date().toISOString().split('T')[0]}.csv`)
  link.style.visibility = 'hidden'
  
  document.body.appendChild(link)
  link.click()
  document.body.removeChild(link)
}

// 搜索处理
const handleSearch = () => {
  searchPopoverVisible.value = false
  ElMessage.success('搜索完成')
}

// 重置搜索
const handleResetSearch = () => {
  Object.assign(searchForm, {
    filterType: '',
    supplierName: '',
    supplierId: '',
    productName: '',
    userName: '',
    personName: '',
    warehouse: '',
    orderStartDate: '',
    orderEndDate: ''
  })
  ElMessage.info('已重置搜索条件')
}

// 格式化金额显示
const formatCurrency = (value: number) => {
  return '¥' + value.toLocaleString('zh-CN', {
    minimumFractionDigits: 2,
    maximumFractionDigits: 2
  })
}

// 获取金额显示样式
const getTotalAmountClass = (row: any) => {
  return row.totalAmount >= 0 ? 'positive-amount' : 'negative-amount'
}

// 计算表格列的显示状态
const showPersonColumn = computed(() => {
  const { filterType } = searchForm
  return filterType === 'person'
})

const showUserColumn = computed(() => {
  const { filterType } = searchForm
  return filterType === 'user'
})

const showSupplierColumn = computed(() => {
  const { filterType } = searchForm
  return filterType === 'supplier'
})

// 当按商品筛选时，隐藏人员相关列
const hideColumnsForProduct = computed(() => {
  return searchForm.filterType === 'product'
})

// 采购汇总表数据
const originalTableData = ref([
  {
    id: 1,
    personName: '张三',
    userName: 'user001',
    supplierName: '上海供应商A',
    productName: '原材料A',
    auxiliaryAttr: '规格A-1',
    warehouse: '一号仓库',
    unit: '吨',
    purchaseUnitPrice: 500,
    purchaseQuantity: 50,
    purchaseAmount: 25000,
    returnUnitPrice: 500,
    returnQuantity: 5,
    returnAmount: 2500,
    totalQuantity: 45,
    totalAmount: 22500
  },
  {
    id: 2,
    personName: '李四',
    userName: 'user002',
    supplierName: '北京供应商B',
    productName: '成品B',
    auxiliaryAttr: '型号B-2',
    warehouse: '二号仓库',
    unit: '件',
    purchaseUnitPrice: 400,
    purchaseQuantity: 100,
    purchaseAmount: 40000,
    returnUnitPrice: 400,
    returnQuantity: 10,
    returnAmount: 4000,
    totalQuantity: 90,
    totalAmount: 36000
  },
  {
    id: 3,
    personName: '王五',
    userName: 'user003',
    supplierName: '广州供应商C',
    productName: '半成品D',
    auxiliaryAttr: '规格D-2',
    warehouse: '一号仓库',
    unit: '个',
    purchaseUnitPrice: 50,
    purchaseQuantity: 200,
    purchaseAmount: 10000,
    returnUnitPrice: 50,
    returnQuantity: 20,
    returnAmount: 1000,
    totalQuantity: 180,
    totalAmount: 9000
  },
  {
    id: 4,
    personName: '赵六',
    userName: 'user004',
    supplierName: '深圳供应商D',
    productName: '电子元件E',
    auxiliaryAttr: '型号E-3',
    warehouse: '一号仓库',
    unit: '个',
    purchaseUnitPrice: 25,
    purchaseQuantity: 500,
    purchaseAmount: 12500,
    returnUnitPrice: 25,
    returnQuantity: 50,
    returnAmount: 1250,
    totalQuantity: 450,
    totalAmount: 11250
  },
  {
    id: 5,
    personName: '钱七',
    userName: 'user005',
    supplierName: '杭州供应商E',
    productName: '包装材料F',
    auxiliaryAttr: '规格F-1',
    warehouse: '二号仓库',
    unit: '卷',
    purchaseUnitPrice: 80,
    purchaseQuantity: 80,
    purchaseAmount: 6400,
    returnUnitPrice: 80,
    returnQuantity: 8,
    returnAmount: 640,
    totalQuantity: 72,
    totalAmount: 5760
  }
])

// 过滤后的表格数据
const filteredTableData = computed(() => {
  let result = [...originalTableData.value]
  
  // 根据筛选类型过滤
  if (searchForm.filterType === 'product' && searchForm.productName) {
    result = result.filter(item => 
      item.productName.includes(searchForm.productName)
    )
  }
  
  if (searchForm.filterType === 'supplier' && searchForm.supplierName) {
    result = result.filter(item => 
      item.supplierName.includes(searchForm.supplierName)
    )
  }
  
  if (searchForm.filterType === 'user' && searchForm.userName) {
    result = result.filter(item => 
      item.userName.includes(searchForm.userName)
    )
  }
  
  if (searchForm.filterType === 'person' && searchForm.personName) {
    result = result.filter(item => 
      item.personName.includes(searchForm.personName)
    )
  }
  
  // 根据仓库过滤
  if (searchForm.warehouse) {
    result = result.filter(item => 
      item.warehouse === searchForm.warehouse
    )
  }
  
  return result
})

// 计算采购总金额、退货总金额和汇总金额
const purchaseTotalAmount = computed(() => {
  return filteredTableData.value
    .reduce((sum, item) => sum + item.purchaseAmount, 0)
})

const returnTotalAmount = computed(() => {
  return filteredTableData.value
    .reduce((sum, item) => sum + item.returnAmount, 0)
})

const totalAmount = computed(() => {
  return purchaseTotalAmount.value - returnTotalAmount.value
})

// 分页相关
const total = ref(originalTableData.value.length)
const currentPage = ref(1)
const pageSize = ref(10)
const loading = ref(false)

// 分页处理
const handleSizeChange = (size: number) => {
  pageSize.value = size
  currentPage.value = 1
}

const handleCurrentChange = (page: number) => {
  currentPage.value = page
}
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

.search-btn,
.action-btn {
  display: flex;
  align-items: center;
  gap: 4px;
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

.supplier-select {
  display: flex;
  gap: 8px;
}

.select-btn {
  min-width: 60px;
}

.date-range {
  display: flex;
  align-items: center;
  gap: 8px;
}

.date-separator {
  color: #909399;
  font-size: 12px;
  width: 20px;
  text-align: center;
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

/* 表格样式 */
:deep(.el-table) {
  flex: 1;
}

:deep(.el-table .el-table__row) {
  cursor: pointer;
}

/* 网状表格样式 */
:deep(.grid-table) {
  border: 1px solid #ebeef5;
}

:deep(.grid-table .el-table__header-wrapper) {
  border-bottom: 1px solid #ebeef5;
}

:deep(.grid-table .el-table__cell) {
  border-right: 1px solid #ebeef5;
}

:deep(.grid-table .el-table__row) {
  border-bottom: 1px solid #ebeef5;
}

/* 金额样式 */
/* .positive-amount {
  color: #67c23a;
  font-weight: 600;
}

.negative-amount {
  color: #f56c6c;
  font-weight: 600;
} */

/* 分页容器样式 */
.pagination-container {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 12px 16px;
  border-top: 1px solid #ebeef5;
  background: #fafafa;
  flex-wrap: wrap;
  gap: 16px;
}

.amount-summary {
  display: flex;
  gap: 20px;
  align-items: center;
}

.amount-item {
  display: flex;
  align-items: center;
  gap: 8px;
}

.amount-label {
  font-size: 14px;
  color: #606266;
  font-weight: 500;
  white-space: nowrap;
}

.amount-value {
  font-size: 14px;
  font-weight: 600;
  color: #303133;
  padding: 5px 12px;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  background-color: #ffffff;
  min-width: 120px;
  text-align: center;
  display: inline-block;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.04);
  transition: all 0.3s ease;
}

.amount-value:hover {
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
  border-color: #c0c4cc;
}

/* .purchase-amount {
  color: #67c23a;
  border-color: #67c23a;
}

.return-amount {
  color: #f56c6c;
  border-color: #f56c6c;
}

.total-amount {
  color: #409eff;
  border-color: #409eff;
} */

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

/* 供应商选择弹框样式 */
.supplier-dialog-content {
  padding: 0;
}

.supplier-search {
  display: flex;
  align-items: center;
  margin-bottom: 15px;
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
  
  .pagination-container {
    flex-direction: column;
    align-items: stretch;
    gap: 12px;
  }
  
  .amount-summary {
    justify-content: center;
    flex-wrap: wrap;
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