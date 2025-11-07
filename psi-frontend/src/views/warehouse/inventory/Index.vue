<!--
 * @Author: f1-duanhong 1271736670@qq.com
 * @Date: 2025-10-26 01:49:50
 * @LastEditors: f1-duanhong 1271736670@qq.com
 * @LastEditTime: 2025-11-03 20:56:20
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
        <el-table-column prop="name" label="商品名称" min-width="220px" fixed="left" />
        <el-table-column prop="totalStock" label="库存数量" min-width="120px" />
        <el-table-column label="仓库">
          <template v-for="wh in tableColumn" :key="wh.warehouseId">
            <el-table-column
              :prop="`warehouse_${wh.warehouseId}.stockNum`"
              :label="wh.name"
              min-width="90px"
            />
          </template>
        </el-table-column>
        <el-table-column prop="threshold" label="预警阈值" min-width="120px" />
        <el-table-column prop="number" label="商品编号" min-width="160px" />
        <el-table-column prop="spec" label="规格型号" min-width="160px" />
        <el-table-column prop="categoryData.name" label="商品分类" min-width="120px" />
        <el-table-column prop="brand" label="商品品牌" min-width="120px" />
        <el-table-column prop="unit" label="商品单位" min-width="120px" />
        <el-table-column prop="code" label="商品条码" min-width="160px" />
        <el-table-column prop="remark" label="商品备注" min-width="160px" />

        <!-- 操作列 - 使用自定义模板 -->
        <el-table-column label="相关操作" min-width="100px" fixed="right">
          <template #default="scope">
            <el-button @click="showStockDetail(scope.row)">详情</el-button>
          </template>
        </el-table-column>
      </template>

      <!-- 自定义单元格内容 -->
      <template #customercell="{ column, prop, row }">
        <!-- 仓库库存显示 -->
        <template v-if="prop.startsWith('warehouse_') && prop.endsWith('.stockNum')">
          <template v-if="row.hasOwnProperty('attrs') && row.attrs && row.attrs.length > 0">
            <span>-</span>
          </template>
          <template v-else>
            {{ row[prop] }}
          </template>
        </template>

        <!-- 商品分类显示 -->
        <template v-else-if="prop === 'categoryData.name'">
          {{ row.categoryData?.name || '-' }}
        </template>

        <!-- 辅助属性名称显示 -->
        <template v-else-if="prop === 'name' && row.hasOwnProperty('pid')">
          <span style="color: #909399">└─ {{ row.attrName || row.name }}</span>
        </template>

        <!-- 辅助属性编号显示 -->
        <template v-else-if="prop === 'number' && row.hasOwnProperty('pid')">
          <span style="color: #909399">{{ row.attrCode || '-' }}</span>
        </template>

        <!-- 辅助属性库存显示 -->
        <template v-else-if="prop === 'totalStock' && row.hasOwnProperty('pid')">
          <span style="color: #909399">{{ row.totalStock || '-' }}</span>
        </template>

        <!-- 默认显示 -->
        <template v-else>
          {{ row[prop] || '-' }}
        </template>
      </template>
    </NormalTable>

    <!-- 库存详情弹窗 -->
    <DetailDialog
      v-model:visible="stockDetailDialog.visible"
      :goods-data="stockDetailDialog.goodsData"
      @closed="handleDetailDialogClose"
      @export="handleDetailExport"
    />
  </div>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import NormalTable from '@/components/normaltable/NormalTable.vue'
import type { MyTableOperationsBtn, PageDTO } from '@/components/normaltable/type'
import SearchPopover from './SearchPopover.vue'

// 定义搜索表单类型
interface SearchForm {
  goodsName?: string
  goodsNumber?: string
  goodsSpec?: string
  goodsCategoryId?: string
  goodsBrand?: string
  goodsCode?: string
  warehouseId?: string
  stockState?: string
}
import DetailDialog from './DetailDialog.vue'
import { getInventoryList } from '@/apis/warehouse/inventory/index'
import type {
  InventoryList,
  WarehouseDto,
  CommodityAttributeDto
} from '@/apis/warehouse/inventory/type'

