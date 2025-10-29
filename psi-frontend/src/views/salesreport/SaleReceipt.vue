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
              <!-- 客户选择 -->
              <div class="form-item">
                <label class="form-label">客户</label>
                <div class="customer-select">
                  <el-input
                    v-model="searchForm.customerName"
                    placeholder="请选择客户"
                    readonly
                    style="width: 100%"
                  />
                  <el-button 
                    type="primary" 
                    @click="openCustomerDialog"
                    class="select-btn"
                  >
                    选择
                  </el-button>
                </div>
              </div>
              
              <!-- 单据编号输入框 -->
              <div class="form-item">
                <label class="form-label">单据编号</label>
                <el-input
                  v-model="searchForm.orderNo"
                  placeholder="请输入单据编号"
                  clearable
                />
              </div>
              
              <!-- 单据类型下拉框 -->
              <div class="form-item">
                <label class="form-label">单据类型</label>
                <el-select
                  v-model="searchForm.orderType"
                  placeholder="请选择单据类型"
                  clearable
                  style="width: 100%"
                >
                  <el-option label="销售单" value="销售单" />
                  <el-option label="销售退货单" value="销售退货单" />
                </el-select>
              </div>
              
              <!-- 核销状态下拉框 -->
              <div class="form-item">
                <label class="form-label">核销状态</label>
                <el-select
                  v-model="searchForm.writeOffStatus"
                  placeholder="请选择核销状态"
                  clearable
                  style="width: 100%"
                >
                  <el-option label="未核销" value="未核销" />
                  <el-option label="部分核销" value="部分核销" />
                  <el-option label="已核销" value="已核销" />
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
        :data="pagedTableData"
        style="width: 100%"
        v-loading="loading"
        border
        class="grid-table"
      >
        <!-- 单据类型列 -->
        <el-table-column
          prop="orderType"
          label="单据类型"
          width="120"
          align="center"
        >
          <template #default="scope">
            {{ scope.row.orderType }}
          </template>
        </el-table-column>
        
        <!-- 所属组织列 -->
        <el-table-column
          prop="orgName"
          label="所属组织"
          width="120"
          align="center"
        >
          <template #default="scope">
            {{ scope.row.orgName }}
          </template>
        </el-table-column>
        
        <!-- 客户列 -->
        <el-table-column
          prop="customerName"
          label="客户"
          width="150"
        >
          <template #default="scope">
            {{ scope.row.customerName }}
          </template>
        </el-table-column>
        
        <!-- 单据时间 -->
        <el-table-column
          prop="orderDate"
          label="单据时间"
          width="120"
          align="center"
        >
          <template #default="scope">
            {{ scope.row.orderDate }}
          </template>
        </el-table-column>
        
        <!-- 单据编号 -->
        <el-table-column
          prop="orderNo"
          label="单据编号"
          width="150"
        >
          <template #default="scope">
            {{ scope.row.orderNo }}
          </template>
        </el-table-column>
        
        <!-- 单据金额 -->
        <el-table-column
          prop="orderAmount"
          label="单据金额"
          width="120"
          align="right"
        >
          <template #default="scope">
            <span :class="getAmountClass(scope.row)">
              {{ formatCurrency(scope.row.orderAmount) }}
            </span>
          </template>
        </el-table-column>
        
        <!-- 实际金额 -->
        <el-table-column
          prop="actualAmount"
          label="实际金额"
          width="120"
          align="right"
        >
          <template #default="scope">
            <span :class="getAmountClass(scope.row)">
              {{ formatCurrency(scope.row.actualAmount) }}
            </span>
          </template>
        </el-table-column>
        
        <!-- 单据收款 -->
        <el-table-column
          prop="receivedAmount"
          label="单据收款"
          width="120"
          align="right"
        >
          <template #default="scope">
            {{ formatCurrency(scope.row.receivedAmount) }}
          </template>
        </el-table-column>
        
        <!-- 应收款余额 -->
        <el-table-column
          prop="receivableBalance"
          label="应收款余额"
          width="130"
          align="right"
        >
          <template #default="scope">
            <span class="receivable-balance">
              {{ formatCurrency(scope.row.receivableBalance) }}
            </span>
          </template>
        </el-table-column>
        
        <!-- 收款率 -->
        <el-table-column
          prop="receiptRate"
          label="收款率"
          width="100"
          align="center"
        >
          <template #default="scope">
            <el-progress 
              :percentage="scope.row.receiptRate" 
              :show-text="true"
            />
          </template>
        </el-table-column>
        
        <!-- 核销状态 -->
        <el-table-column
          prop="writeOffStatus"
          label="核销状态"
          width="120"
          align="center"
        >
          <template #default="scope">
            {{ scope.row.writeOffStatus }}
          </template>
        </el-table-column>
        
        <!-- 备注信息 -->
        <el-table-column
          prop="remark"
          label="备注信息"
          min-width="150"
        >
          <template #default="scope">
            {{ scope.row.remark }}
          </template>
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
            <span class="amount-label">应收款总余额：</span>
            <span class="amount-value receivable-amount">{{ formatCurrency(receivableTotalBalance) }}</span>
          </div>
        </div>
      </div>
    </div>

    <!-- 客户选择弹框 -->
    <el-dialog
      v-model="customerDialogVisible"
      title="选择客户"
      width="700px"
      :before-close="handleCloseCustomerDialog"
    >
      <div class="customer-dialog-content">
        <!-- 客户搜索 -->
        <div class="customer-search">
          <el-input
            v-model="customerSearchKeyword"
            placeholder="请输入客户名称"
            style="width: 200px; margin-right: 10px"
          />
          <el-button type="primary" @click="handleCustomerSearch">搜索</el-button>
        </div>
        
        <!-- 客户列表 -->
        <el-table
          :data="filteredCustomerList"
          highlight-current-row
          @current-change="handleCustomerSelect"
          style="width: 100%; margin-top: 15px"
          height="300"
        >
          <el-table-column prop="name" label="客户名称" width="200" />
          <el-table-column prop="code" label="客户编码" width="150" />
          <el-table-column prop="contact" label="联系人" width="120" />
          <el-table-column prop="phone" label="联系电话" />
        </el-table>
      </div>
      
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="handleCloseCustomerDialog">取消</el-button>
          <el-button type="primary" @click="handleConfirmCustomer">
            确定
          </el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref, computed, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Search, Download, Refresh } from '@element-plus/icons-vue'
