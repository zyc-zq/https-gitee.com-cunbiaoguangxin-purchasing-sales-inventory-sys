<template>
  <div class="demo-container">
    <h1>GoodSearchForm 组件演示</h1>
    
    <!-- 示例1: 基础用法 -->
    <div class="demo-section">
      <h2>1. 基础用法 - 显示所有字段</h2>
      <p class="description">点击"三个点"按钮打开搜索表单，默认显示所有字段</p>
      
      <div class="demo-box">
        <GoodSearchForm 
          v-model="searchForm1"
          @search="handleSearch1"
        />
      </div>
      
      <div class="result-box">
        <h3>搜索结果：</h3>
        <pre>{{ JSON.stringify(searchForm1, null, 2) }}</pre>
      </div>
    </div>

    <el-divider></el-divider>

    <!-- 示例2: 配置部分字段 -->
    <div class="demo-section">
      <h2>2. 配置显示字段 - 只显示常用字段</h2>
      <p class="description">只显示：商品名称、单据编号、供应商、单据日期、审核状态</p>
      
      <div class="demo-box">
        <GoodSearchForm 
          v-model="searchForm2"
          :config="config2"
          @search="handleSearch2"
        />
      </div>
      
      <div class="result-box">
        <h3>搜索结果：</h3>
        <pre>{{ JSON.stringify(searchForm2, null, 2) }}</pre>
      </div>
    </div>

    <el-divider></el-divider>

    <!-- 示例3: 自定义字段 -->
    <div class="demo-section">
      <h2>3. 添加自定义字段</h2>
      <p class="description">在基础字段上添加：订单状态、客户选择、发货日期、快递单号</p>
      
      <div class="demo-box">
        <GoodSearchForm 
          v-model="searchForm3"
          :config="config3"
          @search="handleSearch3"
        />
      </div>
      
      <div class="result-box">
        <h3>搜索结果：</h3>
        <pre>{{ JSON.stringify(searchForm3, null, 2) }}</pre>
      </div>
    </div>

    <el-divider></el-divider>

    <!-- 示例4: 完整表格示例 -->
    <div class="demo-section">
      <h2>4. 实际应用 - 带表格的完整示例</h2>
      <p class="description">模拟 BorForm 中的实际使用场景</p>
      
      <div class="borForm-demo">
        <div class="layout">
          <GoodSearchForm 
            v-model="searchForm4"
            :default-days="7"
            @search="loadTableData"
          />
          
          <el-button-group>
            <el-button icon="el-icon-refresh" @click="refreshData">刷新</el-button>
            <el-button icon="el-icon-plus" type="primary">新增</el-button>
            <el-button icon="el-icon-download">导出</el-button>
          </el-button-group>
        </div>
        
        <el-divider></el-divider>
        
        <el-table
          :data="tableData"
          border
          style="width: 100%"
          height="400"
        >
          <el-table-column type="selection" width="55"></el-table-column>
          <el-table-column prop="number" label="单据编号" width="150"></el-table-column>
          <el-table-column prop="goods" label="商品名称" width="150"></el-table-column>
          <el-table-column prop="supplier" label="供应商" width="120"></el-table-column>
          <el-table-column prop="total" label="金额" width="100"></el-table-column>
          <el-table-column prop="billDate" label="单据日期" width="120"></el-table-column>
          <el-table-column prop="examine" label="审核状态" width="100">
            <template #default="scope">
              <el-tag :type="scope.row.examine === 2 ? 'success' : 'info'">
                {{ scope.row.examine === 2 ? '已审核' : '未审核' }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="state" label="入库状态" width="100">
            <template #default="scope">
              <el-tag :type="getStateType(scope.row.state)">
                {{ getStateText(scope.row.state) }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="data" label="备注"></el-table-column>
          <el-table-column label="操作" width="150" fixed="right">
            <template #default="scope">
              <el-button type="text" size="small">查看</el-button>
              <el-button type="text" size="small">编辑</el-button>
              <el-button type="text" size="small">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
        
        <el-pagination
          class="tablePagination"
          :current-page="page.current"
          :total="page.total"
          :page-size="page.size"
          :page-sizes="[30, 60, 90, 150]"
          layout="prev, pager, next, jumper, sizes, total"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
        >
        </el-pagination>
      </div>
    </div>

    <!-- 操作区域 -->
    <div class="action-section">
      <h2>组件方法演示</h2>
      <el-button @click="resetForm1">重置示例1的表单</el-button>
      <el-button @click="resetForm2">重置示例2的表单</el-button>
      <el-button @click="resetForm3">重置示例3的表单</el-button>
      <el-button @click="resetForm4">重置示例4的表单</el-button>
      <el-button type="primary" @click="showAllData">查看所有搜索数据</el-button>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue'
import GoodSearchForm from '@/components/goodSearchConpoent'
import type { SearchFormData, GoodSearchConfig } from '@/components/goodSearchConpoent'
import { ElMessage } from 'element-plus'

// 示例1: 基础用法
const searchForm1 = ref<SearchFormData>({})
const searchFormRef1 = ref()

const handleSearch1 = (formData: SearchFormData) => {
  ElMessage.success('示例1 - 搜索触发！')
  console.log('示例1 搜索参数:', formData)
}

// 示例2: 配置部分字段
const searchForm2 = ref<SearchFormData>({})
const searchFormRef2 = ref()

const config2: GoodSearchConfig = {
  showGoods: true,
  showNumber: true,
  showSupplier: true,
  showBillDate: true,
  showExamine: true,
  showPeople: false,
  showArrivalDate: false,
  showUser: false,
  showState: false,
  showRemark: false
}

const handleSearch2 = (formData: SearchFormData) => {
  ElMessage.success('示例2 - 搜索触发！')
  console.log('示例2 搜索参数:', formData)
}

// 示例3: 自定义字段
const searchForm3 = ref<SearchFormData>({})
const searchFormRef3 = ref()

const config3: GoodSearchConfig = {
  showGoods: true,
  showNumber: true,
  showSupplier: true,
  showBillDate: true,
  showArrivalDate: false,
  showUser: false,
  showPeople: false,
  showExamine: false,
  showState: false,
  showRemark: false,
  customFields: [
    {
      key: 'orderStatus',
      type: 'select',
      label: '订单状态',
      options: [
        { label: '待处理', value: 1 },
        { label: '处理中', value: 2 },
        { label: '已完成', value: 3 },
        { label: '已取消', value: 4 }
      ]
    },
    {
      key: 'customerId',
      type: 'nodList',
      label: '请选择客户',
      nodListConfig: {
        action: 'service/customerRecord',
        scene: 'customer'
      }
    },
    {
      key: 'deliveryDate',
      type: 'date',
      label: '发货日期'
    },
    {
      key: 'trackingNumber',
      type: 'input',
      label: '请输入快递单号'
    }
  ]
}

const handleSearch3 = (formData: SearchFormData) => {
  ElMessage.success('示例3 - 搜索触发！')
  console.log('示例3 搜索参数:', formData)
}

// 示例4: 完整表格示例
const searchForm4 = ref<SearchFormData>({})
const searchFormRef4 = ref()

// 模拟表格数据
const tableData = ref([
  {
    id: 1,
    number: 'PO20241027001',
    goods: '联想笔记本电脑',
    supplier: '联想供应商',
    total: '15000.00',
    billDate: '2024-10-20',
    examine: 2,
    state: 3,
    data: '正常采购'
  },
  {
    id: 2,
    number: 'PO20241027002',
    goods: '戴尔显示器',
    supplier: '戴尔供应商',
    total: '8000.00',
    billDate: '2024-10-21',
    examine: 1,
    state: 2,
    data: '紧急采购'
  },
  {
    id: 3,
    number: 'PO20241027003',
    goods: '罗技鼠标',
    supplier: '罗技供应商',
    total: '1200.00',
    billDate: '2024-10-22',
    examine: 2,
    state: 1,
    data: ''
  },
  {
    id: 4,
    number: 'PO20241027004',
    goods: '机械键盘',
    supplier: '赛睿供应商',
    total: '3500.00',
    billDate: '2024-10-23',
    examine: 2,
    state: 3,
    data: '批量采购'
  },
  {
    id: 5,
    number: 'PO20241027005',
    goods: 'iPad Pro',
    supplier: '苹果供应商',
    total: '28000.00',
    billDate: '2024-10-24',
    examine: 1,
    state: 1,
    data: '高端设备'
  }
])

const page = reactive({
  current: 1,
  total: 100,
  size: 30
})

const loadTableData = (formData: SearchFormData) => {
  ElMessage.success('正在加载数据...')
  console.log('示例4 搜索参数:', formData)
  // 这里可以调用实际的API
}

const refreshData = () => {
  ElMessage.success('数据已刷新！')
  loadTableData(searchForm4.value)
}

const handleSizeChange = (val: number) => {
  page.size = val
  loadTableData(searchForm4.value)
}

const handleCurrentChange = (val: number) => {
  page.current = val
  loadTableData(searchForm4.value)
}

const getStateType = (state: number) => {
  const types = ['', 'info', 'warning', 'success', 'danger']
  return types[state] || 'info'
}

const getStateText = (state: number) => {
  const texts = ['', '未入库', '部分入库', '已入库', '关闭']
  return texts[state] || '未知'
}

// 重置表单方法
const resetForm1 = () => {
  searchForm1.value = {}
  ElMessage.success('示例1 表单已重置')
}

const resetForm2 = () => {
  searchForm2.value = {}
  ElMessage.success('示例2 表单已重置')
}

const resetForm3 = () => {
  searchForm3.value = {}
  ElMessage.success('示例3 表单已重置')
}

const resetForm4 = () => {
  searchForm4.value = {}
  ElMessage.success('示例4 表单已重置')
}

const showAllData = () => {
  console.log('=== 所有搜索数据 ===')
  console.log('示例1:', searchForm1.value)
  console.log('示例2:', searchForm2.value)
  console.log('示例3:', searchForm3.value)
  console.log('示例4:', searchForm4.value)
  ElMessage.success('所有数据已输出到控制台，请按F12查看')
}
</script>

<style scoped>
.demo-container {
  padding: 20px;
  background: #f5f5f5;
  min-height: 100vh;
}

h1 {
  text-align: center;
  color: #333;
  margin-bottom: 30px;
  font-size: 32px;
}

.demo-section {
  background: white;
  padding: 30px;
  margin-bottom: 30px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.demo-section h2 {
  color: #409eff;
  margin-bottom: 10px;
  font-size: 24px;
}

.description {
  color: #666;
  margin-bottom: 20px;
  font-size: 14px;
}

.demo-box {
  background: #f9f9f9;
  padding: 20px;
  border-radius: 4px;
  border: 1px dashed #ddd;
  margin-bottom: 20px;
}

.result-box {
  background: #f0f9ff;
  padding: 15px;
  border-radius: 4px;
  border: 1px solid #b3d8ff;
}

.result-box h3 {
  color: #409eff;
  margin-bottom: 10px;
  font-size: 16px;
}

.result-box pre {
  background: #fff;
  padding: 15px;
  border-radius: 4px;
  overflow-x: auto;
  font-family: 'Courier New', monospace;
  font-size: 13px;
  line-height: 1.6;
  color: #333;
}

.borForm-demo {
  background: white;
  padding: 20px;
  border-radius: 4px;
  border: 1px solid #eee;
}

.layout {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.tablePagination {
  margin-top: 20px;
  text-align: right;
}

.action-section {
  background: white;
  padding: 30px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  text-align: center;
}

.action-section h2 {
  color: #333;
  margin-bottom: 20px;
  font-size: 20px;
}

.action-section .el-button {
  margin: 0 10px 10px 0;
}

:deep(.el-divider) {
  margin: 40px 0;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .layout {
    flex-direction: column;
    gap: 10px;
  }
  
  .demo-container {
    padding: 10px;
  }
  
  .demo-section {
    padding: 15px;
  }
}
</style>

