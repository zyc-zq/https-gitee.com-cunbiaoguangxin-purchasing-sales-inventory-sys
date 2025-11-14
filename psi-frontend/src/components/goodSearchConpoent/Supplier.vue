<!--
 * @Author: f1-duanhong 1271736670@qq.com
 * @Date: 2025-10-28 08:50:05
 * @LastEditors: f1-duanhong 1271736670@qq.com
 * @LastEditTime: 2025-10-28 21:06:36
 * @FilePath: \psi-frontend\src\components\goodSearchConpoent\Supplier.vue
 * @Description: 搜索组件-获取供应商列表（条件+分页）
-->
<template>
  <div class="supplier-search-container">
    <GoodSearchForm v-model="searchForm" :config="searchConfig" @search="handleSearch" />
    
    <!-- 搜索结果列表 -->
    <div v-if="searchResults.length > 0" class="search-results">
      <el-table
        :data="searchResults"
        stripe
        highlight-current-row
        @row-click="handleRowClick"
        style="width: 100%; margin-top: 16px;"
        max-height="400"
      >
        <el-table-column prop="name" label="供应商名称" width="200" />
        <el-table-column prop="code" label="供应商编号" width="150" />
        <el-table-column prop="category" label="类别" width="120" />
        <el-table-column prop="contact" label="联系人" width="120" />
        <el-table-column prop="phone" label="联系电话" width="150" />
      </el-table>
    </div>
    
    <!-- 无搜索结果提示 -->
    <div v-if="hasSearched && searchResults.length === 0" class="no-results">
      <el-empty description="未找到匹配的供应商" />
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue'
import { ElMessage } from 'element-plus'
import GoodSearchForm from './GoodSearchForm.vue'
import type { SearchFormData, GoodSearchConfig } from './type'
import type { SupplierListItem } from '@/apis/common/type'
import { filterSuppliers } from './mockData'

// 定义分页数据类型
interface PaginationModel {
  pageIndex: number
  pageSize: number
}

// 定义 props
const props = defineProps<{
  pagination?: PaginationModel
}>()

// 定义 emits
const emit = defineEmits<{
  'update:pagination': [value: PaginationModel]
  search: [params: any]
}>()

/**
 * 搜索表单数据
 */
const searchForm = ref<SearchFormData>({})

/**
 * 搜索结果列表
 */
const searchResults = ref<SupplierListItem[]>([])

/**
 * 是否已搜索过
 */
const hasSearched = ref(false)

/**
 * 搜索配置
 */
const searchConfig = reactive<GoodSearchConfig>({
  // 使用内联模式（不显示popover触发按钮）
  inline: true,
  
  // 隐藏不需要的字段
  showSupplier: false,
  showCustomer: false,
  showWarehouse: false,
  showAccount: false,
  showGoods: false,
  showNumber: false,
  showBillDate: false,
  showArrivalDate: false,
  showExamine: false,
  showState: false,
  showPeople: false,
  showUser: true,  // 启用用户搜索（所属用户）
  userPlaceholder: '请选择所属用户',  // 自定义用户字段的占位符
  showRemark: false,

  // 自定义字段
  customFields: [
    {
      key: 'supplierName',
      label: '请输入供应商名称',
      type: 'input'
    },
    {
      key: 'supplierCode',
      label: '请输入供应商编号',
      type: 'input'
    },
    {
      key: 'supplierCategory',
      label: '请选择供应商类别',
      type: 'select',
      options: [
        { label: '常规类别', value: '常规类别' },
        { label: '本地', value: '本地' },
        { label: '电商', value: '电商' },
        { label: '成都', value: '成都' }
      ]
    },
    {
      key: 'contactPerson',
      label: '请输入联系人员',
      type: 'input'
    },
    {
      key: 'contactPhone',
      label: '请输入联系电话',
      type: 'input'
    },
    {
      key: 'remark',
      label: '请输入备注信息',
      type: 'input'
    }
  ]
})

/**
 * 处理搜索事件
 */
function handleSearch(formData: SearchFormData) {
  try {
    hasSearched.value = true
    
    // 构建搜索参数
    const searchParams: Record<string, any> = {
      name: formData.supplierName, // 供应商名称
      number: formData.supplierCode, // 供应商编号
      category: formData.supplierCategory, // 供应商类别
      contacts: formData.contactPerson, // 联系人员
      tel: formData.contactPhone, // 联系电话
      user: formData.user, // 所属用户（使用 UserList 组件选择）
      data: formData.remark // 备注信息
    }

    // 临时使用本地模拟数据
    const results = filterSuppliers(searchParams)
    searchResults.value = results || []

    // 触发搜索事件，将参数传递给父组件
    emit('search', {
      ...searchParams,
      pageIndex: props.pagination?.pageIndex || 1,
      pageSize: props.pagination?.pageSize || 20
    })

    if (results.length === 0) {
      ElMessage.warning('未找到匹配的供应商')
    }
  } catch (error: any) {
    console.error('搜索供应商失败:', error)
    ElMessage.error('搜索供应商失败，请稍后重试')
    searchResults.value = []
  }
}

/**
 * 处理表格行点击事件（选择供应商）
 */
function handleRowClick(row: SupplierListItem) {
  // 触发搜索事件，传递选中的供应商信息
  emit('search', {
    ...row,
    name: row.name,
    number: row.code,
    supplierName: row.name
  })
  ElMessage.success(`已选择供应商：${row.name}`)
}

// 暴露方法给父组件
defineExpose({
  getFormData: () => searchForm.value,
  resetSearch: () => {
    searchForm.value = {}
  },
  triggerSearch: () => {
    handleSearch(searchForm.value)
  },
  searchForm
})
</script>
