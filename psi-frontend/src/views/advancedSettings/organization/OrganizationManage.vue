<!--
 * @Description: 组织机构管理页面
-->
<template>
  <div class="frame area organization-manage">
    <div class="layout">
      <el-button-group>
        <el-button type="success" size="small" @click="handleAdd">
          <el-icon><Plus /></el-icon>
          新增
        </el-button>
        <el-button type="info" size="small" @click="handleRefresh">
          <el-icon><Refresh /></el-icon>
          刷新
        </el-button>
      </el-button-group>
    </div>
    <el-divider></el-divider>
    
    <el-table 
      :data="tableData.rows" 
      height="calc(100% - 60px)" 
      :tree-props="{ children: 'children', hasChildren: 'hasChildren' }" 
      row-key="id" 
      border
      stripe
    >
      <el-table-column prop="name" label="组织名称" width="200px"></el-table-column>
      <el-table-column prop="sort" label="组织排序" align="center" width="120px"></el-table-column>
      <el-table-column prop="remark" label="备注信息" align="center"></el-table-column>
      <el-table-column prop="operate" label="相关操作" align="center" width="200px" fixed="right">
        <template #default="scope">
          <el-button-group>
            <el-button @click="handleDetail(scope.row)" size="small" type="primary">详情</el-button>
            <el-button 
              @click="handleDelete(scope.row)" 
              size="small"
              type="danger"
              :disabled="scope.row.hasChildren"
            >
              删除
            </el-button>
          </el-button-group>
        </template>
      </el-table-column>
    </el-table>

    <!-- 详情对话框 -->
    <el-dialog 
      :title="dialogTitle" 
      v-model="dialogVisible" 
      width="420px"
      :close-on-click-modal="false"
    >
      <transition name="el-fade-in">
        <div v-if="dialogVisible">
          <el-form 
            :model="dialogData" 
            :rules="formRules" 
            ref="formRef" 
            label-width="100px"
          >
            <el-form-item label="组织名称" prop="name">
              <el-input 
                placeholder="请输入组织名称" 
                v-model="dialogData.name"
              ></el-input>
            </el-form-item>
            <el-form-item label="所属组织" prop="parentOrg">
              <!-- 将级联选择器改为树形选择器 -->
              <el-tree-select
                v-model="dialogData.parentOrg"
                :data="treeSelectOptions"
                :props="treeSelectProps"
                placeholder="请选择所属组织"
                style="width: 100%"
                check-strictly
                :render-after-expand="false"
              />
            </el-form-item>
            <el-form-item label="组织排序" prop="sort">
              <el-input 
                placeholder="请输入组织排序" 
                v-model.number="dialogData.sort"
                type="number"
              ></el-input>
            </el-form-item>
            <el-form-item label="备注信息">
              <el-input 
                placeholder="请输入备注信息" 
                v-model="dialogData.remark"
              ></el-input>
            </el-form-item>
          </el-form>
        </div>
      </transition>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button @click="handleConfirm" type="primary">保存</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, nextTick } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus, Refresh } from '@element-plus/icons-vue'
import type { FormInstance, FormRules } from 'element-plus'
import {
  getOrgList,
  getOrgDetail,
  addOrganization,
  updateOrganization,
  deleteOrganization,
  type OrganizationDTO
} from '@/apis/advancedSettings/organization'

// 表格数据
const tableData = reactive({
  total: 0,
  pageIndex: 1,
  pageSize: 100,
  rows: [] as any[]
})

// 表单引用
const formRef = ref<FormInstance>()

// 表单验证规则
const formRules: FormRules = {
  name: [
    { required: true, message: '请输入组织名称', trigger: 'blur' }
  ],
  parentOrg: [
    { required: true, message: '请选择所属组织', trigger: 'change' }
  ],
  sort: [
    { required: true, message: '请输入组织排序', trigger: 'blur' },
    {
      validator: (rule: any, value: any, callback: any) => {
        if (isNaN(value) || value < 0) {
          callback(new Error('组织排序必须为数字且大于等于0'))
        } else {
          callback()
        }
      },
      trigger: 'blur'
    }
  ]
}

