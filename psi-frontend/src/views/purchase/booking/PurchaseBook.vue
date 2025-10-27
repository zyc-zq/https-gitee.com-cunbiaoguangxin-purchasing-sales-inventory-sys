<template>
  <div class="page-container">
    <!-- 商品表格区域 -->
    <div class="table-section">
      <!-- 表单和按钮行 -->
      <div class="header-row">
        <!-- 左侧表单字段 -->
        <div class="header-form">
          <!-- 供应商 -->
          <div class="form-item">
            <label class="form-label">供应商</label>
            <el-input
              v-model="headerForm.supplier"
              placeholder="郑州方之花医药科技有限公司"
              clearable
              readonly
              class="supplier-input"
              @click="handleOpenSupplierPopup"
            >
              <template #suffix>
                <el-icon class="search-icon"><Search /></el-icon>
              </template>
            </el-input>
          </div>

          <!-- 单据日期 -->
          <div class="form-item">
            <label class="form-label">单据日期</label>
            <el-date-picker
              v-model="headerForm.documentDate"
              type="date"
              placeholder="2025-10-26"
              format="YYYY-MM-DD"
              value-format="YYYY-MM-DD"
              class="date-input"
            />
          </div>

          <!-- 单据编号 -->
          <div class="form-item">
            <label class="form-label">单据编号</label>
            <el-input
              v-model="headerForm.documentNumber"
              placeholder="CGDD2510262244385"
              clearable
              class="number-input"
            />
          </div>
        </div>

        <!-- 右侧操作按钮组 -->
        <div class="action-buttons-container">
          <!-- 未审核状态：显示保存和刷新 -->
          <ButtonGroup v-if="!isAudited" align="right" gap="0px">
            <BusinessButton 
              action-type="save"
              @action="handleSave"
            />
            <BusinessButton 
              action-type="refresh"
              @action="handleRefresh"
            />
            <el-button type="primary" @click="handleOpenReport">
              报表
            </el-button>
          </ButtonGroup>
          
          <!-- 已审核状态：显示生成、反审核和刷新 -->
          <ButtonGroup v-else align="right" gap="0px">
            <BusinessButton 
              action-type="generate"
              @action="handleGenerate"
            />
            <BusinessButton 
              action-type="unaudit"
              @action="handleUnaudit"
            />
            <BusinessButton 
              action-type="refresh"
              @action="handleRefresh"
            />
            <el-button type="primary" @click="handleOpenReport">
              报表
            </el-button>
          </ButtonGroup>
        </div>
      </div>

      <!-- AG-Grid 表格 -->
      <ag-grid-vue
        class="ag-theme-alpine"
        style="height: 500px; width: 100%;"
        :columnDefs="grid.column"
        :rowData="rowData"
        :defaultColDef="grid.coldef"
        :gridOptions="grid.options"
        :getRowNodeId="grid.getRowNodeId"
        :components="grid.components"
        :context="grid.context"
        @grid-ready="onGridReady"
        @setter="onSetterClick"
        @schemeChange="onSchemeChange"
        @quickEnter="onQuickEnter"
        @openProductPopup="handleOpenProductPopup"
      ></ag-grid-vue>
      
      <!-- 状态栏 -->
      <div class="grid-status">
        <span v-for="(item, index) in grid.status" :key="index" class="status-item">
          {{ item.text }}: {{ getStatusValue(item) }}
        </span>
      </div>
      
      <!-- 已审核标记 -->
      <div v-if="isAudited" class="audit-stamp">
        已审核
      </div>
    </div>

    <!-- 底部表单 -->
    <DocumentForm :fields="purchaseBookFields" />

    <!-- 商品选择弹窗 -->
    <OperationPopTable 
      v-if="showProductPopup" 
      @confirm="handleProductConfirm"
      @close="handleProductPopupClose"
    />

    <!-- 生成单据弹窗 -->
    <el-dialog
      v-model="showGeneratePopup"
      title="生成单据"
      width="300px"
      :close-on-click-modal="false"
    >
      <div class="generate-options">
        <el-button 
          class="generate-option-btn"
          @click="handleGeneratePurchaseOrder"
        >
          采购单
        </el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import DocumentForm from '@/components/documentform/DocumentForm.vue'
import OperationPopTable from '@/components/operationpoptable/OperationPopTable.vue'
import ButtonGroup from '@/components/mybutton/ButtonGroup.vue'
import BusinessButton from '@/components/mybutton/BusinessButton.vue'
import { ref, reactive, computed, onMounted, getCurrentInstance } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { AgGridVue } from 'ag-grid-vue3'
import { ModuleRegistry, AllCommunityModule } from 'ag-grid-community'
import 'ag-grid-community/styles/ag-grid.css'
import 'ag-grid-community/styles/ag-theme-alpine.css'
import type { GridReadyEvent, GridApi, ColDef, GridOptions } from 'ag-grid-community'
import { Check, Refresh, Search } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import { usePurchaseStore } from '@/stores/purchase'

