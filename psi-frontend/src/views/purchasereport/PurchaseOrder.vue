<template>
  <div class="sys area">
    <!-- 操作按钮区域 -->
    <div class="operation-bar">
      <div class="operation-left">
        <!-- 搜索按钮和弹框 -->
        <el-popover
          placement="bottom-start"
          :width="400"
          trigger="click"
          v-model:visible="searchPopoverVisible"
        >
          <template #reference>
            <el-button class="search-btn">
              <el-icon><Search /></el-icon>
              搜索
            </el-button>
          </template>
          <div class="search-popover">
            <div class="search-form">
              <!-- 供应商选择 -->
              <div class="form-item">
                <label class="form-label">供应商</label>
                <div class="supplier-select">
                  <el-input
                    v-model="searchForm.supplierName"
                    placeholder="请选择供应商"
                    readonly
                    style="width: 100%"
                  />
                  <el-button 
                    type="primary" 
                    @click="openSupplierDialog"
                    class="select-btn"
                  >
                    选择
                  </el-button>
                </div>
              </div>
              
              <!-- 商品名称输入框 -->
              <div class="form-item">
                <label class="form-label">商品名称</label>
                <el-input
                  v-model="searchForm.productName"
                  placeholder="请输入商品名称"
                  clearable
                />
              </div>
              
              <!-- 订单编号输入框 -->
              <div class="form-item">
                <label class="form-label">订单编号</label>
                <el-input
                  v-model="searchForm.orderNo"
                  placeholder="请输入订单编号"
                  clearable
                />
              </div>
              
              <!-- 入库状态下拉框 -->
              <div class="form-item">
                <label class="form-label">入库状态</label>
                <el-select
                  v-model="searchForm.storageStatus"
                  placeholder="请选择入库状态"
                  clearable
                  style="width: 100%"
                >
                  <el-option label="未入库" value="未入库" />
                  <el-option label="部分入库" value="部分入库" />
                  <el-option label="已入库" value="已入库" />
                </el-select>
              </div>
              
              <!-- 单据日期范围 -->
              <div class="form-item">
                <label class="form-label">单据日期</label>
                <div class="date-range">
                  <el-date-picker
                    v-model="searchForm.orderStartDate"
                    type="date"
                    placeholder="开始日期"
                    style="width: 48%"
                    value-format="YYYY-MM-DD"
                  />
                  <span class="date-separator">至</span>
                  <el-date-picker
                    v-model="searchForm.orderEndDate"
                    type="date"
                    placeholder="结束日期"
                    style="width: 48%"
                    value-format="YYYY-MM-DD"
                  />
                </div>
              </div>
              
              <!-- 到货日期范围 -->
              <div class="form-item">
                <label class="form-label">到货日期</label>
                <div class="date-range">
                  <el-date-picker
                    v-model="searchForm.arrivalStartDate"
                    type="date"
                    placeholder="开始日期"
                    style="width: 48%"
                    value-format="YYYY-MM-DD"
                  />
                  <span class="date-separator">至</span>
                  <el-date-picker
                    v-model="searchForm.arrivalEndDate"
                    type="date"
                    placeholder="结束日期"
                    style="width: 48%"
                    value-format="YYYY-MM-DD"
                  />
                </div>
              </div>
              
              <!-- 仓库下拉框 -->
              <div class="form-item">
                <label class="form-label">仓库</label>
                <el-select
                  v-model="searchForm.warehouse"
                  placeholder="请选择仓库"
                  clearable
                  style="width: 100%"
                >
                  <el-option label="一号仓库" value="一号仓库" />
                  <el-option label="二号仓库" value="二号仓库" />
                </el-select>
              </div>
              
              <!-- 排序方式下拉框 -->
              <div class="form-item">
                <label class="form-label">排序方式</label>
                <el-select
                  v-model="searchForm.sortType"
                  placeholder="请选择排序方式"
                  clearable
                  style="width: 100%"
                >
                  <el-option label="单据排序" value="单据排序" />
                  <el-option label="商品排序" value="商品排序" />
                </el-select>
              </div>
              
              <!-- 搜索按钮 -->
              <div class="form-actions">
                <el-button type="primary" @click="handleSearch" class="search-action-btn">
                  搜索
                </el-button>
                <el-button @click="handleResetSearch" class="reset-action-btn">
                  重置
                </el-button>
              </div>
            </div>
          </div>
        </el-popover>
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
        :data="sortedTableData"
        style="width: 100%"
        row-key="id"
        :tree-props="{children: 'children', hasChildren: 'hasChildren'}"
        v-loading="loading"
        :default-expand-all="false"
        border
        class="grid-table"
      >
        <!-- 所属组织列 -->
        <el-table-column
          prop="orgName"
          label="所属组织"
          width="120"
          align="center"
        >
          <template #default="scope">
            <span v-if="!scope.row.isChild" class="parent-row">
              {{ scope.row.orgName }}
            </span>
            <span v-else class="child-row">
              {{ scope.row.orgName }}
            </span>
          </template>
        </el-table-column>
        
        <!-- 供应商列 -->
        <el-table-column
          prop="supplierName"
          label="供应商"
          width="150"
        >
          <template #default="scope">
            <span v-if="!scope.row.isChild" class="parent-row">
              {{ scope.row.supplierName }}
            </span>
            <span v-else class="child-row">
              {{ scope.row.supplierName }}
            </span>
          </template>
        </el-table-column>
        
        <!-- 其他数据列 - 只在子级行显示 -->
        <el-table-column
          prop="orderDate"
          label="单据时间"
          width="120"
          align="center"
        >
          <template #default="scope">
            <span v-if="scope.row.isChild">
              {{ scope.row.orderDate }}
            </span>
            <span v-else class="parent-placeholder">-</span>
          </template>
        </el-table-column>
        
        <el-table-column
          prop="orderNo"
          label="单据编号"
          width="150"
        >
          <template #default="scope">
            <span v-if="scope.row.isChild">
              {{ scope.row.orderNo }}
            </span>
            <span v-else class="parent-placeholder">-</span>
          </template>
        </el-table-column>
        
        <el-table-column
          prop="productName"
          label="商品名称"
          width="150"
        >
          <template #default="scope">
            <span v-if="scope.row.isChild">
              {{ scope.row.productName }}
            </span>
            <span v-else class="parent-placeholder">-</span>
          </template>
        </el-table-column>
        
        <el-table-column
          prop="auxiliaryAttr"
          label="辅助属性"
          width="120"
        >
          <template #default="scope">
            <span v-if="scope.row.isChild">
              {{ scope.row.auxiliaryAttr }}
            </span>
            <span v-else class="parent-placeholder">-</span>
          </template>
        </el-table-column>
        
        <el-table-column
          prop="warehouse"
          label="仓库"
          width="120"
        >
          <template #default="scope">
            <span v-if="scope.row.isChild">
              {{ scope.row.warehouse }}
            </span>
            <span v-else class="parent-placeholder">-</span>
          </template>
        </el-table-column>
        
        <el-table-column
          prop="unit"
          label="单位"
          width="80"
          align="center"
        >
          <template #default="scope">
            <span v-if="scope.row.isChild">
              {{ scope.row.unit }}
            </span>
            <span v-else class="parent-placeholder">-</span>
          </template>
        </el-table-column>
        
        <el-table-column
          prop="quantity"
          label="数量"
          width="100"
          align="right"
        >
          <template #default="scope">
            <span v-if="scope.row.isChild">
              {{ scope.row.quantity }}
            </span>
            <span v-else class="parent-placeholder">-</span>
          </template>
        </el-table-column>
        
        <el-table-column
          prop="amount"
          label="金额"
          width="120"
          align="right"
        >
          <template #default="scope">
            <span v-if="scope.row.isChild">
              {{ scope.row.amount }}
            </span>
            <span v-else class="parent-placeholder">-</span>
          </template>
        </el-table-column>
        
        <el-table-column
          prop="storageStatus"
          label="入库状态"
          width="100"
          align="center"
        >
          <template #default="scope">
            <span v-if="scope.row.isChild">
              {{ scope.row.storageStatus }}
            </span>
            <span v-else class="parent-placeholder">-</span>
          </template>
        </el-table-column>
        
        <el-table-column
          prop="unstockedQuantity"
          label="未入库数量"
          width="120"
          align="right"
        >
          <template #default="scope">
            <span v-if="scope.row.isChild">
              {{ scope.row.unstockedQuantity }}
            </span>
            <span v-else class="parent-placeholder">-</span>
          </template>
        </el-table-column>
        
        <el-table-column
          prop="unstockedAmount"
          label="未入库金额"
          width="120"
          align="right"
        >
          <template #default="scope">
            <span v-if="scope.row.isChild">
              {{ scope.row.unstockedAmount }}
            </span>
            <span v-else class="parent-placeholder">-</span>
          </template>
        </el-table-column>
        
        <el-table-column
          prop="arrivalDate"
          label="到货日期"
          width="120"
          align="center"
        >
          <template #default="scope">
            <span v-if="scope.row.isChild">
              {{ scope.row.arrivalDate }}
            </span>
            <span v-else class="parent-placeholder">-</span>
          </template>
        </el-table-column>
        
        <el-table-column
          prop="remark"
          label="备注信息"
          min-width="150"
        >
          <template #default="scope">
            <span v-if="scope.row.isChild">
              {{ scope.row.remark }}
            </span>
            <span v-else class="parent-placeholder">-</span>
          </template>
        </el-table-column>
      </el-table>
      
      <!-- 分页区域 - 移动到左下角 -->
      <div class="pagination-container pagination-left">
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
    </div>

    <!-- 供应商选择弹框 -->
    <el-dialog
      v-model="supplierDialogVisible"
      title="选择供应商"
      width="700px"
      :before-close="handleCloseSupplierDialog"
    >
      <div class="supplier-dialog-content">
        <!-- 供应商搜索 -->
        <div class="supplier-search">
          <el-input
            v-model="supplierSearchKeyword"
            placeholder="请输入供应商名称"
            style="width: 200px; margin-right: 10px"
          />
          <el-button type="primary" @click="handleSupplierSearch">搜索</el-button>
        </div>
        
        <!-- 供应商列表 -->
        <el-table
          :data="supplierList"
          highlight-current-row
          @current-change="handleSupplierSelect"
          style="width: 100%; margin-top: 15px"
          height="300"
        >
          <el-table-column prop="name" label="供应商名称" width="200" />
          <el-table-column prop="code" label="供应商编码" width="150" />
          <el-table-column prop="contact" label="联系人" width="120" />
          <el-table-column prop="phone" label="联系电话" />
        </el-table>
      </div>
      
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="handleCloseSupplierDialog">取消</el-button>
          <el-button type="primary" @click="handleConfirmSupplier">
            确定
          </el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref, computed, nextTick } from 'vue'