// 对话框显示状态
const dialogVisible = ref(false)

// 对话框标题
const dialogTitle = ref('新增组织')

// 对话框数据
const dialogData = reactive({
  name: '',
  parentOrg: '',
  sort: 0,
  remark: ''
})

// 树形选择器选项
const treeSelectOptions = ref<any[]>([])

// 树形选择器配置
const treeSelectProps = {
  value: 'id',
  label: 'name',
  children: 'children',
}

// 当前操作的组织ID
const currentOrgId = ref<string | null>(null)

/**
 * 获取组织列表
 */
const fetchOrgList = () => {
  getOrgList().then(res => {
    if (res.code === 10000 && res.data) {
      // 递归构建组织树结构
      type OrgTreeItem = typeof res.data[number] & { children?: OrgTreeItem[], hasChildren?: boolean }
      function buildTree(list: OrgTreeItem[], parentId: string | null = null): OrgTreeItem[] {
        return list
          .filter(item => item.parentId === parentId || (!item.parentId && !parentId))
          .map(item => {
            const children = buildTree(list, item.id)
            return {
              ...item,
              children: children.length ? children : undefined,
              hasChildren: children.length > 0
            }
          })
      }
      tableData.rows = buildTree(res.data)
      tableData.total = res.data.length
      
      // 构建树形选择器数据
      buildTreeSelectOptions(res.data)
    } else {
      ElMessage.error(res.message || '获取组织列表失败')
    }
  }).catch(error => {
    console.error('获取组织列表失败:', error)
    ElMessage.error('获取组织列表失败，请稍后重试')
  })
}

/**
 * 构建树形选择器选项
 */
const buildTreeSelectOptions = (orgs: any[]) => {
  // 递归构建树形结构
  type OrgTreeItem = typeof orgs[number] & { children?: OrgTreeItem[] }
  function buildTree(list: OrgTreeItem[], parentId: string | null = null): OrgTreeItem[] {
    return list
      .filter(item => item.parentId === parentId || (!item.parentId && !parentId))
      .map(item => {
        const children = buildTree(list, item.id)
        return {
          ...item,
          children: children.length ? children : undefined
        }
      })
  }
  
  const treeData = buildTree(orgs)
  
  // 添加根节点选项
  treeSelectOptions.value = [{
    id: '',
    name: '默认组织',
    children: treeData
  }]
}

/**
 * 处理新增
 */
const handleAdd = () => {
  dialogTitle.value = '新增组织'
  currentOrgId.value = null
  
  // 重置表单数据
  Object.assign(dialogData, {
    name: '',
    parentOrg: '', // 默认选择根节点
    sort: 0,
    remark: ''
  })
  
  dialogVisible.value = true
  
  // 清除验证
  nextTick(() => {
    formRef.value?.clearValidate()
  })
}

/**
 * 处理详情
 */
const handleDetail = (row: any) => {
  dialogTitle.value = '详情'
  currentOrgId.value = row.id
  
  // 获取组织详情
  getOrgDetail(row.id).then(res => {
    if (res.code === 10000 && res.data) {
      const data = res.data
      Object.assign(dialogData, {
        name: data.name || '',
        parentOrg: data.parentOrg as string || '', 
        sort: data.sort || 0,
        remark: data.remark || ''
      })
      
      dialogVisible.value = true
      
      // 清除验证
      nextTick(() => {
        formRef.value?.clearValidate()
      })
    }
  }).catch(error => {
    console.error('获取组织详情失败:', error)
    ElMessage.error('获取组织详情失败')
    dialogVisible.value = true
  })
}

/**
 * 处理删除
 */
