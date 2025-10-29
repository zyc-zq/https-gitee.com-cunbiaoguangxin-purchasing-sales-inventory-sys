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
              <!-- 商品名称输入框 -->
              <div class="form-item">
                <label class="form-label">商品名称</label>
                <el-input
                  v-model="searchForm.productName"
                  placeholder="请输入商品名称"
                  clearable
                />
              </div>
              
              <!-- 商品编号输入框 -->
              <div class="form-item">
                <label class="form-label">商品编号</label>
                <el-input
                  v-model="searchForm.productCode"
                  placeholder="请输入商品编号"
                  clearable
                />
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
        :default-sort="{ prop: 'quantity', order: 'descending' }"
      >
        <!-- 商品名称列 -->
        <el-table-column
          prop="productName"
          label="商品名称"
          width="180"
        />
        
        <!-- 辅助属性列 -->
        <el-table-column
          prop="auxiliaryAttr"
          label="辅助属性"
          width="120"
        />
        
        <!-- 商品编号列 -->
        <el-table-column
          prop="productCode"
          label="商品编号"
          width="150"
        />
        
        <!-- 规格型号列 -->
        <el-table-column
          prop="specification"
          label="规格型号"
          width="150"
        />
        
        <!-- 单位列 -->
        <el-table-column
          prop="unit"
          label="单位"
          width="80"
          align="center"
        />
        
        <!-- 数量列 -->
        <el-table-column
          prop="quantity"
          label="数量"
          width="120"
          align="right"
          sortable
        >
          <template #default="scope">
            <span class="quantity-highlight">{{ scope.row.quantity }}</span>
          </template>
        </el-table-column>
        
        <!-- 折扣额列 -->
        <el-table-column
          prop="discount"
          label="折扣额"
          width="120"
          align="right"
        >
          <template #default="scope">
            <span>{{ formatCurrency(scope.row.discount) }}</span>
          </template>
        </el-table-column>
        
        <!-- 税额列 -->
        <el-table-column
          prop="tax"
          label="税额"
          width="120"
          align="right"
        >
          <template #default="scope">
            <span>{{ formatCurrency(scope.row.tax) }}</span>
          </template>
        </el-table-column>
        
        <!-- 价税合计列 -->
        <el-table-column
          prop="totalWithTax"
          label="价税合计"
          width="120"
          align="right"
        >
          <template #default="scope">
            <span class="total-highlight">{{ formatCurrency(scope.row.totalWithTax) }}</span>
          </template>
        </el-table-column>
        
        <!-- 成本列 -->
        <el-table-column
          prop="cost"
          label="成本"
          width="120"
          align="right"
        >
          <template #default="scope">
            <span>{{ formatCurrency(scope.row.cost) }}</span>
          </template>
        </el-table-column>
        
        <!-- 总成本列 -->
        <el-table-column
          prop="totalCost"
          label="总成本"
          width="120"
          align="right"
        >
          <template #default="scope">
            <span class="total-cost-highlight">{{ formatCurrency(scope.row.totalCost) }}</span>
          </template>
        </el-table-column>
      </el-table>
      
      <!-- 分页区域 - 移动到左下角 -->
      <div class="pagination-container pagination-left">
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
    </div>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref, computed } from 'vue'
import { ElMessage } from 'element-plus'
import { Search, Download, Refresh } from '@element-plus/icons-vue'

// 搜索弹框显示状态
const searchPopoverVisible = ref(false)

// 搜索表单数据
const searchForm = reactive({
  productName: '',
  productCode: '',
  orderStartDate: '',
  orderEndDate: ''
})

// 事件处理函数
const handleRefresh = () => {
  ElMessage.info('执行刷新操作')
  // 重置搜索条件
  handleResetSearch()
}

// 导出功能实现
const handleExport = () => {
  // 这里实现导出逻辑
  // 在实际项目中，这里应该调用后端导出接口
  // 这里我们模拟导出过程
  
  // 准备导出数据
  const exportData = prepareExportData()
  
  // 模拟导出过程
  ElMessage.success('正在导出数据...')
  
  // 模拟下载
  setTimeout(() => {
    // 在实际项目中，这里应该处理从后端返回的文件流
    // 这里我们简单模拟下载一个CSV文件
    downloadCSV(exportData)
    ElMessage.success('导出成功，已开始下载文件')
  }, 1000)
}

// 准备导出数据
const prepareExportData = () => {
  // 准备导出的数据
  const flatData: any[] = []
  
  originalTableData.value.forEach(item => {
    flatData.push({
      商品名称: item.productName,
      辅助属性: item.auxiliaryAttr,
      商品编号: item.productCode,
      规格型号: item.specification,
      单位: item.unit,
      数量: item.quantity,
      折扣额: item.discount,
      税额: item.tax,
      价税合计: item.totalWithTax,
      成本: item.cost,
      总成本: item.totalCost
    })
  })
  
  return flatData
}