// 导入自定义 AG-Grid 组件
import Dispose from '@/components/ag-Grid/Dispose.vue'
import Scheme from '@/components/ag-Grid/Scheme.vue'
import Storeroom from '@/components/ag-Grid/Storeroom.vue'
import Allowance from '@/components/ag-Grid/Allowance.vue'
import TaxRate from '@/components/ag-Grid/TaxRate.vue'
import Setter from '@/components/ag-Grid/Setter.vue'
import OperationButton from '@/components/ag-Grid/OperationButton.vue'
// @ts-ignore
import QuickInput from '@/components/ag-Grid/QuickInput.vue'
import Company from '@/components/ag-Grid/Company.vue'
import Depot from '@/components/ag-Grid/Depot.vue'
import Storehouse from '@/components/ag-Grid/Storehouse.vue'
import Price from '@/components/ag-Grid/Price.vue'

// 注册 AG-Grid 社区模块
ModuleRegistry.registerModules([AllCommunityModule])

// 获取当前实例和路由
const instance = getCurrentInstance()
const router = useRouter()
const route = useRoute()

// 扩展 GridOptions 类型以支持 api
interface ExtendedGridOptions extends GridOptions {
  api?: GridApi
}

// 扩展 ColDef 类型以支持自定义属性
interface ExtendedColDef extends ColDef {
  dispose?: boolean
  [key: string]: any
}

// 采购订单需要的字段
const purchaseBookFields = [
  'documentCost',      // 单据金额
  'actualAmount',      // 实际金额
  'relatedPerson',     // 关联人员
  'arrivalDate',       // 到货日期
  'logistics',         // 物流信息
  'documentAttachment', // 单据附件
  'remarks'            // 备注信息
]

// 头部表单数据
const headerForm = reactive({
  supplier: '郑州方之花医药科技有限公司',
  documentDate: '2025-10-26',
  documentNumber: 'CGDD2510262244385'
})

// 初始化 Pinia store
const purchaseStore = usePurchaseStore()

// 定义响应式数据
const rowData = ref<any[]>([])

// 表单数据
const form = reactive({
  supplier: null as string | null // 供应商
})

// 商品弹窗控制
const showProductPopup = ref(false)
const currentRowIndex = ref<number | null>(null)

// 审核状态管理
const isAudited = ref(false)

// 生成弹窗控制
const showGeneratePopup = ref(false)

// 生成唯一ID的辅助函数
const getUniqid = () => {
  return Date.now().toString(36) + Math.random().toString(36).substring(2)
}