const handleDelete = (row: any) => {
  if (row.hasChildren) {
    ElMessage.warning('该组织下有子组织，无法删除')
    return
  }
  
  ElMessageBox.confirm('确定要删除该组织吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    deleteOrganization(row.id).then(res => {
      if (res.code === 10000) {
        ElMessage.success('删除成功')
        fetchOrgList()
      } else {
        ElMessage.error(res.message || '删除失败')
      }
    }).catch(error => {
      console.error('删除组织失败:', error)
      ElMessage.error('删除失败，请稍后重试')
    })
  }).catch(() => {
    ElMessage.info('已取消删除')
  })
}

/**
 * 处理刷新
 */
const handleRefresh = () => {
  fetchOrgList()
  ElMessage.success('刷新成功')
}

/**
 * 处理确认
 */
const handleConfirm = async () => {
  if (!formRef.value) return
  
  try {
    // 验证表单
    await formRef.value.validate()
    
    const submitData = {
      name: dialogData.name,
      parentId: dialogData.parentOrg || null, // 转换为 null 而不是空字符串
      sort: dialogData.sort,
      remark: dialogData.remark
    }
    
    console.log('提交数据:', submitData) // 调试用
    
    if (currentOrgId.value) {
      // 修改
      updateOrganization(currentOrgId.value, submitData as OrganizationDTO).then(res => {
        if (res.code === 10000) {
          ElMessage.success('修改成功')
          dialogVisible.value = false
          fetchOrgList()
        } else {
          ElMessage.error(res.message || '修改失败')
        }
      }).catch(error => {
        console.error('修改组织失败:', error)
        ElMessage.error('修改失败，请稍后重试')
      })
    } else {
      // 新增
      addOrganization(submitData as OrganizationDTO).then(res => {
        if (res.code === 10000) {
          ElMessage.success('新增成功')
          dialogVisible.value = false
          fetchOrgList()
        } else {
          ElMessage.error(res.message || '新增失败')
        }
      }).catch(error => {
        console.error('新增组织失败:', error)
        ElMessage.error('新增失败，请稍后重试')
      })
    }
  } catch (error) {
    console.log('表单验证失败:', error)
  }
}

// 页面加载时获取数据
onMounted(() => {
  fetchOrgList()
})
</script>

<style scoped lang="scss">
.frame.area {
  height: 100%;
  display: flex;
  flex-direction: column;
  
  .layout {
    display: flex;
    justify-content: flex-end;
    margin-bottom: 0;
  }
  
  .el-divider {
    margin: 16px 0;
  }
  
  .el-table {
    flex: 1;
    margin-top: 0;
  }
}

// 对话框过渡效果
:deep(.el-fade-in-enter-active),
:deep(.el-fade-in-leave-active) {
  transition: opacity 0.3s;
}

:deep(.el-fade-in-enter-from),
:deep(.el-fade-in-leave-to) {
  opacity: 0;
}

// 按钮组样式调整
:deep(.el-button-group) {
  .el-button {
    margin-right: 0;
    
    &:not(:last-child) {
      border-right-color: transparent;
    }
    
    &:first-child {
      border-top-right-radius: 0;
      border-bottom-right-radius: 0;
    }
    
    &:last-child {
      border-top-left-radius: 0;
      border-bottom-left-radius: 0;
    }
    
    &:not(:first-child):not(:last-child) {
      border-radius: 0;
    }
  }
}

// 表格样式调整
:deep(.el-table) {
  .el-table__body-wrapper {
    overflow-y: auto;
  }
  
  .el-table__row {
    .el-button-group {
      .el-button {
        padding: 5px 8px;
        font-size: 12px;
        
        & + .el-button {
          margin-left: 2px;
        }
      }
    }
  }
}

// 对话框样式调整
:deep(.el-dialog) {
  .el-dialog__body {
    padding: 20px;
  }
  
  .el-form-item {
    margin-bottom: 18px;
  }
  
  .dialog-footer {
    display: flex;
    justify-content: flex-end;
    align-items: center;
    
    .el-button + .el-button {
      margin-left: 10px;
    }
  }
}

// 树形选择器样式调整
:deep(.el-tree-select) {
  .el-select__wrapper {
    padding: 1px 11px;
  }
}
</style>