<!--
 * @Author: f1-duanhong 1271736670@qq.com
 * @Date: 2025-10-26 01:49:50
 * @LastEditors: f1-duanhong 1271736670@qq.com
 * @LastEditTime: 2025-10-29 09:16:20
 * @FilePath: \psi-frontend\src\views\warehouse\inventory\InventoryQuery.vue
 * @Description: 仓库管理-库存盘点主页面
-->
<template>
  <div class="inventory area">
    <div class="layout">
      <SearchPopover v-model="searchFrom" @search="handleSearch(1)" />
      <el-button-group>
        <el-button @click="handleBuild">生成盘点单</el-button>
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
        <!-- 商品名称 -->
        <el-table-column
          prop="goodsName"
          label="商品名称"
          align="left"
          width="220px"
          fixed="left"
        />

        <!-- 库存数量 -->
        <el-table-column prop="totalStock" label="库存数量" align="center" width="120px" />

        <!-- 动态仓库列 -->
        <el-table-column label="仓库" align="center">
          <template v-for="wh in tableColumn" :key="wh.warehouseId">
            <el-table-column :label="wh.name" align="center">
              <!-- 库存数 -->
              <el-table-column
                :prop="`warehouse_${wh.warehouseId}.stockCount`"
                label="库存数"
                align="center"
                width="90px"
              />

              <!-- 盘点数 -->
              <el-table-column
                :prop="`warehouse_${wh.warehouseId}.checkCount`"
                label="盘点数"
                align="center"
                :width="columnWidth"
              />

              <!-- 盘盈盘亏 -->
              <el-table-column
                :prop="`warehouse_${wh.warehouseId}.diff`"
                label="盘盈盘亏"
                align="center"
                :width="columnWidth"
              />
            </el-table-column>
          </template>
        </el-table-column>

        <!-- 商品编号 -->
        <el-table-column prop="goodsNumber" label="商品编号" align="center" width="160px" />

        <!-- 规格型号 -->
        <el-table-column prop="goodsSpec" label="规格型号" align="center" width="160px" />

        <!-- 商品分类 -->
        <el-table-column prop="categoryName" label="商品分类" align="center" width="120px" />

        <!-- 商品品牌 -->
        <el-table-column prop="goodsBrand" label="商品品牌" align="center" width="120px" />

        <!-- 商品单位 -->
        <el-table-column prop="goodsUnit" label="商品单位" align="center" width="120px" />

        <!-- 商品条码 -->
        <el-table-column prop="goodsCode" label="商品条码" align="center" width="160px" />

        <!-- 商品备注 -->
        <el-table-column prop="remark" label="商品备注" align="center" min-width="160px" />

        <!-- 操作列 -->
        <el-table-column prop="operate" label="操作" align="center" width="180px" fixed="right" />
      </template>

      <!-- 自定义单元格内容 -->
      <template #customercell="{ column, prop, row }">
        <!-- 盘点数输入框 -->
        <template v-if="prop.startsWith('warehouse_') && prop.endsWith('.checkCount')">
          <template v-if="row.hasOwnProperty('attr') && row.attr && row.attr.length > 0">
            <span>-</span>
          </template>
          <template v-else>
            <template v-if="Array.isArray(row[prop])">
              <div class="unitGroup">
                <template v-for="(item, index) in row[prop]" :key="index">
                  <div class="unitItem">
                    <input
                      type="text"
                      v-model="item.nums"
                      @input="unitHandle(false)"
                      class="unit-input"
                    />
                    <span @click="unitNameClick">{{ item.name }}</span>
                  </div>
                </template>
              </div>
            </template>
            <template v-else>
              <input
                type="text"
                v-model="row[prop]"
                @input="handleCheckCountChange(row, prop)"
                class="check-input"
              />
            </template>
          </template>
        </template>

        <!-- 盘盈盘亏显示 -->
        <template v-else-if="prop.startsWith('warehouse_') && prop.endsWith('.diff')">
          <template v-if="row.hasOwnProperty('attr') && row.attr && row.attr.length > 0">
            <span>-</span>
          </template>
          <template v-else>
            <span :class="getDiffClass(row[prop])">
              {{ row[prop] }}
            </span>
          </template>
        </template>

        <!-- 库存数显示 -->
        <template v-else-if="prop.startsWith('warehouse_') && prop.endsWith('.stockCount')">
          <template v-if="row.hasOwnProperty('attr') && row.attr && row.attr.length > 0">
            <span>-</span>
          </template>
          <template v-else>
            {{ row[prop] }}
          </template>
        </template>

        <!-- 操作列 -->
        <template v-else-if="prop === 'operate'">
          <el-button-group>
            <el-button @click="handleDetail(row)" size="small">详情</el-button>
            <el-button @click="handleAdjust(row)" size="small">库存调整</el-button>
          </el-button-group>
        </template>

        <!-- 默认显示 -->
        <template v-else>
          {{ row[prop] }}
        </template>
      </template>

      <!-- 顶部操作栏插槽 -->
      <template #header>
        <el-button @click="handleBatchExport" size="small">批量导出</el-button>
        <el-button @click="handleBatchAdjust" size="small">批量调整</el-button>
      </template>
    </NormalTable>

    <!-- 盘点弹窗 -->
    <el-dialog v-model="dialogVisible" title="盘点库存" width="420px">
      <transition name="el-fade-in">
        <template v-if="dialogVisible">
          <div class="exportGroup">
            <div class="item" @click="handleBuildEntry">
              <i class="el-icon-document"></i>
              <p>盘盈单</p>
            </div>
            <div class="item" @click="handleBuildExtry">
              <i class="el-icon-document"></i>
              <p>盘亏单</p>
            </div>
          </div>
        </template>
      </transition>
    </el-dialog>
  </div>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import NormalTable from '@/components/normaltable/NormalTable.vue'
