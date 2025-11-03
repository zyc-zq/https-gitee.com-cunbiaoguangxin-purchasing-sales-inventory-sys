<template>
  <GoodSearchForm v-model="searchForm" :config="searchConfig" @search="handleSearch" />
</template>

<script lang="ts" setup>
import { ref, reactive, watch } from 'vue'
import GoodSearchForm from '@/components/goodSearchConpoent/GoodSearchForm.vue'
import type { SearchFormData, GoodSearchConfig } from '@/components/goodSearchConpoent/type'

// 定义字典搜索表单接口
export interface SearchForm {
  /**
   * 字典类型编码
   */
  code?: string
  /**
   * 字典类型id
   */
  id?: string
  /**
   * 字典类型名称
   */
  name?: string
  /**
   * 查询页码
   */
  pageIndex?: number
  /**
   * 查询条数
   */
  pageSize?: number
  /**
   * 字典类型备注
   */
  remark?: string
  [property: string]: any
}

// 定义组件属性
interface Props {
  modelValue: SearchForm
}

// 定义组件事件
interface Emits {
  (e: 'update:modelValue', value: SearchForm): void
  (e: 'search'): void
}

// 组件属性和事件
const props = defineProps<Props>()
const emit = defineEmits<Emits>()

// 使用自定义字段的搜索表单
const searchForm = ref<SearchFormData>({
  dictCode: props.modelValue.code || '',
  dictName: props.modelValue.name || '',
  dictRemark: props.modelValue.remark || ''
  // 注意：id、pageIndex、pageSize 通常不用于搜索表单，而是用于API请求参数
})

// 搜索配置：使用自定义字段
const searchConfig = reactive<GoodSearchConfig>({
  inline: false, // 使用 popover 模式
  // 隐藏所有默认字段
  showGoods: false,
  showNumber: false,
  showRemark: false,
  showSupplier: false,
  showCustomer: false,
  showWarehouse: false,
  showAccount: false,
  showPeople: false,
  showUser: false,
  showBillDate: false,
  showArrivalDate: false,
  showExamine: false,
  showState: false,
  // 使用自定义字段
  customFields: [
    {
      key: 'name',
      type: 'input',
      label: '请输入字典类型名称'
    },
    {
      key: 'code',
      type: 'input',
      label: '请输入字典类型编码'
    },
    {
      key: 'id',
      type: 'input',
      label: '请输入字典类型id'
    },
    {
      key: 'remark',
      type: 'input',
      label: '请输入字典类型备注'
    }
  ]
})

// 搜索方法
const handleSearch = (): void => {
  const dictionaryForm: SearchForm = {
    code: searchForm.value.dictCode || '',
    name: searchForm.value.dictName || '',
    remark: searchForm.value.dictRemark || ''
  }

  emit('update:modelValue', dictionaryForm)
  emit('search')
}

// 监听父组件的值变化
watch(
  () => props.modelValue,
  (newValue) => {
    searchForm.value.dictCode = newValue.code || ''
    searchForm.value.dictName = newValue.name || ''
    searchForm.value.dictRemark = newValue.remark || ''
  },
  { deep: true }
)

// 暴露方法给父组件
defineExpose({
  getFormData: () => {
    return {
      code: searchForm.value.dictCode || '',
      name: searchForm.value.dictName || '',
      remark: searchForm.value.dictRemark || ''
    }
  },
  setFormData: (data: Partial<SearchForm>) => {
    if (data.code !== undefined) searchForm.value.dictCode = data.code
    if (data.name !== undefined) searchForm.value.dictName = data.name
    if (data.remark !== undefined) searchForm.value.dictRemark = data.remark
  },
  // 额外提供重置方法
  resetForm: () => {
    searchForm.value.dictCode = ''
    searchForm.value.dictName = ''
    searchForm.value.dictRemark = ''
  }
})
</script>
