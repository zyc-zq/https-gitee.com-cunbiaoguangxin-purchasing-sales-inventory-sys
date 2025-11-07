<template>
  <div class="purchase-book-form">
    <!-- 顶部操作栏 -->
    <div class="toolbar">
      <div class="toolbar-left">
        <!-- 左上角搜索组件 -->
        <GoodSearchForm
          :model-value="searchModel"
          @update:model-value="(val) => Object.assign(searchModel, val)"
          class="mr-8"
          @search="onGoodSearch"
          ref="goodSearchRef"
        />
      </div>
      <div class="toolbar-right">
        <div class="btn-join">
          <!-- 批量操作按钮组：当有选中项时显示 -->
          <template v-if="selected.length > 0">
            <el-popover
              class="btnGroupPopover"
              placement="bottom"
              popper-class="blockPopover"
              trigger="click"
            >
              <template #reference>
                <el-button type="info">操作</el-button>
              </template>
              <ul>
                <li @click="onBatchExamine(0)">审核</li>
                <li @click="onBatchExamine(1)">反审核</li>
              </ul>
            </el-popover>
            <el-button @click="onBatchDelete" type="info">删除</el-button>
          </template>
          <OperationButtons
            :show-add="false"
            :show-batch="true"
            :show-refresh="false"
            :table-columns="columns"
            @batch="onBatch"
            @import-data="onImportData"
          />
          <el-button :loading="refreshing" type="primary" @click="onRefresh">刷新</el-button>
        </div>
      </div>
    </div>

    <!-- 表格 + 固定横向滚动条 + 状态栏 -->
    <div class="table-section">
      <!-- 表格滚动容器 -->
      <div ref="tableWrapper" class="table-wrapper">
        <el-table
          ref="tableRef"
          :data="pagedData"
          border
          style="width: 100%"
          :header-cell-style="{ background: '#fafafa' }"
          @selection-change="handleSelectionChange"
        >
          <el-table-column fixed="left" type="selection" width="48" align="center" />

          <!-- 动态列 -->
          <el-table-column
            v-for="col in columns"
            :key="col.prop"
            :prop="col.prop"
            :label="col.label"
            :width="col.width"
            align="center"
            header-align="center"
            :show-overflow-tooltip="true"
          >
            <template #header="{ column }">
              <div class="header-sortable">
                <span class="col-title">{{ column.label }}</span>
                <div v-if="col.sortable" class="sort-vertical">
                  <el-icon
                    :class="{ active: sortKey === col.prop && sortOrder === 'asc' }"
                    title="升序"
                    @click.stop="sortTable(col.prop, 'asc')"
                    ><ArrowUp
                  /></el-icon>
                  <el-icon
                    :class="{ active: sortKey === col.prop && sortOrder === 'desc' }"
                    title="降序"
                    @click.stop="sortTable(col.prop, 'desc')"
                    ><ArrowDown
                  /></el-icon>
                </div>
              </div>
            </template>
          </el-table-column>

          <!-- 操作列：灰描边、黑白配、无缝拼接、更多仅图标 -->
          <el-table-column fixed="right" label="相关操作" width="170" align="center">
            <template #default="scope">
              <div class="op-row">
                <el-button size="small" class="op-btn op-gray" @click="openDetail(scope.row)"
                  >详情</el-button
                >
                <el-button size="small" class="op-btn op-gray" @click="onDelete(scope.row)"
                  >删除</el-button
                >
                <el-dropdown trigger="click">
                  <el-button size="small" class="op-btn op-gray op-more">
                    <el-icon><ArrowDown /></el-icon>
                  </el-button>
                  <template #dropdown>
                    <!-- 只展示信息，禁交互 -->
                    <el-dropdown-menu class="info-dropdown">
                      <el-dropdown-item>单据号：{{ scope.row.orderNo }}</el-dropdown-item>
                      <el-dropdown-item>供应商：{{ scope.row.supplier }}</el-dropdown-item>
                      <el-dropdown-item
                        >金额：{{ scope.row.amount.toLocaleString() }}</el-dropdown-item
                      >
                    </el-dropdown-menu>
                  </template>
                </el-dropdown>
              </div>
            </template>
          </el-table-column>
        </el-table>
        </div>

      <!-- 固定横向拖动条（紧贴状态栏上方；与表格联动） -->
      <div ref="xScroll" class="x-scroll scrollbar">
        <div ref="xInner" class="x-scroll-inner"></div>
        </div>

      <!-- 底部状态栏 -->
      <div class="status-bar">
        <div class="status-left">
          <el-pagination
            background
            layout="prev, pager, next, sizes, jumper, total"
            :total="tableData.length"
            v-model:current-page="currentPage"
            v-model:page-size="pageSize"
            :page-sizes="[10, 20, 30, 50, 100]"
          />
        </div>
        <div class="status-right">
          <span>总单据金额：{{ totalAmount.toLocaleString() }}</span>
          <span class="ml-24">总实际金额：{{ totalRealAmount.toLocaleString() }}</span>
        </div>
      </div>
    </div>
    <PurchaseBookDetailDialog
      v-model:visible="detailVisible"
      :record="currentRow"
      @save="handleDetailSave"
    />
  </div>
