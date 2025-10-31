<template>
  <div class="sys area">
    <!-- 操作按钮区域 -->
    <div class="operation-bar">
      <div class="operation-left">
        <!-- 直接使用 GoodSearch 组件的搜索弹框 -->
        <GoodSearch
          v-model="goodSearchForm"
          :config="goodSearchConfig"
          @search="handleSearch"
          class="good-search-custom"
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
        :data="filteredTableData"
        style="width: 100%"
        v-loading="loading"
        border
        class="grid-table"
      >
        <!-- 单据类型列 -->
        <el-table-column prop="orderType" label="单据类型" width="120" align="center">
          <template #default="scope">
            {{ scope.row.orderType }}
          </template>
        </el-table-column>

        <!-- 所属组织列 -->
        <el-table-column prop="orgName" label="所属组织" width="120" align="center">
          <template #default="scope">
            {{ scope.row.orgName }}
          </template>
        </el-table-column>

        <!-- 供应商列 -->
        <el-table-column prop="supplierName" label="供应商" width="150">
          <template #default="scope">
            {{ scope.row.supplierName }}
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

        <!-- 单据金额 -->
        <el-table-column prop="orderAmount" label="单据金额" width="120" align="right">
          <template #default="scope">
            <span :class="getAmountClass(scope.row)">
              {{ formatCurrency(scope.row.orderAmount) }}
            </span>
          </template>
        </el-table-column>

        <!-- 实际金额 -->
        <el-table-column prop="actualAmount" label="实际金额" width="120" align="right">
          <template #default="scope">
            <span :class="getAmountClass(scope.row)">
              {{ formatCurrency(scope.row.actualAmount) }}
            </span>
          </template>
        </el-table-column>

        <!-- 单据付款 -->
        <el-table-column prop="paidAmount" label="单据付款" width="120" align="right">
          <template #default="scope">
            {{ formatCurrency(scope.row.paidAmount) }}
          </template>
        </el-table-column>

        <!-- 应付款余额 -->
        <el-table-column prop="payableBalance" label="应付款余额" width="130" align="right">
          <template #default="scope">
            <span class="payable-balance">
              {{ formatCurrency(scope.row.payableBalance) }}
            </span>
          </template>
        </el-table-column>

        <!-- 付款率 -->
        <el-table-column prop="paymentRate" label="付款率" width="100" align="center">
          <template #default="scope">
            <el-progress :percentage="scope.row.paymentRate" :show-text="true" />
          </template>
        </el-table-column>

        <!-- 核销状态 -->
        <el-table-column prop="writeOffStatus" label="核销状态" width="120" align="center">
          <template #default="scope">
            {{ scope.row.writeOffStatus }}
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
            :total="total"
            layout="total, sizes, prev, pager, next, jumper"
            @size-change="handleSizeChange"
            @current-change="handleCurrentChange"
          />
        </div>
        <div class="amount-summary">
          <div class="amount-item">
            <span class="amount-label">应付款总余额：</span>
            <span class="amount-value payable-amount">{{
              formatCurrency(payableTotalBalance)
            }}</span>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref, computed } from 'vue'
import { ElMessage } from 'element-plus'
import { Download, Refresh } from '@element-plus/icons-vue'
import GoodSearch from '@/components/goodSearchConpoent/GoodSearchForm.vue'
import type { SearchFormData, GoodSearchConfig } from '@/components/goodSearchConpoent/type'

// 类型定义
interface PurchasePaymentItem {
  id: number
  orderType: string
  orgName: string
  supplierName: string
  orderDate: string
  orderNo: string
  orderAmount: number
  actualAmount: number
  paidAmount: number
  payableBalance: number
  paymentRate: number
  writeOffStatus: string
  remark: string
}

interface SearchForm {
  supplierName: string
  supplierId: string
  orderNo: string
  orderType: string
  orderStartDate: string
  orderEndDate: string
  writeOffStatus: string
}

// 搜索表单数据
const searchForm = reactive<SearchForm>({
  supplierName: '',
  supplierId: '',
  orderNo: '',
  orderType: '',
  orderStartDate: '',
  orderEndDate: '',
  writeOffStatus: ''
})

