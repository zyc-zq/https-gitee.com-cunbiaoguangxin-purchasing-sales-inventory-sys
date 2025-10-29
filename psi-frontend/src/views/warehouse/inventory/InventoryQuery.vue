<!--
 * @Author: f1-duanhong 1271736670@qq.com
 * @Date: 2025-10-26 01:49:50
 * @LastEditors: f1-duanhong 1271736670@qq.com
 * @LastEditTime: 2025-10-29 09:30:44
 * @FilePath: \psi-frontend\src\views\warehouse\inventory\InventoryQuery.vue
 * @Description: 仓库管理-库存查询主页面
-->
<template>
  <div class="stock area">
    <div class="layout">
      <SearchPopover v-model="searchFrom" @search="handleSearch(1)" />
      <el-button-group>
        <el-button @click="handleExport">导出</el-button>
        <el-button @click="handleReload">刷新</el-button>
      </el-button-group>
    </div>
    <el-divider />

    <NormalTable
      :tabdata="tablePageData"
      :taboperbtns="tableOperBtns"
      :istabexpand="false"
      :istabmultiple="false"
      :tabattr="tableAttr"
      @page-change="handlePageChange"
      @taboper-click="handleTableOperClick"
    >
      <!-- 多级表头定义 -->
      <template #columns>
        <el-table-column prop="goodsName" label="商品名称" width="160px" fixed="left" />
        <el-table-column prop="totalStock" label="库存数量" width="120px" />
        <el-table-column label="仓库">
          <template v-for="wh in tableColumn" :key="wh.warehouseId">
            <el-table-column
              :prop="`warehouse_${wh.warehouseId}.stockCount`"
              :label="wh.name"
              width="90px"
            />
          </template>
        </el-table-column>
        <el-table-column prop="stock" label="预警阈值" width="120px" />
        <el-table-column prop="goodsNumber" label="商品编号" width="160px" />
        <el-table-column prop="goodsSpec" label="规格型号" width="160px" />
        <el-table-column prop="categoryName" label="商品分类" width="120px" />
        <el-table-column prop="goodsBrand" label="商品品牌" width="120px" />
        <el-table-column prop="goodsUnit" label="商品单位" width="120px" />
        <el-table-column prop="goodsCode" label="商品条码" width="160px" />
        <el-table-column prop="remark" label="商品备注" width="160px" />

        <!-- 操作列 - 使用自定义模板 -->
        <el-table-column label="相关操作" align="center" min-width="100px" fixed="right">
          <template #default="scope">
            <el-button @click="showStockDetail(scope.row)" size="mini">详情</el-button>
          </template>
        </el-table-column>
      </template>

      <!-- 自定义单元格内容 -->
      <template #customercell="{ column, prop, row }">
        <!-- 仓库库存显示 -->
        <template v-if="prop.startsWith('warehouse_') && prop.endsWith('.stockCount')">
          <template v-if="row.hasOwnProperty('attr') && row.attr && row.attr.length > 0">
            <span>-</span>
          </template>
          <template v-else>
            {{ row[prop] }}
          </template>
        </template>

        <!-- 默认显示 -->
        <template v-else>
          {{ row[prop] }}
        </template>
      </template>
    </NormalTable>

    <!-- 库存详情弹窗 -->
    <DetailDialog v-if="stockDetailDialog.show" />
  </div>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import NormalTable from '@/components/normaltable/NormalTable.vue'
import type { MyTableOperationsBtn, PageDTO } from '@/components/normaltable/type'
import SearchPopover from './SearchPopover.vue'
import type { SearchForm } from './SearchPopover.vue'
import DetailDialog from './DetailDialog.vue' // 导入库存详情组件
import { getInventoryList } from '@/apis/warehouse/inventory/index'

// 响应式数据
const tableData = ref([])
const tableColumn = ref([])

// 库存详情弹窗
const stockDetailDialog = reactive({
  show: false,
  condition: null
})