import { ElMessage, ElMessageBox, type FormInstance, type FormRules } from 'element-plus'
import { Search, Download, Refresh, CaretRight, CaretBottom } from '@element-plus/icons-vue'

// 搜索弹框显示状态
const searchPopoverVisible = ref(false)

// 搜索表单数据
const searchForm = reactive({
  supplierName: '',
  supplierId: '',
  productName: '',
  orderNo: '',
  storageStatus: '',
  orderStartDate: '',
  orderEndDate: '',
  arrivalStartDate: '',
  arrivalEndDate: '',
  warehouse: '',
  sortType: ''
})

// 供应商选择弹框
const supplierDialogVisible = ref(false)
const supplierSearchKeyword = ref('')
const supplierList = ref([
  { id: 1, name: '上海供应商A', code: 'GYS001', contact: '张经理', phone: '13800138001' },
  { id: 2, name: '北京供应商B', code: 'GYS002', contact: '李经理', phone: '13800138002' },
  { id: 3, name: '广州供应商C', code: 'GYS003', contact: '王经理', phone: '13800138003' },
  { id: 4, name: '深圳供应商D', code: 'GYS004', contact: '赵经理', phone: '13800138004' },
  { id: 5, name: '杭州供应商E', code: 'GYS005', contact: '陈经理', phone: '13800138005' },
  { id: 6, name: '成都供应商F', code: 'GYS006', contact: '刘经理', phone: '13800138006' },
])
const selectedSupplier = ref<any>(null)