// 响应式数据
interface TableColumn {
  warehouseId?: string
  name?: string
  key?: string
}
const tableColumn = ref<TableColumn[]>([])

// 库存详情弹窗
const stockDetailDialog = reactive({
  visible: false,
  goodsData: null as any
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
  'tree-props': { children: 'attrs' }, // 修改为 attrs，匹配接口字段名
  'row-key': 'id' // 设置行key为id
})

// 表格操作按钮配置
const tableOperBtns = ref<MyTableOperationsBtn[]>([
  { text: '详情', evtname: 'detail', attr: { size: 'small', type: 'primary' } }
])

// 处理数据，将仓库记录转换为表格列数据
function processInventoryData(data: InventoryList[]) {
  return data.map(function (item) {
    const processedItem: Record<string, any> = {
      ...item,
      // 添加商品ID字段，用于详情弹窗
      goodsId: item.id,
      // 确保attrs存在
      attrs: item.attrs || []
    }

    // 处理仓库数据
    if (item.warehouses && Array.isArray(item.warehouses)) {
      item.warehouses.forEach(function (wh: WarehouseDto) {
        // 为每个仓库创建对应的属性
        if (wh.warehouseId) {
          processedItem[`warehouse_${wh.warehouseId}.stockNum`] = wh.stockNum
        }
      })
    }

    // 处理辅助属性的仓库数据
    if (item.attrs && Array.isArray(item.attrs)) {
      processedItem.attrs = item.attrs.map(function (attr: CommodityAttributeDto) {
        const processedAttr: Record<string, any> = {
          ...attr,
          // 设置父级ID用于树形结构
          pid: item.id,
          // 辅助属性使用attrName作为显示名称
          name: attr.attrName,
          // 辅助属性使用attrCode作为编号
          number: attr.attrCode,
          // 辅助属性没有分类、品牌等信息
          categoryData: null,
          brand: '-',
          spec: '-',
          unit: '-',
          code: '-',
          remark: '-',
          threshold: '-'
        }

        // 处理辅助属性的仓库数据
        if (attr.warehouses && Array.isArray(attr.warehouses)) {
          attr.warehouses.forEach(function (wh: WarehouseDto) {
            if (wh.warehouseId) {
              processedAttr[`warehouse_${wh.warehouseId}.stockNum`] = wh.stockNum
            }
          })
        }

        return processedAttr
      })
    }

    return processedItem
  })
}

// 显示库存详情
function showStockDetail(row: any) {
  console.log('显示详情:', row)

  // 如果是辅助属性，则显示其父级商品的详情
  const goodsData = row.hasOwnProperty('pid')
    ? (tablePageData.rows || []).find((item) => item.id === row.pid) || row
    : row

  stockDetailDialog.goodsData = {
    id: goodsData.id,
    name: goodsData.name,
    number: goodsData.number,
    spec: goodsData.spec,
    categoryName: goodsData.categoryData?.name,
    brand: goodsData.brand,
    unit: goodsData.unit,
    code: goodsData.code,
    remark: goodsData.remark,
    totalStock: goodsData.totalStock,
    threshold: goodsData.threshold,
    // 如果是辅助属性，传递属性信息
    attrId: row.hasOwnProperty('pid') ? row.attrId : undefined,
    attrName: row.hasOwnProperty('pid') ? row.attrName : undefined
  }
  stockDetailDialog.visible = true
}

// 处理弹窗关闭
function handleDetailDialogClose() {
  stockDetailDialog.visible = false
  stockDetailDialog.goodsData = null
}

// 处理详情弹窗的导出事件
function handleDetailExport(exportData: any) {
  console.log('处理详情导出:', exportData)
  ElMessage({
    type: 'info',
    message: '正在导出库存详情数据...'
  })
}

