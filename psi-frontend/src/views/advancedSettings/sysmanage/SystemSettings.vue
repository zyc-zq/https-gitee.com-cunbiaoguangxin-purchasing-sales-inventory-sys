<!--
 * @Description: 系统设置页面
-->
<template>
  <div class="system-settings">
    <my-form
      :model="formData"
      :items="formItems"
      formtitle="系统设置"
      :showback="true"
      :showreset="false"
      submittext="保存设置"
      @do-submit="handleSave"
    >
      <!-- 自定义表单项内容 -->
      <template #itemdefault="{ item, model }">
        <!-- 基础信息 -->
        <div v-if="item.prop === 'basic'" class="basic-info-section">
          <h4>基础信息</h4>
          <el-form :model="model" label-width="100px">
            <el-form-item label="系统名称" required>
              <el-input v-model="model.basic.systemName" placeholder="请输入系统名称" />
            </el-form-item>
            <el-form-item label="公司名称" required>
              <el-input v-model="model.basic.companyName" placeholder="请输入公司名称" />
            </el-form-item>
            <el-form-item label="备案信息">
              <el-input v-model="model.basic.filingInfo" placeholder="请输入备案信息" />
            </el-form-item>
            <el-form-item label="公告信息">
              <el-input
                v-model="model.basic.notice"
                type="textarea"
                :rows="5"
                placeholder="请输入公告信息"
                resize="vertical"
              />
            </el-form-item>
          </el-form>
        </div>

        <!-- 功能参数 -->
        <div v-else-if="item.prop === 'function'" class="function-params-section">
          <h4>功能参数</h4>
          <my-table
            :tabdata="functionTableData"
            :tabdatacolumns="functionColumns"
            :istabpage="false"
            :istabseq="true"
            :tabattr="{ border: true, stripe: true }"
          >
            <template #customercell="{ column, row }">
              <template v-if="column.prop === 'config'">
                <!-- 开关类型 -->
                <el-switch
                  v-if="row.type === 'switch'"
                  v-model="row.value"
                  @change="handleFunctionChange(row)"
                />
                <!-- 复合控件：开关 + 税率输入框 -->
                <div v-else-if="row.key === 'enableTax'" class="tax-config">
                  <el-switch v-model="row.value" @change="handleFunctionChange(row)" />
                  <span class="tax-label">增值税税率</span>
                  <el-input
                    v-model="row.extra"
                    type="number"
                    :min="0"
                    :max="100"
                    class="tax-input"
                    @change="handleFunctionChange(row)"
                  />
                  <span>%</span>
                </div>
                <!-- 下拉选择类型 -->
                <el-select
                  v-else-if="row.type === 'select'"
                  v-model="row.value"
                  @change="handleFunctionChange(row)"
                >
                  <el-option
                    v-for="option in row.options"
                    :key="option.value"
                    :label="option.label"
                    :value="option.value"
                  />
                </el-select>
                <!-- 数字输入类型 -->
                <el-input-number
                  v-else-if="row.type === 'number'"
                  v-model="row.value"
                  :min="0"
                  :precision="0"
                  @change="handleFunctionChange(row)"
                />
              </template>
            </template>
          </my-table>
        </div>

        <!-- 物流配置 -->
        <div v-else-if="item.prop === 'logistics'" class="logistics-section">
          <h4>物流配置</h4>
          <my-table
            :tabdata="logisticsTableData"
            :tabdatacolumns="logisticsColumns"
            :istabpage="false"
            :istabseq="true"
            :tabattr="{ border: true, stripe: true }"
          >
            <template #header>
              <el-button type="primary" size="small" @click="handleAddLogistics">
                <el-icon><Plus /></el-icon>
                添加物流
              </el-button>
            </template>
            <template #customercell="{ column, row }">
              <template v-if="column.prop === 'enabled'">
                <el-switch
                  v-model="row.enabled"
                  :disabled="row.key === 'auto'"
                  @change="handleLogisticsChange"
                />
              </template>
              <template v-else-if="column.prop === 'operate'">
                <el-button
                  v-if="row.key !== 'auto'"
                  type="danger"
                  size="small"
                  @click="handleDeleteLogistics(row)"
                >
                  <el-icon><Delete /></el-icon>
                  删除
                </el-button>
              </template>
            </template>
          </my-table>
        </div>

        <!-- 列表配置 -->
        <div v-else-if="isListConfig(item.prop)" class="list-config-section">
          <h4>{{ getListConfigTitle(item.prop) }}</h4>
          <input-list-config
            v-model:model-value="formData[item.prop as keyof typeof formData] as string[]"
            :label="getListConfigTitle(item.prop)"
            :placeholder="`请输入${getListConfigTitle(item.prop)}名称`"
            :protected-items="getProtectedItems(item.prop)"
            :reserved-items="getReservedItems(item.prop)"
          />
        </div>
      </template>
    </my-form>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, computed } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus, Delete } from '@element-plus/icons-vue'
