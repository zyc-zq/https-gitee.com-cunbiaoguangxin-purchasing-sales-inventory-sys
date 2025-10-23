<template>
  <div class="menu area">
    <div class="layout">
      <el-button-group>
        <el-button @click="set(0)">新增</el-button>
        <el-button @click="reload">刷新</el-button>
      </el-button-group>
    </div>
    <el-divider />
    <el-table
      :data="tableData"
      height="calc(100% - 60px)"
      :tree-props="{ children: 'sub' }"
      row-key="id"
      border
    >
      <el-table-column prop="name" label="菜单名称" width="220px" />
      <el-table-column prop="key" label="菜单标识" align="center" width="120px" />
      <el-table-column prop="extension.model" label="菜单模式" align="center" width="120px" />
      <el-table-column prop="extension.type" label="菜单类型" align="center" width="120px" />
      <el-table-column prop="resource" label="菜单地址" align="center" width="160px" />
      <el-table-column prop="sort" label="菜单排序" align="center" width="90px" />
      <el-table-column prop="data" label="备注信息" align="center" width="160px" />
      <el-table-column label="相关操作" align="center" width="160px">
        <template #default="scope">
          <el-button-group>
            <el-button @click="set(scope.row.id)" size="small">详情</el-button>
            <el-button @click="del(scope.row.id)" size="small">删除</el-button>
          </el-button-group>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" title="详情" width="420px">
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
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="handleSave">保存</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script lang="ts" setup>
import { ref, reactive, computed, onMounted, type Ref } from 'vue'
import { ElMessage, ElMessageBox, type FormInstance, type FormRules } from 'element-plus'
import NodTree from '@/components/lib/NodTree.vue'

// 类型定义
interface MenuItem {
  id: number
  name: string
  key: string
  pid: number | null
  model: number
  type: number
  resource: string
  sort: number
  ico: string
  root: string
  data: string
  extension: {
    model: number
    type: number
  }
  sub?: MenuItem[]
}

interface ApiResponse {
  state: 'success' | 'error'
  info: any
  message?: string
}

// 响应式数据
const tableData: Ref<MenuItem[]> = ref([])
const dialogVisible = ref(false)
const formRef = ref<FormInstance>()

// 表单数据
const initialForm: MenuItem = {
  id: 0,
  name: '',
  key: '',
  pid: null,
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

// 计算属性
const treeData = computed(() => [{
  id: 0,
  name: '默认菜单',
  sub: tableData.value,
  extension: { model: 0, type: 0 }
}])

// API 调用函数（需要根据实际项目调整）
const api = {
  record: (): Promise<ApiResponse> => {
    // 这里替换为实际的 API 调用
    return new Promise((resolve) => {
      setTimeout(() => {
        resolve({
          state: 'success',
          info: []
        })
      }, 100)
    })
  },

  get: (id: number): Promise<ApiResponse> => {
    // 这里替换为实际的 API 调用
    return new Promise((resolve) => {
      setTimeout(() => {
        resolve({
          state: 'success',
          info: { ...initialForm, id }
        })
      }, 100)
    })
  },

  save: (data: MenuItem): Promise<ApiResponse> => {
    // 这里替换为实际的 API 调用
    return new Promise((resolve) => {
      setTimeout(() => {
        resolve({
          state: 'success',
          info: data
        })
      }, 100)
    })
  },

  del: (id: number): Promise<ApiResponse> => {
    // 这里替换为实际的 API 调用
    return new Promise((resolve) => {
      setTimeout(() => {
        resolve({
          state: 'success',
          info: { id }
        })
      }, 100)
    })
  }
}

// 方法
const fetchMenuData = async (): Promise<void> => {
  try {
    const result = await api.record()
    if (result.state === 'success') {
      tableData.value = result.info
    } else {
      ElMessage({
        type: 'warning',
        message: result.message || '获取数据失败'
      })
    }
  } catch (error) {
    ElMessage({
      type: 'error',
      message: '服务器响应超时!'
    })
    console.error('Error fetching menu data:', error)
  }
}

const handleSet = async (id: number): Promise<void> => {
  // 重置表单
  Object.assign(form, initialForm)

  if (id > 0) {
    try {
      const result = await api.get(id)
      if (result.state === 'success') {
        Object.assign(form, result.info)
        dialogVisible.value = true
      } else {
        ElMessage({
          type: 'warning',
          message: result.message || '获取详情失败'
        })
      }
    } catch (error) {
      ElMessage({
        type: 'error',
        message: '服务器响应超时!'
      })
      console.error('Error fetching menu detail:', error)
    }
  } else {
    dialogVisible.value = true
  }
}

const handleSave = async (): Promise<void> => {
  if (!formRef.value) return

  try {
    const valid = await formRef.value.validate()
    if (valid) {
      const result = await api.save(form)
      if (result.state === 'success') {
        await fetchMenuData()
        dialogVisible.value = false
        ElMessage({
          type: 'success',
          message: '详情保存成功!'
        })
        // 这里可以调用更新 store 的方法
        // updateStore()
      } else {
        ElMessage({
          type: 'warning',
          message: result.message || '保存失败'
        })
      }
    }
  } catch (error) {
    ElMessage({
      type: 'error',
      message: '服务器响应超时!'
    })
    console.error('Error saving menu:', error)
  }
}

const handleDelete = async (id: number): Promise<void> => {
  try {
    await ElMessageBox.confirm('您确定要删除该数据吗?', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    const result = await api.del(id)
    if (result.state === 'success') {
      await fetchMenuData()
      ElMessage({
        type: 'success',
        message: '删除成功!'
      })
      // 这里可以调用更新 store 的方法
      // updateStore()
    } else {
      ElMessage({
        type: 'warning',
        message: result.message || '删除失败'
      })
    }
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage({
        type: 'error',
        message: '服务器响应超时!'
      })
      console.error('Error deleting menu:', error)
    }
  }
}

const handleReload = (): void => {
  fetchMenuData()
  ElMessage({
    type: 'success',
    message: '页面刷新成功!'
  })
  // 这里可以调用事件总线
  // eventBus.emit('homeReload', 'Menu')
}

// 生命周期
onMounted(() => {
  fetchMenuData()
})

// 暴露给模板
defineExpose({
  tableData,
  dialogVisible,
  form,
  rules,
  formRef,
  treeData,
  record: fetchMenuData,
  set: handleSet,
  save: handleSave,
  del: handleDelete,
  reload: handleReload
})
</script>

<style scoped>
.layout {
  display: flex;
  justify-content: flex-end;
}
.menu.area {
  height: 100%;
}
:deep(.el-table) {
  font-size: 14px;
}
:deep(.el-form-item) {
  margin-bottom: 18px;
}
</style>
