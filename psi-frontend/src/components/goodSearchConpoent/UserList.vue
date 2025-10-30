<!--
 * @Author: f1-duanhong 1271736670@qq.com
 * @Date: 2025-10-28 08:50:05
 * @LastEditors: f1-duanhong 1271736670@qq.com
 * @LastEditTime: 2025-10-28 23:18:46
 * @FilePath: \psi-frontend\src\components\goodSearchConpoent\UserList.vue
 * @Description: 搜索组件-获取用户列表（条件+分页）
-->
<template>
  <good-search-form v-model="searchForm" :config="searchConfig" @search="handleSearch" />
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue'
import GoodSearchForm from './GoodSearchForm.vue'
import type { GoodSearchConfig, SearchFormData } from './type'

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

// 搜索表单数据
const searchForm = ref<SearchFormData>({})

// 搜索配置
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
      key: 'name',
      label: '请输入用户名称',
      type: 'input'
    },
    {
      key: 'user',
      label: '请输入用户账号',
      type: 'input'
    },
    {
      key: 'tel',
      label: '请输入手机号码',
      type: 'input'
    },
    {
      key: 'data',
      label: '请输入备注信息',
      type: 'input'
    }
  ]
})

// 处理搜索事件
function handleSearch(formData: SearchFormData) {
  const searchParams = {
    name: formData.name,
    user: formData.user,
    tel: formData.tel,
    data: formData.data,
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