import type { MyTableOperationsBtn, PageDTO } from '@/components/normaltable/type'
import SearchPopover from './SearchPopover.vue'
import type { SearchForm } from './SearchPopover.vue'
import { getInventoryList } from '@/apis/warehouse/inventory/index'

// 响应式数据
const tableData = ref([])
const tableColumn = ref([])
const dialogVisible = ref(false)
const columnWidth = ref(120)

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

// 表格操作按钮配置
const tableOperBtns = ref<MyTableOperationsBtn[]>([
  { text: '详情', evtname: 'detail', attr: { size: 'small', type: 'primary' } },
  { text: '调整', evtname: 'adjust', attr: { size: 'small', type: 'warning' } }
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
        processedItem[`warehouse_${wh.warehouseId}.checkCount`] = wh.stockCount // 默认盘点数等于库存数
        processedItem[`warehouse_${wh.warehouseId}.diff`] = 0 // 初始差异为0
      })
    }

    return processedItem
  })
}

// 处理盘点数变化
const handleCheckCountChange = (row: any, prop: string) => {
  // 提取 warehouseId
  const warehouseId = prop.replace('warehouse_', '').replace('.checkCount', '')
  const stockCount = row[`warehouse_${warehouseId}.stockCount`]
  const checkCount = row[prop]

  // 计算差异
  row[`warehouse_${warehouseId}.diff`] = checkCount - stockCount
}

// 单位处理
const unitHandle = (isInit: boolean) => {
  // 单位换算逻辑
  console.log('单位处理', isInit)
}

// 单位名称点击
const unitNameClick = () => {
  // 单位名称点击逻辑
  console.log('单位名称点击')
}

// 获取差异样式
const getDiffClass = (diff: number) => {
  if (diff > 0) return 'profit'
  if (diff < 0) return 'loss'
  return ''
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

// NormalTable 操作按钮点击处理
const handleTableOperClick = (index: number, row: any, evtname: string): void => {
  switch (evtname) {
    case 'detail':
      handleDetail(row)
      break
    case 'adjust':
      handleAdjust(row)
      break
    default:
      console.warn('未知的操作类型:', evtname)
  }
}

// 生成盘点单
const handleBuild = (): void => {
  dialogVisible.value = true
}

// 导出
const handleExport = (): void => {
  ElMessage({
    type: 'info',
    message: '导出功能开发中...'
  })
}

// 批量导出
const handleBatchExport = (): void => {
  ElMessage({
    type: 'info',
    message: '批量导出功能开发中...'
  })
}

// 批量调整
const handleBatchAdjust = (): void => {
  ElMessage({
    type: 'info',
    message: '批量调整功能开发中...'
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

// 查看详情
const handleDetail = (row: any): void => {
  ElMessage({
    type: 'info',
    message: `查看商品详情: ${row.goodsName}`
  })
  // 这里可以打开详情弹窗
}

// 库存调整
const handleAdjust = (row: any): void => {
  ElMessage({
    type: 'info',
    message: `调整商品库存: ${row.goodsName}`
  })
  // 这里可以打开库存调整弹窗
}

// 生成盘盈单
const handleBuildEntry = (): void => {
  dialogVisible.value = false
  ElMessage({
    type: 'success',
    message: '盘盈单生成成功!'
  })
}

// 生成盘亏单
const handleBuildExtry = (): void => {
  dialogVisible.value = false
  ElMessage({
    type: 'success',
    message: '盘亏单生成成功!'
  })
}

// 生命周期
onMounted(() => {
  fetchInventoryData()
})
</script>

<style scoped>
.inventory.area {
  height: 100%;
  display: flex;
  flex-direction: column;
}

.layout {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.exportGroup {
  display: flex;
  justify-content: space-around;
  padding: 20px 0;
}

.exportGroup .item {
  display: flex;
  flex-direction: column;
  align-items: center;
  cursor: pointer;
  padding: 20px;
  border: 1px solid #e4e7ed;
  border-radius: 4px;
  transition: all 0.3s;
}

.exportGroup .item:hover {
  border-color: #409eff;
  background-color: #f5f7fa;
}

.exportGroup .item i {
  font-size: 32px;
  color: #409eff;
  margin-bottom: 8px;
}

.exportGroup .item p {
  margin: 0;
  color: #606266;
}

.check-input {
  width: 60px;
  padding: 4px 8px;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  text-align: center;
}

.check-input:focus {
  outline: none;
  border-color: #409eff;
}

.unitGroup {
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.unitItem {
  display: flex;
  align-items: center;
  gap: 4px;
}

.unit-input {
  width: 50px;
  padding: 2px 4px;
  border: 1px solid #dcdfe6;
  border-radius: 3px;
  text-align: center;
}

.unitItem span {
  cursor: pointer;
  color: #409eff;
  font-size: 12px;
}

.profit {
  color: #67c23a;
  font-weight: bold;
}

.loss {
  color: #f56c6c;
  font-weight: bold;
}
</style>
