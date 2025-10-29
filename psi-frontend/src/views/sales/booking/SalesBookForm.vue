<template>
  <div class="purchase-book-form-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <h2 class="page-title">销售订单报表</h2>
      <div class="header-actions">
        <el-button @click="handleClose" type="info" plain>关闭</el-button>
      </div>
    </div>

    <!-- 搜索条件区域 -->
    <div class="search-section">
      <div class="search-row">
        <div class="search-item">
          <label class="search-label">供应商</label>
          <el-input
            v-model="searchForm.supplier"
            placeholder="请输入供应商名称"
            clearable
            style="width: 200px"
          />
        </div>
        <div class="search-item">
          <label class="search-label">单据编号</label>
          <el-input
            v-model="searchForm.documentNumber"
            placeholder="请输入单据编号"
            clearable
            style="width: 200px"
          />
        </div>
        <div class="search-item">
          <label class="search-label">日期范围</label>
          <el-date-picker
            v-model="searchForm.dateRange"
            type="daterange"
            range-separator="-"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
            format="YYYY-MM-DD"
            value-format="YYYY-MM-DD"
            style="width: 280px"
          />
        </div>
        <div class="search-actions">
          <el-button type="primary" @click="handleSearch">查询</el-button>
          <el-button @click="handleReset">重置</el-button>
          <el-button type="success" @click="handleExport">导出</el-button>
        </div>
      </div>
    </div>

    <!-- 报表表格 -->
    <ReportButtonTable
      :columns="tableColumns"
      :data="filteredTableData"
      :total="filteredTableData.length"
      :current-page="currentPage"
      :page-size="pageSize"
      :loading="loading"
      :show-selection="true"
      :show-operations="true"
      :summary-data="summaryData"
      :row-logs="getRowLogs"
      @view="handleView"
      @delete="handleDelete"
      @edit="handleEdit"
      @search="handleSearch"
      @reset="handleReset"
      @export="handleExport"
      @refresh="handleRefresh"
      @sort-change="handleSortChange"
      @page-change="handlePageChange"
      @selection-change="handleSelectionChange"
    >
      <!-- 自定义状态列插槽 -->
      <template #status="{ row }">
        <el-tag v-if="row.status === 'pending'" type="warning">待审核</el-tag>
        <el-tag v-else-if="row.status === 'approved'" type="success">已审核</el-tag>
        <el-tag v-else-if="row.status === 'rejected'" type="danger">已驳回</el-tag>
        <el-tag v-else type="info">{{ row.status }}</el-tag>
      </template>

      <!-- 自定义金额列插槽，显示格式化的金额 -->
      <template #totalAmount="{ row }">
        <span class="amount-text">¥{{ row.totalAmount.toFixed(2) }}</span>
      </template>
    </ReportButtonTable>

    <!-- 查看详情弹窗 -->
    <el-dialog
      v-model="showDetailDialog"
      title="单据详情"
      width="80%"
      :close-on-click-modal="false"
    >
      <div v-if="currentRow" class="detail-content">
        <el-descriptions :column="2" border>
          <el-descriptions-item label="单据编号">{{
            currentRow.documentNumber
          }}</el-descriptions-item>
          <el-descriptions-item label="供应商">{{ currentRow.supplier }}</el-descriptions-item>
          <el-descriptions-item label="单据日期">{{
            currentRow.documentDate
          }}</el-descriptions-item>
          <el-descriptions-item label="状态">
            <el-tag v-if="currentRow.status === 'pending'" type="warning">待审核</el-tag>
            <el-tag v-else-if="currentRow.status === 'approved'" type="success">已审核</el-tag>
            <el-tag v-else-if="currentRow.status === 'rejected'" type="danger">已驳回</el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="商品数量">{{ currentRow.itemCount }}</el-descriptions-item>
          <el-descriptions-item label="总金额"
            >¥{{ currentRow.totalAmount.toFixed(2) }}</el-descriptions-item
          >
          <el-descriptions-item label="创建人">{{ currentRow.creator }}</el-descriptions-item>
          <el-descriptions-item label="创建时间">{{ currentRow.createTime }}</el-descriptions-item>
          <el-descriptions-item label="备注" :span="2">{{
            currentRow.remarks || '无'
          }}</el-descriptions-item>
        </el-descriptions>
      </div>
      <template #footer>
        <el-button @click="showDetailDialog = false">关闭</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, computed } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import ReportButtonTable from '@/components/report/reportButtonTable.vue'