import type { SalesReceipt, Customer, SearchForm } from './types'

// 搜索弹框显示状态
const searchPopoverVisible = ref(false)

// 搜索表单数据
const searchForm = reactive<SearchForm>({
  customerName: '',
  customerId: '',
  orderNo: '',
  orderType: '',
  orderStartDate: '',
  orderEndDate: '',
  writeOffStatus: ''
})

// 客户选择弹框
const customerDialogVisible = ref(false)
const customerSearchKeyword = ref('')
const customerList = ref<Customer[]>([
  { id: 1, name: '上海客户A', code: 'KH001', contact: '张经理', phone: '13800138001' },
  { id: 2, name: '北京客户B', code: 'KH002', contact: '李经理', phone: '13800138002' },
  { id: 3, name: '广州客户C', code: 'KH003', contact: '王经理', phone: '13800138003' },
  { id: 4, name: '深圳客户D', code: 'KH004', contact: '赵经理', phone: '13800138004' },
  { id: 5, name: '杭州客户E', code: 'KH005', contact: '陈经理', phone: '13800138005' },
  { id: 6, name: '成都客户F', code: 'KH006', contact: '刘经理', phone: '13800138006' },
])
const selectedCustomer = ref<Customer | null>(null)

// 过滤后的客户列表
const filteredCustomerList = computed(() => {
  if (!customerSearchKeyword.value) {
    return customerList.value
  }
  return customerList.value.filter(customer => 
    customer.name.includes(customerSearchKeyword.value) ||
    customer.code.includes(customerSearchKeyword.value)
  )
})