// 下载CSV文件
const downloadCSV = (data: any[]) => {
  // 在实际项目中，这里应该处理从后端返回的文件流
  // 这里我们简单模拟前端生成CSV文件
  
  // 创建CSV内容
  const headers = Object.keys(data[0]).join(',')
  const rows = data.map(row => 
    Object.values(row).map(value => `"${value}"`).join(',')
  )
  
  const csvContent = [headers, ...rows].join('\n')
  
  // 创建Blob并下载
  const blob = new Blob([csvContent], { type: 'text/csv;charset=utf-8;' })
  const link = document.createElement('a')
  const url = URL.createObjectURL(blob)
  
  link.setAttribute('href', url)
  link.setAttribute('download', `采购排行表_${new Date().toISOString().split('T')[0]}.csv`)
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
    productName: '',
    productCode: '',
    orderStartDate: '',
    orderEndDate: ''
  })
  ElMessage.info('已重置搜索条件')
}

// 格式化货币显示
const formatCurrency = (value: number) => {
  return `¥${value.toLocaleString('zh-CN', { minimumFractionDigits: 2, maximumFractionDigits: 2 })}`
}

// 表格数据 - 采购排行表数据
const originalTableData = ref([
  {
    id: 1,
    productName: '商品A',
    auxiliaryAttr: '红色',
    productCode: 'SP001',
    specification: '规格A',
    unit: '个',
    quantity: 1500,
    discount: 5000,
    tax: 3000,
    totalWithTax: 120000,
    cost: 75,
    totalCost: 112500
  },
  {
    id: 2,
    productName: '商品B',
    auxiliaryAttr: '蓝色',
    productCode: 'SP002',
    specification: '规格B',
    unit: '件',
    quantity: 1200,
    discount: 4500,
    tax: 2700,
    totalWithTax: 108000,
    cost: 82,
    totalCost: 98400
  },
  {
    id: 3,
    productName: '商品C',
    auxiliaryAttr: '绿色',
    productCode: 'SP003',
    specification: '规格C',
    unit: '箱',
    quantity: 980,
    discount: 3800,
    tax: 2300,
    totalWithTax: 95000,
    cost: 90,
    totalCost: 88200
  },
  {
    id: 4,
    productName: '商品D',
    auxiliaryAttr: '黄色',
    productCode: 'SP004',
    specification: '规格D',
    unit: '套',
    quantity: 850,
    discount: 3200,
    tax: 1900,
    totalWithTax: 78000,
    cost: 85,
    totalCost: 72250
  },
  {
    id: 5,
    productName: '商品E',
    auxiliaryAttr: '黑色',
    productCode: 'SP005',
    specification: '规格E',
    unit: '台',
    quantity: 720,
    discount: 2800,
    tax: 1700,
    totalWithTax: 65000,
    cost: 80,
    totalCost: 57600
  },
  {
    id: 6,
    productName: '商品F',
    auxiliaryAttr: '白色',
    productCode: 'SP006',
    specification: '规格F',
    unit: '包',
    quantity: 680,
    discount: 2500,
    tax: 1500,
    totalWithTax: 58000,
    cost: 78,
    totalCost: 53040
  },
  {
    id: 7,
    productName: '商品G',
    auxiliaryAttr: '紫色',
    productCode: 'SP007',
    specification: '规格G',
    unit: '盒',
    quantity: 550,
    discount: 2200,
    tax: 1300,
    totalWithTax: 48000,
    cost: 82,
    totalCost: 45100
  },
  {
    id: 8,
    productName: '商品H',
    auxiliaryAttr: '橙色',
    productCode: 'SP008',
    specification: '规格H',
    unit: '桶',
    quantity: 480,
    discount: 1800,
    tax: 1100,
    totalWithTax: 42000,
    cost: 85,
    totalCost: 40800
  },
  {
    id: 9,
    productName: '商品I',
    auxiliaryAttr: '灰色',
    productCode: 'SP009',
    specification: '规格I',
    unit: '卷',
    quantity: 420,
    discount: 1500,
    tax: 900,
    totalWithTax: 35000,
    cost: 75,
    totalCost: 31500
  },
  {
    id: 10,
    productName: '商品J',
    auxiliaryAttr: '棕色',
    productCode: 'SP010',
    specification: '规格J',
    unit: '打',
    quantity: 380,
    discount: 1200,
    tax: 700,
    totalWithTax: 30000,
    cost: 72,
    totalCost: 27360
  }
])

// 过滤后的表格数据
const filteredTableData = computed(() => {
  let result = [...originalTableData.value]
  
  // 根据商品名称过滤
  if (searchForm.productName) {
    result = result.filter(item => 
      item.productName.includes(searchForm.productName)
    )
  }
  
  // 根据商品编号过滤
  if (searchForm.productCode) {
    result = result.filter(item => 
      item.productCode.includes(searchForm.productCode)
    )
  }
  
  return result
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
  min-height: 0; /* 重要：防止flex item溢出 */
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

/* 高亮样式 */
/* .quantity-highlight {
  font-weight: bold;
  color: #409EFF;
}

.total-highlight {
  font-weight: bold;
  color: #67C23A;
}

.total-cost-highlight {
  font-weight: bold;
  color: #E6A23C;
} */

/* 分页容器样式 - 移动到左下角 */
.pagination-container {
  padding: 12px 16px;
  border-top: 1px solid #ebeef5;
  background: #fafafa;
  display: flex;
}

.pagination-left {
  justify-content: flex-start;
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