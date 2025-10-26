<template>
  <el-dialog v-model="dialogVisible" :title="title" width="420px">
    <transition name="el-fade-in">
      <el-form
        v-if="dialogVisible"
        :model="form"
        :rules="rules"
        ref="formRef"
        label-width="80px"
      >
        <el-form-item label="菜单名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入菜单名称" />
        </el-form-item>
        <el-form-item label="菜单标识" prop="key">
          <el-input v-model="form.key" placeholder="请输入菜单标识" />
        </el-form-item>
        <el-form-item label="所属菜单" prop="pid">
          <nod-tree
            v-model:value="form.pid"
            :tree-data="treeData"
            placeholder="请选择所属菜单"
            trigger="click"
          />
        </el-form-item>
        <el-form-item label="菜单模式">
          <el-select v-model="form.model" placeholder="请选择菜单模式" style="width: 100%">
            <el-option label="标签模式" :value="0" />
            <el-option label="新页模式" :value="1" />
          </el-select>
        </el-form-item>
        <el-form-item label="菜单类型">
          <el-select v-model="form.type" placeholder="请选择菜单类型" style="width: 100%">
            <el-option label="独立菜单" :value="0" />
            <el-option label="附属菜单" :value="1" />
          </el-select>
        </el-form-item>
        <el-form-item label="菜单地址">
          <el-input v-model="form.resource" placeholder="请输入菜单地址" />
        </el-form-item>
        <el-form-item label="菜单排序" prop="sort">
          <el-input v-model.number="form.sort" placeholder="请输入菜单排序" />
        </el-form-item>
        <el-form-item label="菜单图标">
          <el-input v-model="form.ico" placeholder="请输入菜单图标" />
        </el-form-item>
        <el-form-item label="权限标识">
          <el-input v-model="form.root" placeholder="请输入权限标识" />
        </el-form-item>
        <el-form-item label="备注信息">
          <el-input v-model="form.data" placeholder="请输入备注信息" />
        </el-form-item>
      </el-form>
    </transition>
    <template #footer>
      <span class="dialog-footer">
        <el-button @click="handleCancel">取消</el-button>
        <el-button type="primary" @click="handleSave">保存</el-button>
      </span>
    </template>
  </el-dialog>
</template>

<script lang="ts" setup>
import { ref, reactive, computed, watch } from 'vue'
import { ElMessage, type FormInstance, type FormRules } from 'element-plus'
import NodTree from '@/components/lib/NodTree.vue'
import type { MenuItem } from '@/apis/sysmanage/menu/type'

interface Props {
  visible: boolean
  formData?: MenuItem
  treeData: any[]
  mode: 'add' | 'edit'
}

interface Emits {
  (e: 'update:visible', value: boolean): void
  (e: 'save', data: MenuItem): void
  (e: 'cancel'): void
}

const props = defineProps<Props>()
const emit = defineEmits<Emits>()

// 响应式数据
const formRef = ref<FormInstance>()

// 表单数据
const initialForm: MenuItem = {
  id: 0,
  name: '',
  key: '',
  pid: undefined,
  model: 0,
  type: 0,
  resource: '',
  sort: 0,
  ico: '',
  root: '',
  data: '',
  extension: {
    model: 0,
    type: 0
  }
}

const form = reactive<MenuItem>({ ...initialForm })

// 计算属性
const title = computed(() => props.mode === 'add' ? '新增菜单' : '编辑菜单')
const dialogVisible = computed({
  get: () => props.visible,
  set: (value) => emit('update:visible', value)
})

// 表单验证规则
const rules: FormRules = {
  name: [
    { required: true, message: '请输入菜单名称', trigger: 'blur' }
  ],
  key: [
    { required: true, message: '请输入菜单标识', trigger: 'blur' }
  ],
  pid: [
    { required: true, message: '请选择所属菜单', trigger: 'change' }
  ],
  sort: [
    { required: true, message: '请输入菜单排序', trigger: 'blur' },
    {
      validator: (rule, value, callback) => {
        if (value === '' || value === null || value === undefined) {
          callback(new Error('请输入菜单排序'))
        } else if (!Number.isInteger(Number(value)) || Number(value) < 0) {
          callback(new Error('菜单排序必须为非负整数'))
        } else {
          callback()
        }
      },
      trigger: 'blur'
    }
  ]
}

// 监听表单数据变化
watch(
  () => props.formData,
  (newData) => {
    if (newData) {
      Object.assign(form, newData)
    } else {
      Object.assign(form, initialForm)
    }
  },
  { immediate: true }
)

// 方法
const handleSave = async (): Promise<void> => {
  if (!formRef.value) return

  try {
    const valid = await formRef.value.validate()
    if (valid) {
      emit('save', { ...form })
    }
  } catch (error) {
    ElMessage({
      type: 'error',
      message: '表单验证失败!'
    })
    console.error('Form validation error:', error)
  }
}

const handleCancel = (): void => {
  emit('cancel')
  // 重置表单
  Object.assign(form, initialForm)
}

// 暴露方法给父组件
defineExpose({
  resetForm: () => {
    Object.assign(form, initialForm)
  }
})
</script>
