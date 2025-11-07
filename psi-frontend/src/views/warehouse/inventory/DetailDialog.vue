<!--
 * @Author: f1-duanhong 1271736670@qq.com
 * @Date: 2025-10-29 07:56:03
 * @LastEditors: f1-duanhong 1271736670@qq.com
 * @LastEditTime: 2025-10-30 09:19:53
 * @FilePath: \psi-frontend\src\views\warehouse\inventory\DetailDialog.vue
 * @Description: 仓库管理-库存详情弹窗
-->
<template>
  <div class="stockDetail">
    <el-dialog
      v-model="dialog"
      title="库存详情"
      width="900px"
      @closed="handleClosed"
      :append-to-body="true"
      v-madeDialog
    >
      <!-- 使用 NormalTable 组件 -->
      <NormalTable
        height="380px"
        :tabdata="tableData"
        :tabdatacolumns="columns"
        :emptyText="'暂无库存记录'"
        @page-change="handlePageChange"
        @update:tabdata="handleTableDataUpdate"
      />
      <!-- 底部操作区域插槽 -->
      <template #footer>
        <div class="footer-button">
          <GoodSearchForm
            ref="searchFormRef"
            v-model="searchFormData"
            :config="searchConfig"
            placement="top-start"
            @search="handleSearch"
          />
          <el-button @click="handleExport">导出</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, computed, watch, nextTick } from 'vue'
import NormalTable from '@/components/normaltable/NormalTable.vue'
import GoodSearchForm from '@/components/goodSearchConpoent/GoodSearchForm.vue'
import type { PageDTO, MyTableColumn } from '@/components/normaltable/type'
import type { GoodSearchConfig, SearchFormData } from '@/components/goodSearchConpoent/type'
import { getInventoryDetailList, type DetailRequest } from '@/apis/warehouse/inventory/index'
import type { InventoryDetailDTO, InventoryList } from '@/apis/warehouse/inventory/type'
import { formatDateTime } from '@/utils/time'

// 定义导出数据类型
interface ExportData {
  searchParams: Record<string, unknown>
  tableData: InventoryDetailDTO[]
  goodsData?: InventoryList
  formData: SearchFormData
}

// 定义props
interface Props {
  visible: boolean
  goodsData?: InventoryList // 商品数据，用于获取库存详情
}

const props = withDefaults(defineProps<Props>(), {
  visible: false,
  goodsData: () => ({})
})

// 定义emits
const emit = defineEmits<{
  (event: 'update:visible', value: boolean): void
  (event: 'closed'): void
  (event: 'export', data: ExportData): void
}>()

// 弹窗显示状态
const dialog = computed({
  get: () => props.visible,
  set: (value: boolean) => emit('update:visible', value)
})

// 搜索表单数据
const searchFormData = ref<SearchFormData>({})

// 搜索配置 - 针对库存详情调整
const searchConfig = reactive<GoodSearchConfig>({
  // 隐藏不需要的字段
  showGoods: false,
  showNumber: false,
  showSupplier: false,
  showPeople: false,
  showBillDate: false,
  showArrivalDate: false,
  showUser: false,
  showExamine: false,
  showState: false,
  showRemark: false,

  // 自定义字段 - 针对库存详情
  customFields: [
    {
      key: 'documentNumber',
      label: '请输入单据编号',
      type: 'input'
    },
    {
      key: 'documentTypes',
      label: '请选择单据类型',
      type: 'select',
      multiple: true,
      options: [
        { label: '采购单', value: 'buy' },
        { label: '采购退货单', value: 'bre' },
        { label: '销售单', value: 'sell' },
        { label: '销售退货单', value: 'sre' },
        { label: '调拨单-出', value: 'swapOut' },
        { label: '调拨单-入', value: 'swapEnter' },
        { label: '其它入库单', value: 'entry' },
        { label: '其它出库单', value: 'extry' }
      ]
    },
    {
      key: 'startTime',
      label: '请输入开始日期',
      type: 'date'
    },
    {
      key: 'endTime',
      label: '请输入结束日期',
      type: 'date'
    }
  ],

  // 设置默认日期范围为30天
  defaultDays: 30
})

