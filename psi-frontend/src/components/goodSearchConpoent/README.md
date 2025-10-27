# GoodSearchForm 商品搜索表单组件

一个通用的商品/单据搜索表单组件，支持多种搜索条件配置和自定义字段扩展。

## 功能特性

- 🔍 支持多种搜索条件：商品名称、单据编号、供应商、人员、日期范围等
- 🎛️ 灵活的配置项，可显示/隐藏任意字段
- 🔧 支持自定义字段扩展
- 📅 自动初始化默认日期范围
- 💾 支持 v-model 双向绑定
- 📱 响应式设计，适配不同屏幕

## 基础用法

### 1. 简单使用

```vue
<template>
  <GoodSearchForm 
    v-model="searchForm"
    @search="handleSearch"
  />
</template>

<script setup lang="ts">
import { ref } from 'vue'
import GoodSearchForm from '@/components/goodSearchConpoent'
import type { SearchFormData } from '@/components/goodSearchConpoent'

const searchForm = ref<SearchFormData>({})

const handleSearch = (formData: SearchFormData) => {
  console.log('搜索参数:', formData)
  // 执行搜索逻辑
}
</script>
```

### 2. 配置显示字段

```vue
<template>
  <GoodSearchForm 
    v-model="searchForm"
    :config="searchConfig"
    @search="handleSearch"
  />
</template>

<script setup lang="ts">
import { ref } from 'vue'
import GoodSearchForm from '@/components/goodSearchConpoent'
import type { SearchFormData, GoodSearchConfig } from '@/components/goodSearchConpoent'

const searchForm = ref<SearchFormData>({})

// 配置只显示部分字段
const searchConfig: GoodSearchConfig = {
  showGoods: true,
  showNumber: true,
  showSupplier: true,
  showBillDate: true,
  showArrivalDate: false, // 隐藏到货日期
  showUser: false, // 隐藏制单人
  showExamine: true,
  showState: true,
  showPeople: false, // 隐藏关联人员
  showRemark: true
}

const handleSearch = (formData: SearchFormData) => {
  console.log('搜索参数:', formData)
}
</script>
```

### 3. 添加自定义字段

```vue
<template>
  <GoodSearchForm 
    v-model="searchForm"
    :config="searchConfig"
    @search="handleSearch"
  />
</template>

<script setup lang="ts">
import { ref } from 'vue'
import GoodSearchForm from '@/components/goodSearchConpoent'
import type { SearchFormData, GoodSearchConfig } from '@/components/goodSearchConpoent'

const searchForm = ref<SearchFormData>({})

const searchConfig: GoodSearchConfig = {
  // 基础字段配置...
  showGoods: true,
  showNumber: true,
  
  // 自定义字段
  customFields: [
    {
      key: 'orderStatus',
      type: 'select',
      label: '订单状态',
      options: [
        { label: '待处理', value: 1 },
        { label: '处理中', value: 2 },
        { label: '已完成', value: 3 }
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

const handleSearch = (formData: SearchFormData) => {
  console.log('搜索参数:', formData)
  console.log('自定义字段值:', formData.orderStatus, formData.customerId)
}
</script>
```

### 4. 设置默认日期范围

```vue
<template>
  <!-- 默认显示最近7天的数据 -->
  <GoodSearchForm 
    v-model="searchForm"
    :default-days="7"
    @search="handleSearch"
  />
</template>
```

### 5. 在原有 BorForm 中使用

```vue
<template>
  <div class="borForm area">
    <div class="layout">
      <!-- 使用新的搜索组件替代原有的 el-popover + el-form -->
      <GoodSearchForm 
        v-model="searchFrom"
        @search="record(1)"
      />
      
      <el-button-group>
        <!-- 其他按钮... -->
      </el-button-group>
    </div>
    <!-- 表格等其他内容... -->
  </div>
</template>

<script>
import GoodSearchForm from '@/components/goodSearchConpoent'

export default {
  components: {
    GoodSearchForm
  },
  data() {
    return {
      searchFrom: {}
    }
  },
  methods: {
    record(page) {
      // 原有的搜索逻辑
      console.log('搜索参数:', this.searchFrom)
    }
  }
}
</script>
```

## API

### Props

| 参数 | 说明 | 类型 | 默认值 |
|------|------|------|--------|
| modelValue | 表单数据（支持 v-model） | `SearchFormData` | `{}` |
| config | 配置项 | `GoodSearchConfig` | `{}` |
| defaultDays | 默认日期范围（天数） | `number` | `30` |

### Events

| 事件名 | 说明 | 回调参数 |
|--------|------|----------|
| search | 点击搜索按钮时触发 | `(formData: SearchFormData)` |
| update:modelValue | 表单数据更新时触发 | `(formData: SearchFormData)` |

### Expose Methods

| 方法名 | 说明 | 参数 |
|--------|------|------|
| resetForm | 重置表单 | - |

使用示例：

```vue
<template>
  <GoodSearchForm ref="searchFormRef" />
  <el-button @click="reset">重置</el-button>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import GoodSearchForm from '@/components/goodSearchConpoent'

const searchFormRef = ref()

const reset = () => {
  searchFormRef.value?.resetForm()
}
</script>
```

## 类型定义

### SearchFormData

```typescript
interface SearchFormData {
  goods?: string              // 商品名称
  number?: string             // 单据编号
  supplier?: string | null    // 供应商ID
  people?: string | null      // 关联人员ID
  user?: string | null        // 制单人ID
  startTime?: string          // 单据开始日期
  endTime?: string            // 单据结束日期
  startArrival?: string       // 到货开始日期
  endArrival?: string         // 到货结束日期
  examine?: number | string   // 审核状态
  state?: number | string     // 入库状态
  data?: string               // 备注信息
  [key: string]: any          // 其他自定义字段
}
```

### GoodSearchConfig

```typescript
interface GoodSearchConfig {
  showGoods?: boolean         // 是否显示商品名称
  showNumber?: boolean        // 是否显示单据编号
  showSupplier?: boolean      // 是否显示供应商
  showPeople?: boolean        // 是否显示关联人员
  showBillDate?: boolean      // 是否显示单据日期
  showArrivalDate?: boolean   // 是否显示到货日期
  showUser?: boolean          // 是否显示制单人
  showExamine?: boolean       // 是否显示审核状态
  showState?: boolean         // 是否显示入库状态
  showRemark?: boolean        // 是否显示备注
  customFields?: CustomField[] // 自定义字段
}
```

### CustomField

```typescript
interface CustomField {
  key: string                 // 字段key
  type: 'input' | 'select' | 'date' | 'nodList'  // 字段类型
  label: string               // 字段标签
  options?: Array<{           // 下拉选项（select类型）
    label: string
    value: any
  }>
  nodListConfig?: {           // NodList配置
    action: string
    scene: string
  }
}
```

## 注意事项

1. 组件依赖 `NodList` 组件，确保项目中已正确引入
2. 日期格式默认为 `yyyy-MM-dd`
3. 所有字段默认都是显示的，通过 `config` 中的 `showXxx: false` 来隐藏
4. 自定义字段会追加在默认字段之后显示

## 更新日志

### v1.0.0 (2024-10-27)

- 🎉 初始版本发布
- ✨ 支持基础搜索字段
- ✨ 支持自定义字段扩展
- ✨ 支持 v-model 双向绑定

