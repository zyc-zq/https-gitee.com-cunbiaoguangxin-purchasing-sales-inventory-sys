<template>
  <div class="good-search-demo">
    <el-card header="商品搜索组件演示 - GoodSearchForm">
      <el-space direction="vertical" :size="20" style="width: 100%">
        
        <!-- 演示1: 默认配置 -->
        <el-card class="demo-card">
          <template #header>
            <div class="card-header">
              <span>演示1：默认配置（显示所有字段）</span>
            </div>
          </template>
          <div class="demo-content">
            <GoodSearchForm
              v-model="searchData1"
              @search="handleSearch1"
            />
            <el-divider />
            <div class="result-box">
              <strong>搜索结果：</strong>
              <pre>{{ JSON.stringify(searchData1, null, 2) }}</pre>
            </div>
          </div>
        </el-card>

        <!-- 演示2: 自定义显示字段 -->
        <el-card class="demo-card">
          <template #header>
            <div class="card-header">
              <span>演示2：只显示部分字段（商品名称、单据编号、供应商、日期）</span>
            </div>
          </template>
          <div class="demo-content">
            <GoodSearchForm
              v-model="searchData2"
              :config="config2"
              @search="handleSearch2"
            />
            <el-divider />
            <div class="result-box">
              <strong>搜索结果：</strong>
              <pre>{{ JSON.stringify(searchData2, null, 2) }}</pre>
            </div>
          </div>
        </el-card>

        <!-- 演示3: 带自定义字段 -->
        <el-card class="demo-card">
          <template #header>
            <div class="card-header">
              <span>演示3：带自定义字段（商品类型、品牌、仓库等）</span>
            </div>
          </template>
          <div class="demo-content">
            <GoodSearchForm
              v-model="searchData3"
              :config="config3"
              @search="handleSearch3"
            />
            <el-divider />
            <div class="result-box">
              <strong>搜索结果：</strong>
              <pre>{{ JSON.stringify(searchData3, null, 2) }}</pre>
            </div>
          </div>
        </el-card>

        <!-- 演示4: 自定义默认日期范围 -->
        <el-card class="demo-card">
          <template #header>
            <div class="card-header">
              <span>演示4：自定义默认日期范围（最近7天）</span>
            </div>
          </template>
          <div class="demo-content">
            <GoodSearchForm
              v-model="searchData4"
              :config="config4"
              :defaultDays="7"
              @search="handleSearch4"
            />
            <el-divider />
            <div class="result-box">
              <strong>搜索结果：</strong>
              <pre>{{ JSON.stringify(searchData4, null, 2) }}</pre>
            </div>
          </div>
        </el-card>

        <!-- 组件说明 -->
        <el-card class="demo-card">
          <template #header>
            <div class="card-header">
              <span>📖 组件使用说明</span>
            </div>
          </template>
          <div class="usage-content">
            <h3>基本用法</h3>
            <div class="code-block">
              <pre><code>{{ basicUsage }}</code></pre>
            </div>
            
            <h3 style="margin-top: 20px">配置项说明</h3>
            <el-table :data="configTableData" border style="margin-top: 10px">
              <el-table-column prop="field" label="字段名" width="180" />
              <el-table-column prop="type" label="类型" width="120" />
              <el-table-column prop="default" label="默认值" width="100" />
              <el-table-column prop="desc" label="说明" />
            </el-table>

            <h3 style="margin-top: 20px">自定义字段配置</h3>
            <div class="code-block">
              <pre><code>{{ customFieldUsage }}</code></pre>
            </div>
          </div>
        </el-card>

      </el-space>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue'
import GoodSearchForm from '@/components/goodSearchConpoent/GoodSearchForm.vue'
import type { SearchFormData, GoodSearchConfig } from '@/components/goodSearchConpoent/type'
import { ElMessage } from 'element-plus'

// 演示1：默认配置
const searchData1 = ref<SearchFormData>({})
const handleSearch1 = (data: SearchFormData) => {
  ElMessage.success('演示1 - 执行搜索')
  console.log('演示1搜索数据：', data)
}

// 演示2：自定义显示字段
const searchData2 = ref<SearchFormData>({})
const config2: GoodSearchConfig = {
  showGoods: true,
  showNumber: true,
  showSupplier: true,
  showBillDate: true,
  showPeople: false,
  showArrivalDate: false,
  showUser: false,
  showExamine: false,
  showState: false,
  showRemark: false
}
const handleSearch2 = (data: SearchFormData) => {
  ElMessage.success('演示2 - 执行搜索')
  console.log('演示2搜索数据：', data)
}