</template>

<script setup lang="ts">
import {
  ref,
  reactive,
  computed,
  onMounted,
  onBeforeUnmount,
  nextTick,
  defineAsyncComponent
} from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { ArrowUp, ArrowDown } from '@element-plus/icons-vue'
import PurchaseBookDetailDialog from './PurchaseBookDetailDialog.vue'

/** 外部组件 */
import GoodSearchForm from '@/components/goodSearchConpoent/GoodSearchForm.vue'
import OperationButtons from '@/components/operationbuttons/OperationButtons.vue'

const detailVisible = ref(false)
const currentRow = ref<RowData | null>(null)

const openDetail = (row: RowData) => {
  currentRow.value = row
  detailVisible.value = true
}
const handleDetailSave = (payload: any) => {
  // 这里按需把修改回写到表格或提交后端
  // 示例：仅提示并关闭
  ElMessage.success('详情已保存（示例）')
  detailVisible.value = false
}

interface RowData {
  org: string
  supplier: string
  date: string
  orderNo: string
  amount: number
  realAmount: number
  arrivalDate: string
  contact: string
  auditStatus: string
  stockStatus: string
  maker: string
  remark: string
}

/* 示例数据 */
const tableData = ref<RowData[]>([
  {
    org: '默认组织',
    supplier: '郑州方之花医药科技有限公司',
    date: '2025-10-26',
    orderNo: 'CGDD2510262244385',
    amount: 12500,
    realAmount: 12500,
    arrivalDate: '',
    contact: '张三',
    auditStatus: '已审核',
    stockStatus: '未入库',
    maker: '管理员',
    remark: '紧急采购订单'
  },
  {
    org: '默认组织',
    supplier: '北京华康医药有限公司',
    date: '2025-10-25',
    orderNo: 'CGDD2510252144123',
    amount: 8900,
    realAmount: 8900,
    arrivalDate: '',
    contact: '李四',
    auditStatus: '已审核',
    stockStatus: '已入库',
    maker: '管理员',
    remark: '常规补货'
  },
  {
    org: '默认组织',
    supplier: '上海康宁医疗器械公司',
    date: '2025-10-24',
    orderNo: 'CGDD2510241944088',
    amount: 25600,
    realAmount: 25600,
    arrivalDate: '',
    contact: '王五',
    auditStatus: '未审核',
    stockStatus: '未入库',
    maker: '管理员',
    remark: '年度采购计划'
  }
])

const columns = [
  { prop: 'org', label: '所属组织', width: 120 },
  { prop: 'supplier', label: '供应商', width: 180 },
  { prop: 'date', label: '单据时间', width: 130, sortable: true },
  { prop: 'orderNo', label: '单据编号', width: 200, sortable: true },
  { prop: 'amount', label: '单据金额', width: 130, sortable: true },
  { prop: 'realAmount', label: '实际金额', width: 130, sortable: true },
  { prop: 'arrivalDate', label: '到货日期', width: 130 },
  { prop: 'contact', label: '关联人员', width: 120 },
  { prop: 'auditStatus', label: '审核状态', width: 100 },
  { prop: 'stockStatus', label: '入库状态', width: 100 },
  { prop: 'maker', label: '制单人', width: 100 },
  { prop: 'remark', label: '备注信息', width: 180 }
]

/* 选择 / 排序 */
const selected = ref<RowData[]>([])
const handleSelectionChange = (rows: RowData[]) => {
  selected.value = rows
}

