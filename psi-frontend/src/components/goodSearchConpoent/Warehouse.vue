<!--
 * @Description: 搜索组件-获取仓库列表（条件+分页）
-->
<template>
  <GoodSearchForm 
    v-model="searchForm" 
    :config="searchConfig" 
    @search="handleSearch"
    @confirm="handleConfirm"
  />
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
  confirm: [params: any]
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
  showUser: false,
  showRemark: false,

  // 自定义字段
  customFields: [
    {
      key: 'warehouseId',
      label: '请输入仓库唯一标识',
      type: 'input'
    },
    {
      key: 'warehouseName',
      label: '请输入仓库名称',
      type: 'input'
    },
    {
      key: 'warehouseCode',
      label: '请输入仓库编号',
      type: 'input'
    }
  ]
})

/**
 * 处理搜索事件
 */
function handleSearch(formData: SearchFormData) {
  // 在这里处理搜索逻辑，比如调用API
  // 可以根据实际需求将参数转换为后端需要的格式
  const searchParams = {
    id: formData.warehouseId, // 仓库唯一标识
    name: formData.warehouseName, // 仓库名称
    number: formData.warehouseCode, // 仓库编号
    pageIndex: props.pagination?.pageIndex || 1, // 当前页码
    pageSize: props.pagination?.pageSize || 20 // 每页数据条数
  }

  // 触发搜索事件，将参数传递给父组件
  emit('search', searchParams)
  
  // 触发确认事件，将参数传递给父组件
  emit('confirm', searchParams)

  // 调用搜索API
  // searchWarehouse(searchParams)
}

/**
 * 处理确认事件
 */
function handleConfirm(params: any) {
  // 将 confirm 事件传递给父组件
  emit('confirm', params)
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