// Grid 配置
const grid = reactive({
  options: {
    theme: 'legacy',
    animateRows: true,
    rowSelection: 'multiple',
    enableCellTextSelection: true,
    ensureDomOrder: true,
    suppressMenu: false,
    singleClickEdit: true,
    suppressColumnVirtualisation: true, // 禁用列虚拟化，确保所有列都渲染
    suppressHorizontalScroll: false, // 允许水平滚动
    onCellEditingStopped: (params: any) => {
      // 单元格编辑停止后的处理
      grid.context.runHandleGrid()
    },
    api: undefined
  } as ExtendedGridOptions,
  context: {
    row: { uniqid: getUniqid(), key: null },
    runHandleGrid: () => {
      if (grid.options.api == null) {
        return false
      } else {
        handleGrid()
      }
    },
    componentParent: null as any // 将在 mounted 时设置
  },
  coldef: {
    suppressMenu: false,
    resizable: false, // 禁用列宽调整，使列宽固定
    singleClickEdit: true,
    suppressMovable: true
  } as ExtendedColDef,
  components: {
    dispose: Dispose,
    scheme: Scheme,
    storeroom: Storeroom,
    allowance: Allowance,
    taxRate: TaxRate,
    setter: Setter,
    operationButton: OperationButton,
    quickInput: QuickInput,
    company: Company,
    depot: Depot,
    storehouse: Storehouse,
    price: Price
  },
  getRowNodeId(row: any) {
    return row.uniqid
  },
  column: [
    {
      headerName: "序号",
      width: 50,
      field: "sequence",
      headerComponent: "dispose",
      headerComponentParams: { dispose: { key: "bor" } },
      valueGetter: (params: any) => params.node.rowIndex + 1,
      hide: false,
      dispose: false
    },
    {
      headerName: "商品名称",
      width: 150,
      field: "name",
      headerComponent: "scheme",
      headerComponentParams: { dispose: { title: "商品名称" } },
      editable: true,
      cellEditor: "quickInput",
      hide: false,
      dispose: true
    },
    {
      headerName: "商品编号",
      width: 120,
      field: "number",
      hide: false,
      dispose: true
    },
    {
      headerName: "规格型号",
      width: 120,
      field: "spec",
      hide: false,
      dispose: true
    },
    {
      headerName: "辅助属性",
      width: 120,
      field: "attr",
      hide: false,
      dispose: true
    },
    {
      headerName: "单位",
      width: 120,
      field: "unit",
      editable: true,
      cellEditor: "company",
      hide: false,
      dispose: true
    },
    {
      headerName: "仓库",
      width: 120,
      field: "warehouse",
      headerComponent: "storeroom",
      headerComponentParams: {
        dispose: { title: "仓库", key: "warehouseId", text: "warehouse" }
      },
      cellRenderer: "depot",
      cellRendererParams: {
        dispose: { key: "warehouseId", text: "warehouse" }
      },
      editable: true,
      cellEditor: "storehouse",
      cellEditorParams: {
        dispose: { key: "warehouseId", text: "warehouse" }
      },
      hide: false,
      dispose: true
    },
    {
      headerName: "单价",
      width: 90,
      field: "price",
      editable: true,
      cellEditor: "price",
      cellEditorParams: {
        dispose: {
          model: "bor",
          source: () => {
            return form.supplier
          }
        }
      },
      hide: false,
      dispose: true
    },
    {
      headerName: "数量",
      width: 90,
      field: "nums",
      editable: true,
      hide: false,
      dispose: true
    },
    {
      headerName: "入库数量",
      width: 90,
      field: "handle",
      hide: true,
      dispose: false
    },
    {
      headerName: "折扣率(%)",
      width: 90,
      field: "discount",
      headerComponent: "allowance",
      headerComponentParams: {
        dispose: { title: "折扣率(%)", key: "discount" }
      },
      editable: true,
      hide: true,
      dispose: true
    },
    {
      headerName: "折扣额",
      width: 90,
      field: "dsc",
      hide: true,
      dispose: true
    },
    {
      headerName: "金额",
      width: 120,
      field: "total",
      hide: false,
      dispose: true
    },
    {
      headerName: "税率(%)",
      width: 90,
      field: "tax",
      headerComponent: "taxRate",
      headerComponentParams: {
        dispose: { title: "税率(%)", key: "tax" }
      },
      editable: true,
      hide: false,
      dispose: true
    },
    {
      headerName: "税额",
      width: 90,
      field: "tat",
      hide: false,
      dispose: true
    },
    {
      headerName: "价税合计",
      width: 120,
      field: "tpt",
      hide: true,
      dispose: false
    },
    {
      headerName: "备注信息",
      width: 120,
      field: "data",
      editable: true,
      hide: false,
      dispose: true
    },
    {
      headerName: "操作",
      width: 68,
      field: "operation",
      cellRenderer: "operationButton",
      pinned: 'right', // 固定在右侧
      hide: false,
      dispose: false,
      suppressSizeToFit: true, // 防止自动调整大小
      lockPosition: true // 锁定位置
    }
  ] as ExtendedColDef[],
  status: [
    { text: "总条数", type: "count" },
    { text: "总合计", type: "sum", key: "tpt" }
  ]
}) as {
  options: ExtendedGridOptions
  context: any
  coldef: ExtendedColDef
  components: any
  getRowNodeId: (row: any) => string
  column: ExtendedColDef[]
  status: any[]
}