// 打开供应商选择弹框
const openSupplierDialog = () => {
  supplierDialogVisible.value = true
  supplierSearchKeyword.value = ''
  selectedSupplier.value = null
}

// 关闭供应商选择弹框
const handleCloseSupplierDialog = () => {
  supplierDialogVisible.value = false
}

// 供应商搜索
const handleSupplierSearch = () => {
  // 这里应该调用API搜索供应商
  ElMessage.info('执行供应商搜索')
}

// 供应商选择
const handleSupplierSelect = (currentRow: any) => {
  selectedSupplier.value = currentRow
}

// 确认选择供应商
const handleConfirmSupplier = () => {
  if (selectedSupplier.value) {
    searchForm.supplierName = selectedSupplier.value.name
    searchForm.supplierId = selectedSupplier.value.id
    supplierDialogVisible.value = false
  } else {
    ElMessage.warning('请选择一个供应商')
  }
}

// 事件处理函数
const handleRefresh = () => {
  ElMessage.info('执行刷新操作')
  // 重置搜索条件
  handleResetSearch()
}

// 导出功能实现
const handleExport = () => {
  // 这里实现导出逻辑
  // 在实际项目中，这里应该调用后端导出接口
  // 这里我们模拟导出过程
  
  // 准备导出数据
  const exportData = prepareExportData()
  
  // 模拟导出过程
  ElMessage.success('正在导出数据...')
  
  // 模拟下载
  setTimeout(() => {
    // 在实际项目中，这里应该处理从后端返回的文件流
    // 这里我们简单模拟下载一个CSV文件
    downloadCSV(exportData)
    ElMessage.success('导出成功，已开始下载文件')
  }, 1000)
}