const sortKey = ref<string>('')
const sortOrder = ref<'asc' | 'desc' | ''>('')
const sortTable = (key: string, order: 'asc' | 'desc') => {
  sortKey.value = key
  sortOrder.value = order
  tableData.value.sort((a, b) => {
    const va = a[key as keyof RowData] as any
    const vb = b[key as keyof RowData] as any
    if (order === 'asc') return va > vb ? 1 : va < vb ? -1 : 0
    return va < vb ? 1 : va > vb ? -1 : 0
  })
}

/* 合计 / 分页 */
const totalAmount = computed(() => tableData.value.reduce((s, r) => s + (r.amount || 0), 0))
const totalRealAmount = computed(() => tableData.value.reduce((s, r) => s + (r.realAmount || 0), 0))
const currentPage = ref(1)
const pageSize = ref(10)
const pagedData = computed(() => {
  const s = (currentPage.value - 1) * pageSize.value
  return tableData.value.slice(s, s + pageSize.value)
})

/** ---------------- 搜索组件对接（本地筛选） ---------------- */
type SearchFormData = {
  goods?: string
  number?: string
  supplier?: any
  people?: any
  user?: any
  startTime?: string
  endTime?: string
  startArrival?: string
  endArrival?: string
  examine?: number | string // 1 未审核，2 已审核
  state?: number | string // 1 未入库 / 2 部分入库 / 3 已入库 / 4 关闭
  data?: string // 备注
  [k: string]: any
}
const searchModel = reactive<SearchFormData>({})
const goodSearchRef = ref<InstanceType<typeof GoodSearchForm> | null>(null)

const originalAllData = ref<RowData[]>([])

const toTime = (d?: string) => (d ? new Date(d).getTime() : NaN)
const toText = (v: any) => {
  if (v == null) return ''
  if (typeof v === 'object') return v.label || v.name || v.text || String(v.id ?? '')
  return String(v)
}
const includes = (src?: string, kw?: string) =>
  (src ?? '').toLowerCase().includes((kw ?? '').trim().toLowerCase())

const examineMap: Record<string | number, string> = { 1: '未审核', 2: '已审核' }
const stockMap: Record<string | number, string> = {
  1: '未入库',
  2: '部分入库',
  3: '已入库',
  4: '关闭'
}

const applyLocalFilter = (cond: SearchFormData) => {
  const list = originalAllData.value.filter((row) => {
    // goods：当前无商品字段，这里用 remark 兜底模糊
    if (cond.goods && !includes(row.remark, cond.goods)) return false
    if (cond.number && !includes(row.orderNo, cond.number)) return false
    if (cond.supplier && !includes(row.supplier, toText(cond.supplier))) return false
    if (cond.people && !includes(row.contact, toText(cond.people))) return false
    if (cond.user && !includes(row.maker, toText(cond.user))) return false
    if (cond.examine && row.auditStatus !== examineMap[cond.examine]) return false
    if (cond.state && row.stockStatus !== stockMap[cond.state]) return false

    // 单据时间
    if (cond.startTime) {
      const t = toTime(row.date)
      if (!isNaN(t) && t < toTime(cond.startTime)) return false
    }
    if (cond.endTime) {
      const t = toTime(row.date)
      const e = toTime(cond.endTime)
      if (!isNaN(t) && !isNaN(e) && t > new Date(e).setHours(23, 59, 59, 999)) return false
    }

    // 到货日期
    if (cond.startArrival) {
      const t = toTime(row.arrivalDate)
      if (isNaN(t) || t < toTime(cond.startArrival)) return false
    }
    if (cond.endArrival) {
      const t = toTime(row.arrivalDate)
      const e = toTime(cond.endArrival)
      if (isNaN(t) || (!isNaN(e) && t > new Date(e).setHours(23, 59, 59, 999))) return false
    }

    // 备注
    if (cond.data && !includes(row.remark, cond.data)) return false

    // 透传自定义字段（GoodSearchForm 若有 customFields）
    for (const k in cond) {
      if (
        ![
          'goods',
          'number',
          'supplier',
          'people',
          'user',
          'startTime',
          'endTime',
          'startArrival',
          'endArrival',
          'examine',
          'state',
          'data'
        ].includes(k)
      ) {
        const v = cond[k]
        if (v == null || v === '') continue
        if (!includes(row.remark, toText(v))) return false
      }
    }
    return true
  })

  tableData.value = list
  currentPage.value = 1
}

