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
      :tree-props="{ children: 'children' }"
      row-key="id"
      border
    >
      <el-table-column prop="name" label="菜单名称" width="220px" />
      <el-table-column prop="key" label="菜单标识" align="center" width="120px" />
      <el-table-column prop="model" label="菜单模式" align="center" width="120px">
        <template #default="scope">
          {{ getModelText(scope.row.model) }}
        </template>
      </el-table-column>
      <el-table-column prop="type" label="菜单类型" align="center" width="120px">
        <template #default="scope">
          {{ getTypeText(scope.row.type) }}
        </template>
      </el-table-column>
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
    <AddDialog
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
import AddDialog from './AddDialog.vue'
import type { MenuItem } from '@/apis/sysmanage/menu/type'
import { 
  getMenuList, 
  getMenuDetail, 
  addMenu, 
  updateMenu, 
  deleteMenu,
  MenuType,
  MenuModel,
  type Request 
} from '@/apis/sysmanage/menu/index'

// 响应式数据
const tableData: Ref<MenuItem[]> = ref([])
const dialogVisible = ref(false)
const dialogMode = ref<'add' | 'edit'>('add')
const currentFormData = ref<MenuItem>()

// 获取子菜单
const getChildren = (pid: number): Array<{ id?: number; name?: string; children: Array<{ id?: number; name?: string; children: any[]; pid?: number }>; pid?: number }> => {
  return tableData.value.filter(item => item.pid === pid).map(item => ({
    id: item.id,
    name: item.name,
    children: item.id !== undefined ? getChildren(item.id) : [],
    pid: item.pid
  }))
}

// 计算属性 - 生成树形数据
const treeData = computed(() => {
  return tableData.value.filter(item => item.pid === 0).map(item => ({
    id: item.id,
    name: item.name,
    children: item.id !== undefined ? getChildren(item.id) : [],
    pid: item.pid
  }))
})

// 菜单模式文本映射
const getModelText = (model: number) => {
  const modelMap: { [key: number]: string } = {
    [MenuModel.INDEPENDENT]: '独立菜单',
    [MenuModel.AFFILIATED]: '附属菜单'
  }
  return modelMap[model] || '未知'
}

// 菜单类型文本映射
const getTypeText = (type: number) => {
  const typeMap: { [key: number]: string } = {
    [MenuType.TAB]: '标签模式'
  }
  return typeMap[type] || '未知'
}

// 方法
const fetchMenuData = async (): Promise<void> => {
  try {
    const result = await getMenuList()
    if (result.code === 200) {
      tableData.value = result.data || []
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
    const result = await getMenuDetail(id)
    if (result.code === 200) {
      currentFormData.value = result.data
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
    let result
    if (dialogMode.value === 'add') {
      // 新增菜单
      result = await addMenu(formData as Request)
    } else {
      // 编辑菜单
      if (formData.id) {
        result = await updateMenu(formData.id, formData as Request)
      } else {
        ElMessage({
          type: 'warning',
          message: '菜单ID不存在'
        })
        return
      }
    }

    if (result.code === 200) {
      await fetchMenuData()
      dialogVisible.value = false
      ElMessage({
        type: 'success',
        message: result.message || '操作成功!'
      })
      // 这里可以调用更新 store 的方法
      // updateStore()
    } else {
      ElMessage({
        type: 'warning',
        message: result.message || '操作失败'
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

    const result = await deleteMenu(id)
    if (result.code === 200) {
      await fetchMenuData()
      ElMessage({
        type: 'success',
        message: result.message || '删除成功!'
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
