<template>
  <div class="product-management">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>商品管理</span>
        </div>
      </template>

      <!-- 搜索区域 -->
      <el-form :model="searchForm" :inline="true" class="search-form">
        <el-form-item label="商品名称">
          <el-input v-model="searchForm.name" placeholder="请输入商品名称" clearable />
        </el-form-item>
        <el-form-item label="商品编码">
          <el-input v-model="searchForm.code" placeholder="请输入商品编码" clearable />
        </el-form-item>
        <el-form-item label="商品类别">
          <el-select v-model="searchForm.categoryId" placeholder="请选择商品类别" clearable>
            <el-option
              v-for="category in categoryOptions"
              :key="category.id"
              :label="category.label"
              :value="category.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" placeholder="请选择状态" clearable>
            <el-option label="启用" :value="1" />
            <el-option label="禁用" :value="0" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

      <!-- 操作按钮区域 -->
      <div class="action-buttons">
        <el-button type="primary" @click="handleAdd">新增商品</el-button>
        <el-button type="danger" @click="handleBatchDelete" :disabled="!hasSelection">批量删除</el-button>
      </div>

      <!-- 数据表格 -->
      <el-table
        v-loading="loading"
        :data="productList"
        style="width: 100%"
        @selection-change="handleSelectionChange"
      >
        <el-table-column type="selection" width="55" />
        <el-table-column prop="code" label="商品编码" width="120" />
        <el-table-column prop="name" label="商品名称" show-overflow-tooltip />
        <el-table-column prop="categoryName" label="商品类别" width="120" />
        <el-table-column prop="unit" label="单位" width="80" />
        <el-table-column prop="price" label="售价" width="100">
          <template #default="scope">
            {{ formatPrice(scope.row.price) }}
          </template>
        </el-table-column>
        <el-table-column prop="costPrice" label="成本价" width="100">
          <template #default="scope">
            {{ formatPrice(scope.row.costPrice) }}
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="80">
          <template #default="scope">
            <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">
              {{ scope.row.status === 1 ? '启用' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180" />
        <el-table-column label="操作" width="150" fixed="right">
          <template #default="scope">
            <el-button size="small" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button size="small" type="danger" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div class="pagination">
        <el-pagination
          v-model:current-page="pagination.current"
          v-model:page-size="pagination.size"
          :page-sizes="[10, 20, 50, 100]"
          layout="total, sizes, prev, pager, next, jumper"
          :total="pagination.total"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
        />
      </div>
    </el-card>

    <!-- 编辑弹窗 -->
    <el-dialog
      v-model="dialogVisible"
      :title="dialogType === 'add' ? '新增商品' : '编辑商品'"
      width="600px"
      destroy-on-close
    >
      <el-form
        ref="formRef"
        :model="formData"
        :rules="formRules"
        label-width="100px"
      >
        <el-form-item label="商品名称" prop="name">
          <el-input v-model="formData.name" placeholder="请输入商品名称" />
        </el-form-item>
        <el-form-item label="商品编码" prop="code">
          <el-input v-model="formData.code" placeholder="请输入商品编码" />
        </el-form-item>
        <el-form-item label="商品类别" prop="categoryId">
          <el-select v-model="formData.categoryId" placeholder="请选择商品类别">
            <el-option
              v-for="category in categoryOptions"
              :key="category.id"
              :label="category.label"
              :value="category.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="单位" prop="unit">
          <el-input v-model="formData.unit" placeholder="请输入单位" />
        </el-form-item>
        <el-form-item label="售价" prop="price">
          <el-input-number
            v-model="formData.price"
            :min="0"
            :precision="2"
            placeholder="请输入售价"
          />
        </el-form-item>
        <el-form-item label="成本价" prop="costPrice">
          <el-input-number
            v-model="formData.costPrice"
            :min="0"
            :precision="2"
            placeholder="请输入成本价"
          />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-switch v-model="formData.status" :active-value="1" :inactive-value="0" />
        </el-form-item>
        <el-form-item label="描述" prop="description">
          <el-input
            v-model="formData.description"
            type="textarea"
            :rows="3"
            placeholder="请输入描述"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, computed, nextTick } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useCommonStore } from '@/stores/common'
import { ProductAPI, type Product, type ProductQuery } from '@/apis/basicdata/product'

// 状态管理
const commonStore = useCommonStore()

// 搜索表单
const searchForm = reactive<ProductQuery>({
  name: '',
  code: '',
  categoryId: '',
  status: undefined
})

// 分页数据
const pagination = reactive({
  current: 1,
  size: 10,
  total: 0
})

// 表格数据
const productList = ref<Product[]>([])
const loading = ref(false)
const selectedRows = ref<Product[]>([])