// 网格就绪事件
const onGridReady = (params: GridReadyEvent) => {
  grid.options.api = params.api
  // Note: columnApi 在 ag-Grid v31+ 已被弃用，所有功能都合并到 api 中
  
  // 优先级1: 检查是否需要接收传输数据（从其他页面跳转过来）
  if (route.query.dataTransfer === 'true' && params.api) {
    console.log('🔍 检测到数据传输请求，尝试从 Store 获取数据...')
    
    // 从 Pinia Store 获取传输数据
    const transferData = purchaseStore.getTransferData
    
    if (transferData) {
      console.log('📥 [PurchaseBook] 接收到传输数据:', transferData)
      console.log('  - 来源:', transferData.from)
      console.log('  - 数据条数:', transferData.tableData?.length || 0)
      console.log('  - 时间戳:', transferData.timestamp)
      
      // 填充表头数据
      if (transferData.supplier) {
        headerForm.supplier = transferData.supplier
        form.supplier = transferData.supplier
      }
      if (transferData.documentDate) {
        headerForm.documentDate = transferData.documentDate
      }
      if (transferData.documentNumber) {
        headerForm.documentNumber = transferData.documentNumber
      }
      
      // 填充表格数据
      if (transferData.tableData && Array.isArray(transferData.tableData)) {
        console.log('📋 开始填充表格数据，共', transferData.tableData.length, '条')
        
        // 先清空现有数据
        const allRows: any[] = []
        params.api.forEachNode((node: any) => {
          if (node.data) {
            allRows.push(node.data)
          }
        })
        if (allRows.length > 0) {
          console.log('🧹 清空现有数据，共', allRows.length, '条')
          params.api.applyTransaction({ remove: allRows })
        }
        
        // 添加新数据，确保每行有唯一ID
        const newRows = transferData.tableData.map((item: any) => ({
          ...item,
          uniqid: item.uniqid || getUniqid() // 保留原有ID或生成新ID
        }))
        
        params.api.applyTransaction({ add: newRows })
        
        // 重新计算网格数据
        handleGrid()
        
        const fromText = transferData.from === 'purchase-order' ? '采购单' : '其他页面'
        ElMessage.success(`✅ 已从${fromText}导入 ${newRows.length} 条数据`)
        
        // 接收完成后清空 Store 中的传输数据
        purchaseStore.clearTransferData()
      } else {
        console.warn('⚠️ 传输数据中没有表格数据')
        // 初始化时添加一行空白数据
        addGridRow(params.api)
        // 清空 Store
        purchaseStore.clearTransferData()
      }
    } else {
      console.warn('⚠️ Store 中没有找到传输数据，可能已过期或未设置')
      // 初始化时添加一行空白数据
      addGridRow(params.api)
    }
    return
  }
  
  // 优先级2: 尝试从 Store 恢复之前保存的数据（返回本页面）
  const savedData = purchaseStore.getPurchaseBookData
  if (savedData && params.api) {
    console.log('🔄 [PurchaseBook] 检测到已保存的数据，恢复中...')
    console.log('  - 数据条数:', savedData.tableData?.length || 0)
    
    // 恢复表头数据
    if (savedData.headerForm.supplier) {
      headerForm.supplier = savedData.headerForm.supplier
      form.supplier = savedData.headerForm.supplier
    }
    if (savedData.headerForm.documentDate) {
      headerForm.documentDate = savedData.headerForm.documentDate
    }
    if (savedData.headerForm.documentNumber) {
      headerForm.documentNumber = savedData.headerForm.documentNumber
    }
    
    // 恢复审核状态
    isAudited.value = savedData.isAudited || false
    
    // 恢复表格数据
    if (savedData.tableData && Array.isArray(savedData.tableData) && savedData.tableData.length > 0) {
      // 清空现有数据
      const allRows: any[] = []
      params.api.forEachNode((node: any) => {
        if (node.data) {
          allRows.push(node.data)
        }
      })
      if (allRows.length > 0) {
        params.api.applyTransaction({ remove: allRows })
      }
      
      // 恢复数据
      const restoredRows = savedData.tableData.map((item: any) => ({
        ...item,
        uniqid: item.uniqid || getUniqid()
      }))
      
      params.api.applyTransaction({ add: restoredRows })
      
      // 重新计算网格数据
      handleGrid()
      
      console.log('✅ [PurchaseBook] 已恢复 ' + restoredRows.length + ' 条数据')
      // 静默恢复数据，不显示提示信息
    } else {
      // 如果没有表格数据，添加一行空白
      addGridRow(params.api)
    }
    return
  }
  
  // 优先级3: 正常初始化：添加一行空白数据
  if (params.api) {
    console.log('🆕 [PurchaseBook] 初始化空白表格')
    addGridRow(params.api)
  }
}

// 添加新行
const addGridRow = (api: GridApi) => {
  const newRow = {
    uniqid: getUniqid(),
    key: null,
    sequence: 0,
    name: '',
    number: '',
    spec: '',
    attr: '',
    unit: '',
    warehouse: '',
    warehouseId: null,
    price: 0,
    nums: 0,
    handle: 0,
    discount: 0,
    dsc: 0,
    total: 0,
    tax: 13, // 默认税率 13%
    tat: 0,
    tpt: 0,
    data: '',
    goodsType: 0
  }
  api.applyTransaction({ add: [newRow] })
}

