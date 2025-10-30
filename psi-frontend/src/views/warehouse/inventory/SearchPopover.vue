<!--
 * @Author: f1-duanhong 1271736670@qq.com
 * @Date: 2025-10-29 07:56:03
 * @LastEditors: f1-duanhong 1271736670@qq.com
 * @LastEditTime: 2025-10-30 08:48:12
 * @FilePath: \psi-frontend\src\views\warehouse\inventory\SearchPopover.vue
 * @Description: 仓库管理-库存查询-搜索弹窗
-->
<template>
  <GoodSearchForm v-model="searchForm" :config="searchConfig" @search="handleSearch" />
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue'
import GoodSearchForm from '@/components/goodSearchConpoent/GoodSearchForm.vue'
import type { GoodSearchConfig, SearchFormData } from '@/components/goodSearchConpoent/type'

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
  // 显示需要的字段
  showGoods: true, // 显示商品名称
  // 隐藏其他不需要的字段
  showNumber: false,
  showSupplier: false,
  showPeople: false,
  showBillDate: false,
  showArrivalDate: false,
  showUser: false,
  showExamine: false,
  showState: false,
  showRemark: false,

  // 自定义字段
  customFields: [
    {
      key: 'goodsNumber',
      label: '请输入商品编号',
      type: 'input'
    },
    {
      key: 'goodsSpec',
      label: '请输入商品型号',
      type: 'input'
    },
    {
      key: 'goodsCategoryId',
      label: '请选择商品类别',
      type: 'treeSelect',
      checkStrictly: true, // 可选择任意级别
      renderAfterExpand: false,
      clearable: true,
      treeData: [
        {
          value: '1',
          label: '电子产品',
          children: [
            {
              value: '1-1',
              label: '手机'
            },
            {
              value: '1-2',
              label: '电脑'
            }
          ]
        },
        {
          value: '2',
          label: '服装',
          children: [
            {
              value: '2-1',
              label: '男装'
            },
            {
              value: '2-2',
              label: '女装'
            }
          ]
        }
      ]
    },
    {
      key: 'goodsBrand',
      label: '请选择商品品牌',
      type: 'select',
      options: [
        { label: '品牌A', value: 'A' },
        { label: '品牌B', value: 'B' },
        { label: '品牌C', value: 'C' }
        // 可根据实际业务补充品牌选项
      ]
    },
    {
      key: 'goodsCode',
      label: '请输入商品条码',
      type: 'input'
    },
    {
      key: 'warehouseId',
      label: '请选择仓库信息',
      type: 'select',
      options: [
        { label: '仓库1', value: 'warehouse1' },
        { label: '仓库2', value: 'warehouse2' },
        { label: '仓库3', value: 'warehouse3' }
      ]
    },
    {
      key: 'stockState',
      label: '请选择库存类型',
      type: 'select',
      options: [
        { label: '常规库存', value: 0 },
        { label: '非零库存', value: 1 },
        { label: '预警库存', value: 2 }
      ]
    }
  ]
})

// 处理搜索事件
function handleSearch(formData: SearchFormData) {
  const searchParams = {
    goodsName: formData.goodsName,
    goodsNumber: formData.goodsNumber,
    goodsSpec: formData.goodsSpec,
    goodsCategoryId: formData.goodsCategoryId,
    goodsBrand: formData.goodsBrand,
    goodsCode: formData.goodsCode,
    warehouseId: formData.warehouseId ? [formData.warehouseId] : undefined,
    stockState: formData.stockState ? Number(formData.stockState) : undefined,
    pageIndex: props.pagination?.pageIndex || 1,
    pageSize: props.pagination?.pageSize || 20
  }

  console.log('搜索参数：', searchParams)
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