import MyForm from '@/components/myform/MyForm.vue'
import MyTable from '@/components/mytable/MyTable.vue'
import InputListConfig from './components/InputListConfig.vue'
import { getSystemSettings, saveSystemSettings, SystemConfigTransformer } from '@/apis/advancedSettings/systemSettings'
import type { MyFormProps } from '@/components/myform/type'
import type { MyTableColumn, PageDTO } from '@/components/mytable/type'

// 表单数据
const formData = reactive({
  basic: {
    systemName: '',
    companyName: '',
    filingInfo: '',
    notice: ''
  },
  function: {
    autoAudit: false,
    enableTax: false,
    taxRate: 13,
    allowNegativeInventory: false,
    pricingMethod: 'fifo',
    accountingType: 'warehouse',
    costRule: 'balance',
    quantityDecimal: 2,
    amountDecimal: 2,
    reportDays: 365
  },
  logistics: [
    { key: 'auto', name: '自动物流', enabled: true }
  ],
  brand: [],
  unit: [],
  customerCategory: [],
  customerGrade: [],
  supplierCategory: []
})

// 表单配置项
const formItems: MyFormProps<any>['items'] = [
  { prop: 'basic', label: '基础信息', type: 'input' },
  { prop: 'function', label: '功能参数', type: 'input' },
  { prop: 'logistics', label: '物流配置', type: 'input' },
  { prop: 'brand', label: '商品品牌', type: 'input' },
  { prop: 'unit', label: '计量单位', type: 'input' },
  { prop: 'customerCategory', label: '客户类别', type: 'input' },
  { prop: 'customerGrade', label: '客户等级', type: 'input' },
  { prop: 'supplierCategory', label: '供应商类别', type: 'input' }
]

// 功能参数表格数据
const functionTableData = computed<PageDTO<any>>(() => ({
  total: functionRows.length,
  pageIndex: 1,
  pageSize: functionRows.length,
  rows: functionRows
}))

// 功能参数表格列配置
const functionColumns: MyTableColumn[] = [
  { prop: 'name', label: '功能名称', width: '200' },
  { prop: 'config', label: '功能配置', width: '300' },
  { prop: 'description', label: '功能说明' }
]

// 物流配置表格数据
const logisticsTableData = computed<PageDTO<any>>(() => ({
  total: formData.logistics.length,
  pageIndex: 1,
  pageSize: formData.logistics.length,
  rows: formData.logistics
}))

// 物流配置表格列配置
const logisticsColumns: MyTableColumn[] = [
  { prop: 'key', label: '物流标识', width: '150' },
  { prop: 'name', label: '物流名称', width: '150' },
  { prop: 'enabled', label: '启用状态', width: '150' },
  { prop: 'operate', label: '操作', width: '120' }
]