const onGoodSearch = (payload: SearchFormData) => {
  applyLocalFilter(payload && Object.keys(payload).length ? payload : searchModel)
}

/** ---------------- 批量/导入/刷新 ---------------- */
const refreshing = ref(false)
const onRefresh = () => {
  if (refreshing.value) return
  refreshing.value = true
  setTimeout(() => {
    // 恢复原始数据 + 重置分页
    tableData.value = JSON.parse(JSON.stringify(originalAllData.value))
    currentPage.value = 1
    // 重置搜索组件
    goodSearchRef.value?.resetForm?.()
    refreshing.value = false
    ElMessage.success('已刷新')
  }, 700)
}

const onBatch = () => {
  ElMessage.info('打开批量操作窗口')
}

/** 承接 OperationButtons 的导入数据 */
const onImportData = (rows: any[]) => {
  // 根据你表的结构，尽量做字段映射；这里示例仅做最小合并处理
  // 假设导入的字段名与 columns 的 prop 一致
  const mapped = rows.map((r, i) => ({
    org: r.org ?? '默认组织',
    supplier: r.supplier ?? r.供应商 ?? '导入供应商' + (i + 1),
    date: r.date ?? r.单据时间 ?? new Date().toISOString().slice(0, 10),
    orderNo: r.orderNo ?? r.单据编号 ?? 'CGDD' + Date.now() + i,
    amount: Number(r.amount ?? r.单据金额 ?? 0),
    realAmount: Number(r.realAmount ?? r.实际金额 ?? r.amount ?? 0),
    arrivalDate: r.arrivalDate ?? r.到货日期 ?? '',
    contact: r.contact ?? r.关联人员 ?? '',
    auditStatus: r.auditStatus ?? r.审核状态 ?? '未审核',
    stockStatus: r.stockStatus ?? r.入库状态 ?? '未入库',
    maker: r.maker ?? r.制单人 ?? '导入',
    remark: r.remark ?? r.备注信息 ?? ''
  })) as RowData[]

  // 合并到数据源
  tableData.value = [...tableData.value, ...mapped]
  originalAllData.value = JSON.parse(JSON.stringify(tableData.value))
  ElMessage.success(`已导入 ${mapped.length} 条记录`)
}

/* 删除 */
const onDelete = (row: RowData) => {
  ElMessageBox.confirm(`确定删除单据【${row.orderNo}】吗？`, '提示', {
      type: 'warning',
    confirmButtonText: '删除',
      cancelButtonText: '取消'
  })
    .then(() => {
      const i = tableData.value.findIndex((r) => r.orderNo === row.orderNo)
      if (i > -1) tableData.value.splice(i, 1)
      // 更新原始集合，避免刷新后"复活"
      originalAllData.value = JSON.parse(JSON.stringify(tableData.value))
      ElMessage.success('删除成功')
    })
    .catch(() => {})
}

/* 批量审核/反审核 */
const onBatchExamine = (type: 0 | 1) => {
  // type: 0=审核, 1=反审核
  const validRows: RowData[] = []
  
  selected.value.forEach((row) => {
    const currentStatus = row.auditStatus
    // 审核：只处理未审核的
    if (type === 0 && currentStatus === '未审核') {
      validRows.push(row)
    }
    // 反审核：只处理已审核的
    if (type === 1 && currentStatus === '已审核') {
      validRows.push(row)
    }
  })

  if (validRows.length === 0) {
    ElMessage.warning('无可操作单据！')
    return
  }

  // 执行批量操作
  validRows.forEach((row) => {
    row.auditStatus = type === 0 ? '已审核' : '未审核'
  })

  // 更新原始集合
  originalAllData.value = JSON.parse(JSON.stringify(tableData.value))
  
  // 清空选中项
  selected.value = []
  if (tableRef.value) {
    tableRef.value.clearSelection()
  }

  ElMessage.success(`操作成功！共处理 ${validRows.length} 条单据`)
}

