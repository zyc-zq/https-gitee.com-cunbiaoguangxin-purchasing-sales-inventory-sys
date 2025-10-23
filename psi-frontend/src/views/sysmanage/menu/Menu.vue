<template>
  <div class="menu area">
    <div class="layout">
      <el-button-group>
        <el-button @click="handleAdd">新增</el-button>
        <el-button @click="handleReload">刷新</el-button>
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
            <el-button @click="handleEdit(scope.row.id)" size="small">详情</el-button>
            <el-button @click="handleDelete(scope.row.id)" size="small">删除</el-button>
          </el-button-group>
        </template>
      </el-table-column>
    </el-table>

    <!-- 弹窗组件 -->
    <MenuDialog
      v-model:visible="dialogVisible"
      :form-data="currentFormData"
      :tree-data="treeData"
      :mode="dialogMode"
      @save="handleSave"
      @cancel="handleDialogCancel"
    />
  </div>
</template>

<script lang="ts" setup>
import { ref, computed, onMounted, type Ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import MenuDialog from './MenuDialog.vue'
import type { MenuItem } from '@/apis/sysmanage/menu/type'

// 响应式数据
const tableData: Ref<MenuItem[]> = ref([])
const dialogVisible = ref(false)
const dialogMode = ref<'add' | 'edit'>('add')
const currentFormData = ref<MenuItem>()

// 计算属性
const treeData = computed(() => [{
  id: 0,
  name: '默认菜单',
  sub: tableData.value,
  extension: { model: 0, type: 0 }
}])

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

const handleAdd = (): void => {
  dialogMode.value = 'add'
  currentFormData.value = undefined
  dialogVisible.value = true
}

const handleEdit = async (id: number): Promise<void> => {
  dialogMode.value = 'edit'
  
  try {
    const result = await api.get(id)
    if (result.state === 'success') {
      currentFormData.value = result.info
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
}

const handleSave = async (formData: MenuItem): Promise<void> => {
  try {
    const result = await api.save(formData)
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
}

const handleDialogCancel = (): void => {
  dialogVisible.value = false
  currentFormData.value = undefined
}

// 生命周期
onMounted(() => {
  fetchMenuData()
})
</script>

<style scoped>
.layout {
  display: flex;
  justify-content: flex-end;
}
</style>