// 获取库存数据
async function fetchInventoryData(): Promise<void> {
  try {
    const params: Record<string, any> = {
      pageIndex: tablePageData.pageIndex,
      pageSize: tablePageData.pageSize,
      ...searchFrom.value
    }

    console.log('请求参数:', params) // 添加调试日志

    // 清理空值参数
    Object.keys(params).forEach(function (key) {
      if (params[key] === '' || params[key] === null || params[key] === undefined) {
        delete params[key]
      }
    })

    console.log('清理后的参数:', params) // 添加调试日志

    const result = await getInventoryList(params)
    console.log('API响应:', result) // 添加调试日志

    if (result.code === 200 && result.data) {
      // 处理数据格式
      const processedData = processInventoryData(result.data.rows || [])

      // 转换数据格式适配 NormalTable
      tablePageData.rows = processedData
      tablePageData.total = result.data.total || 0

      console.log('更新后的表格数据:', {
        pageIndex: tablePageData.pageIndex,
        pageSize: tablePageData.pageSize,
        total: tablePageData.total,
        rowsCount: tablePageData.rows.length,
        hasAttrs: processedData.some((item) => item.attrs && item.attrs.length > 0)
      }) // 添加调试日志

      // 设置表格列（仓库列）
      if (result.data.warehouseColumns) {
        tableColumn.value = result.data.warehouseColumns
      } else {
        // 如果没有返回仓库列，从数据中提取
        extractWarehouseColumns(result.data.rows || [])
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

// 从数据中提取仓库列信息
function extractWarehouseColumns(data: InventoryList[]) {
  const warehouseMap = new Map<string, TableColumn>()

  data.forEach(function (item) {
    // 处理主商品的仓库
    if (item.warehouses && Array.isArray(item.warehouses)) {
      item.warehouses.forEach(function (wh) {
        if (wh.warehouseId && wh.warehouseName) {
          warehouseMap.set(wh.warehouseId, {
            warehouseId: wh.warehouseId,
            name: wh.warehouseName,
            key: `warehouse_${wh.warehouseId}`
          })
        }
      })
    }

    // 处理辅助属性的仓库（如果有的话）
    if (item.attrs && Array.isArray(item.attrs)) {
      item.attrs.forEach(function (attr) {
        if (attr.warehouses && Array.isArray(attr.warehouses)) {
          attr.warehouses.forEach(function (wh) {
            if (wh.warehouseId && wh.warehouseName) {
              warehouseMap.set(wh.warehouseId, {
                warehouseId: wh.warehouseId,
                name: wh.warehouseName,
                key: `warehouse_${wh.warehouseId}`
              })
            }
          })
        }
      })
    }
  })

  tableColumn.value = Array.from(warehouseMap.values()) as TableColumn[]
}

// 搜索方法
function handleSearch(resetPage?: number): void {
  if (resetPage) {
    tablePageData.pageIndex = 1
  }
  fetchInventoryData()
}

// NormalTable 分页变化处理
function handlePageChange(data: PageDTO<any>): void {
  // 直接更新分页参数，然后调用数据加载
  tablePageData.pageIndex = data.pageIndex
  tablePageData.pageSize = data.pageSize
  fetchInventoryData()
}

// NormalTable 操作按钮点击处理
function handleTableOperClick(index: number, row: any, evtname: string): void {
  switch (evtname) {
    case 'detail':
      showStockDetail(row)
      break
    default:
      console.warn('未知的操作类型:', evtname)
  }
}

// 导出主表格数据
function handleExport(): void {
  ElMessage({
    type: 'info',
    message: '导出功能开发中...'
  })
}

// 刷新
function handleReload(): void {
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
/* 覆盖表格样式，让第一列居左，其他列居中 */
:deep(.el-table .el-table__header-wrapper .el-table__header .el-table__cell:first-child),
:deep(.el-table .el-table__body-wrapper .el-table__body .el-table__cell:first-child) {
  text-align: left !important;
}
</style>