// 弹窗相关
const dialogVisible = ref(false)
const dialogType = ref<'add' | 'edit'>('add')
const formRef = ref()
const formData = reactive<Partial<Product>>({
  name: '',
  code: '',
  categoryId: '',
  unit: '',
  price: 0,
  costPrice: 0,
  status: 1,
  description: ''
})

// 表单验证规则
const formRules = {
  name: [{ required: true, message: '请输入商品名称', trigger: 'blur' }],
  code: [{ required: true, message: '请输入商品编码', trigger: 'blur' }],
  categoryId: [{ required: true, message: '请选择商品类别', trigger: 'change' }],
  unit: [{ required: true, message: '请输入单位', trigger: 'blur' }],
  price: [{ required: true, message: '请输入售价', trigger: 'blur' }],
  costPrice: [{ required: true, message: '请输入成本价', trigger: 'blur' }]
}

// 计算属性
const hasSelection = computed(() => selectedRows.value.length > 0)
const categoryOptions = computed(() => {
  // 扁平化商品类别树
  const flattenTree = (nodes: any[], prefix = ''): any[] => {
    let result: any[] = []
    nodes.forEach(node => {
      result.push({
        id: node.id,
        label: prefix + node.label
      })
      if (node.children && node.children.length > 0) {
        result = result.concat(flattenTree(node.children, prefix + '  └─ '))
      }
    })
    return result
  }
  return flattenTree(commonStore.productCategoryTree)
})

// 生命周期
onMounted(() => {
  initData()
})

// 初始化数据
async function initData() {
  // 加载商品类别树
  await commonStore.loadProductCategoryTree()
  // 加载商品列表
  loadProductList()
}

// 加载商品列表
async function loadProductList() {
  loading.value = true
  try {
    const params = {
      ...searchForm,
      current: pagination.current,
      size: pagination.size
    }
    const res = await ProductAPI.getProductList(params)
    productList.value = res.data.records
    pagination.total = res.data.total
  } catch (error) {
    ElMessage.error('加载商品列表失败')
    console.error('加载商品列表失败:', error)
  } finally {
    loading.value = false
  }
}

// 查询
function handleSearch() {
  pagination.current = 1
  loadProductList()
}

// 重置
function handleReset() {
  Object.assign(searchForm, {
    name: '',
    code: '',
    categoryId: '',
    status: undefined
  })
}

// 选择变化
function handleSelectionChange(val: Product[]) {
  selectedRows.value = val
}

// 分页大小变化
function handleSizeChange(val: number) {
  pagination.size = val
  loadProductList()
}

// 页码变化
function handleCurrentChange(val: number) {
  pagination.current = val
  loadProductList()
}

// 新增
function handleAdd() {
  dialogType.value = 'add'
  // 清空表单数据
  Object.assign(formData, {
    name: '',
    code: '',
    categoryId: '',
    unit: '',
    price: 0,
    costPrice: 0,
    status: 1,
    description: ''
  })
  // 打开弹窗
  dialogVisible.value = true
}

// 编辑
function handleEdit(row: Product) {
  dialogType.value = 'edit'
  // 复制数据到表单
  Object.assign(formData, row)
  // 打开弹窗
  dialogVisible.value = true
}

// 删除
function handleDelete(row: Product) {
  ElMessageBox.confirm(`确定要删除商品「${row.name}」吗？`, '删除确认', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      await ProductAPI.deleteProduct(row.id)
      ElMessage.success('删除成功')
      loadProductList()
    } catch (error) {
      ElMessage.error('删除失败')
    }
  })
}

// 批量删除
function handleBatchDelete() {
  if (selectedRows.value.length === 0) {
    ElMessage.warning('请选择要删除的商品')
    return
  }

  ElMessageBox.confirm(`确定要删除选中的 ${selectedRows.value.length} 个商品吗？`, '删除确认', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      const ids = selectedRows.value.map(row => row.id)
      await ProductAPI.batchDeleteProduct(ids)
      ElMessage.success('删除成功')
      loadProductList()
      selectedRows.value = []
    } catch (error) {
      ElMessage.error('删除失败')
    }
  })
}

// 提交表单
async function handleSubmit() {
  if (!formRef.value) return
  
  try {
    await formRef.value.validate()
    
    if (dialogType.value === 'add') {
      await ProductAPI.addProduct(formData)
      ElMessage.success('新增成功')
    } else {
      await ProductAPI.updateProduct(formData.id!, formData)
      ElMessage.success('更新成功')
    }
    
    dialogVisible.value = false
    loadProductList()
  } catch (error: any) {
    if (error === false) {
      // 表单验证失败
      return
    }
    ElMessage.error(dialogType.value === 'add' ? '新增失败' : '更新失败')
  }
}

// 格式化价格
function formatPrice(price: number) {
  return price.toFixed(2)
}
</script>

<style scoped>
.product-management {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.search-form {
  margin-bottom: 20px;
}

.action-buttons {
  margin-bottom: 20px;
  display: flex;
  gap: 10px;
}

.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style>