// 分页数据 - 使用 NormalTable 的 PageDTO 格式
const tablePageData = reactive<PageDTO<any>>({
  rows: [],
  total: 0,
  pageIndex: 1,
  pageSize: 30
})

// 搜索表单
const searchFrom = ref<SearchForm>({
  goodsName: '',
  goodsNumber: '',
  goodsSpec: '',
  goodsCategoryId: '',
  goodsBrand: '',
  goodsCode: '',
  warehouseId: '',
  stockState: ''
})

// 表格属性配置
const tableAttr = reactive({
  'header-cell-style': { textAlign: 'center', backgroundColor: '#f5f7fa' },
  'cell-style': { textAlign: 'center' },
  height: 'calc(100vh - 250px)'
})

// 表格操作按钮配置（在使用columns插槽时，这个配置可能不会被使用）
const tableOperBtns = ref<MyTableOperationsBtn[]>([
  { text: '详情', evtname: 'detail', attr: { size: 'small', type: 'primary' } }
])

// 处理数据，将仓库记录转换为表格列数据
const processInventoryData = (data: any[]) => {
  return data.map((item) => {
    const processedItem = { ...item }

    // 处理仓库数据
    if (item.warehouseRecords && Array.isArray(item.warehouseRecords)) {
      item.warehouseRecords.forEach((wh) => {
        // 为每个仓库创建对应的属性
        processedItem[`warehouse_${wh.warehouseId}.stockCount`] = wh.stockCount
      })
    }

    return processedItem
  })
}

// 显示库存详情
const showStockDetail = (row: any) => {
  stockDetailDialog.condition = {
    goodsId: row.goodsId,
    goodsName: row.goodsName
  }
  stockDetailDialog.show = true
}

// 获取库存数据
const fetchInventoryData = async (): Promise<void> => {
  try {
    const params = {
      pageIndex: tablePageData.pageIndex,
      pageSize: tablePageData.pageSize,
      ...searchFrom.value
    }

    // 清理空值参数
    Object.keys(params).forEach((key) => {
      if (params[key] === '' || params[key] === null || params[key] === undefined) {
        delete params[key]
      }
    })

    const result = await getInventoryList(params)
    if (result.code === 200 && result.data) {
      // 处理数据格式
      const processedData = processInventoryData(result.data.rows || [])

      // 转换数据格式适配 NormalTable
      tablePageData.rows = processedData
      tablePageData.total = result.data.total || 0

      // 设置表格列（仓库列）
      if (result.data.warehouseColumns) {
        tableColumn.value = result.data.warehouseColumns
      }
    } else {
      ElMessage({
        type: 'warning',
        message: result.message || '获取库存数据失败'
      })
    }
  } catch (error) {
    ElMessage({
      type: 'error',
      message: '服务器响应超时!'
    })
    console.error('Error fetching inventory data:', error)
  }
}

// 搜索方法
const handleSearch = (resetPage?: number): void => {
  if (resetPage) {
    tablePageData.pageIndex = 1
  }
  fetchInventoryData()
}

// NormalTable 分页变化处理
const handlePageChange = (data: PageDTO<any>): void => {
  tablePageData.pageIndex = data.pageIndex
  tablePageData.pageSize = data.pageSize
  fetchInventoryData()
}

// NormalTable 操作按钮点击处理（在使用columns插槽时，这个事件可能不会被触发）
const handleTableOperClick = (index: number, row: any, evtname: string): void => {
  switch (evtname) {
    case 'detail':
      showStockDetail(row)
      break
    default:
      console.warn('未知的操作类型:', evtname)
  }
}

// 导出
const handleExport = (): void => {
  ElMessage({
    type: 'info',
    message: '导出功能开发中...'
  })
}

// 刷新
const handleReload = (): void => {
  fetchInventoryData()
  ElMessage({
    type: 'success',
    message: '页面刷新成功!'
  })
}

// 生命周期
onMounted(() => {
  fetchInventoryData()
})
</script>

<style scoped>
.layout {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
