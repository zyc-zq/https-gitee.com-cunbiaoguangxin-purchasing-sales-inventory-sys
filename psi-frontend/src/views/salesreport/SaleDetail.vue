<template>
  <div class="sys area">
    <!-- 操作按钮区域 -->
    <div class="operation-bar">
      <div class="operation-left">
        <!-- 搜索按钮 - 使用GoodSearch组件 -->
        <GoodSearch
          v-model="searchFormData"
          :config="searchConfig"
          @search="handleSearch"
          class="small-search"
        />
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
        <!-- 单位类型列 -->
        <el-table-column prop="unitType" label="单位类型" width="100" align="center">
          <template #default="scope">
            {{ scope.row.unitType }}
          </template>
        </el-table-column>

        <!-- 所属组织列 -->
        <el-table-column prop="orgName" label="所属组织" width="120" align="center">
          <template #default="scope">
            {{ scope.row.orgName }}
          </template>
        </el-table-column>

        <!-- 客户列 -->
        <el-table-column prop="customerName" label="客户" width="150">
          <template #default="scope">
            {{ scope.row.customerName }}
          </template>
        </el-table-column>

        <!-- 单据时间 -->
        <el-table-column prop="orderDate" label="单据时间" width="120" align="center">
          <template #default="scope">
            {{ scope.row.orderDate }}
          </template>
        </el-table-column>

        <!-- 单据编号 -->
        <el-table-column prop="orderNo" label="单据编号" width="150">
          <template #default="scope">
            {{ scope.row.orderNo }}
          </template>
        </el-table-column>

        <!-- 商品名称 -->
        <el-table-column prop="productName" label="商品名称" width="150">
          <template #default="scope">
            {{ scope.row.productName }}
          </template>
        </el-table-column>

        <!-- 辅助属性 -->
        <el-table-column prop="auxiliaryAttr" label="辅助属性" width="120">
          <template #default="scope">
            {{ scope.row.auxiliaryAttr }}
          </template>
        </el-table-column>

        <!-- 仓库 -->
        <el-table-column prop="warehouse" label="仓库" width="100" align="center">
          <template #default="scope">
            {{ scope.row.warehouse }}
          </template>
        </el-table-column>

        <!-- 单位 -->
        <el-table-column prop="unit" label="单位" width="80" align="center">
          <template #default="scope">
            {{ scope.row.unit }}
          </template>
        </el-table-column>

        <!-- 单价 -->
        <el-table-column prop="unitPrice" label="单价" width="100" align="right">
          <template #default="scope">
            {{ formatCurrency(scope.row.unitPrice) }}
          </template>
        </el-table-column>

        <!-- 数量 -->
        <el-table-column prop="quantity" label="数量" width="100" align="right">
          <template #default="scope">
            {{ scope.row.quantity }}
          </template>
        </el-table-column>

        <!-- 折扣额 -->
        <el-table-column prop="discountAmount" label="折扣额" width="100" align="right">
          <template #default="scope">
            {{ formatCurrency(scope.row.discountAmount) }}
          </template>
        </el-table-column>

        <!-- 金额 -->
        <el-table-column prop="amount" label="金额" width="120" align="right">
          <template #default="scope">
            <span :class="getAmountClass(scope.row)">
              {{ formatCurrency(scope.row.amount) }}
            </span>
          </template>
        </el-table-column>

        <!-- 税额 -->
        <el-table-column prop="taxAmount" label="税额" width="120" align="right">
          <template #default="scope">
            {{ formatCurrency(scope.row.taxAmount) }}
          </template>
        </el-table-column>

        <!-- 价税合计 -->
        <el-table-column prop="totalAmount" label="价税合计" width="120" align="right">
          <template #default="scope">
            <span :class="getTotalAmountClass(scope.row)">
              {{ formatCurrency(scope.row.totalAmount) }}
            </span>
          </template>
        </el-table-column>

        <!-- 备注信息 -->
        <el-table-column prop="remark" label="备注信息" min-width="150">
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
            :total="filteredTableData.length"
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
  </div>
</template>