// 路由
const router = useRouter()

// 搜索表单
const searchForm = reactive({
  supplier: '',
  documentNumber: '',
  dateRange: [] as string[]
})

// 分页数据
const currentPage = ref(1)
const pageSize = ref(30)
const loading = ref(false)

// 详情弹窗
const showDetailDialog = ref(false)
const currentRow = ref<any>(null)

// 表格列配置
const tableColumns = [
  {
    prop: 'documentNumber',
    label: '单据编号',
    width: '160px',
    sortable: true,
    align: 'left' as const
  },
  {
    prop: 'supplier',
    label: '供应商',
    minWidth: '200px',
    sortable: true,
    align: 'left' as const
  },
  {
    prop: 'documentDate',
    label: '单据日期',
    width: '120px',
    sortable: true,
    align: 'center' as const
  },
  {
    prop: 'status',
    label: '状态',
    width: '100px',
    sortable: true,
    align: 'center' as const,
    slot: 'status' // 使用自定义插槽
  },
  {
    prop: 'itemCount',
    label: '商品数量',
    width: '100px',
    sortable: true,
    align: 'center' as const
  },
  {
    prop: 'totalAmount',
    label: '总金额',
    width: '120px',
    sortable: true,
    align: 'right' as const,
    slot: 'totalAmount' // 使用自定义插槽
  },
  {
    prop: 'creator',
    label: '创建人',
    width: '100px',
    align: 'center' as const
  },
  {
    prop: 'createTime',
    label: '创建时间',
    width: '160px',
    sortable: true,
    align: 'center' as const
  },
  {
    prop: 'remarks',
    label: '备注',
    minWidth: '150px',
    align: 'left' as const
  }
]

// 模拟表格数据（实际应从后端获取）
const tableData = ref([
  {
    id: 1,
    documentNumber: 'CGDD2510262244385',
    supplier: '郑州方之花医药科技有限公司',
    documentDate: '2025-10-26',
    status: 'approved',
    itemCount: 5,
    totalAmount: 12500.0,
    creator: '张三',
    createTime: '2025-10-26 10:30:25',
    remarks: '紧急采购订单'
  },
  {
    id: 2,
    documentNumber: 'CGDD2510252144123',
    supplier: '北京华康医药有限公司',
    documentDate: '2025-10-25',
    status: 'pending',
    itemCount: 3,
    totalAmount: 8900.5,
    creator: '李四',
    createTime: '2025-10-25 14:20:18',
    remarks: '常规补货'
  },
  {
    id: 3,
    documentNumber: 'CGDD2510241944088',
    supplier: '上海康宁医疗器械公司',
    documentDate: '2025-10-24',
    status: 'approved',
    itemCount: 8,
    totalAmount: 25600.75,
    creator: '王五',
    createTime: '2025-10-24 09:15:42',
    remarks: '年度采购计划'
  },
  {
    id: 4,
    documentNumber: 'CGDD2510231844001',
    supplier: '广州健康药业集团',
    documentDate: '2025-10-23',
    status: 'rejected',
    itemCount: 2,
    totalAmount: 4200.0,
    creator: '赵六',
    createTime: '2025-10-23 16:45:30',
    remarks: '价格谈判中'
  },
  {
    id: 5,
    documentNumber: 'CGDD2510221743955',
    supplier: '深圳医疗设备供应商',
    documentDate: '2025-10-22',
    status: 'approved',
    itemCount: 6,
    totalAmount: 18300.25,
    creator: '孙七',
    createTime: '2025-10-22 11:20:15',
    remarks: '设备采购'
  }
])

// 过滤后的表格数据
const filteredTableData = computed(() => {
  let data = [...tableData.value]

  // 供应商筛选
  if (searchForm.supplier) {
    data = data.filter((item) =>
      item.supplier.toLowerCase().includes(searchForm.supplier.toLowerCase())
    )
  }

  // 单据编号筛选
  if (searchForm.documentNumber) {
    data = data.filter((item) =>
      item.documentNumber.toLowerCase().includes(searchForm.documentNumber.toLowerCase())
    )
  }

  // 日期范围筛选
  if (searchForm.dateRange && searchForm.dateRange.length === 2) {
    const [startDate, endDate] = searchForm.dateRange
    data = data.filter((item) => item.documentDate >= startDate && item.documentDate <= endDate)
  }

  return data
})