// 处理表格数据变化
const handleGrid = () => {
  if (!grid.options.api) return
  
  const allRows: any[] = []
  grid.options.api.forEachNode((node: any) => {
    if (node.data) {
      allRows.push(node.data)
    }
  })
  
  // 计算每行的金额、税额、价税合计
  allRows.forEach(row => {
    if (row.key != null) {
      // 金额 = 单价 * 数量
      const price = parseFloat(row.price) || 0
      const nums = parseFloat(row.nums) || 0
      row.total = price * nums
      
      // 折扣额 = 金额 * 折扣率
      const discount = parseFloat(row.discount) || 0
      row.dsc = row.total * (discount / 100)
      
      // 折后金额
      const discountedTotal = row.total - row.dsc
      
      // 税额 = 折后金额 * 税率
      const taxRate = parseFloat(row.tax) || 0
      row.tat = discountedTotal * (taxRate / 100)
      
      // 价税合计 = 折后金额 + 税额
      row.tpt = discountedTotal + row.tat
    }
  })
  
  // 刷新表格显示
  grid.options.api.refreshCells()
  
  // 同步数据到 Pinia store，用于底部表单的单据金额计算
  syncGridDataToStore(allRows)
  
  // 确保至少有一个空行用于输入
  const hasEmptyRow = allRows.some(row => row.key == null)
  if (!hasEmptyRow) {
    addGridRow(grid.options.api)
  }
}

/**
 * 同步表格数据到 Pinia store
 * 用于实时更新底部表单的单据金额
 */
const syncGridDataToStore = (allRows: any[]) => {
  // 只同步有效的商品行（key 不为 null 的行）
  const validRows = allRows.filter(row => row.key != null)
  purchaseStore.setItems(validRows)
  console.log('同步数据到 store，有效商品数:', validRows.length)
}

// 获取状态栏的值
const getStatusValue = (item: any) => {
  if (!grid.options.api) return 0
  
  const allRows: any[] = []
  grid.options.api.forEachNode((node: any) => {
    if (node.data && node.data.key != null) {
      allRows.push(node.data)
    }
  })
  
  if (item.type === 'count') {
    return allRows.length
  } else if (item.type === 'sum' && item.key) {
    return allRows.reduce((sum, row) => {
      return sum + (parseFloat(row[item.key]) || 0)
    }, 0).toFixed(2)
  }
  return 0
}

// Setter 组件的点击事件
const onSetterClick = (cell: any) => {
  console.log('Setter clicked:', cell)
  // 这里可以打开商品选择对话框
  // 示例：打开商品列表弹窗，选择商品后填充到当前行
}

// Scheme 组件的切换事件（扫码模式切换）
const onSchemeChange = (isScanning: boolean) => {
  console.log('Scheme changed to:', isScanning ? '扫码模式' : '常规模式')
  // 这里可以切换输入模式
}

// QuickInput 组件的回车事件
const onQuickEnter = (value: string, rowIndex: number) => {
  console.log('Quick enter:', value, 'at row:', rowIndex)
  // 这里可以根据输入值（商品编码、条码等）查询商品信息并填充
  // 示例：调用 API 查询商品
  // searchGoods(value).then(goods => {
  //   if (goods) {
  //     const node = grid.options.api.getDisplayedRowAtIndex(rowIndex)
  //     if (node) {
  //       node.setData({
  //         ...node.data,
  //         key: goods.id,
  //         name: goods.name,
  //         number: goods.number,
  //         spec: goods.spec,
  //         attr: goods.attr,
  //         unit: goods.unit,
  //         price: goods.price
  //       })
  //       handleGrid()
  //     }
  //   }
  // })
}

/**
 * 处理打开商品选择弹窗
 * @param payload 包含行索引、行数据和 API 的对象
 */
const handleOpenProductPopup = (payload: any) => {
  console.log('打开商品选择弹窗:', payload)
  currentRowIndex.value = payload.rowIndex
  showProductPopup.value = true
}

/**
 * 处理商品选择弹窗关闭
 */
const handleProductPopupClose = () => {
  console.log('关闭商品选择弹窗')
  showProductPopup.value = false
  // 注意：不在这里重置 currentRowIndex，因为 confirm 事件处理完后会重置
}

/**
 * 处理商品选择确认
 * @param selectedProducts 选中的商品列表
 */
