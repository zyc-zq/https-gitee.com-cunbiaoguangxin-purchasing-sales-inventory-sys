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
              
              <!-- 商品名称输入框 -->
              <div class="form-item">
                <label class="form-label">商品名称</label>
                <el-input
                  v-model="searchForm.productName"
                  placeholder="请输入商品名称"
                  clearable
                />
              </div>
              
              <!-- 订单编号输入框 -->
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
              
              <!-- 备注信息输入框 -->
              <div class="form-item">
                <label class="form-label">备注信息</label>
                <el-input
                  v-model="searchForm.remark"
                  placeholder="请输入备注信息"
                  clearable
                />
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
        <!-- 单位类型列 -->
        <el-table-column
          prop="unitType"
          label="单位类型"
          width="100"
          align="center"
        >
          <template #default="scope">
            {{ scope.row.unitType }}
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
        
        <!-- 单价 -->
        <el-table-column
          prop="unitPrice"
          label="单价"
          width="100"
          align="right"
        >
          <template #default="scope">
            {{ formatCurrency(scope.row.unitPrice) }}
          </template>
        </el-table-column>
        
        <!-- 数量 -->
        <el-table-column
          prop="quantity"
          label="数量"
          width="100"
          align="right"
        >
          <template #default="scope">
            {{ scope.row.quantity }}
          </template>
        </el-table-column>
        
        <!-- 折扣额 -->
        <el-table-column
          prop="discountAmount"
          label="折扣额"
          width="100"
          align="right"
        >
          <template #default="scope">
            {{ formatCurrency(scope.row.discountAmount) }}
          </template>
        </el-table-column>
        
        <!-- 金额 -->
        <el-table-column
          prop="amount"
          label="金额"
          width="120"
          align="right"
        >
          <template #default="scope">
            <span :class="getAmountClass(scope.row)">
              {{ formatCurrency(scope.row.amount) }}
            </span>
          </template>
        </el-table-column>
        
        <!-- 税额 -->
        <el-table-column
          prop="taxAmount"
          label="税额"
          width="120"
          align="right"
        >
          <template #default="scope">
            {{ formatCurrency(scope.row.taxAmount) }}
          </template>
        </el-table-column>
        
        <!-- 价税合计 -->
        <el-table-column
          prop="totalAmount"
          label="价税合计"
          width="120"
          align="right"
        >
          <template #default="scope">
            <span :class="getTotalAmountClass(scope.row)">
              {{ formatCurrency(scope.row.totalAmount) }}
            </span>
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
          <span class="amount-label">销售总金额：</span>
          <span class="amount-value sale-amount">{{ formatCurrency(saleTotalAmount) }}</span>
        </div>
        <div class="amount-item">
          <span class="amount-label">退货总金额：</span>
          <span class="amount-value return-amount">{{ formatCurrency(returnTotalAmount) }}</span>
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
          :data="customerList"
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
import { reactive, ref, computed, nextTick } from 'vue'
import { ElMessage, ElMessageBox, type FormInstance, type FormRules } from 'element-plus'
import { Search, Download, Refresh, CaretRight, CaretBottom } from '@element-plus/icons-vue'

// 搜索弹框显示状态
const searchPopoverVisible = ref(false)

// 搜索表单数据
const searchForm = reactive({
  customerName: '',
  customerId: '',
  productName: '',
  orderNo: '',
  orderType: '',
  orderStartDate: '',
  orderEndDate: '',
  warehouse: '',
  remark: ''
})

// 客户选择弹框
const customerDialogVisible = ref(false)
const customerSearchKeyword = ref('')
const customerList = ref([
  { id: 1, name: '上海客户A', code: 'KH001', contact: '张经理', phone: '13800138001' },
  { id: 2, name: '北京客户B', code: 'KH002', contact: '李经理', phone: '13800138002' },
  { id: 3, name: '广州客户C', code: 'KH003', contact: '王经理', phone: '13800138003' },
  { id: 4, name: '深圳客户D', code: 'KH004', contact: '赵经理', phone: '13800138004' },
  { id: 5, name: '杭州客户E', code: 'KH005', contact: '陈经理', phone: '13800138005' },
  { id: 6, name: '成都客户F', code: 'KH006', contact: '刘经理', phone: '13800138006' },
])
const selectedCustomer = ref<any>(null)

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
  // 这里应该调用API搜索客户
  ElMessage.info('执行客户搜索')
}

// 客户选择
const handleCustomerSelect = (currentRow: any) => {
  selectedCustomer.value = currentRow
}

