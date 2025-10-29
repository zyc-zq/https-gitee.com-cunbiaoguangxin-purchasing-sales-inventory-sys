<template>
  <div class="inventory-summary area">
    <div class="layout">
      <!-- 使用 GoodSearchForm 组件 -->
      <GoodSearchForm 
        v-model="searchForm"
        :config="searchConfig"
        @search="handleSearch"
      />
      
      <el-button-group>
        <el-button @click="handleExport">导出</el-button>
        <el-button @click="handleReload">刷新</el-button>
      </el-button-group>
    </div>

    <el-divider></el-divider>

    <el-table
      :data="tableData"
      height="calc(100% - 90px)"
      border
      v-loading="loading"
    >
      <!-- 固定列：商品信息 -->
      <el-table-column 
        prop="goodsData.name" 
        label="商品名称" 
        align="center" 
        width="160px" 
        fixed="left"
      ></el-table-column>
      <el-table-column 
        prop="goodsData.number" 
        label="商品编号" 
        align="center" 
        width="120px"
      ></el-table-column>
      <el-table-column 
        prop="goodsData.spce" 
        label="规格型号" 
        align="center" 
        width="90px"
      ></el-table-column>
      <el-table-column 
        prop="unit" 
        label="单位" 
        align="center" 
        width="90px"
      ></el-table-column>

      <!-- 动态列：各仓库库存信息 -->
      <el-table-column 
        v-for="column in tableColumn" 
        :key="column.id"
        :label="column.name" 
        align="center"
      >
        <el-table-column 
          :prop="`wb_${column.id}.uct`" 
          label="成本" 
          align="center" 
          width="90px"
        >
          <template #default="{ row }">
            {{ formatNumber(row[`wb_${column.id}`]?.uct) }}
          </template>
        </el-table-column>
        <el-table-column 
          :prop="`wb_${column.id}.uns`" 
          label="数量" 
          align="center" 
          width="90px"
        >
          <template #default="{ row }">
            {{ formatNumber(row[`wb_${column.id}`]?.uns) }}
          </template>
        </el-table-column>
        <el-table-column 
          :prop="`wb_${column.id}.bct`" 
          label="总成本" 
          align="center" 
          width="90px"
        >
          <template #default="{ row }">
            {{ formatNumber(row[`wb_${column.id}`]?.bct) }}
          </template>
        </el-table-column>
      </el-table-column>

      <!-- 汇总列 -->
      <el-table-column label="汇总" align="center">
        <el-table-column 
          prop="balance.uct" 
          label="成本" 
          align="center" 
          width="90px"
        >
          <template #default="{ row }">
            {{ formatNumber(row.balance?.uct) }}
          </template>
        </el-table-column>
        <el-table-column 
          prop="balance.uns" 
          label="数量" 
          align="center" 
          width="90px"
        >
          <template #default="{ row }">
            {{ formatNumber(row.balance?.uns) }}
          </template>
        </el-table-column>
        <el-table-column 
          prop="balance.bct" 
          label="总成本" 
          align="center" 
          width="90px"
        >
          <template #default="{ row }">
            {{ formatNumber(row.balance?.bct) }}
          </template>
        </el-table-column>
      </el-table-column>
    </el-table>

    <el-pagination
      class="tablePagination"
      v-model:current-page="pagination.pageIndex"
      v-model:page-size="pagination.pageSize"
      :total="pagination.total"
      :page-sizes="[30, 60, 90, 150, 300]"
      :pager-count="5"
      layout="prev, pager, next, jumper, sizes, total"
      @size-change="handlePageSizeChange"
      @current-change="handlePageChange"
    >
    </el-pagination>

    <!-- 统计信息 -->
    <div class="table-summary">
      <span>总成本：{{ formatNumber(totalCost) }}</span>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, computed } from 'vue'
import { ElMessage } from 'element-plus'
import GoodSearchForm from '@/components/goodSearchConpoent'
import type { SearchFormData, GoodSearchConfig } from '@/components/goodSearchConpoent'
import axios from 'axios'

/**
 * 类型定义
 */
interface GoodsData {
  name: string
  number: string
  spce: string
}

interface WarehouseBalance {
  uct: number  // 单位成本
  uns: number  // 数量
  bct: number  // 总成本
}

interface TableRow {
  goodsData: GoodsData
  unit: string
  balance: WarehouseBalance
  [key: string]: any  // 动态仓库字段 wb_${id}
}

interface TableColumn {
  id: number | string
  name: string
}

/**
 * 搜索配置
 */
const searchConfig: GoodSearchConfig = {
  showGoods: true,
  showNumber: false,
  showSupplier: false,
  showCustomer: false,
  showBillDate: false,
  showArrivalDate: false,
  showUser: false,
  showPeople: false,
  showExamine: false,
  showState: false,
  showRemark: false,
  customFields: [
    {
      key: 'warehouse',
      type: 'select',
      label: '请选择仓库信息',
      options: []  // 将在初始化时从 store 加载
    },
    {
      key: 'time',
      type: 'date',
      label: '库存日期'
    }
  ]
}