const handleProductConfirm = (selectedProducts: any[]) => {
  console.log('=== 开始处理商品确认 ===')
  console.log('选中的商品:', selectedProducts)
  console.log('当前行索引:', currentRowIndex.value)
  console.log('Grid API 状态:', !!grid.options.api)
  
  if (!grid.options.api || currentRowIndex.value === null) {
    console.warn('Grid API 未初始化或未选择行')
    return
  }

  // 获取当前行节点
  const rowNode = grid.options.api.getDisplayedRowAtIndex(currentRowIndex.value)
  console.log('当前行节点:', rowNode)
  console.log('当前行数据:', rowNode?.data)
  
  if (rowNode && selectedProducts.length > 0) {
    // 取第一个选中的商品填充当前行
    const firstProduct = selectedProducts[0]
    console.log('第一个商品数据:', firstProduct)
    
    // 更新当前行数据
    const updatedData = {
      ...rowNode.data,
      key: firstProduct.id,
      name: firstProduct.name,
      number: firstProduct.code,
      spec: firstProduct.model,
      attr: firstProduct.category,
      unit: firstProduct.unit,
      price: firstProduct.purchasePrice,
      price2: firstProduct.salePrice,
      barcode: firstProduct.barcode,
      nums: firstProduct.quantity || 1
    }
    console.log('更新后的行数据:', updatedData)
    rowNode.setData(updatedData)
    
    // 如果选择了多个商品，为其他商品添加新行
    for (let i = 1; i < selectedProducts.length; i++) {
      const product = selectedProducts[i]
      const newRow = {
        uniqid: getUniqid(),
        key: product.id,
        name: product.name,
        number: product.code,
        spec: product.model,
        attr: product.category,
        unit: product.unit,
        price: product.purchasePrice,
        price2: product.salePrice,
        barcode: product.barcode,
        nums: product.quantity || 1
      }
      
      // 在当前行后插入新行
      console.log(`添加第 ${i} 个商品:`, newRow)
      const result = grid.options.api.applyTransaction({
        add: [newRow],
        addIndex: currentRowIndex.value + i
      })
      console.log('添加结果:', result)
    }
    
    // 重新计算网格数据
    console.log('调用 handleGrid 重新计算')
    handleGrid()
    console.log('=== 商品确认处理完成 ===')
  }
  
  // 关闭弹窗并重置状态
  showProductPopup.value = false
  currentRowIndex.value = null
}

/**
 * 打开供应商选择弹窗
 */
function handleOpenSupplierPopup() {
  console.log('打开供应商选择弹窗')
  // TODO: 这里可以实现供应商选择弹窗逻辑
  ElMessage.info('供应商选择功能开发中')
}

/**
 * 保存按钮处理函数
 */
function handleSave() {
  console.log('保存数据')
  console.log('头部表单数据:', headerForm)
  
  // 获取当前表格数据
  const tableData: any[] = []
  if (grid.options.api) {
    grid.options.api.forEachNode((node: any) => {
      if (node.data) {
        tableData.push(node.data)
      }
    })
  }
  
  // 保存到 Pinia store
  purchaseStore.savePurchaseBookData({
    headerForm: {
      supplier: form.supplier || '',
      documentDate: headerForm.documentDate,
      documentNumber: headerForm.documentNumber
    },
    tableData: tableData,
    isAudited: true
  })
  
  console.log('已保存到 store:', tableData.length, '条数据')
  
  // 保存成功后，设置为已审核状态
  isAudited.value = true
  ElMessage.success(`保存成功，已保存 ${tableData.length} 条数据`)
}

/**
 * 刷新按钮处理函数
 */
function handleRefresh() {
  console.log('刷新数据')
  
  // 从 store 恢复数据
  const savedData = purchaseStore.getPurchaseBookData
  
  if (savedData && grid.options.api) {
    // 恢复表头数据
    if (savedData.headerForm.supplier) {
      form.supplier = savedData.headerForm.supplier
    }
    if (savedData.headerForm.documentDate) {
      headerForm.documentDate = savedData.headerForm.documentDate
    }
    if (savedData.headerForm.documentNumber) {
      headerForm.documentNumber = savedData.headerForm.documentNumber
    }
    
    // 清空现有表格数据
    const rowsToRemove: any[] = []
    grid.options.api.forEachNode((node: any) => {
      if (node.data) {
        rowsToRemove.push(node.data)
      }
    })
    if (rowsToRemove.length > 0) {
      grid.options.api.applyTransaction({ remove: rowsToRemove })
    }
    
    // 恢复表格数据
    if (savedData.tableData && savedData.tableData.length > 0) {
      const restoredRows = savedData.tableData.map((item: any) => ({
        ...item,
        uniqid: item.uniqid || getUniqid()
      }))
      grid.options.api.applyTransaction({ add: restoredRows })
      
      // 重新计算网格数据
      handleGrid()
      
      ElMessage.success(`已恢复 ${restoredRows.length} 条数据`)
    } else {
      // 如果没有保存的数据，添加一行空白
      addGridRow(grid.options.api)
      ElMessage.success('已刷新为空白数据')
    }
    
    // 恢复审核状态
    isAudited.value = savedData.isAudited || false
  } else {
    // 如果没有保存的数据，清空表格并添加一行空白
    if (grid.options.api) {
      const rowsToRemove: any[] = []
      grid.options.api.forEachNode((node: any) => {
        if (node.data) {
          rowsToRemove.push(node.data)
        }
      })
      if (rowsToRemove.length > 0) {
        grid.options.api.applyTransaction({ remove: rowsToRemove })
      }
      addGridRow(grid.options.api)
    }
    ElMessage.success('数据已刷新')
  }
}

