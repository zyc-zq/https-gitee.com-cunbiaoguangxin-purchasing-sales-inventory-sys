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
        <el-input placeholder="请输入菜单名称" v-model="searchForm.name" clearable></el-input>
      </el-form-item>
      <el-form-item>
        <el-input placeholder="请输入菜单标识" v-model="searchForm.key" clearable></el-input>
      </el-form-item>
      <el-form-item>
        <el-input placeholder="请输入菜单地址" v-model="searchForm.resource" clearable></el-input>
      </el-form-item>
      <el-form-item>
        <el-select v-model="searchForm.model" placeholder="请选择菜单模式" clearable>
          <el-option label="目录" :value="0"></el-option>
          <el-option label="菜单" :value="1"></el-option>
          <el-option label="按钮" :value="2"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-select v-model="searchForm.type" placeholder="请选择菜单类型" clearable>
          <el-option label="系统菜单" :value="0"></el-option>
          <el-option label="业务菜单" :value="1"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-select v-model="searchForm.state" placeholder="查询类型">
          <el-option label="常规库存" :value="0"></el-option>
          <el-option label="非零库存" :value="1"></el-option>
          <el-option label="预警库存" :value="2"></el-option>
        </el-select>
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
  key: string
  resource: string
  model: number | null
  type: number | null
  state: number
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

// 监听父组件传递的值变化
watch(() => props.modelValue, (newValue) => {
  searchForm.value = { ...newValue }
}, { deep: true })

// 监听本地表单变化，同步到父组件
watch(searchForm, (newValue) => {
  emit('update:modelValue', { ...newValue })
}, { deep: true })

// 搜索方法
const handleSearch = (): void => {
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