// GoodSearch 组件配置和数据 - 使用自定义字段来扩展搜索条件
const goodSearchConfig = ref<GoodSearchConfig>({
  inline: false, // 使用弹框模式
  showGoods: false,
  showNumber: true, // 显示单据编号
  showSupplier: true, // 显示供应商
  showCustomer: false,
  showPeople: false,
  showBillDate: true, // 显示单据日期
  showArrivalDate: false,
  showUser: false,
  showExamine: false,
  showState: false,
  showRemark: false,
  // 添加自定义字段
  customFields: [
    {
      key: 'orderType',
      type: 'select',
      label: '单据类型',
      options: [
        { label: '采购单', value: '采购单' },
        { label: '采购退货单', value: '采购退货单' }
      ]
    },
    {
      key: 'writeOffStatus',
      type: 'select',
      label: '核销状态',
      options: [
        { label: '未核销', value: '未核销' },
        { label: '部分核销', value: '部分核销' },
        { label: '已核销', value: '已核销' }
      ]
    }
  ]
})

const goodSearchForm = ref<SearchFormData>({
  supplier: null,
  number: '',
  startTime: '',
  endTime: '',
  orderType: '',
  writeOffStatus: ''
})

// 处理搜索事件
const handleSearch = (formData: SearchFormData) => {
  // 将 GoodSearch 表单数据同步到页面搜索表单
  if (formData.supplier) {
    searchForm.supplierName = formData.supplier as string
  } else {
    searchForm.supplierName = ''
    searchForm.supplierId = ''
  }

  searchForm.orderNo = formData.number || ''
  searchForm.orderStartDate = formData.startTime || ''
  searchForm.orderEndDate = formData.endTime || ''
  searchForm.orderType = (formData.orderType as string) || ''
  searchForm.writeOffStatus = (formData.writeOffStatus as string) || ''

  ElMessage.success('搜索完成')
}

// 事件处理函数
const handleRefresh = () => {
  ElMessage.info('执行刷新操作')
  // 重置搜索条件
  handleResetSearch()
}

// 重置搜索
const handleResetSearch = () => {
  Object.assign(searchForm, {
    supplierName: '',
    supplierId: '',
    orderNo: '',
    orderType: '',
    orderStartDate: '',
    orderEndDate: '',
    writeOffStatus: ''
  })
  // 同时重置 GoodSearch 表单
  Object.assign(goodSearchForm.value, {
    supplier: null,
    number: '',
    startTime: '',
    endTime: '',
    orderType: '',
    writeOffStatus: ''
  })
  ElMessage.info('已重置搜索条件')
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

  originalTableData.value.forEach((item: PurchasePaymentItem) => {
    flatData.push({
      单据类型: item.orderType,
      所属组织: item.orgName,
      供应商: item.supplierName,
      单据时间: item.orderDate,
      单据编号: item.orderNo,
      单据金额: item.orderAmount,
      实际金额: item.actualAmount,
      单据付款: item.paidAmount,
      应付款余额: item.payableBalance,
      付款率: `${item.paymentRate}%`,
      核销状态: item.writeOffStatus,
      备注信息: item.remark
    })
  })

  return flatData
}

// 下载CSV文件
const downloadCSV = (data: any[]) => {
  if (data.length === 0) return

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
  link.setAttribute('download', `采购付款表_${new Date().toISOString().split('T')[0]}.csv`)
  link.style.visibility = 'hidden'

  document.body.appendChild(link)
  link.click()
  document.body.removeChild(link)
}

// 格式化金额显示
const formatCurrency = (value: number) => {
  return (
    '¥' +
    value.toLocaleString('zh-CN', {
      minimumFractionDigits: 2,
      maximumFractionDigits: 2
    })
  )
}

// 获取金额显示样式
const getAmountClass = (row: PurchasePaymentItem) => {
  return row.orderType === '采购退货单' ? 'negative-amount' : 'positive-amount'
}