/**
 * 生成按钮处理函数
 */
function handleGenerate() {
  console.log('打开生成弹窗')
  showGeneratePopup.value = true
}

/**
 * 反审核按钮处理函数
 */
function handleUnaudit() {
  console.log('反审核')
  // 恢复到未审核状态
  isAudited.value = false
  ElMessage.success('已反审核，恢复到未审核状态')
}

/**
 * 打开报表页面
 */
function handleOpenReport() {
  console.log('打开采购订单报表')
  router.push({
    path: '/purchase-booking-report'
  })
}

/**
 * 生成采购单处理函数
 */
function handleGeneratePurchaseOrder() {
  console.log('🚀 [handleGeneratePurchaseOrder] 开始执行')
  
  // 先保存当前页面的完整数据到 Store（用于返回时恢复）
  const allTableData: any[] = []
  if (grid.options.api) {
    grid.options.api.forEachNode((node: any) => {
      if (node.data) {
        // 保存所有数据，包括空行
        allTableData.push(node.data)
      }
    })
  }
  
  purchaseStore.savePurchaseBookData({
    headerForm: {
      supplier: form.supplier || headerForm.supplier,
      documentDate: headerForm.documentDate,
      documentNumber: headerForm.documentNumber
    },
    tableData: allTableData,
    isAudited: isAudited.value
  })
  console.log('💾 已保存当前页面数据到 Store，共', allTableData.length, '条')
  
  // 获取有效的表格数据用于传输
  const validTableData = allTableData.filter(item => item.key != null)
  console.log('📊 有效数据条数:', validTableData.length)
  
  // 关闭弹窗
  showGeneratePopup.value = false
  console.log('✅ 弹窗已关闭')
  
  // 使用 Pinia Store 存储传输数据
  const transferData = {
    tableData: validTableData,
    supplier: form.supplier || headerForm.supplier,
    documentDate: headerForm.documentDate,
    documentNumber: headerForm.documentNumber,
    from: 'purchase-booking'
  }
  console.log('📦 准备传输的数据:', transferData)
  
  // 检查方法是否存在
  if (typeof purchaseStore.setTransferData === 'function') {
    purchaseStore.setTransferData(transferData)
    console.log('✅ 传输数据已存储到 Store')
  } else {
    console.error('❌ setTransferData 方法不存在，使用备用方案')
    // 备用方案：直接设置 state
    purchaseStore.$patch({
      transferData: {
        ...transferData,
        timestamp: Date.now()
      }
    })
    console.log('✅ 使用 $patch 存储传输数据')
  }
  
  // 跳转到采购单页面
  const targetRoute = {
    path: '/purchase-order',
    query: {
      from: 'purchase-booking',
      dataTransfer: 'true'
    }
  }
  console.log('🎯 准备跳转到:', targetRoute)
  
  router.push(targetRoute).then(() => {
    console.log('✅ 路由跳转成功')
  }).catch((error: any) => {
    console.error('❌ 路由跳转失败:', error)
  })
  
  // 显示提示信息
  if (validTableData.length === 0) {
    ElMessage.info('正在跳转到采购单页面（无商品数据）')
  } else {
    ElMessage.success(`正在跳转到采购单页面，共 ${validTableData.length} 条数据`)
  }
  
  console.log('🏁 [handleGeneratePurchaseOrder] 执行完成')
}

// 在组件挂载后的操作
onMounted(() => {
  // 设置 context 的 componentParent 为当前实例
  if (instance) {
    grid.context.componentParent = {
      quickEnter: onQuickEnter,
      handleOpenProductPopup: handleOpenProductPopup
    }
  }
  
  // 初始化一些示例数据（可选）
  // 如果需要从后端加载数据，可以在这里调用 API
})
</script>

<style scoped>
.page-container {
  padding: 20px;
  display: flex;
  flex-direction: column;
  gap: 0; /* 去掉间隔，让表格和表单紧密连接 */
}