/* 批量删除 */
const onBatchDelete = () => {
  if (selected.value.length === 0) {
    ElMessage.warning('未选择要删除的数据！')
    return
  }

  ElMessageBox.confirm(
    `确定删除选中的 ${selected.value.length} 条单据吗？`,
    '提示',
    {
      type: 'warning',
      confirmButtonText: '删除',
      cancelButtonText: '取消'
    }
  )
    .then(() => {
      // 获取要删除的单据编号
      const orderNos = selected.value.map((r) => r.orderNo)
      
      // 从数据中删除
      tableData.value = tableData.value.filter((r) => !orderNos.includes(r.orderNo))
      
      // 更新原始集合
      originalAllData.value = JSON.parse(JSON.stringify(tableData.value))
      
      // 清空选中项
      selected.value = []
      if (tableRef.value) {
        tableRef.value.clearSelection()
      }

      ElMessage.success(`删除成功！共删除 ${orderNos.length} 条单据`)
    })
    .catch(() => {})
}

/* —— 固定横向滚动条：仅显示这一个，隐藏表格内部横向条 —— */
const tableRef = ref()
const tableWrapper = ref<HTMLElement | null>(null)
const bodyWrapper = ref<HTMLElement | null>(null)
const headerWrapper = ref<HTMLElement | null>(null)

const xScroll = ref<HTMLElement | null>(null)
const xInner = ref<HTMLElement | null>(null)
let ro: ResizeObserver | null = null

const setWidths = () => {
  if (!bodyWrapper.value || !xInner.value) return
  xInner.value.style.width = bodyWrapper.value.scrollWidth + 'px'
}

const bodyScroll = () => {
  if (!xScroll.value || !bodyWrapper.value) return
  if (xScroll.value.scrollLeft !== bodyWrapper.value.scrollLeft) {
    xScroll.value.scrollLeft = bodyWrapper.value.scrollLeft
  }
  if (headerWrapper.value) headerWrapper.value.scrollLeft = bodyWrapper.value.scrollLeft
}

const xScrollScroll = () => {
  if (!xScroll.value || !bodyWrapper.value) return
  if (bodyWrapper.value.scrollLeft !== xScroll.value.scrollLeft) {
    bodyWrapper.value.scrollLeft = xScroll.value.scrollLeft
    if (headerWrapper.value) headerWrapper.value.scrollLeft = xScroll.value.scrollLeft
  }
}

onMounted(async () => {
  // 备份原始数据用于重置
  originalAllData.value = JSON.parse(JSON.stringify(tableData.value))

  await nextTick()
  const tableEl = (tableRef.value?.$el ?? null) as HTMLElement | null
  bodyWrapper.value = tableEl?.querySelector('.el-table__body-wrapper') as HTMLElement | null
  headerWrapper.value = tableEl?.querySelector('.el-table__header-wrapper') as HTMLElement | null

  if (bodyWrapper.value) {
    bodyWrapper.value.addEventListener('scroll', bodyScroll, { passive: true })
  }
  if (xScroll.value) {
    xScroll.value.addEventListener('scroll', xScrollScroll, { passive: true })
  }
  setWidths()
  if (bodyWrapper.value) {
    ro = new ResizeObserver(() => setWidths())
    ro.observe(bodyWrapper.value)
  }
})

onBeforeUnmount(() => {
  if (bodyWrapper.value) bodyWrapper.value.removeEventListener('scroll', bodyScroll)
  if (xScroll.value) xScroll.value.removeEventListener('scroll', xScrollScroll)
  if (ro && bodyWrapper.value) ro.unobserve(bodyWrapper.value)
  ro = null
})
</script>

<style scoped>
/* 批量 + 刷新贴合为一组 */
.btn-join {
  display: inline-flex;
  align-items: center;
}

/* 相邻边界合并成 1px，无缝贴合 */
.btn-join > * + * {
  margin-left: -1px;
}

/* 统一圆角：中间不圆角，仅两端有圆角 */
.btn-join :deep(.el-button) {
  border-radius: 0;
}
.btn-join :deep(.el-button:first-child) {
  border-top-left-radius: 4px;
  border-bottom-left-radius: 4px;
}
.btn-join :deep(.el-button:last-child) {
  border-top-right-radius: 4px;
  border-bottom-right-radius: 4px;
}

:root {
  --status-h: 20px;
} /* 状态栏高度（同步 x-scroll 粘附位置） */

.purchase-book-form {
  display: flex;
  flex-direction: column;
  min-height: 100vh;
  background: #fff;
}

/* 顶部工具栏 */
.toolbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px;
}

/* 主体布局 */
.table-section {
  flex: 1 1 auto;
  min-height: 0;
  display: flex;
  flex-direction: column;
  position: relative;
}
.table-wrapper {
  flex: 1 1 auto;
  min-height: 0;
  overflow-y: auto;
  overflow-x: hidden;
  padding-bottom: 14px;
  border-bottom: 1px solid #ebeef5;
}

