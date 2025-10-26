<!--
 * @Author: f1-duanhong 1271736670@qq.com
 * @Date: 2025-10-24 13:30:12
 * @LastEditors: f1-duanhong 1271736670@qq.com
 * @LastEditTime: 2025-10-24 17:25:19
 * @FilePath: \psi-frontend\src\views\sysmanage\dictionary\SearchPopover.vue
 * @Description: 系统配置-字典管理-搜索弹出框组件
-->
<template>
  <el-popover
    ref="searchPopover"
    popper-class="searchPopover"
    placement="bottom-start"
    trigger="click"
  >
    <template #reference>
      <el-button>
        <el-icon><MoreFilled /></el-icon>
      </el-button>
    </template>
    <el-form class="searchFrom" ref="searchFrom" inline>
      <el-form-item>
        <el-input
          placeholder="请输入字典名称"
          v-model="searchForm.name"
          clearable
        />
      </el-form-item>
      <el-form-item>
        <el-input
          placeholder="请输入字典类型名称"
          v-model="searchForm.type_name"
          clearable
        />
      </el-form-item>
      <el-form-item>
        <el-input
          placeholder="请输入字典值"
          v-model="searchForm.value"
          clearable
        />
      </el-form-item>
      <el-divider></el-divider>
      <el-button class="searchBtn" @click="handleSearch">
        <el-icon><Search /></el-icon>
      </el-button>
    </el-form>
  </el-popover>
</template>

<script lang="ts" setup>
import { ref, watch } from 'vue'

// 定义接口
export interface SearchForm {
  name: string
  type_name: string
  value: string
}

// 定义组件属性
interface Props {
  modelValue: SearchForm
}

// 定义组件事件
interface Emits {
  (e: 'update:modelValue', value: SearchForm): void
  (e: 'search'): void
  (e: 'reset'): void
}

// 组件属性和事件
const props = defineProps<Props>()
const emit = defineEmits<Emits>()

// 本地搜索表单数据
const searchForm = ref<SearchForm>({ ...props.modelValue })

// 只监听父组件到子组件的单向数据流
watch(() => props.modelValue, (newValue) => {
  searchForm.value = { ...newValue }
}, { deep: true })

// 搜索方法
const handleSearch = (): void => {
  // 搜索时一次性提交数据
  emit('update:modelValue', { ...searchForm.value })
  emit('search')
}

// 暴露方法给父组件
defineExpose({
  getFormData: () => ({ ...searchForm.value }),
  setFormData: (data: Partial<SearchForm>) => {
    searchForm.value = { ...searchForm.value, ...data }
  }
})
</script>