// 采购付款表数据
const originalTableData = ref<PurchasePaymentItem[]>([
  {
    id: 1,
    orderType: '采购单',
    orgName: '总部',
    supplierName: '上海供应商A',
    orderDate: '2023-10-01',
    orderNo: 'CG20231001001',
    orderAmount: 27120,
    actualAmount: 27120,
    paidAmount: 15000,
    payableBalance: 12120,
    paymentRate: 55,
    writeOffStatus: '部分核销',
    remark: '首批采购'
  },
  {
    id: 2,
    orderType: '采购退货单',
    orgName: '总部',
    supplierName: '上海供应商A',
    orderDate: '2023-10-05',
    orderNo: 'CGTH20231005001',
    orderAmount: -2712,
    actualAmount: -2712,
    paidAmount: 0,
    payableBalance: -2712,
    paymentRate: 0,
    writeOffStatus: '未核销',
    remark: '质量问题退货'
  },
  {
    id: 3,
    orderType: '采购单',
    orgName: '分部',
    supplierName: '北京供应商B',
    orderDate: '2023-10-10',
    orderNo: 'CG20231010001',
    orderAmount: 42940,
    actualAmount: 42940,
    paidAmount: 42940,
    payableBalance: 0,
    paymentRate: 100,
    writeOffStatus: '已核销',
    remark: '正常采购'
  },
  {
    id: 4,
    orderType: '采购单',
    orgName: '分部',
    supplierName: '北京供应商B',
    orderDate: '2023-10-15',
    orderNo: 'CG20231015001',
    orderAmount: 19323,
    actualAmount: 19323,
    paidAmount: 10000,
    payableBalance: 9323,
    paymentRate: 52,
    writeOffStatus: '部分核销',
    remark: '追加采购'
  },
  {
    id: 5,
    orderType: '采购退货单',
    orgName: '总部',
    supplierName: '广州供应商C',
    orderDate: '2023-10-20',
    orderNo: 'CGTH20231020001',
    orderAmount: -1073.5,
    actualAmount: -1073.5,
    paidAmount: 0,
    payableBalance: -1073.5,
    paymentRate: 0,
    writeOffStatus: '未核销',
    remark: '规格不符退货'
  },
  {
    id: 6,
    orderType: '采购单',
    orgName: '总部',
    supplierName: '深圳供应商D',
    orderDate: '2023-10-25',
    orderNo: 'CG20231025001',
    orderAmount: 13418.75,
    actualAmount: 13418.75,
    paidAmount: 5000,
    payableBalance: 8418.75,
    paymentRate: 37,
    writeOffStatus: '部分核销',
    remark: '批量采购'
  },
  {
    id: 7,
    orderType: '采购单',
    orgName: '分部',
    supplierName: '杭州供应商E',
    orderDate: '2023-10-28',
    orderNo: 'CG20231028001',
    orderAmount: 6870.4,
    actualAmount: 6870.4,
    paidAmount: 6870.4,
    payableBalance: 0,
    paymentRate: 100,
    writeOffStatus: '已核销',
    remark: '包装材料采购'
  }
])

// 过滤后的表格数据
const filteredTableData = computed(() => {
  let result = [...originalTableData.value]

  // 根据供应商过滤
  if (searchForm.supplierName) {
    result = result.filter((item: PurchasePaymentItem) =>
      item.supplierName.includes(searchForm.supplierName)
    )
  }

  // 根据订单编号过滤
  if (searchForm.orderNo) {
    result = result.filter((item: PurchasePaymentItem) => item.orderNo.includes(searchForm.orderNo))
  }

  // 根据单据类型过滤
  if (searchForm.orderType) {
    result = result.filter((item: PurchasePaymentItem) => item.orderType === searchForm.orderType)
  }

  // 根据核销状态过滤
  if (searchForm.writeOffStatus) {
    result = result.filter(
      (item: PurchasePaymentItem) => item.writeOffStatus === searchForm.writeOffStatus
    )
  }

  // 根据单据日期范围过滤
  if (searchForm.orderStartDate && searchForm.orderEndDate) {
    result = result.filter((item: PurchasePaymentItem) => {
      const orderDate = new Date(item.orderDate)
      const startDate = new Date(searchForm.orderStartDate)
      const endDate = new Date(searchForm.orderEndDate)
      return orderDate >= startDate && orderDate <= endDate
    })
  }

  return result
})

// 计算应付款总余额
const payableTotalBalance = computed(() => {
  return filteredTableData.value.reduce(
    (sum: number, item: PurchasePaymentItem) => sum + item.payableBalance,
    0
  )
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

.action-btn {
  display: flex;
  align-items: center;
  gap: 4px;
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

.payable-balance {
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

/* .payable-amount {
  color: #e6a23c;
  border-color: #e6a23c;
  background-color: #fdf6ec;
} */

.amount-value:hover {
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
  border-color: #c0c4cc;
}

/* GoodSearch 组件样式调整 */
:deep(.good-search-custom .el-button) {
  display: flex;
  align-items: center;
  gap: 4px;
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
