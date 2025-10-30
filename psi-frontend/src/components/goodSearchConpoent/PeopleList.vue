<!--
 * @Description: 搜索组件-获取人员列表（条件+分页）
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
  showUser: false,
  showRemark: false,

  // 自定义字段
  customFields: [
    {
      key: 'peopleName',
      label: '请输入人员名称',
      type: 'input'
    },
    {
      key: 'peopleCode',
      label: '请输入人员编号',
      type: 'input'
    },
    {
      key: 'gender',
      label: '请选择人员性别',
      type: 'select',
      options: [
        { label: '男', value: '男' },
        { label: '女', value: '女' }
      ]
    },
    {
      key: 'contactPhone',
      label: '请输入联系电话',
      type: 'input'
    },
    {
      key: 'contactAddress',
      label: '请输入联系地址',
      type: 'input'
    },
    {
      key: 'idCard',
      label: '请输入身份证号',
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
  // 在这里处理搜索逻辑，比如调用API
  // 可以根据实际需求将参数转换为后端需要的格式
  const searchParams = {
    name: formData.peopleName, // 人员名称
    number: formData.peopleCode, // 人员编号
    gender: formData.gender, // 性别
    tel: formData.contactPhone, // 联系电话
    address: formData.contactAddress, // 联系地址
    idCard: formData.idCard, // 身份证号
    data: formData.remark, // 备注信息
    pageIndex: props.pagination?.pageIndex || 1, // 当前页码
    pageSize: props.pagination?.pageSize || 20 // 每页数据条数
  }

  // 触发搜索事件，将参数传递给父组件
  emit('search', searchParams)

  // 调用搜索API
  // searchPeople(searchParams)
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