/**
 * 响应式数据
 */
const searchForm = ref<SearchFormData>({
  goods: '',
  warehouse: [],
  time: getCurrentDate()
})

const tableData = ref<TableRow[]>([])
const tableColumn = ref<TableColumn[]>([])
const loading = ref(false)

const pagination = reactive({
  pageIndex: 1,
  pageSize: 30,
  total: 0
})

/**
 * 计算属性：总成本
 */
const totalCost = computed(() => {
  return tableData.value.reduce((sum, row) => {
    return sum + (row.balance?.bct || 0)
  }, 0)
})

/**
 * 初始化
 */
onMounted(() => {
  initWarehouseOptions()
  loadData(1)
})

/**
 * 获取当前日期
 */
function getCurrentDate(): string {
  const now = new Date()
  const year = now.getFullYear()
  const month = String(now.getMonth() + 1).padStart(2, '0')
  const day = String(now.getDate()).padStart(2, '0')
  return `${year}-${month}-${day}`
}

/**
 * 初始化仓库选项
 * 注意：这里需要根据实际的 store 结构调整
 */
function initWarehouseOptions() {
  // TODO: 从 store 或 API 获取仓库列表
  // 示例代码，需要根据实际情况调整
  /*
  import { useCommonStore } from '@/stores/common'
  const commonStore = useCommonStore()
  
  if (searchConfig.customFields) {
    const warehouseField = searchConfig.customFields.find(f => f.key === 'warehouse')
    if (warehouseField && commonStore.warehouseList) {
      warehouseField.options = commonStore.warehouseList.map(w => ({
        label: w.name,
        value: w.id
      }))
    }
  }
  */
}

/**
 * 加载数据
 */
async function loadData(page?: number) {
  if (page !== undefined) {
    pagination.pageIndex = page
  }

  loading.value = true

  try {
    const params = {
      page: pagination.pageIndex,
      limit: pagination.pageSize,
      goods: searchForm.value.goods,
      warehouse: searchForm.value.warehouse,
      time: searchForm.value.time
    }

    // TODO: 替换为实际的 API 地址
    const response = await axios.post('wrf/wbs', params)

    if (response.data.state === 'success') {
      tableData.value = response.data.info
      tableColumn.value = response.data.column
      pagination.total = response.data.count

      ElMessage.success('数据加载成功')
    } else if (response.data.state === 'error') {
      ElMessage.warning(response.data.info)
    }
  } catch (error) {
    console.error('加载数据失败:', error)
    ElMessage.error('服务器响应超时，请稍后重试')
  } finally {
    loading.value = false
  }
}

/**
 * 处理搜索
 */
function handleSearch(formData: SearchFormData) {
  searchForm.value = formData
  loadData(1)
}

/**
 * 处理页码变化
 */
function handlePageChange(page: number) {
  loadData(page)
}

/**
 * 处理每页条数变化
 */
function handlePageSizeChange() {
  loadData(1)
}

/**
 * 导出数据
 */
function handleExport() {
  ElMessage.success('导出数据请求中...')

  const params = new URLSearchParams()
  if (searchForm.value.goods) params.append('goods', searchForm.value.goods)
  if (searchForm.value.warehouse) {
    if (Array.isArray(searchForm.value.warehouse)) {
      searchForm.value.warehouse.forEach(w => params.append('warehouse[]', String(w)))
    } else {
      params.append('warehouse', String(searchForm.value.warehouse))
    }
  }
  if (searchForm.value.time) params.append('time', searchForm.value.time)

  setTimeout(() => {
    // TODO: 替换为实际的导出 API 地址
    const baseUrl = import.meta.env.VITE_API_BASE_URL || ''
    window.open(`${baseUrl}/wrf/wbsExports?${params.toString()}`)
  }, 1000)
}

/**
 * 刷新页面
 */
function handleReload() {
  searchForm.value = {
    goods: '',
    warehouse: [],
    time: getCurrentDate()
  }
  loadData(1)
  ElMessage.success('页面刷新成功')
}

/**
 * 格式化数字
 */
function formatNumber(value: number | undefined | null): string {
  if (value === undefined || value === null) return '-'
  return value.toFixed(2)
}
</script>

<style scoped lang="scss">
.inventory-summary {
  height: 100%;
  display: flex;
  flex-direction: column;

  .layout {
    display: flex;
    justify-content: space-between;
    align-items: center;
  }

  .table-summary {
    margin-top: 10px;
    padding: 10px;
    background-color: #f5f7fa;
    border-radius: 4px;
    font-weight: bold;
    
    span {
      margin-right: 20px;
    }
  }
}

.area {
  padding: 20px;
  box-sizing: border-box;
}

.tablePagination {
  margin-top: 10px;
  display: flex;
  justify-content: flex-end;
}
</style>