/* ——隐藏表格自带横向滚动条—— */
.table-wrapper :deep(.el-table__body-wrapper) {
  overflow-x: hidden !important;
}
.table-wrapper :deep(.el-table__header-wrapper) {
  overflow: hidden !important;
}

/* 固定横向拖动条（紧贴状态栏上方） */
.x-scroll {
  position: absolute;
  left: 0;
  right: 0;
  bottom: var(--status-h);
  z-index: 6;
  height: 12px;
  overflow-x: auto;
  overflow-y: hidden;
  background: #f0f2f5;
  border-top: 1px solid #ebeef5;
}
.x-scroll-inner {
  height: 1px;
}

/* 统一滚动条样式（横/纵一致） */
.scrollbar::-webkit-scrollbar,
.table-wrapper::-webkit-scrollbar {
  height: 12px;
  width: 12px;
}
.scrollbar::-webkit-scrollbar-track,
.table-wrapper::-webkit-scrollbar-track {
  background: #f0f2f5;
  border-radius: 6px;
}
.scrollbar::-webkit-scrollbar-thumb,
.table-wrapper::-webkit-scrollbar-thumb {
  background: #c0c4cc;
  border-radius: 6px;
  border: 2px solid #f0f2f5;
}
.scrollbar::-webkit-scrollbar-thumb:hover,
.table-wrapper::-webkit-scrollbar-thumb:hover {
  background: #a8abb2;
}

/* 表头：列名 + 垂直排序箭头（列名右侧上下排列） */
.header-sortable {
  display: inline-flex;
  align-items: center;
  justify-content: center;
}
.col-title {
  white-space: nowrap;
}
.sort-vertical {
  display: inline-flex;
  flex-direction: column;
  margin-left: 4px;
  line-height: 10px;
}
.sort-vertical .el-icon {
  font-size: 14px;
  color: #c0c4cc;
  cursor: pointer;
}
.sort-vertical .el-icon.active {
  color: #409eff;
}

/* 相关操作三按钮：灰描边、黑白配、无缝拼接、hover 蓝高亮 */
.op-row {
  display: inline-flex;
  align-items: center;
  justify-content: center;
}

/* 通用按钮外观 */
.op-btn {
  height: 28px;
  line-height: 26px;
  background: #fff;
  color: #606266;
  border: 1px solid #dcdfe6;
  border-radius: 0;
  padding: 0 10px;
  transition: all 0.15s ease;
}
/* 消除相邻边框双线，确保删除与下拉"贴合"（el-dropdown 也参与） */
.op-row > * + * {
  margin-left: -1px;
}
.op-btn + .op-btn {
  margin-left: -1px;
}

/* 仅两端保留圆角：第一个按钮左圆角，最后一个按钮右圆角 */
.op-row > :first-child .op-btn,
.op-row > :first-child.op-btn {
  border-top-left-radius: 4px;
  border-bottom-left-radius: 4px;
}
/* 下拉按钮去左圆角 */
:deep(.op-row .el-dropdown .el-button) {
  border-radius: 0 !important;
}
/* 下拉按钮位于末端时给右圆角 */
:deep(.op-row .el-dropdown:last-child .el-button) {
  border-top-right-radius: 4px !important;
  border-bottom-right-radius: 4px !important;
}

/* hover / focus 高亮 */
.op-btn:hover,
.op-btn:focus {
  border-color: #409eff;
  color: #409eff;
}
:deep(.op-row .el-dropdown .el-button:hover),
:deep(.op-row .el-dropdown .el-button:focus) {
  border-color: #409eff;
  color: #409eff;
}

/* 下拉菜单仅展示：不可交互 */
.info-dropdown {
  pointer-events: none;
}

/* 底部状态栏（贴底） */
.status-bar {
  position: sticky;
  bottom: 0;
  z-index: 5;
  display: flex;
  align-items: center;
  justify-content: space-between;
  background: #f7f8fa;
  border-top: 1px solid #ebeef5;
  height: var(--status-h);
  padding: 4px 10px;
}
.status-right {
  font-size: 13px;
  color: #606266;
}
.ml-24 {
  margin-left: 24px;
}

/* 小工具类 */
.mr-8 {
  margin-right: 8px;
}
</style>
