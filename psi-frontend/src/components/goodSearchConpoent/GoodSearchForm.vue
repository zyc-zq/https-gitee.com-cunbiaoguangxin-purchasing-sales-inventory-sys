<template>
  <el-popover
    ref="searchPopover"
    popper-class="searchPopover"
    placement="bottom-start"
    trigger="click"
  >
    <el-form class="searchFrom" ref="searchFormRef" inline>
      <!-- 商品名称 -->
      <el-form-item v-if="config.showGoods !== false">
        <el-input placeholder="请输入商品名称" v-model="formData.goods" clearable></el-input>
      </el-form-item>

      <!-- 单据编号 -->
      <el-form-item v-if="config.showNumber !== false">
        <el-input placeholder="请输入单据编号" v-model="formData.number" clearable></el-input>
      </el-form-item>

      <!-- 供应商 -->
      <el-form-item v-if="config.showSupplier !== false">
        <nodList
          v-model="formData.supplier"
          placeholder="请选择供应商"
          action="service/supplierRecord"
          scene="supplier"
        ></nodList>
      </el-form-item>

      <!-- 关联人员 -->
      <el-form-item v-if="config.showPeople !== false">
        <nodList
          v-model="formData.people"
          placeholder="请选择关联人员"
          action="service/peopleRecord"
          scene="people"
        ></nodList>
      </el-form-item>

      <!-- 单据开始日期 -->
      <el-form-item v-if="config.showBillDate !== false">
        <el-date-picker
          v-model="formData.startTime"
          placeholder="单据开始日期"
          value-format="yyyy-MM-dd"
          type="date"
        ></el-date-picker>
      </el-form-item>

      <!-- 单据结束日期 -->
      <el-form-item v-if="config.showBillDate !== false">
        <el-date-picker
          v-model="formData.endTime"
          placeholder="单据结束日期"
          value-format="yyyy-MM-dd"
          type="date"
        ></el-date-picker>
      </el-form-item>

      <!-- 到货开始日期 -->
      <el-form-item v-if="config.showArrivalDate !== false">
        <el-date-picker
          v-model="formData.startArrival"
          placeholder="到货开始日期"
          value-format="yyyy-MM-dd"
          type="date"
        ></el-date-picker>
      </el-form-item>

      <!-- 到货结束日期 -->
      <el-form-item v-if="config.showArrivalDate !== false">
        <el-date-picker
          v-model="formData.endArrival"
          placeholder="到货结束日期"
          value-format="yyyy-MM-dd"
          type="date"
        ></el-date-picker>
      </el-form-item>

      <!-- 制单人 -->
      <el-form-item v-if="config.showUser !== false">
        <nodList
          v-model="formData.user"
          placeholder="请选择制单人"
          action="service/userRecord"
          scene="user"
        ></nodList>
      </el-form-item>

      <!-- 审核状态 -->
      <el-form-item v-if="config.showExamine !== false">
        <el-select
          v-model="formData.examine"
          placeholder="请选择审核状态"
          clearable
          class="full-width-select"
        >
          <el-option label="未审核" :value="1"></el-option>
          <el-option label="已审核" :value="2"></el-option>
        </el-select>
      </el-form-item>

      <!-- 入库状态 -->
      <el-form-item v-if="config.showState !== false">
        <el-select
          v-model="formData.state"
          placeholder="请选择入库状态"
          clearable
          class="full-width-select"
        >
          <el-option label="未入库" :value="1"></el-option>
          <el-option label="部分入库" :value="2"></el-option>
          <el-option label="已入库" :value="3"></el-option>
          <el-option label="关闭" :value="4"></el-option>
        </el-select>
      </el-form-item>

      <!-- 备注信息 -->
      <el-form-item v-if="config.showRemark !== false">
        <el-input placeholder="请输入备注信息" v-model="formData.data" clearable></el-input>
      </el-form-item>

      <!-- 自定义字段 -->
      <template v-if="config.customFields && config.customFields.length > 0">
        <el-form-item v-for="field in config.customFields" :key="field.key">
          <!-- 输入框类型 -->
          <el-input
            v-if="field.type === 'input'"
            v-model="formData[field.key]"
            :placeholder="field.label"
            clearable
          ></el-input>

          <!-- 下拉选择类型 -->
          <el-select
            v-else-if="field.type === 'select'"
            v-model="formData[field.key]"
            :placeholder="field.label"
            :multiple="field.multiple || false"
            :collapse-tags="field.collapseTags !== false"
            clearable
            class="full-width-select"
          >
            <el-option
              v-for="option in field.options"
              :key="option.value"
              :label="option.label"
              :value="option.value"
            ></el-option>
          </el-select>

          <!-- 日期选择类型 -->
          <el-date-picker
            v-else-if="field.type === 'date'"
            v-model="formData[field.key]"
            :placeholder="field.label"
            value-format="yyyy-MM-dd"
            type="date"
          ></el-date-picker>

          <!-- NodList类型 -->
          <nodList
            v-else-if="field.type === 'nodList' && field.nodListConfig"
            v-model="formData[field.key]"
            :placeholder="field.label"
            :action="field.nodListConfig.action"
            :scene="field.nodListConfig.scene"
          ></nodList>

          <!-- 树形选择器类型 -->
          <el-tree-select
            v-else-if="field.type === 'treeSelect'"
            v-model="formData[field.key]"
            :data="field.treeData || []"
            :placeholder="field.label"
            :check-strictly="field.checkStrictly !== false"
            :render-after-expand="field.renderAfterExpand !== false"
            :multiple="field.multiple || false"
            :clearable="field.clearable !== false"
            class="full-width-select"
          />
        </el-form-item>
      </template>

      <el-divider></el-divider>

      <!-- 搜索按钮 -->
      <el-button class="searchBtn" @click="handleSearch">
        <el-icon><Search /></el-icon>
      </el-button>
    </el-form>

    <!-- 触发按钮 -->
    <template #reference>
      <el-button>
        <el-icon><MoreFilled /></el-icon>
      </el-button>
    </template>
  </el-popover>