// 确认选择客户
const handleConfirmCustomer = () => {
  if (selectedCustomer.value) {
    searchForm.customerName = selectedCustomer.value.name
    searchForm.customerId = selectedCustomer.value.id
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
      单位类型: item.unitType,
      所属组织: item.orgName,
      客户: item.customerName,
      单据时间: item.orderDate,
      单据编号: item.orderNo,
      商品名称: item.productName,
      辅助属性: item.auxiliaryAttr,
      仓库: item.warehouse,
      单位: item.unit,
      单价: item.unitPrice,
      数量: item.quantity,
      折扣额: item.discountAmount,
      金额: item.amount,
      税额: item.taxAmount,
      价税合计: item.totalAmount,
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
  link.setAttribute('download', `销售明细表_${new Date().toISOString().split('T')[0]}.csv`)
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
    customerName: '',
    customerId: '',
    productName: '',
    orderNo: '',
    orderType: '',
    orderStartDate: '',
    orderEndDate: '',
    warehouse: '',
    remark: ''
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
const getAmountClass = (row: any) => {
  return row.orderType === '销售退货单' ? 'negative-amount' : 'positive-amount'
}

// 获取价税合计显示样式
const getTotalAmountClass = (row: any) => {
  return row.orderType === '销售退货单' ? 'negative-amount' : 'positive-amount'
}

// 销售明细表数据
const originalTableData = ref([
  {
    id: 1,
    unitType: '销售单位',
    orgName: '总部',
    customerName: '上海客户A',
    orderDate: '2023-10-01',
    orderNo: 'XS20231001001',
    orderType: '销售单',
    productName: '商品A',
    auxiliaryAttr: '规格A-1',
    warehouse: '一号仓库',
    unit: '件',
    unitPrice: 500,
    quantity: 50,
    discountAmount: 1000,
    amount: 24000,
    taxAmount: 3120,
    totalAmount: 27120,
    remark: '首批销售'
  },
  {
    id: 2,
    unitType: '销售单位',
    orgName: '总部',
    customerName: '上海客户A',
    orderDate: '2023-10-05',
    orderNo: 'XSTH20231005001',
    orderType: '销售退货单',
    productName: '商品A',
    auxiliaryAttr: '规格A-1',
    warehouse: '一号仓库',
    unit: '件',
    unitPrice: 500,
    quantity: 5,
    discountAmount: 100,
    amount: -2400,
    taxAmount: -312,
    totalAmount: -2712,
    remark: '质量问题退货'
  },
  {
    id: 3,
    unitType: '销售单位',
    orgName: '分部',
    customerName: '北京客户B',
    orderDate: '2023-10-10',
    orderNo: 'XS20231010001',
    orderType: '销售单',
    productName: '商品B',
    auxiliaryAttr: '型号B-2',
    warehouse: '二号仓库',
    unit: '件',
    unitPrice: 400,
    quantity: 100,
    discountAmount: 2000,
    amount: 38000,
    taxAmount: 4940,
    totalAmount: 42940,
    remark: '正常销售'
  },
  {
    id: 4,
    unitType: '销售单位',
    orgName: '分部',
    customerName: '北京客户B',
    orderDate: '2023-10-15',
    orderNo: 'XS20231015001',
    orderType: '销售单',
    productName: '商品C',
    auxiliaryAttr: '型号C-1',
    warehouse: '二号仓库',
    unit: '套',
    unitPrice: 600,
    quantity: 30,
    discountAmount: 900,
    amount: 17100,
    taxAmount: 2223,
    totalAmount: 19323,
    remark: '追加销售'
  },
  {
    id: 5,
    unitType: '销售单位',
    orgName: '总部',
    customerName: '广州客户C',
    orderDate: '2023-10-20',
    orderNo: 'XSTH20231020001',
    orderType: '销售退货单',
    productName: '商品D',
    auxiliaryAttr: '规格D-2',
    warehouse: '一号仓库',
    unit: '个',
    unitPrice: 50,
    quantity: 20,
    discountAmount: 50,
    amount: -950,
    taxAmount: -123.5,
    totalAmount: -1073.5,
    remark: '规格不符退货'
  },
  {
    id: 6,
    unitType: '销售单位',
    orgName: '总部',
    customerName: '深圳客户D',
    orderDate: '2023-10-25',
    orderNo: 'XS20231025001',
    orderType: '销售单',
    productName: '商品E',
    auxiliaryAttr: '型号E-3',
    warehouse: '一号仓库',
    unit: '个',
    unitPrice: 25,
    quantity: 500,
    discountAmount: 625,
    amount: 11875,
    taxAmount: 1543.75,
    totalAmount: 13418.75,
    remark: '批量销售'
  },
  {
    id: 7,
    unitType: '销售单位',
    orgName: '分部',
    customerName: '杭州客户E',
    orderDate: '2023-10-28',
    orderNo: 'XS20231028001',
    orderType: '销售单',
    productName: '商品F',
    auxiliaryAttr: '规格F-1',
    warehouse: '二号仓库',
    unit: '卷',
    unitPrice: 80,
    quantity: 80,
    discountAmount: 320,
    amount: 6080,
    taxAmount: 790.4,
    totalAmount: 6870.4,
    remark: '促销活动销售'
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
  
  // 根据商品名称过滤
  if (searchForm.productName) {
    result = result.filter(item => 
      item.productName.includes(searchForm.productName)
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
  
  // 根据仓库过滤
  if (searchForm.warehouse) {
    result = result.filter(item => 
      item.warehouse === searchForm.warehouse
    )
  }
  
  // 根据备注过滤
  if (searchForm.remark) {
    result = result.filter(item => 
      item.remark.includes(searchForm.remark)
    )
  }
  
  return result
})

// 计算销售总金额和退货总金额
const saleTotalAmount = computed(() => {
  return filteredTableData.value
    .filter(item => item.orderType === '销售单')
    .reduce((sum, item) => sum + item.totalAmount, 0)
})

const returnTotalAmount = computed(() => {
  return Math.abs(filteredTableData.value
    .filter(item => item.orderType === '销售退货单')
    .reduce((sum, item) => sum + item.totalAmount, 0))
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

/* 金额样式
.positive-amount {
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

/* .sale-amount {
  color: #67c23a;
  border-color: #67c23a;
}

.return-amount {
  color: #f56c6c;
  border-color: #f56c6c;
} */

/* 分页器样式调整，确保与金额统计样式一致 */
:deep(.el-pagination) {
  font-weight: 500;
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