// 准备导出数据
const prepareExportData = () => {
  // 将所有数据扁平化处理，便于导出
  const flatData: any[] = []
  
  originalTableData.value.forEach(parent => {
    // 添加父级数据
    flatData.push({
      所属组织: parent.orgName,
      供应商: parent.supplierName,
      单据时间: '',
      单据编号: '',
      商品名称: '',
      辅助属性: '',
      仓库: '',
      单位: '',
      数量: '',
      金额: '',
      入库状态: '',
      未入库数量: '',
      未入库金额: '',
      到货日期: '',
      备注信息: ''
    })
    
    // 添加子级数据
    if (parent.children && parent.children.length > 0) {
      parent.children.forEach(child => {
        flatData.push({
          所属组织: child.orgName,
          供应商: child.supplierName,
          单据时间: child.orderDate,
          单据编号: child.orderNo,
          商品名称: child.productName,
          辅助属性: child.auxiliaryAttr,
          仓库: child.warehouse,
          单位: child.unit,
          数量: child.quantity,
          金额: child.amount,
          入库状态: child.storageStatus,
          未入库数量: child.unstockedQuantity,
          未入库金额: child.unstockedAmount,
          到货日期: child.arrivalDate,
          备注信息: child.remark
        })
      })
    }
  })
  
  return flatData
}