</template>

<script setup lang="ts">
import { ref, reactive, watch, onMounted } from 'vue'
import type { SearchFormData, GoodSearchConfig } from './type'
import NodList from '@/components/lib/NodList.vue'

/**
 * 组件属性
 */
interface Props {
  /** 表单数据（支持v-model） */
  modelValue?: SearchFormData
  /** 配置项 */
  config?: GoodSearchConfig
  /** 默认日期范围（天数） */
  defaultDays?: number
}

/**
 * 组件事件
 */
interface Emits {
  (e: 'update:modelValue', value: SearchFormData): void
  (e: 'search', value: SearchFormData): void
}

const props = withDefaults(defineProps<Props>(), {
  modelValue: () => ({}),
  config: () => ({}),
  defaultDays: 30
})

const emit = defineEmits<Emits>()

// 表单引用
const searchPopover = ref()
const searchFormRef = ref()

// 表单数据
const formData = reactive<SearchFormData>({
  goods: '',
  number: '',
  supplier: null,
  people: null,
  user: null,
  startTime: '',
  endTime: '',
  startArrival: '',
  endArrival: '',
  examine: '',
  state: '',
  data: ''
})

/**
 * 初始化表单数据
 */
const initFormData = () => {
  // 如果配置了默认日期范围，则初始化日期
  if (props.config.showBillDate !== false && props.defaultDays > 0) {
    const today = new Date()
    const startDate = new Date()
    startDate.setDate(today.getDate() - props.defaultDays)

    formData.startTime = formatDate(startDate)
    formData.endTime = formatDate(today)
  }

  // 合并外部传入的值
  if (props.modelValue) {
    Object.assign(formData, props.modelValue)
  }

  // 初始化多选字段为数组类型
  if (props.config.customFields) {
    props.config.customFields.forEach((field) => {
      if (
        (field.type === 'select' || field.type === 'treeSelect') &&
        field.multiple &&
        !Array.isArray(formData[field.key])
      ) {
        formData[field.key] = []
      }
    })
  }
}

/**
 * 格式化日期
 */
const formatDate = (date: Date): string => {
  const year = date.getFullYear()
  const month = String(date.getMonth() + 1).padStart(2, '0')
  const day = String(date.getDate()).padStart(2, '0')
  return `${year}-${month}-${day}`
}

/**
 * 处理搜索
 */
const handleSearch = () => {
  emit('update:modelValue', formData)
  emit('search', formData)

  // 关闭弹窗
  if (searchPopover.value) {
    searchPopover.value.showPopper = false
  }
}

/**
 * 重置表单
 */
const resetForm = () => {
  if (searchFormRef.value) {
    searchFormRef.value.resetFields()
  }
  initFormData()
}

// 监听外部数据变化
watch(
  () => props.modelValue,
  (newVal) => {
    if (newVal) {
      Object.assign(formData, newVal)
    }
  },
  { deep: true }
)

// 监听内部数据变化
watch(
  formData,
  (newVal) => {
    emit('update:modelValue', newVal)
  },
  { deep: true }
)

// 初始化
onMounted(() => {
  initFormData()
})

// 暴露方法给父组件
defineExpose({
  resetForm,
  formData
})
</script>

<style scoped>
.searchFrom {
  max-width: 800px;
}

/* 让下拉框宽度和其他输入框一致 */
.full-width-select {
  width: 200px;
}
</style>