// 表格列定义 - 根据新的接口结构调整
const columns: MyTableColumn[] = [
  {
    prop: 'name',
    label: '所属组织',
    align: 'center',
    minWidth: '120',
    formatter: (row: InventoryDetailDTO) => {
      return row.costData?.frameData?.name || '-'
    }
  },
  {
    prop: 'time',
    label: '操作时间',
    align: 'center',
    minWidth: '150',
    formatter: (row: InventoryDetailDTO) => {
      return formatDateTime(row.time ?? null)
    }
  },
  {
    prop: 'type',
    label: '单据类型',
    align: 'center',
    minWidth: '120',
    formatter: (row: InventoryDetailDTO) => {
      const typeMap: Record<string, string> = {
        buy: '采购单',
        bre: '采购退货单',
        sell: '销售单',
        sre: '销售退货单',
        swapOut: '调拨单-出',
        swapEnter: '调拨单-入',
        entry: '其它入库单',
        extry: '其它出库单'
      }
      return typeMap[row.type || ''] || row.type || '-'
    }
  },
  {
    prop: 'number',
    label: '单据编号',
    align: 'center',
    minWidth: '200',
    formatter: (row: InventoryDetailDTO) => {
      return row.costData?.number || '-'
    }
  },
  {
    prop: 'direction',
    label: '操作类型',
    align: 'center',
    minWidth: '100',
    formatter: (row: InventoryDetailDTO) => {
      return row.direction === 1 ? '入库' : '出库'
    }
  },
  {
    prop: 'nums',
    label: '操作数量',
    align: 'center',
    minWidth: '100',
    formatter: (row: InventoryDetailDTO) => {
      const num = row.nums || 0
      const direction = row.direction
      const prefix = direction === 1 ? '+' : '-'
      return `${prefix}${num}`
    }
  }
]

// 表格数据
const tableData = reactive<PageDTO<InventoryDetailDTO>>({
  rows: [],
  total: 0,
  pageIndex: 1,
  pageSize: 20
})

// 搜索表单引用
const searchFormRef = ref()

// 搜索参数
const searchParams = ref<Record<string, any>>({})

// 监听弹窗打开
watch(dialog, (newVal) => {
  if (newVal) {
    // 弹窗打开时重置数据并加载
    resetTableData()
    nextTick(() => {
      loadTableData()
    })
  }
})

// 重置表格数据
function resetTableData() {
  tableData.pageIndex = 1
  tableData.pageSize = 20
  tableData.total = 0
  tableData.rows = []
  searchParams.value = {}

  // 重置搜索表单
  if (searchFormRef.value) {
    searchFormRef.value.resetForm()
  }
}

// 处理搜索
function handleSearch(formData: SearchFormData) {
  // 转换表单数据为搜索参数
  searchParams.value = {
    documentNumber: formData.documentNumber,
    documentTypes: formData.documentTypes,
    direction: formData.direction,
    startDate: formData.startTime ? new Date(formData.startTime) : undefined,
    endDate: formData.endTime ? new Date(formData.endTime) : undefined
  }

  tableData.pageIndex = 1 // 搜索时重置到第一页
  loadTableData()
}

// 处理表格数据更新
function handleTableDataUpdate(newData: PageDTO<InventoryDetailDTO>) {
  Object.assign(tableData, newData)
  loadTableData()
}

// 处理页面变化
function handlePageChange(pageData: PageDTO<InventoryDetailDTO>) {
  Object.assign(tableData, pageData)
  loadTableData()
}

// 加载表格数据
async function loadTableData() {
  try {
    // 构建请求参数
    const requestParams: DetailRequest = {
      goodsId: props.goodsData?.id || '', // 从商品数据获取商品ID
      attrId: '', // 默认查询主商品，不查询具体属性
      pageIndex: tableData.pageIndex,
      pageSize: tableData.pageSize,
      ...searchParams.value
    }

    console.log('加载库存详情数据:', requestParams)

    // 调用API接口
    const response = await getInventoryDetailList(requestParams)
    if (response.code === 200 && response.data) {
      tableData.rows = response.data.rows || []
      tableData.total = response.data.total || 0
    } else {
      console.error('获取库存详情失败:', response.message)
      tableData.rows = []
      tableData.total = 0
    }
  } catch (error) {
    console.error('加载库存详情失败:', error)
    tableData.rows = []
    tableData.total = 0
  }
}

// 处理导出
function handleExport() {
  const exportData: ExportData = {
    searchParams: searchParams.value,
    tableData: tableData.rows || [],
    goodsData: props.goodsData,
    formData: searchFormData.value
  }

  console.log('导出数据:', exportData)
  emit('export', exportData)

  // 实际导出逻辑
  // 1. 可以调用后端导出接口
  // 2. 或者前端生成Excel文件
}

// 处理弹窗关闭
function handleClosed() {
  emit('closed')
  resetTableData()
}

// 暴露方法给父组件
defineExpose({
  refresh: () => {
    loadTableData()
  },
  getTableData: () => tableData,
  getSearchParams: () => searchParams.value,
  getFormData: () => searchFormData.value
})
</script>

<style lang="scss" scoped>
/* 操作按钮浮动 */
.dialog-footer > span {
  float: left;
}
.footer-button {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