// 下载CSV文件
const downloadCSV = (data: any[]) => {
  // 在实际项目中，这里应该处理从后端返回的文件流
  // 这里我们简单模拟前端生成CSV文件
  
  // 创建CSV内容
  const headers = Object.keys(data[0]).join(',')
  const rows = data.map(row => 
    Object.values(row).map(value => `"${value}"`).join(',')
  )
  
  const csvContent = [headers, ...rows].join('\n')
  
  // 创建Blob并下载
  const blob = new Blob([csvContent], { type: 'text/csv;charset=utf-8;' })
  const link = document.createElement('a')
  const url = URL.createObjectURL(blob)
  
  link.setAttribute('href', url)
  link.setAttribute('download', `采购订单跟踪表_${new Date().toISOString().split('T')[0]}.csv`)
  link.style.visibility = 'hidden'
  
  document.body.appendChild(link)
  link.click()
  document.body.removeChild(link)
}

// 搜索处理
const handleSearch = () => {
  searchPopoverVisible.value = false
  ElMessage.success('搜索完成')
}

// 重置搜索
const handleResetSearch = () => {
  Object.assign(searchForm, {
    supplierName: '',
    supplierId: '',
    productName: '',
    orderNo: '',
    storageStatus: '',
    orderStartDate: '',
    orderEndDate: '',
    arrivalStartDate: '',
    arrivalEndDate: '',
    warehouse: '',
    sortType: ''
  })
  ElMessage.info('已重置搜索条件')
}

// 树状表格数据 - 重新设计数据结构
const originalTableData = ref([
  {
    id: 1,
    orgName: '总部',
    supplierName: '上海供应商A',
    isChild: false,
    children: [
      {
        id: 11,
        orgName: '总部',
        supplierName: '上海供应商A',
        orderDate: '2023-10-01',
        orderNo: 'PO20231001001',
        productName: '原材料A-批次1',
        auxiliaryAttr: '规格A',
        warehouse: '一号仓库',
        unit: '吨',
        quantity: 50,
        amount: 25000,
        storageStatus: '已入库',
        unstockedQuantity: 0,
        unstockedAmount: 0,
        arrivalDate: '2023-10-10',
        remark: '首批到货',
        isChild: true
      },
      {
        id: 12,
        orgName: '总部',
        supplierName: '上海供应商A',
        orderDate: '2023-10-01',
        orderNo: 'PO20231001001',
        productName: '原材料A-批次2',
        auxiliaryAttr: '规格A',
        warehouse: '二号仓库',
        unit: '吨',
        quantity: 50,
        amount: 25000,
        storageStatus: '未入库',
        unstockedQuantity: 50,
        unstockedAmount: 25000,
        arrivalDate: '2023-10-15',
        remark: '第二批到货',
        isChild: true
      }
    ]
  },
  {
    id: 2,
    orgName: '分部',
    supplierName: '北京供应商B',
    isChild: false,
    children: [
      {
        id: 21,
        orgName: '分部',
        supplierName: '北京供应商B',
        orderDate: '2023-10-05',
        orderNo: 'PO20231005001',
        productName: '成品B-批次1',
        auxiliaryAttr: '型号B',
        warehouse: '一号仓库',
        unit: '件',
        quantity: 100,
        amount: 40000,
        storageStatus: '已入库',
        unstockedQuantity: 0,
        unstockedAmount: 0,
        arrivalDate: '2023-10-12',
        remark: '首批到货',
        isChild: true
      },
      {
        id: 22,
        orgName: '分部',
        supplierName: '北京供应商B',
        orderDate: '2023-10-05',
        orderNo: 'PO20231005001',
        productName: '成品B-批次2',
        auxiliaryAttr: '型号B',
        warehouse: '二号仓库',
        unit: '件',
        quantity: 100,
        amount: 40000,
        storageStatus: '未入库',
        unstockedQuantity: 100,
        unstockedAmount: 40000,
        arrivalDate: '2023-10-20',
        remark: '第二批到货',
        isChild: true
      }
    ]
  },
  {
    id: 3,
    orgName: '总部',
    supplierName: '广州供应商C',
    isChild: false,
    children: [
      {
        id: 31,
        orgName: '总部',
        supplierName: '广州供应商C',
        orderDate: '2023-10-08',
        orderNo: 'PO20231008001',
        productName: '半成品C-批次1',
        auxiliaryAttr: '规格C',
        warehouse: '一号仓库',
        unit: '套',
        quantity: 30,
        amount: 18000,
        storageStatus: '已入库',
        unstockedQuantity: 0,
        unstockedAmount: 0,
        arrivalDate: '2023-10-10',
        remark: '首批到货',
        isChild: true
      },
      {
        id: 32,
        orgName: '总部',
        supplierName: '广州供应商C',
        orderDate: '2023-10-08',
        orderNo: 'PO20231008001',
        productName: '半成品C-批次2',
        auxiliaryAttr: '规格C',
        warehouse: '二号仓库',
        unit: '套',
        quantity: 20,
        amount: 12000,
        storageStatus: '已入库',
        unstockedQuantity: 0,
        unstockedAmount: 0,
        arrivalDate: '2023-10-12',
        remark: '第二批到货',
        isChild: true
      }
    ]
  },
  {
    id: 4,
    orgName: '分部',
    supplierName: '深圳供应商D',
    isChild: false,
    children: [
      {
        id: 41,
        orgName: '分部',
        supplierName: '深圳供应商D',
        orderDate: '2023-10-10',
        orderNo: 'PO20231010001',
        productName: '电子元件D-批次1',
        auxiliaryAttr: '型号D-1',
        warehouse: '一号仓库',
        unit: '个',
        quantity: 300,
        amount: 15000,
        storageStatus: '已入库',
        unstockedQuantity: 0,
        unstockedAmount: 0,
        arrivalDate: '2023-10-15',
        remark: '首批到货',
        isChild: true
      },
      {
        id: 42,
        orgName: '分部',
        supplierName: '深圳供应商D',
        orderDate: '2023-10-10',
        orderNo: 'PO20231010001',
        productName: '电子元件D-批次2',
        auxiliaryAttr: '型号D-1',
        warehouse: '二号仓库',
        unit: '个',
        quantity: 200,
        amount: 10000,
        storageStatus: '未入库',
        unstockedQuantity: 200,
        unstockedAmount: 10000,
        arrivalDate: '2023-10-25',
        remark: '第二批到货',
        isChild: true
      }
    ]
  }
])