// 演示3：带自定义字段
const searchData3 = ref<SearchFormData>({})
const config3: GoodSearchConfig = {
  showGoods: true,
  showNumber: true,
  showSupplier: true,
  showBillDate: true,
  customFields: [
    {
      key: 'goodsType',
      label: '商品类型',
      type: 'select',
      options: [
        { label: '成品', value: 1 },
        { label: '原材料', value: 2 },
        { label: '半成品', value: 3 }
      ]
    },
    {
      key: 'brand',
      label: '品牌',
      type: 'input'
    },
    {
      key: 'warehouse',
      label: '仓库',
      type: 'nodList',
      nodListConfig: {
        action: 'service/warehouseRecord',
        scene: 'warehouse'
      }
    }
  ]
}
const handleSearch3 = (data: SearchFormData) => {
  ElMessage.success('演示3 - 执行搜索')
  console.log('演示3搜索数据：', data)
}

// 演示4：自定义默认日期范围
const searchData4 = ref<SearchFormData>({})
const config4: GoodSearchConfig = {
  showGoods: true,
  showBillDate: true,
  showExamine: true,
  showState: true
}
const handleSearch4 = (data: SearchFormData) => {
  ElMessage.success('演示4 - 执行搜索')
  console.log('演示4搜索数据：', data)
}

// 基本用法代码
const basicUsage = `<template>
  <GoodSearchForm
    v-model="searchData"
    :config="config"
    :defaultDays="30"
    @search="handleSearch"
  />
</template>

<script setup lang="ts">
import GoodSearchForm from '@/components/goodSearchConpoent/GoodSearchForm.vue'
import type { SearchFormData, GoodSearchConfig } from '@/components/goodSearchConpoent/type'

const searchData = ref<SearchFormData>({})
const config: GoodSearchConfig = {
  showGoods: true,
  showNumber: true,
  showSupplier: true
}

const handleSearch = (data: SearchFormData) => {
  console.log('搜索数据：', data)
  // 执行搜索逻辑
}
<\/script>`

// 自定义字段用法代码
const customFieldUsage = `const config: GoodSearchConfig = {
  customFields: [
    {
      key: 'goodsType',
      label: '商品类型',
      type: 'select',
      options: [
        { label: '成品', value: 1 },
        { label: '原材料', value: 2 }
      ]
    },
    {
      key: 'brand',
      label: '品牌',
      type: 'input'
    },
    {
      key: 'warehouse',
      label: '仓库',
      type: 'nodList',
      nodListConfig: {
        action: 'service/warehouseRecord',
        scene: 'warehouse'
      }
    }
  ]
}`

// 配置项表格数据
const configTableData = [
  { field: 'showGoods', type: 'boolean', default: 'true', desc: '是否显示商品名称搜索' },
  { field: 'showNumber', type: 'boolean', default: 'true', desc: '是否显示单据编号搜索' },
  { field: 'showSupplier', type: 'boolean', default: 'true', desc: '是否显示供应商选择' },
  { field: 'showPeople', type: 'boolean', default: 'true', desc: '是否显示关联人员选择' },
  { field: 'showBillDate', type: 'boolean', default: 'true', desc: '是否显示单据日期范围' },
  { field: 'showArrivalDate', type: 'boolean', default: 'true', desc: '是否显示到货日期范围' },
  { field: 'showUser', type: 'boolean', default: 'true', desc: '是否显示制单人选择' },
  { field: 'showExamine', type: 'boolean', default: 'true', desc: '是否显示审核状态选择' },
  { field: 'showState', type: 'boolean', default: 'true', desc: '是否显示入库状态选择' },
  { field: 'showRemark', type: 'boolean', default: 'true', desc: '是否显示备注信息搜索' },
  { field: 'customFields', type: 'array', default: '[]', desc: '自定义字段配置数组' },
  { field: 'defaultDays', type: 'number', default: '30', desc: '默认日期范围（天数）' }
]
</script>

<style scoped>
.good-search-demo {
  padding: 20px;
}

.demo-card {
  margin-bottom: 20px;
}

.card-header {
  font-weight: bold;
  font-size: 16px;
}

.demo-content {
  padding: 10px 0;
}

.result-box {
  background-color: #f5f7fa;
  padding: 15px;
  border-radius: 4px;
  margin-top: 10px;
}

.result-box pre {
  margin: 10px 0 0 0;
  font-family: 'Courier New', Courier, monospace;
  font-size: 13px;
  color: #606266;
}

.usage-content {
  padding: 10px;
}

.usage-content h3 {
  color: #409eff;
  font-size: 16px;
  margin-bottom: 10px;
}

.code-block {
  background-color: #f5f7fa;
  border: 1px solid #e4e7ed;
  border-radius: 4px;
  overflow-x: auto;
}

.code-block pre {
  margin: 0;
  padding: 15px;
  overflow-x: auto;
}

.code-block code {
  font-family: 'Courier New', Courier, monospace;
  font-size: 13px;
  line-height: 1.6;
  color: #303133;
  white-space: pre;
}
</style>