<script setup lang="ts">
import { reactive, ref, computed, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { Download, Refresh } from '@element-plus/icons-vue'
import GoodSearch from '@/components/goodSearchConpoent/GoodSearchForm.vue' // 根据实际路径调整
import type { SearchFormData, GoodSearchConfig } from '@/components/goodSearchConpoent/type' // 根据实际路径调整

// 搜索配置 - 使用与采购明细表相同的配置
const searchConfig: GoodSearchConfig = {
  inline: false, // 弹窗模式

  /** 是否显示商品名称输入框 */
  showGoods: true,
  /** 是否显示单据编号输入框 */
  showNumber: true,
  /** 是否显示供应商选择 */
  showSupplier: false,
  /** 是否显示客户选择 */
  showCustomer: true, // 销售明细表需要客户
  /** 是否显示关联人员选择 */
  showPeople: false,
  /** 是否显示单据日期范围 */
  showBillDate: true,
  /** 是否显示到货日期范围 */
  showArrivalDate: false,
  /** 是否显示制单人选择 */
  showUser: false,
  /** 是否显示审核状态选择 */
  showExamine: false,
  /** 是否显示入库状态选择 */
  showState: false,
  /** 是否显示备注输入框 */
  showRemark: true,

  // 自定义字段 - 使用与采购明细表相同的配置
  customFields: [
    {
      key: 'orderType',
      type: 'select',
      label: '单据类型',
      options: [
        { label: '销售单', value: '销售单' },
        { label: '销售退货单', value: '销售退货单' }
      ]
    },
    {
      key: 'warehouse',
      label: '仓库',
      type: 'nodList',
      nodListConfig: {
        action: 'service/warehouseRecord',
        scene: 'warehouse'
      }
    }
  ]
}

// 搜索表单数据
const searchFormData = reactive<SearchFormData>({})

// 搜索处理 - 使用与采购明细表相同的逻辑
const handleSearch = (formData: SearchFormData) => {
  Object.assign(searchFormData, formData)
  // 重置到第一页
  currentPage.value = 1
  ElMessage.success('搜索完成')
}

// 刷新功能实现 - 使用与采购明细表相同的逻辑
const handleRefresh = () => {
  // 清空搜索表单数据
  Object.keys(searchFormData).forEach((key) => {
    delete searchFormData[key]
  })

  // 重置分页到第一页
  currentPage.value = 1

  // 显示刷新成功消息
  ElMessage.success('数据已刷新')

  console.log('刷新完成，搜索条件已清空', searchFormData)
}

// 导出功能实现 - 使用与采购明细表相同的逻辑
const handleExport = () => {
  // 这里实现导出逻辑
  ElMessage.success('正在导出数据...')

  setTimeout(() => {
    const exportData = prepareExportData()
    downloadCSV(exportData)
    ElMessage.success('导出成功，已开始下载文件')
  }, 1000)
}

// 准备导出数据 - 使用与采购明细表相同的逻辑
const prepareExportData = () => {
  const flatData: any[] = []

  originalTableData.value.forEach((item) => {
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

// 下载CSV文件 - 使用与采购明细表相同的逻辑
const downloadCSV = (data: any[]) => {
  const headers = Object.keys(data[0]).join(',')
  const rows = data.map((row) =>
    Object.values(row)
      .map((value) => `"${value}"`)
      .join(',')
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

// 格式化金额显示 - 使用与采购明细表相同的逻辑
const formatCurrency = (value: number) => {
  return (
    '¥' +
    value.toLocaleString('zh-CN', {
      minimumFractionDigits: 2,
      maximumFractionDigits: 2
    })
  )
}

// 获取金额显示样式 - 使用与采购明细表相同的逻辑
const getAmountClass = (row: any) => {
  return row.orderType === '销售退货单' ? 'negative-amount' : 'positive-amount'
}

// 获取价税合计显示样式 - 使用与采购明细表相同的逻辑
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

// 过滤后的表格数据 - 使用与采购明细表相同的过滤逻辑
const filteredTableData = computed(() => {
  let result = [...originalTableData.value]

  // 根据客户过滤
  if (searchFormData.customer) {
    result = result.filter((item) => item.customerName.includes(searchFormData.customer as string))
  }

  // 根据商品名称过滤
  if (searchFormData.goods) {
    result = result.filter((item) => item.productName.includes(searchFormData.goods as string))
  }

  // 根据订单编号过滤
  if (searchFormData.number) {
    result = result.filter((item) => item.orderNo.includes(searchFormData.number as string))
  }

  // 根据单据类型过滤（新增）
  if (searchFormData.orderType) {
    result = result.filter((item) => item.orderType === searchFormData.orderType)
  }

  // 根据仓库过滤（新增）- 处理 nodList 返回的数据结构
  if (searchFormData.warehouse) {
    let warehouseValue = searchFormData.warehouse

    // 如果 nodList 返回的是对象，提取 name 属性
    if (typeof searchFormData.warehouse === 'object' && searchFormData.warehouse !== null) {
      warehouseValue = (searchFormData.warehouse as any).name || searchFormData.warehouse
    }

    result = result.filter((item) => item.warehouse === warehouseValue)
  }

  // 根据备注过滤
  if (searchFormData.data) {
    result = result.filter((item) => item.remark.includes(searchFormData.data as string))
  }

  // 根据单据日期范围过滤
  if (searchFormData.startTime) {
    result = result.filter((item) => item.orderDate >= searchFormData.startTime!)
  }

  if (searchFormData.endTime) {
    result = result.filter((item) => item.orderDate <= searchFormData.endTime!)
  }

  return result
})

// 分页后的表格数据
const pagedTableData = computed(() => {
  const start = (currentPage.value - 1) * pageSize.value
  const end = start + pageSize.value
  return filteredTableData.value.slice(start, end)
})

// 计算销售总金额和退货总金额
const saleTotalAmount = computed(() => {
  return filteredTableData.value
    .filter((item) => item.orderType === '销售单')
    .reduce((sum, item) => sum + item.totalAmount, 0)
})

const returnTotalAmount = computed(() => {
  return Math.abs(
    filteredTableData.value
      .filter((item) => item.orderType === '销售退货单')
      .reduce((sum, item) => sum + item.totalAmount, 0)
  )
})

// 分页相关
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

onMounted(() => {
  // 组件挂载后的初始化逻辑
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
  padding: 8px 16px;
  background: white;
  border-radius: 6px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  margin-bottom: 0;
  min-height: 60px;
}

.operation-left {
  display: flex;
  align-items: center;
}

.operation-right {
  display: flex;
  align-items: center;
  gap: 8px;
  flex-shrink: 0;
}

.action-btn {
  display: flex;
  align-items: center;
  gap: 4px;
}

/* 小型搜索按钮样式 */
.small-search {
  :deep(.search-trigger-btn) {
    padding: 6px 12px;
    font-size: 12px;
    height: 32px;
  }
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

/* 响应式设计 */
@media (max-width: 1200px) {
  .pagination-container {
    flex-direction: column;
    align-items: stretch;
    gap: 12px;
  }

  .pagination-left {
    justify-content: center;
  }

  .amount-summary {
    justify-content: center;
    flex-wrap: wrap;
  }
}

@media (max-width: 768px) {
  .sys.area {
    padding: 8px;
    height: calc(100vh - 16px);
  }

  .operation-bar {
    flex-direction: column;
    gap: 12px;
    align-items: stretch;
    padding: 12px;
  }

  .operation-left,
  .operation-right {
    justify-content: center;
  }

  .operation-left {
    border-bottom: 1px solid #e4e7ed;
    padding-bottom: 12px;
  }

  .pagination-container {
    padding: 8px 12px;
  }

  .amount-summary {
    gap: 12px;
  }

  .amount-item {
    flex-direction: column;
    gap: 4px;
    text-align: center;
  }

  .amount-value {
    min-width: 100px;
    padding: 4px 8px;
  }

  :deep(.el-pagination) {
    justify-content: center;
  }

  :deep(.el-pagination__sizes),
  :deep(.el-pagination__jump) {
    margin-top: 8px;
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

/* 金额样式 */
/* .positive-amount {
  color: #67c23a;
  font-weight: bold;
}

.negative-amount {
  color: #f56c6c;
  font-weight: bold;
}

.sale-amount {
  color: #67c23a;
  border-color: #67c23a !important;
  background-color: #f0f9eb !important;
}

.return-amount {
  color: #f56c6c;
  border-color: #f56c6c !important;
  background-color: #fef0f0 !important;
} */
</style>
