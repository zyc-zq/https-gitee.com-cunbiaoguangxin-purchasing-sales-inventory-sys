<!--
 * @Author: f1-duanhong 1271736670@qq.com
 * @Date: 2025-10-28 08:50:05
 * @LastEditors: f1-duanhong 1271736670@qq.com
 * @LastEditTime: 2025-10-28 21:06:36
 * @FilePath: \psi-frontend\src\components\goodSearchConpoent\Supplier.vue
 * @Description: 搜索组件-获取供应商列表（条件+分页）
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
  // 隐藏不需要的字段
  showSupplier: false,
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
      key: 'belongUser',
      label: '请选择所属用户',
      type: 'nodList',
      nodListConfig: {
        action: 'service/userRecord',
        scene: 'user'
      }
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
    name: formData.supplierName, // 供应商名称
    number: formData.supplierCode, // 供应商编号
    category: formData.supplierCategory, // 供应商类别
    contacts: formData.contactPerson, // 联系人员
    tel: formData.contactPhone, // 联系电话
    user: formData.belongUser, // 所属用户（使用 nodList 的值）
    data: formData.remark, // 备注信息
    pageIndex: props.pagination?.pageIndex || 1, // 当前页码
    pageSize: props.pagination?.pageSize || 20 // 每页数据条数
  }

  // 触发搜索事件，将参数传递给父组件
  emit('search', searchParams)

  // 调用搜索API
  // searchSupplier(searchParams)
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