// 打开客户选择弹框
const openCustomerDialog = () => {
  customerDialogVisible.value = true
  customerSearchKeyword.value = ''
  selectedCustomer.value = null
}

// 关闭客户选择弹框
const handleCloseCustomerDialog = () => {
  customerDialogVisible.value = false
}

// 客户搜索
const handleCustomerSearch = () => {
  ElMessage.info('执行客户搜索')
}

// 客户选择
const handleCustomerSelect = (currentRow: Customer | undefined) => {
  if (currentRow) {
    selectedCustomer.value = currentRow
  }
}

// 确认选择客户
const handleConfirmCustomer = () => {
  if (selectedCustomer.value) {
    searchForm.customerName = selectedCustomer.value.name
    searchForm.customerId = selectedCustomer.value.id.toString()
    customerDialogVisible.value = false
  } else {
    ElMessage.warning('请选择一个客户')
  }
}

// 事件处理函数
const handleRefresh = () => {
  ElMessage.info('执行刷新操作')
  // 重置搜索条件
  handleResetSearch()
}

// 导出功能实现
const handleExport = () => {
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
      单据类型: item.orderType,
      所属组织: item.orgName,
      客户: item.customerName,
      单据时间: item.orderDate,
      单据编号: item.orderNo,
      单据金额: item.orderAmount,
      实际金额: item.actualAmount,
      单据收款: item.receivedAmount,
      应收款余额: item.receivableBalance,
      收款率: `${item.receiptRate}%`,
      核销状态: item.writeOffStatus,
      备注信息: item.remark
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
  link.setAttribute('download', `销售收款表_${new Date().toISOString().split('T')[0]}.csv`)
  link.style.visibility = 'hidden'
  
  document.body.appendChild(link)
  link.click()
  document.body.removeChild(link)
}

// 搜索处理
const handleSearch = () => {
  searchPopoverVisible.value = false
  currentPage.value = 1 // 搜索时重置到第一页
  ElMessage.success('搜索完成')
}

