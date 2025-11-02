image.png<!--
 * @Description: 搜索组件-客户搜索（条件+分页）
-->
<template>
  <GoodSearchForm v-model="searchForm" :config="searchConfig" @search="handleSearch" />
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue'
import GoodSearchForm from './GoodSearchForm.vue'
import type { SearchFormData, GoodSearchConfig } from './type'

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

  // 自定义字段（参考截图）
  customFields: [
    { key: 'customerName', label: '请输入客户名称', type: 'input' },
    { key: 'customerCode', label: '请输入客户编号', type: 'input' },
    {
      key: 'customerCategory',
      label: '请选择客户类别',
      type: 'select',
      options: [
        { label: '零售', value: '零售' },
        { label: '批发', value: '批发' },
        { label: '电商', value: '电商' },
        { label: 'VIP', value: 'VIP' }
      ]
    },
    {
      key: 'customerLevel',
      label: '请选择客户等级',
      type: 'select',
      options: [
        { label: 'A', value: 'A' },
        { label: 'B', value: 'B' },
        { label: 'C', value: 'C' },
        { label: 'D', value: 'D' }
      ]
    },
    { key: 'contactPerson', label: '请输入联系人', type: 'input' },
    { key: 'contactPhone', label: '请输入联系电话', type: 'input' },
    { key: 'remark', label: '请输入备注信息', type: 'input' }
  ]
})

/**
 * 处理搜索事件
 */
function handleSearch(formData: SearchFormData) {
  const searchParams = {
    name: formData.customerName, // 客户名称
    number: formData.customerCode, // 客户编号
    category: formData.customerCategory, // 客户类别
    level: formData.customerLevel, // 客户等级
    contacts: formData.contactPerson, // 联系人
    tel: formData.contactPhone, // 联系电话
    user: formData.user, // 所属用户（使用 UserList 组件选择）
    data: formData.remark, // 备注
    pageIndex: props.pagination?.pageIndex || 1,
    pageSize: props.pagination?.pageSize || 20
  }

  emit('search', searchParams)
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