// 过滤后的表格数据
const filteredTableData = computed(() => {
  let result = [...originalTableData.value]
  
  // 根据供应商过滤
  if (searchForm.supplierName) {
    result = result.filter(item => 
      item.supplierName.includes(searchForm.supplierName)
    )
  }
  
  // 根据商品名称过滤
  if (searchForm.productName) {
    result = result.filter(item => 
      item.children?.some(child => child.productName.includes(searchForm.productName))
    )
  }
  
  // 根据订单编号过滤
  if (searchForm.orderNo) {
    result = result.filter(item => 
      item.children?.some(child => child.orderNo.includes(searchForm.orderNo))
    )
  }
  
  // 根据入库状态过滤
  if (searchForm.storageStatus) {
    result = result.filter(item => 
      item.children?.some(child => child.storageStatus === searchForm.storageStatus)
    )
  }
  
  // 根据仓库过滤
  if (searchForm.warehouse) {
    result = result.filter(item => 
      item.children?.some(child => child.warehouse === searchForm.warehouse)
    )
  }
  
  return result
})

// 排序后的表格数据
const sortedTableData = computed(() => {
  let result = [...filteredTableData.value]
  
  // 根据排序方式进行排序
  if (searchForm.sortType === '商品排序') {
    // 按商品名称排序
    result = result.map(parent => {
      // 对子级按商品名称排序
      const sortedChildren = [...(parent.children || [])].sort((a, b) => 
        a.productName.localeCompare(b.productName)
      )
      return {
        ...parent,
        children: sortedChildren
      }
    })
  } else if (searchForm.sortType === '单据排序') {
    // 按单据编号排序
    result = result.map(parent => {
      // 对子级按单据编号排序
      const sortedChildren = [...(parent.children || [])].sort((a, b) => 
        a.orderNo.localeCompare(b.orderNo)
      )
      return {
        ...parent,
        children: sortedChildren
      }
    })
  }
  
  return result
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
  height: calc(100vh - 32px); /* 减去padding */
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

.search-btn,
.action-btn {
  display: flex;
  align-items: center;
  gap: 4px;
}

.more-actions .el-button {
  justify-content: flex-start;
  padding: 8px 16px;
}

/* 搜索弹框样式 */
.search-popover {
  padding: 0;
}

.search-form {
  padding: 16px;
}

.form-item {
  margin-bottom: 16px;
}

.form-label {
  display: block;
  margin-bottom: 6px;
  font-size: 14px;
  color: #606266;
  font-weight: 500;
}

.supplier-select {
  display: flex;
  gap: 8px;
}

.select-btn {
  min-width: 60px;
}

.date-range {
  display: flex;
  align-items: center;
  gap: 8px;
}

.date-separator {
  color: #909399;
  font-size: 12px;
  width: 20px;
  text-align: center;
}

.form-actions {
  display: flex;
  justify-content: flex-end;
  gap: 8px;
  margin-top: 20px;
  padding-top: 16px;
  border-top: 1px solid #e4e7ed;
}

.search-action-btn,
.reset-action-btn {
  min-width: 60px;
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
  min-height: 0; /* 重要：防止flex item溢出 */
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

/* 树形表格样式 */
:deep(.el-table .el-table__row--level-0) {
  background-color: #f8f9fa;
}

:deep(.el-table .el-table__row--level-1) {
  background-color: #ffffff;
}

:deep(.el-table .el-table__expand-icon) {
  transform: rotate(0deg);
  transition: transform 0.2s ease-in-out;
}

:deep(.el-table .el-table__expand-icon--expanded) {
  transform: rotate(90deg);
}

/* 父级行样式 */
.parent-row {
  font-weight: 600;
  color: #303133;
}

/* 子级行样式 */
.child-row {
  color: #606266;
}

/* 父级行占位符样式 */
.parent-placeholder {
  color: #c0c4cc;
  font-style: italic;
}

/* 分页容器样式 - 移动到左下角 */
.pagination-container {
  padding: 12px 16px;
  border-top: 1px solid #ebeef5;
  background: #fafafa;
  display: flex;
}

.pagination-left {
  justify-content: flex-start;
}

/* 供应商选择弹框样式 */
.supplier-dialog-content {
  padding: 0;
}

.supplier-search {
  display: flex;
  align-items: center;
  margin-bottom: 15px;
}

/* 弹框样式优化 */
:deep(.el-dialog) {
  border-radius: 8px;
}

:deep(.el-dialog__header) {
  padding: 20px 20px 10px;
  border-bottom: 1px solid #e4e7ed;
  margin-right: 0;
}

:deep(.el-dialog__title) {
  font-size: 16px;
  font-weight: 600;
  color: #303133;
}

:deep(.el-dialog__body) {
  padding: 20px;
}

:deep(.el-form-item) {
  margin-bottom: 20px;
}

:deep(.el-form-item__label) {
  font-weight: 500;
  color: #606266;
}

:deep(.el-dialog__footer) {
  padding: 10px 20px 20px;
  border-top: 1px solid #e4e7ed;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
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
  
  .search-popover {
    width: 280px !important;
  }
  
  :deep(.el-dialog) {
    width: 90% !important;
    max-width: 400px;
  }
  
  .pagination-container {
    justify-content: center;
  }
}

/* 美化滚动条 */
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