// 重置搜索
const handleResetSearch = () => {
  Object.assign(searchForm, {
    customerName: '',
    customerId: '',
    orderNo: '',
    orderType: '',
    orderStartDate: '',
    orderEndDate: '',
    writeOffStatus: ''
  })
  currentPage.value = 1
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
const getAmountClass = (row: SalesReceipt) => {
  return row.orderType === '销售退货单' ? 'negative-amount' : 'positive-amount'
}

// 销售收款表数据
const originalTableData = ref<SalesReceipt[]>([
  {
    id: 1,
    orderType: '销售单',
    orgName: '总部',
    customerName: '上海客户A',
    orderDate: '2023-10-01',
    orderNo: 'XS20231001001',
    orderAmount: 27120,
    actualAmount: 27120,
    receivedAmount: 15000,
    receivableBalance: 12120,
    receiptRate: 55,
    writeOffStatus: '部分核销',
    remark: '首批销售'
  },
  {
    id: 2,
    orderType: '销售退货单',
    orgName: '总部',
    customerName: '上海客户A',
    orderDate: '2023-10-05',
    orderNo: 'XSTH20231005001',
    orderAmount: -2712,
    actualAmount: -2712,
    receivedAmount: 0,
    receivableBalance: -2712,
    receiptRate: 0,
    writeOffStatus: '未核销',
    remark: '质量问题退货'
  },
  {
    id: 3,
    orderType: '销售单',
    orgName: '分部',
    customerName: '北京客户B',
    orderDate: '2023-10-10',
    orderNo: 'XS20231010001',
    orderAmount: 42940,
    actualAmount: 42940,
    receivedAmount: 42940,
    receivableBalance: 0,
    receiptRate: 100,
    writeOffStatus: '已核销',
    remark: '正常销售'
  },
  {
    id: 4,
    orderType: '销售单',
    orgName: '分部',
    customerName: '北京客户B',
    orderDate: '2023-10-15',
    orderNo: 'XS20231015001',
    orderAmount: 19323,
    actualAmount: 19323,
    receivedAmount: 10000,
    receivableBalance: 9323,
    receiptRate: 52,
    writeOffStatus: '部分核销',
    remark: '追加销售'
  },
  {
    id: 5,
    orderType: '销售退货单',
    orgName: '总部',
    customerName: '广州客户C',
    orderDate: '2023-10-20',
    orderNo: 'XSTH20231020001',
    orderAmount: -1073.5,
    actualAmount: -1073.5,
    receivedAmount: 0,
    receivableBalance: -1073.5,
    receiptRate: 0,
    writeOffStatus: '未核销',
    remark: '规格不符退货'
  },
  {
    id: 6,
    orderType: '销售单',
    orgName: '总部',
    customerName: '深圳客户D',
    orderDate: '2023-10-25',
    orderNo: 'XS20231025001',
    orderAmount: 13418.75,
    actualAmount: 13418.75,
    receivedAmount: 5000,
    receivableBalance: 8418.75,
    receiptRate: 37,
    writeOffStatus: '部分核销',
    remark: '批量销售'
  },
  {
    id: 7,
    orderType: '销售单',
    orgName: '分部',
    customerName: '杭州客户E',
    orderDate: '2023-10-28',
    orderNo: 'XS20231028001',
    orderAmount: 6870.4,
    actualAmount: 6870.4,
    receivedAmount: 6870.4,
    receivableBalance: 0,
    receiptRate: 100,
    writeOffStatus: '已核销',
    remark: '包装材料销售'
  }
])

// 过滤后的表格数据
const filteredTableData = computed(() => {
  let result = [...originalTableData.value]
  
  // 根据客户过滤
  if (searchForm.customerName) {
    result = result.filter(item => 
      item.customerName.includes(searchForm.customerName)
    )
  }
  
  // 根据订单编号过滤
  if (searchForm.orderNo) {
    result = result.filter(item => 
      item.orderNo.includes(searchForm.orderNo)
    )
  }
  
  // 根据单据类型过滤
  if (searchForm.orderType) {
    result = result.filter(item => 
      item.orderType === searchForm.orderType
    )
  }
  
  // 根据核销状态过滤
  if (searchForm.writeOffStatus) {
    result = result.filter(item => 
      item.writeOffStatus === searchForm.writeOffStatus
    )
  }
  
  // 根据日期范围过滤
  if (searchForm.orderStartDate && searchForm.orderEndDate) {
    result = result.filter(item => {
      const orderDate = new Date(item.orderDate)
      const startDate = new Date(searchForm.orderStartDate)
      const endDate = new Date(searchForm.orderEndDate)
      return orderDate >= startDate && orderDate <= endDate
    })
  }
  
  return result
})

// 分页后的表格数据
const pagedTableData = computed(() => {
  const start = (currentPage.value - 1) * pageSize.value
  const end = start + pageSize.value
  return filteredTableData.value.slice(start, end)
})

// 计算应收款总余额
const receivableTotalBalance = computed(() => {
  return filteredTableData.value
    .reduce((sum, item) => sum + item.receivableBalance, 0)
})

// 分页相关
const total = computed(() => filteredTableData.value.length)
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

// 初始化数据
onMounted(() => {
  loading.value = true
  // 模拟API调用
  setTimeout(() => {
    loading.value = false
  }, 500)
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

.customer-select {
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
}

.receivable-balance {
  color: #e6a23c;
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

/* .receivable-amount {
  color: #e6a23c;
  border-color: #e6a23c;
  background-color: #fdf6ec;
} */

.amount-value:hover {
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
  border-color: #c0c4cc;
}

/* 客户选择弹框样式 */
.customer-dialog-content {
  padding: 0;
}

.customer-search {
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