.table-section {
  position: relative; /* 为审核标记提供定位上下文 */
  background-color: white;
  border-radius: 8px 8px 0 0; /* 只保留顶部圆角 */
  padding: 20px;
  padding-bottom: 10px; /* 减少底部内边距 */
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.grid-status {
  margin-top: 15px;
  padding: 10px;
  background-color: #f5f7fa;
  border-radius: 4px;
  display: flex;
  gap: 20px;
}

.status-item {
  font-size: 14px;
  color: #606266;
  font-weight: 500;
}

/* 表单和按钮行 */
.header-row {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 15px;
  gap: 20px;
}

/* 左侧表单字段 */
.header-form {
  display: flex;
  gap: 16px;
  align-items: flex-start;
  flex: 1;
}

/* 单个表单项 */
.form-item {
  display: flex;
  flex-direction: column;
  gap: 6px;
}

/* 表单标签 */
.form-label {
  font-size: 13px;
  color: #606266;
  font-weight: 500;
  white-space: nowrap;
}

/* 供应商输入框 */
.supplier-input {
  width: 240px;
}

.supplier-input :deep(.el-input__inner) {
  cursor: pointer;
}

.search-icon {
  cursor: pointer;
  color: #409eff;
}

/* 单据日期 */
.date-input {
  width: 160px;
}

/* 单据编号 */
.number-input {
  width: 180px;
}

/* 操作按钮容器 - 在表格上方 */
.action-buttons-container {
  display: flex;
  justify-content: flex-end;
  padding: 0;
}

/* 按钮组样式 - 使按钮连在一起 */
.action-buttons-container :deep(.button-group) {
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  border-radius: 4px;
  overflow: hidden;
}

/* 按钮样式 */
.action-buttons-container :deep(.el-button) {
  margin: 0 !important;
  border-radius: 0 !important;
  transition: all 0.3s ease;
}

/* 按钮之间的分隔线 */
.action-buttons-container :deep(.el-button + .el-button) {
  border-left: 1px solid rgba(255, 255, 255, 0.3);
}

/* 第一个按钮左侧圆角 */
.action-buttons-container :deep(.el-button:first-child) {
  border-top-left-radius: 4px !important;
  border-bottom-left-radius: 4px !important;
}

/* 最后一个按钮右侧圆角 */
.action-buttons-container :deep(.el-button:last-child) {
  border-top-right-radius: 4px !important;
  border-bottom-right-radius: 4px !important;
}

/* 按钮悬浮效果 */
.action-buttons-container :deep(.el-button:hover) {
  background-color: #66b1ff;
  border-color: #66b1ff;
  z-index: 1;
}

/* 按钮激活效果 */
.action-buttons-container :deep(.el-button:active) {
  background-color: #3a8ee6;
  border-color: #3a8ee6;
}

/* 已审核标记样式 */
.audit-stamp {
  position: absolute;
  bottom: 80px;
  right: 40px;
  padding: 12px 32px;
  font-size: 28px;
  font-weight: bold;
  color: #e74c3c;
  border: 4px solid #e74c3c;
  border-radius: 8px;
  background-color: rgba(255, 255, 255, 0.95);
  transform: rotate(-15deg);
  box-shadow: 0 4px 12px rgba(231, 76, 60, 0.3);
  pointer-events: none;
  z-index: 10;
  letter-spacing: 4px;
  font-family: 'Microsoft YaHei', 'SimHei', sans-serif;
  animation: stamp-appear 0.4s ease-out;
}

@keyframes stamp-appear {
  0% {
    opacity: 0;
    transform: rotate(-15deg) scale(0.5);
  }
  50% {
    transform: rotate(-15deg) scale(1.1);
  }
  100% {
    opacity: 1;
    transform: rotate(-15deg) scale(1);
  }
}

/* 生成弹窗样式 */
.generate-options {
  display: flex;
  flex-direction: column;
  gap: 12px;
  padding: 10px 0;
}

.generate-option-btn {
  width: 100%;
  height: 50px;
  font-size: 16px;
  font-weight: 500;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border: none;
  color: white;
  transition: all 0.3s ease;
  box-shadow: 0 4px 15px rgba(102, 126, 234, 0.3);
}

.generate-option-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 6px 20px rgba(102, 126, 234, 0.4);
  background: linear-gradient(135deg, #764ba2 0%, #667eea 100%);
}

.generate-option-btn:active {
  transform: translateY(0);
  box-shadow: 0 2px 10px rgba(102, 126, 234, 0.3);
}

/* AG-Grid 主题样式 */
.ag-theme-alpine {
  --ag-header-height: 40px;
  --ag-row-height: 40px;
  --ag-header-background-color: #f5f7fa;
  --ag-odd-row-background-color: #fafbfc;
  --ag-border-color: #e4e7ed;
}
</style>