// 功能参数行数据
const functionRows = reactive([
  {
    key: 'autoAudit',
    name: '自动审核',
    value: computed(() => formData.function.autoAudit),
    type: 'switch',
    description: '启用后单据模块将自动审核'
  },
  {
    key: 'enableTax',
    name: '启用税金',
    value: computed(() => formData.function.enableTax),
    extra: computed(() => formData.function.taxRate),
    description: '增值税税率'
  },
  {
    key: 'allowNegativeInventory',
    name: '允许负库存',
    value: computed(() => formData.function.allowNegativeInventory),
    type: 'switch',
    description: '启用后商品库存将允许为负数'
  },
  {
    key: 'pricingMethod',
    name: '计价方法',
    value: computed(() => formData.function.pricingMethod),
    type: 'select',
    options: [
      { label: '先进先出', value: 'fifo' },
      { label: '基础计价', value: 'base' },
      { label: '移动平均', value: 'ma' }
    ],
    description: '根据实际情况选择相应计价方法'
  },
  {
    key: 'accountingType',
    name: '核算类型',
    value: computed(() => formData.function.accountingType),
    type: 'select',
    options: [
      { label: '分仓核算', value: 'warehouse' },
      { label: '总仓核算', value: 'headquarters' }
    ],
    description: '根据实际情况选择相应核算类型'
  },
  {
    key: 'costRule',
    name: '成本规则',
    value: computed(() => formData.function.costRule),
    type: 'select',
    options: [
      { label: '结存结余', value: 'balance' },
      { label: '辅助属性', value: 'attr' },
      { label: '批次日期', value: 'batch' },
      { label: '属性批次', value: 'aab' }
    ],
    description: '根据实际情况选择相应成本规则'
  },
  {
    key: 'quantityDecimal',
    name: '数量位数',
    value: computed(() => formData.function.quantityDecimal),
    type: 'select',
    options: [
      { label: '0位小数', value: 0 },
      { label: '1位小数', value: 1 },
      { label: '2位小数', value: 2 },
      { label: '3位小数', value: 3 },
      { label: '4位小数', value: 4 }
    ],
    description: '全局数量小数位数范围'
  },
  {
    key: 'amountDecimal',
    name: '金额位数',
    value: computed(() => formData.function.amountDecimal),
    type: 'select',
    options: [
      { label: '2位小数', value: 2 },
      { label: '3位小数', value: 3 },
      { label: '4位小数', value: 4 }
    ],
    description: '全局金额小数位数范围'
  },
  {
    key: 'reportDays',
    name: '报表天数',
    value: computed(() => formData.function.reportDays),
    type: 'number',
    description: '全局报表统计天数范围'
  }
])

// 工具函数
const isListConfig = (prop: string) => {
  const listConfigs = ['brand', 'unit', 'customerCategory', 'customerGrade', 'supplierCategory']
  return listConfigs.indexOf(prop) !== -1
}

const getListConfigTitle = (prop: string) => {
  const titles: Record<string, string> = {
    brand: '商品品牌',
    unit: '计量单位',
    customerCategory: '客户类别',
    customerGrade: '客户等级',
    supplierCategory: '供应商类别'
  }
  return titles[prop] || prop
}

const getProtectedItems = (prop: string) => {
  const protectedItems: Record<string, string[]> = {
    customerCategory: ['常规类别'],
    customerGrade: ['常规等级'],
    supplierCategory: ['常规类别']
  }
  return protectedItems[prop] || []
}

const getReservedItems = (prop: string) => {
  const reservedItems: Record<string, string[]> = {
    unit: ['多单位', '-1'],
    customerCategory: ['常规类别'],
    customerGrade: ['常规等级'],
    supplierCategory: ['常规类别']
  }
  return reservedItems[prop] || []
}

// 事件处理函数
const handleFunctionChange = (row: any) => {
  switch (row.key) {
    case 'autoAudit':
      formData.function.autoAudit = row.value
      break
    case 'enableTax':
      formData.function.enableTax = row.value
      if (row.extra !== undefined) {
        formData.function.taxRate = row.extra
      }
      break
    case 'allowNegativeInventory':
      formData.function.allowNegativeInventory = row.value
      break
    case 'pricingMethod':
      formData.function.pricingMethod = row.value
      break
    case 'accountingType':
      formData.function.accountingType = row.value
      break
    case 'costRule':
      formData.function.costRule = row.value
      break
    case 'quantityDecimal':
      formData.function.quantityDecimal = row.value
      break
    case 'amountDecimal':
      formData.function.amountDecimal = row.value
      break
    case 'reportDays':
      formData.function.reportDays = row.value
      break
  }
}