// 汇总数据
const summaryData = computed(() => {
  const total = filteredTableData.value.reduce((sum, item) => sum + item.totalAmount, 0)
  const count = filteredTableData.value.length

  return [
    { label: '单据数量', value: count },
    { label: '总金额', value: `¥${total.toFixed(2)}` }
  ]
})

/**
 * 获取行操作日志
 */
function getRowLogs(row: any) {
  // 模拟操作日志（实际应从后端获取）
  return [
    {
      time: row.createTime,
      user: row.creator,
      action: '创建单据'
    },
    {
      time: '2025-10-26 11:30:00',
      user: '审核员',
      action:
        row.status === 'approved' ? '审核通过' : row.status === 'rejected' ? '审核驳回' : '待审核'
    }
  ]
}

/**
 * 查询
 */
function handleSearch() {
  console.log('查询条件:', searchForm)
  loading.value = true

  // 模拟异步查询
  setTimeout(() => {
    loading.value = false
    ElMessage.success('查询成功')
  }, 500)
}

/**
 * 重置
 */
function handleReset() {
  searchForm.supplier = ''
  searchForm.documentNumber = ''
  searchForm.dateRange = []
  currentPage.value = 1
  ElMessage.info('已重置查询条件')
}

/**
 * 导出
 */
function handleExport() {
  ElMessage.success('导出功能开发中...')
  console.log('导出数据:', filteredTableData.value)
}

/**
 * 刷新
 */
function handleRefresh() {
  loading.value = true

  // 模拟数据刷新
  setTimeout(() => {
    loading.value = false
    ElMessage.success('数据已刷新')
  }, 500)
}

/**
 * 查看详情
 */
function handleView(row: any) {
  console.log('查看详情:', row)
  currentRow.value = row
  showDetailDialog.value = true
}

/**
 * 删除
 */
function handleDelete(rows: any[]) {
  console.log('删除数据:', rows)

  ElMessageBox.confirm(`确定要删除选中的 ${rows.length} 条数据吗？`, '删除确认', {
    type: 'warning',
    confirmButtonText: '确定',
    cancelButtonText: '取消'
  })
    .then(() => {
      // 模拟删除操作
      rows.forEach((row) => {
        const index = tableData.value.findIndex((item) => item.id === row.id)
        if (index !== -1) {
          tableData.value.splice(index, 1)
        }
      })
      ElMessage.success(`已删除 ${rows.length} 条数据`)
    })
    .catch(() => {
      // 取消删除
    })
}

/**
 * 编辑
 */
function handleEdit(row: any) {
  console.log('编辑数据:', row)
  ElMessage.info('编辑功能开发中...')
}

/**
 * 排序变化
 */
function handleSortChange(sort: any) {
  console.log('排序变化:', sort)
}

/**
 * 分页变化
 */
function handlePageChange(page: number, size: number) {
  currentPage.value = page
  pageSize.value = size
  console.log('分页变化:', page, size)
}

/**
 * 选择变化
 */
function handleSelectionChange(selection: any[]) {
  console.log('选中数据:', selection)
}

/**
 * 关闭页面
 */
function handleClose() {
  router.back()
}
</script>

<style scoped>
.purchase-book-form-page {
  padding: 20px;
  background-color: #f5f7fa;
  min-height: 100vh;
}

/* 页面标题 */
.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  padding: 16px 20px;
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.page-title {
  margin: 0;
  font-size: 20px;
  font-weight: 600;
  color: #303133;
}

.header-actions {
  display: flex;
  gap: 12px;
}

/* 搜索区域 */
.search-section {
  margin-bottom: 20px;
  padding: 20px;
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.search-row {
  display: flex;
  flex-wrap: wrap;
  gap: 16px;
  align-items: flex-end;
}

.search-item {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.search-label {
  font-size: 14px;
  color: #606266;
  font-weight: 500;
}

.search-actions {
  display: flex;
  gap: 8px;
  margin-left: auto;
}

/* 金额文本样式 */
.amount-text {
  color: #67c23a;
  font-weight: 500;
}

/* 详情内容 */
.detail-content {
  padding: 20px 0;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .search-row {
    flex-direction: column;
    align-items: stretch;
  }

  .search-actions {
    margin-left: 0;
    justify-content: flex-start;
  }
}
</style>