const handleLogisticsChange = () => {
  // 物流配置变化处理
}

const handleAddLogistics = () => {
  const newItem = {
    key: `custom_${Date.now()}`,
    name: '自定义物流',
    enabled: false
  }
  formData.logistics.push(newItem)
}

const handleDeleteLogistics = (row: any) => {
  const index = formData.logistics.findIndex(item => item.key === row.key)
  if (index > -1) {
    formData.logistics.splice(index, 1)
    ElMessage.success('删除成功')
  }
}

// 获取系统设置
const fetchSystemSettings = () => {
  return getSystemSettings().then(res => {
    if (res.code === 10000) {
      // 使用数据转换器将后端格式转换为前端格式
      const transformedData = SystemConfigTransformer.transformFromApiFormat(res.data || [])
      // 手动合并数据，避免使用Object.assign
      if (transformedData.basic) {
        formData.basic = { ...formData.basic, ...transformedData.basic }
      }
      if (transformedData.function) {
        formData.function = { ...formData.function, ...transformedData.function }
      }
      if (transformedData.logistics) {
        formData.logistics = [...transformedData.logistics]
      }
      if (transformedData.brand) {
        formData.brand = [...transformedData.brand] as never[]
      }
      if (transformedData.unit) {
        formData.unit = [...transformedData.unit] as never[]
      }
      if (transformedData.customerCategory) {
        formData.customerCategory = [...transformedData.customerCategory] as never[]
      }
      if (transformedData.customerGrade) {
        formData.customerGrade = [...transformedData.customerGrade] as never[]
      }
      if (transformedData.supplierCategory) {
        formData.supplierCategory = [...transformedData.supplierCategory] as never[]
      }
      ElMessage.success('配置信息加载成功')
    } else {
      ElMessage.error(res.message || '获取配置信息失败')
    }
  }).catch(error => {
    console.error('获取系统设置失败:', error)
    ElMessage.error('获取配置信息失败，请稍后重试')
  })
}

// 保存设置
const handleSave = (data: any) => {
  ElMessageBox.confirm('确定要保存系统设置吗？', '确认保存', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    // 使用数据转换器将前端格式转换为后端格式
    const apiData = SystemConfigTransformer.transformToApiFormat(formData)
    return saveSystemSettings(apiData)
  }).then(res => {
    if (res.code === 10000) {
      ElMessage.success('系统设置保存成功！')
    } else {
      ElMessage.error(res.message || '保存失败，请稍后重试')
    }
  }).catch(error => {
    if (error !== 'cancel') {
      console.error('保存系统设置失败:', error)
      ElMessage.error('保存失败，请稍后重试')
    } else {
      ElMessage.info('已取消保存')
    }
  })
}

// 页面加载时获取数据
onMounted(() => {
  fetchSystemSettings()
})
</script>

<style scoped lang="scss">
.system-settings {
  // 使用项目统一的容器样式
  .basic-info-section,
  .function-params-section,
  .logistics-section,
  .list-config-section {
    margin-bottom: 24px;
    
    h4 {
      margin: 0 0 16px 0;
      font-size: 16px;
      font-weight: 500;
      color: #303133;
      padding-bottom: 8px;
      border-bottom: 1px solid #e4e7ed;
    }
  }

  // 税率配置样式
  .tax-config {
    display: flex;
    align-items: center;
    gap: 8px;
    
    .tax-label {
      white-space: nowrap;
      margin-right: 8px;
    }
    
    .tax-input {
      width: 80px;
    }
  }

  // 表格样式调整
  :deep(.el-table) {
    margin-top: 16px;
  }

  // 表单项样式调整
  :deep(.el-form-item) {
    margin-bottom: 20px;
  }

  // 输入框宽度统一
  :deep(.el-input) {
    width: 400px;
  }

  :deep(.el-textarea) {
    width: 400px;
  }
}
</style>
