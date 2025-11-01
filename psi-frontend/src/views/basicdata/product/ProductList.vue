<template>
  <div class="sys-area">
    <!-- 操作按钮区域 -->
    <div class="operation-bar">
      <div class="operation-left">
        <!-- 三点下拉菜单 -->
        <div class="dropdown-menu">
          <button class="dropdown-button" @click="dropdownVisible = !dropdownVisible">
            <span class="dots-menu">•••</span>
          </button>
          <div
            v-if="dropdownVisible"
            class="dropdown-content"
            @click.stop
          >
            <!-- 搜索表单 -->
            <div class="search-form">
              <div class="form-row">
                <el-input
                  v-model="searchForm.name"
                  placeholder="请输入商品名称"
                  clearable
                  size="large"
                  class="form-input"
                />
                <el-input
                  v-model="searchForm.code"
                  placeholder="请输入商品编号"
                  clearable
                  size="large"
                  class="form-input"
                />
              </div>
              <div class="form-row">
                <el-input
                  v-model="searchForm.model"
                  placeholder="请输入商品型号"
                  clearable
                  size="large"
                  class="form-input"
                />
                <el-select
                  v-model="searchForm.category"
                  placeholder="请选择商品类别"
                  clearable
                  size="large"
                  class="form-select"
                >
                  <el-option label="类别1" value="类别1" />
                  <el-option label="类别2" value="类别2" />
                </el-select>
              </div>
              <div class="form-row">
                <el-select
                  v-model="searchForm.brand"
                  placeholder="请选择商品品牌"
                  clearable
                  size="large"
                  class="form-select"
                >
                  <el-option label="品牌1" value="品牌1" />
                  <el-option label="品牌2" value="品牌2" />
                </el-select>
                <el-input
                  v-model="searchForm.barcode"
                  placeholder="请输入商品条码"
                  clearable
                  size="large"
                  class="form-input"
                />
              </div>
              <div class="form-row search-button-row">
                <el-button circle @click="handleSearch">
                  <el-icon><Search /></el-icon>
                </el-button>
                <el-button @click="handleResetSearch">重置</el-button>
              </div>
            </div>
          </div>
        </div>
      </div>

      <div class="operation-right">
        <el-button type="primary" @click="handleAdd" class="action-btn">
          <el-icon><Plus /></el-icon>
          新增
        </el-button>
        <el-button @click="handleBatch" class="action-btn">
          <el-icon><Collection /></el-icon>
          批量
        </el-button>
        <el-button @click="handleRefresh" class="action-btn">
          <el-icon><Refresh /></el-icon>
          刷新
        </el-button>
      </div>
    </div>

    <el-divider class="custom-divider" />

    <!-- 主内容区域：表格和右侧操作栏 -->
    <div class="main-content">
      <!-- 数据表格 -->
      <div class="table-section">
        <!-- 表格容器 - 添加滚动条 -->
        <div class="table-container">
          <el-table
            :data="paginatedProducts"
            style="width: 100%"
            border
            highlight-current-row
            @selection-change="handleSelectionChange"
          >
            <el-table-column type="selection" width="55" />
            <el-table-column prop="name" label="商品名称" width="180" />
            <el-table-column prop="code" label="商品编号" width="120" />
            <el-table-column prop="model" label="商品型号" width="120" />
            <el-table-column prop="category" label="商品类别" width="100" />
            <el-table-column prop="brand" label="商品品牌" width="100" />
            <el-table-column prop="type" label="商品类型" width="100" />
            <el-table-column prop="barcode" label="商品条码" width="150" />
            <el-table-column prop="remark" label="备注" />
            <el-table-column label="相关操作" width="150" fixed="right">
              <template #default="{ row }">
                <el-button-group>
                  <el-button size="small" @click="handleView(row)">详情</el-button>
                  <el-button type="danger" size="small" @click="handleDelete(row)">删除</el-button>
                </el-button-group>
              </template>
            </el-table-column>
          </el-table>
        </div>

        <!-- 分页 -->
        <div class="pagination">
          <el-pagination
            v-model:current-page="currentPage"
            v-model:page-size="pageSize"
            :page-sizes="[10, 20, 50, 100]"
            layout="total, sizes, prev, pager, next, jumper"
            :total="filteredProducts.length"
            @size-change="handleSizeChange"
            @current-change="handleCurrentChange"
          />
        </div>
      </div>
    </div>
  </div>

  <!-- 商品编辑对话框 -->
  <el-dialog
    v-model="dialogVisible"
    title="商品详情"
    width="800px"
    :before-close="handleDialogClose"
  >
    <el-tabs v-model="activeTab" type="card">
      <!-- 基础信息标签页 -->
      <el-tab-pane label="基础信息" name="basic">
        <div class="form-content">
          <div class="form-grid">
            <div class="form-item">
              <label class="required">商品名称</label>
              <el-input v-model="productForm.name" placeholder="请输入商品名称" />
            </div>
            <div class="form-item">
              <label class="required">商品编号</label>
              <el-input v-model="productForm.code" placeholder="请输入商品编号" />
            </div>
            <div class="form-item">
              <label>商品型号</label>
              <el-input v-model="productForm.model" placeholder="请输入商品型号" />
            </div>
          </div>
          <div class="form-grid">
            <div class="form-item">
              <label class="required">商品类别</label>
              <el-select v-model="productForm.category" placeholder="请选择商品类别">
                <el-option label="类别1" value="类别1" />
                <el-option label="类别2" value="类别2" />
              </el-select>
            </div>
            <div class="form-item">
              <label>商品品牌</label>
              <el-select v-model="productForm.brand" placeholder="请选择商品品牌">
                <el-option label="品牌1" value="品牌1" />
                <el-option label="品牌2" value="品牌2" />
              </el-select>
            </div>
            <div class="form-item">
              <label class="required">商品单位</label>
              <el-select v-model="productForm.unit" placeholder="请选择商品单位">
                <el-option label="个" value="个" />
                <el-option label="件" value="件" />
                <el-option label="箱" value="箱" />
              </el-select>
            </div>
          </div>
          <div class="form-grid">
            <div class="form-item">
              <label class="required">采购价格</label>
              <el-input
                v-model.number="productForm.purchasePrice"
                placeholder="请输入采购价格"
                type="number"
              />
            </div>
            <div class="form-item">
              <label class="required">销售价格</label>
              <el-input
                v-model.number="productForm.salesPrice"
                placeholder="请输入销售价格"
                type="number"
              />
            </div>
            <div class="form-item">
              <label>商品条码</label>
              <el-input v-model="productForm.barcode" placeholder="请输入商品条码" />
            </div>
          </div>
          <div class="form-grid">
            <div class="form-item">
              <label>商品货位</label>
              <el-input v-model="productForm.location" placeholder="请输入商品货位" />
            </div>
            <div class="form-item">
              <label class="required">库存阈值</label>
              <el-input
                v-model.number="productForm.stockThreshold"
                placeholder="请输入库存阈值"
                type="number"
              />
            </div>
            <div class="form-item">
              <label>商品类型</label>
              <el-select v-model="productForm.type" placeholder="请选择商品类型">
                <el-option label="常规商品" value="常规商品" />
                <el-option label="特殊商品" value="特殊商品" />
              </el-select>
            </div>
          </div>
          <div class="form-item full-width">
            <label>备注信息</label>
            <el-input v-model="productForm.remark" placeholder="请输入备注信息" type="textarea" />
          </div>
        </div>
      </el-tab-pane>

      <!-- 辅助属性标签页 -->
      <el-tab-pane label="辅助属性" name="auxiliary">
        <div class="attributes-container">
          <div class="attribute-item">
            <span class="attribute-name">SN码</span>
            <el-checkbox-group v-model="productForm.attributes.sn">
              <el-checkbox label="SN序列号">SN序列号</el-checkbox>
            </el-checkbox-group>
          </div>
          <div class="attribute-item">
            <span class="attribute-name">OEM</span>
            <el-checkbox-group v-model="productForm.attributes.oem">
              <el-checkbox label="OEM">OEM</el-checkbox>
            </el-checkbox-group>
          </div>
          <div class="attribute-item">
            <span class="attribute-name">材质</span>
            <el-checkbox-group v-model="productForm.attributes.material">
              <el-checkbox label="4.8">4.8</el-checkbox>
              <el-checkbox label="8.8">8.8</el-checkbox>
              <el-checkbox label="10.9">10.9</el-checkbox>
              <el-checkbox label="12.9">12.9</el-checkbox>
              <el-checkbox label="304">304</el-checkbox>
            </el-checkbox-group>
          </div>
          <div class="attribute-item">
            <span class="attribute-name">表面</span>
            <el-checkbox-group v-model="productForm.attributes.surface">
              <el-checkbox label="发黑">发黑</el-checkbox>
              <el-checkbox label="本色">本色</el-checkbox>
              <el-checkbox label="镀锌">镀锌</el-checkbox>
            </el-checkbox-group>
          </div>
          <div class="attribute-item">
            <span class="attribute-name">颜色</span>
            <el-checkbox-group v-model="productForm.attributes.color">
              <el-checkbox label="红色">红色</el-checkbox>
              <el-checkbox label="白色">白色</el-checkbox>
            </el-checkbox-group>
          </div>
          <div class="attribute-item">
            <span class="attribute-name">内存</span>
            <el-checkbox-group v-model="productForm.attributes.memory">
              <el-checkbox label="8G">8G</el-checkbox>
              <el-checkbox label="10G">10G</el-checkbox>
              <el-checkbox label="12G">12G</el-checkbox>
              <el-checkbox label="6G">6G</el-checkbox>
            </el-checkbox-group>
          </div>
          <div class="attribute-item">
            <span class="attribute-name">存储空间</span>
            <el-checkbox-group v-model="productForm.attributes.storage">
              <el-checkbox label="128G">128G</el-checkbox>
              <el-checkbox label="256G">256G</el-checkbox>
              <el-checkbox label="512G">512G</el-checkbox>
            </el-checkbox-group>
          </div>
          <div class="attribute-item">
            <span class="attribute-name">渠道</span>
            <el-checkbox-group v-model="productForm.attributes.channel">
              <el-checkbox label="自研">自研</el-checkbox>
              <el-checkbox label="经销">经销</el-checkbox>
            </el-checkbox-group>
          </div>
          <div class="attribute-item">
            <span class="attribute-name">尺码</span>
            <el-checkbox-group v-model="productForm.attributes.size">
              <el-checkbox label="S">S</el-checkbox>
              <el-checkbox label="M">M</el-checkbox>
              <el-checkbox label="L">L</el-checkbox>
            </el-checkbox-group>
          </div>
          <div class="attribute-item">
            <span class="attribute-name">生产日期</span>
            <el-checkbox-group v-model="productForm.attributes.productionDate">
              <el-checkbox label="生产日期">生产日期</el-checkbox>
            </el-checkbox-group>
          </div>
        </div>
      </el-tab-pane>

      <!-- 属性配置标签页 -->
      <el-tab-pane label="属性配置" name="config">
        <div class="config-container">
            <!-- 折扣策略标题行 -->
            <div 
              class="discount-strategy-header"
              @click="showDiscountTable = !showDiscountTable"
              style="display: flex; justify-content: space-between; align-items: center; cursor: pointer; padding: 10px 0; background-color: transparent; border: none;"
            >
              <span>折扣策略</span>
              <i 
                class="el-icon-arrow-down" 
                :class="{ 'rotate-180': showDiscountTable }"
                style="font-size: 14px; transition: transform 0.3s;"
              ></i>
            </div>
            
            <!-- 折扣策略表格（使用公共组件） -->
            <div v-if="showDiscountTable" class="discount-table-container" style="margin-bottom: 15px;">
              <NormalTable 
                :tabdata="{ rows: discountStrategies, total: discountStrategies.length }"
                :tabdatacolumns="discountTableColumns"
                :taboperbtns="discountTableButtons"
                @taboper-click="handleDiscountTableOperate"
                :istabpage="false"
                :istabseq="false"
                :containerStyle="{ border: '1px solid #ebeef5', borderRadius: '0 0 4px 4px' }"
                emptyText="暂无数据"
              >
                <!-- 自定义操作列 -->
                <template #customercell="{ column, row, index }">
                  <template v-if="column.prop === 'operate'">
                    <el-dropdown @command="(cmd) => handleDiscountStrategy(cmd, index)">
                      <el-button type="text" size="small">
                        相关操作 <i class="el-icon-more"></i>
                      </el-button>
                      <template #dropdown>
                        <el-dropdown-menu>
                          <el-dropdown-item command="edit">编辑</el-dropdown-item>
                          <el-dropdown-item command="delete">删除</el-dropdown-item>
                        </el-dropdown-menu>
                      </template>
                    </el-dropdown>
                  </template>
                </template>
              </NormalTable>
            </div>
            
            <!-- 序列商品和批次商品配置 -->
            <div class="config-item">
            <span>序列商品</span>
            <el-switch v-model="productForm.config.serialProduct" style="float: right" />
          </div>
          <div class="config-item">
            <span>批次商品</span>
            <el-switch v-model="productForm.config.batchProduct" style="float: right" />
          </div>
          <div class="config-item" v-if="productForm.config.batchProduct">
            <span>有效期</span>
            <el-switch v-model="productForm.config.validPeriod" style="float: right" />
          </div>
          <div class="config-item" v-if="productForm.config.batchProduct && productForm.config.validPeriod">
            <label class="required">保质期</label>
            <el-input
              v-model.number="productForm.config.shelfLife"
              placeholder="0"
              type="number"
              style="width: 150px"
            >
              <template #append>天</template>
            </el-input>
          </div>
          <div class="config-item" v-if="productForm.config.batchProduct && productForm.config.validPeriod">
            <label class="required">预警阈值</label>
            <el-input
              v-model.number="productForm.config.warningThreshold"
              placeholder="0"
              type="number"
              style="width: 150px"
            >
              <template #append>天</template>
            </el-input>
          </div>
        </div>
      </el-tab-pane>

      <!-- 图文详情标签页 -->
      <el-tab-pane label="图文详情" name="detail">
        <div class="detail-container">
          <div class="image-upload">
            <label>商品图像</label>
            <div class="upload-area" @click="handleImageUpload">
              <el-icon class="upload-icon"><Plus /></el-icon>
              <span class="upload-text">点击上传</span>
            </div>
            <!-- 显示已上传的图片 -->
            <div class="image-list" v-if="productForm.detail.images.length > 0">
              <div
                v-for="(image, index) in productForm.detail.images"
                :key="index"
                class="image-item"
              >
                <img :src="image" alt="商品图片" class="preview-image" />
                <el-icon class="delete-icon" @click.stop="handleDeleteImage(index)"
                  ><Delete
                /></el-icon>
              </div>
            </div>
          </div>
          <div class="rich-text">
            <label>图文详情</label>
            <div class="editor-toolbar">
              <!-- 简化的编辑器工具栏 -->
              <el-button size="small" type="text"><strong>H</strong></el-button>
              <el-button size="small" type="text"><strong>B</strong></el-button>
              <el-button size="small" type="text"><em>I</em></el-button>
              <el-button size="small" type="text"><u>U</u></el-button>
              <el-button size="small" type="text">S</el-button>
              <el-button size="small" type="text">≡</el-button>
              <el-button size="small" type="text">≣</el-button>
              <el-button size="small" type="text">📎</el-button>
              <el-button size="small" type="text">📷</el-button>
            </div>
            <el-input
              v-model="productForm.detail.content"
              placeholder="请输入内容..."
              type="textarea"
              :rows="10"
              style="margin-top: 10px"
            />
          </div>
        </div>
      </el-tab-pane>
    </el-tabs>

    <template #footer>
      <div style="display: flex; justify-content: flex-end; gap: 10px">
        <el-button @click="handleDialogClose">取消</el-button>
        <el-button type="primary" @click="handleSave">保存</el-button>
      </div>
    </template>
  </el-dialog>

  <!-- 批量操作对话框 -->
  <el-dialog
    v-model="batchDialogVisible"
    title="批量"
    width="400px"
    @close="handleBatchDialogClose"
    :close-on-click-modal="false"
    :close-on-press-escape="false"
  >
    <el-tabs v-model="batchActiveTab" class="batch-tabs">
      <!-- 导入数据标签页 -->
      <el-tab-pane label="导入数据" name="import">
        <div class="import-content">
          <ol class="import-instructions">
            <li>该功能适用于批量导入数据。</li>
            <li>您需要下载数据模板后使用Excel录入数据。</li>
            <li>录入数据时，请勿修改首行数据标题以及排序。</li>
            <li>请查询使用文档获取字段格式内容以及相关导入须知。</li>
            <li>点击下方上传模板，选择您编辑好的模板文件即可。</li>
          </ol>
          <div class="import-actions">
            <el-button @click="handleDownloadTemplate">下载模板</el-button>
            <el-button type="primary" @click="handleUploadTemplate" :disabled="uploadDisabled"
              >上传模板</el-button
            >
          </div>
        </div>
      </el-tab-pane>

      <!-- 导出数据标签页 -->
      <el-tab-pane label="导出数据" name="export">
        <div class="export-content" @click="handleExportData">
          <div class="export-button-container">
            <el-icon class="export-icon"><Refresh /></el-icon>
            <span class="export-text">导出数据</span>
          </div>
        </div>
      </el-tab-pane>
    </el-tabs>
  </el-dialog>
</template>

<script setup lang="ts">
import '../styles/common-styles.css';
import { ref, computed, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox, ElFilePicker } from 'element-plus'
import { Plus, Refresh, Collection, Search, Delete } from '@element-plus/icons-vue'
import NormalTable from '@/components/normaltable/NormalTable.vue'

// 三点下拉菜单可见性
const dropdownVisible = ref(false)

// 对话框可见性
const dialogVisible = ref(false)

// 批量操作对话框可见性
const batchDialogVisible = ref(false)

// 当前激活的标签页
const activeTab = ref('basic')

// 批量操作当前激活的标签页
const batchActiveTab = ref('import')

// 文件上传相关
const fileList = ref<
  Array<{
    name: string
    url?: string
    raw?: File
  }>
>([])

const uploadDisabled = ref(false)

// 搜索表单数据
const searchForm = reactive({
  name: '',
  code: '',
  model: '',
  category: '',
  brand: '',
  type: '',
  barcode: '',
  remark: ''
})

// 商品表单数据
const productForm = reactive({
  id: '',
  name: '',
  code: '',
  model: '',
  category: '',
  brand: '',
  unit: '',
  purchasePrice: 0,
  salesPrice: 0,
  barcode: '',
  location: '',
  stockThreshold: 30,
  type: '常规商品',
  remark: '',
  attributes: {
    sn: [],
    oem: [],
    material: [],
    surface: [],
    color: [],
    memory: [],
    storage: [],
    channel: [],
    size: [],
    productionDate: []
  },
  config: {
    serialProduct: false,
    batchProduct: false,
    validPeriod: false,
    shelfLife: 0,
    warningThreshold: 0
  },
  detail: {
    images: [],
    content: ''
  }
})

// 分页数据
const currentPage = ref(1)
const pageSize = ref(10)
const selectedProducts = ref<any[]>([])

// 折扣策略数据
const discountStrategies = ref([])
// 控制折扣策略表格显示状态
const showDiscountTable = ref(false)

// 折扣策略表格列配置
const discountTableColumns = [
  { prop: 'customerLevel', label: '客户等级', width: '150px' },
  { prop: 'discountRate', label: '折扣率(%)', width: '100px' },
  { prop: 'remark', label: '备注信息', minWidth: '200px' },
  { prop: 'operate', label: '相关操作', width: '100px', fixed: 'right' }
]

// 折扣策略表格按钮配置（预留，实际操作通过自定义插槽实现）
const discountTableButtons = []

// 折扣表格操作处理函数（预留，便于后续扩展）
const handleDiscountTableOperate = (index, row, evtName) => {
  // 可以根据需要扩展其他操作
  console.log('Table operation:', evtName, row)
}
// 序列商品开关状态
const sequenceProductEnabled = ref(false)
// 批次商品开关状态
const batchProductEnabled = ref(false)

// 表格数据
const tableData = ref([
  {
    id: '1',
    name: '商品名称1',
    code: 'SP001',
    model: 'M001',
    category: '类别1',
    brand: '品牌1',
    type: '类型1',
    barcode: '1234567890',
    remark: '备注1'
  },
  {
    id: '2',
    name: '商品名称2',
    code: 'SP002',
    model: 'M002',
    category: '类别2',
    brand: '品牌2',
    type: '类型2',
    barcode: '0987654321',
    remark: '备注2'
  },
  {
    id: '3',
    name: '商品名称3',
    code: 'SP003',
    model: 'M003',
    category: '类别3',
    brand: '品牌3',
    type: '类型3',
    barcode: '1122334455',
    remark: '备注3'
  },
  {
    id: '4',
    name: '商品名称4',
    code: 'SP004',
    model: 'M004',
    category: '类别4',
    brand: '品牌4',
    type: '类型4',
    barcode: '5544332211',
    remark: '备注4'
  },
  {
    id: '5',
    name: '商品名称5',
    code: 'SP005',
    model: 'M005',
    category: '类别5',
    brand: '品牌5',
    type: '类型5',
    barcode: '1234567895',
    remark: '备注5'
  }
])

// 计算过滤后的商品
const filteredProducts = computed(() => {
  return tableData.value.filter((product) => {
    return (
      (!searchForm.name || product.name.includes(searchForm.name)) &&
      (!searchForm.code || product.code.includes(searchForm.code)) &&
      (!searchForm.model || product.model.includes(searchForm.model)) &&
      (!searchForm.category || product.category.includes(searchForm.category)) &&
      (!searchForm.brand || product.brand.includes(searchForm.brand)) &&
      (!searchForm.type || product.type.includes(searchForm.type)) &&
      (!searchForm.barcode || product.barcode.includes(searchForm.barcode)) &&
      (!searchForm.remark || product.remark.includes(searchForm.remark))
    )
  })
})

// 计算分页后的商品
const paginatedProducts = computed(() => {
  const start = (currentPage.value - 1) * pageSize.value
  const end = start + pageSize.value
  return filteredProducts.value.slice(start, end)
})

// 处理选中项变化
const handleSelectionChange = (val: any[]) => {
  selectedProducts.value = val
}

// 分页处理函数
const handleSizeChange = (size: number) => {
  pageSize.value = size
  currentPage.value = 1
}

const handleCurrentChange = (current: number) => {
  currentPage.value = current
}

// 搜索处理
const handleSearch = () => {
  currentPage.value = 1
  dropdownVisible.value = false
  console.log('搜索条件:', searchForm)
}

// 重置搜索
const handleResetSearch = () => {
  Object.keys(searchForm).forEach((key) => {
    searchForm[key as keyof typeof searchForm] = ''
  })
  currentPage.value = 1
}

// 批量操作
const handleBatch = () => {
  // 打开批量操作对话框
  batchDialogVisible.value = true
  // 默认显示导入数据标签页
  batchActiveTab.value = 'import'
}

// 下载模板
const handleDownloadTemplate = () => {
  ElMessage.success('模板下载中...')
  // 这里应该调用后端API下载模板文件
}

// 上传模板
const handleUploadTemplate = () => {
  // 创建一个隐藏的文件输入框
  const fileInput = document.createElement('input')
  fileInput.type = 'file'
  fileInput.accept = '.xlsx,.xls'

  // 监听文件选择事件
  fileInput.onchange = (event) => {
    const files = (event.target as HTMLInputElement).files
    if (files && files.length > 0) {
      const selectedFile = files[0]
      ElMessage.success(`已选择文件: ${selectedFile.name}`)

      // 这里应该实现文件上传的实际逻辑
      // 例如使用FormData和fetch/axios上传文件
      const formData = new FormData()
      formData.append('file', selectedFile)

      // 模拟上传过程
      uploadDisabled.value = true
      setTimeout(() => {
        ElMessage.success('文件上传成功')
        uploadDisabled.value = false
      }, 1000)
    }
  }

  // 触发文件选择对话框
  fileInput.click()
}

// 导出数据
const handleExportData = () => {
  if (selectedProducts.value.length === 0) {
    ElMessage.warning('请先选择要导出的商品')
    return
  }

  ElMessage.success(`正在导出${selectedProducts.value.length}条数据...`)

  // 这里应该实现数据导出的实际逻辑
  // 例如调用后端API获取Excel文件，或者在前端生成Excel文件

  // 模拟导出过程
  setTimeout(() => {
    ElMessage.success('数据导出成功')

    // 模拟文件下载（实际项目中应该由后端提供下载链接或前端生成文件）
    // 这里创建一个简单的CSV内容作为示例
    const csvContent =
      '商品ID,商品名称,商品编号,商品型号,商品类别,商品品牌\n' +
      selectedProducts.value
        .map((p) => `${p.id},${p.name},${p.code},${p.model},${p.category},${p.brand}`)
        .join('\n')

    // 创建下载链接
    const blob = new Blob([csvContent], { type: 'text/csv;charset=utf-8;' })
    const url = URL.createObjectURL(blob)
    const link = document.createElement('a')
    link.setAttribute('href', url)
    link.setAttribute('download', `商品数据_${new Date().getTime()}.csv`)
    link.style.display = 'none'
    document.body.appendChild(link)
    link.click()
    document.body.removeChild(link)
  }, 1000)
}

// 关闭批量操作对话框
const handleBatchDialogClose = () => {
  batchDialogVisible.value = false
}

// 刷新
const handleRefresh = () => {
  ElMessage.info('正在刷新数据...')

  // 模拟数据刷新过程
  // 在实际项目中，这里应该调用API重新获取数据
  setTimeout(() => {
    // 重置当前页码
    currentPage.value = 1

    // 刷新表格数据（这里使用模拟数据，可以替换为实际API调用）
    // 例如: tableData.value = await fetchProductData();

    ElMessage.success('数据刷新成功')
  }, 500)
}

// 处理折扣策略操作
const handleDiscountStrategy = (command, index = null) => {
  switch (command) {
    case 'add':
      ElMessage.success('添加折扣')
      break
    case 'edit':
      if (index !== null) {
        ElMessage.success(`编辑第${index + 1}个折扣`)
      } else {
        ElMessage.success('编辑折扣')
      }
      break
    case 'delete':
      if (index !== null) {
        ElMessage.success(`删除第${index + 1}个折扣`)
      } else {
        ElMessage.success('删除折扣')
      }
      break
  }
}

// 处理新增商品
const handleAdd = () => {
  // 重置表单数据
  resetProductForm()
  // 打开对话框
  dialogVisible.value = true
  // 激活第一个标签页
  activeTab.value = 'basic'
}

// 重置商品表单
const resetProductForm = () => {
  productForm.id = ''
  productForm.name = ''
  productForm.code = ''
  productForm.model = ''
  productForm.category = ''
  productForm.brand = ''
  productForm.unit = ''
  productForm.purchasePrice = 0
  productForm.salesPrice = 0
  productForm.barcode = ''
  productForm.location = ''
  productForm.stockThreshold = 30
  productForm.type = '常规商品'
  productForm.remark = ''

  // 重置辅助属性
  Object.keys(productForm.attributes).forEach((key) => {
    ;(productForm.attributes as any)[key] = []
  })

  // 重置配置
  productForm.config.serialProduct = false
  productForm.config.batchProduct = false
  productForm.config.validPeriod = false
  productForm.config.shelfLife = 0
  productForm.config.warningThreshold = 0

  // 重置详情
  productForm.detail.content = ''
  productForm.detail.images = []
}

// 处理图片上传
const handleImageUpload = () => {
  // 创建一个隐藏的文件输入框
  const fileInput = document.createElement('input')
  fileInput.type = 'file'
  fileInput.accept = 'image/*'
  fileInput.multiple = true

  // 监听文件选择事件
  fileInput.onchange = (event) => {
    const files = (event.target as HTMLInputElement).files
    if (files && files.length > 0) {
      ElMessage.success(`已选择 ${files.length} 张图片`)

      // 处理每个选择的文件
      Array.from(files).forEach((file) => {
        // 创建文件读取器来预览图片
        const reader = new FileReader()
        reader.onload = (e) => {
          const imageUrl = e.target?.result as string
          productForm.detail.images.push(imageUrl)
        }
        reader.readAsDataURL(file)

        // 这里应该实现图片上传到服务器的实际逻辑
        // 例如使用FormData和fetch/axios上传文件
      })
    }
  }

  // 触发文件选择对话框
  fileInput.click()
}

// 处理删除图片
const handleDeleteImage = (index: number) => {
  ElMessageBox.confirm('确定要删除这张图片吗？', '删除确认', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  })
    .then(() => {
      productForm.detail.images.splice(index, 1)
      ElMessage.success('图片删除成功')
    })
    .catch(() => {
      ElMessage.info('已取消删除')
    })
}

// 处理对话框关闭
const handleDialogClose = () => {
  dialogVisible.value = false
  // 重置表单数据
  resetProductForm()
}

// 处理保存
const handleSave = () => {
  // 验证表单数据
  if (
    !productForm.name ||
    !productForm.code ||
    !productForm.category ||
    !productForm.unit ||
    productForm.purchasePrice === null ||
    productForm.salesPrice === null ||
    productForm.stockThreshold === null
  ) {
    ElMessage.warning('请填写所有必填项')
    return
  }

  // 如果启用了有效期，需要验证保质期和预警阈值
  if (
    productForm.config.validPeriod &&
    (productForm.config.shelfLife === null || productForm.config.warningThreshold === null)
  ) {
    ElMessage.warning('请填写保质期和预警阈值')
    return
  }

  // 模拟保存操作
  const productData = JSON.parse(JSON.stringify(productForm))

  if (!productForm.id) {
    // 新增操作
    const newProduct = {
      id: Date.now().toString(),
      ...productData
    }
    tableData.value.push(newProduct)
    ElMessage.success('商品新增成功')
  } else {
    // 编辑操作
    const index = tableData.value.findIndex((item) => item.id === productForm.id)
    if (index > -1) {
      tableData.value[index] = {
        ...tableData.value[index],
        ...productData
      }
      ElMessage.success('商品更新成功')
    }
  }

  // 关闭对话框
  dialogVisible.value = false
}

// 已在前面定义

// 查看商品详情
const handleView = (product: any) => {
  // 填充表单数据
  productForm.id = product.id
  productForm.name = product.name || ''
  productForm.code = product.code || ''
  productForm.model = product.model || ''
  productForm.category = product.category || ''
  productForm.brand = product.brand || ''
  productForm.unit = product.unit || ''
  productForm.purchasePrice = product.purchasePrice || 0
  productForm.salesPrice = product.salesPrice || 0
  productForm.barcode = product.barcode || ''
  productForm.location = product.location || ''
  productForm.stockThreshold = product.stockThreshold || 30
  productForm.type = product.type || '常规商品'
  productForm.remark = product.remark || ''

  // 填充详情数据
  productForm.detail.images = product.detail?.images || []
  productForm.detail.content = product.detail?.content || ''

  // 打开对话框
  dialogVisible.value = true
}

// 删除商品
const handleDelete = (product: any) => {
  ElMessageBox.confirm(`确定要删除商品「${product.name}」吗？`, '删除确认', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  })
    .then(() => {
      const index = tableData.value.findIndex((item) => item.id === product.id)
      if (index > -1) {
        tableData.value.splice(index, 1)
        ElMessage.success('删除成功')
      }
    })
    .catch(() => {
      ElMessage.info('已取消删除')
    })
}

// 组件挂载时的初始化操作
onMounted(() => {
  console.log('商品管理页面已加载')
})
</script>

<style scoped>
.sys-area {
  padding: 20px;
  background-color: #f0f2f5;
  min-height: 100vh;
}

/* 操作栏样式 */
.operation-bar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background: white;
  padding: 15px 20px;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  margin-bottom: 16px;
}

/* 商品编辑对话框样式 */
.form-content {
  padding: 20px 0;
}

.form-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
  margin-bottom: 20px;
}

.form-item {
  display: flex;
  flex-direction: column;
  gap: 5px;
}

.form-item.full-width {
  grid-column: span 3;
}

.form-item label {
  font-size: 14px;
  color: #606266;
}

.form-item label.required::before {
  content: '*';
  color: #f56c6c;
  margin-right: 4px;
}

/* 辅助属性样式 */
.attributes-container {
  max-height: 400px;
  overflow-y: auto;
  padding: 20px 0;
}

/* 折扣策略样式 */
.discount-strategy-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px;
  background-color: #fff;
  border: 1px solid #ebeef5;
  border-radius: 4px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.discount-strategy-header:hover {
  background-color: #f5f7fa;
}

/* 使用NormalTable组件后，自定义表格样式已不再需要 */

/* 配置选项样式 */
.config-option {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px;
  margin-top: 10px;
  background-color: #fff;
  border: 1px solid #ebeef5;
  border-radius: 4px;
}

/* 有效期配置样式 */
.validity-period-config {
  padding: 10px;
  margin-top: 10px;
  background-color: #fff;
  border: 1px solid #ebeef5;
  border-radius: 4px;
}

/* 箭头旋转动画 */
.rotate-180 {
  transform: rotate(180deg);
}

:deep(.el-icon-arrow-down) {
  transition: transform 0.3s ease;
}

.discount-table table {
  width: 100%;
  border-collapse: collapse;
}

.discount-table th,
.discount-table td {
  padding: 12px;
  text-align: left;
  border-bottom: 1px solid #ebeef5;
}

.discount-table th {
  background-color: #f5f7fa;
  font-weight: 500;
  color: #303133;
}

.discount-table tr:last-child td {
  border-bottom: none;
}

.attribute-item {
  margin-bottom: 20px;
  display: flex;
  flex-wrap: wrap;
  align-items: center;
}

.attribute-name {
  width: 80px;
  font-size: 14px;
  color: #606266;
  flex-shrink: 0;
}

.attribute-item .el-checkbox-group {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

/* 配置样式 */
.config-container {
  padding: 20px 0;
}

.config-item {
  margin-bottom: 20px;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

/* 详情样式 */
.detail-container {
  padding: 20px 0;
}

.image-upload {
  margin-bottom: 30px;
}

.upload-area {
  width: 120px;
  height: 120px;
  border: 1px dashed #dcdfe6;
  border-radius: 4px;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  margin-top: 10px;
  transition: all 0.3s;
}

.upload-area:hover {
  border-color: #409eff;
}

.upload-icon {
  font-size: 24px;
  color: #c0c4cc;
}

.upload-text {
  display: block;
  margin-top: 8px;
  font-size: 12px;
  color: #c0c4cc;
}

.image-list {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
  margin-top: 10px;
}

.image-item {
  position: relative;
  width: 120px;
  height: 120px;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  overflow: hidden;
}

.preview-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.delete-icon {
  position: absolute;
  top: 5px;
  right: 5px;
  background: rgba(0, 0, 0, 0.5);
  color: white;
  width: 20px;
  height: 20px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
  cursor: pointer;
}

.delete-icon:hover {
  background: rgba(245, 108, 108, 0.8);
}

.rich-text {
  margin-top: 20px;
}

.rich-text label {
  font-size: 14px;
  color: #606266;
}

.editor-toolbar {
  display: flex;
  gap: 5px;
  padding: 10px;
  background-color: #f5f7fa;
  border-radius: 4px;
  border: 1px solid #dcdfe6;
  margin: 10px 0;
}

.rich-text-editor {
  min-height: 300px;
  padding: 10px;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  outline: none;
  margin-top: 10px;
}

.rich-text-editor[contenteditable='true']:empty:before {
  content: attr(placeholder);
  color: #c0c4cc;
  pointer-events: none;
}

/* 批量操作对话框样式 */
.batch-tabs {
  width: 100%;
}

.batch-tabs .el-tabs__header {
  margin-bottom: 16px;
}

.batch-tabs .el-tabs__item {
  padding: 0 20px;
}

.batch-tabs .el-tabs__active-bar {
  height: 2px;
  background-color: #1890ff;
}

/* 导入数据样式 */
.import-content {
  padding: 0 8px;
}

.import-instructions {
  margin-bottom: 24px;
  padding-left: 20px;
  color: #333;
  line-height: 28px;
  font-size: 14px;
}

.import-instructions li {
  margin-bottom: 8px;
}

.import-actions {
  display: flex;
  justify-content: center;
  gap: 16px;
  margin-top: 16px;
}

/* 导出数据样式 */
.export-content {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 180px;
  padding: 20px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.export-content:hover {
  background-color: #f5f5f5;
}

.export-button-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  width: 100%;
  padding: 20px;
  border: 1px solid #e8e8e8;
  border-radius: 4px;
  background-color: #fafafa;
  transition: all 0.3s ease;
}

.export-content:hover .export-button-container {
  border-color: #1890ff;
  background-color: #fff;
}

.export-icon {
  font-size: 32px;
  color: #909399;
  margin-bottom: 12px;
  transform: rotate(180deg);
}

.export-text {
  font-size: 14px;
  color: #1890ff;
  padding: 0;
}

.operation-left {
  display: flex;
  align-items: center;
}

.operation-right {
  display: flex;
  gap: 10px;
}

.action-btn {
  min-width: 80px;
  font-size: 14px;
}

/* 三点下拉菜单样式 */
.dropdown-menu {
  position: relative;
  display: inline-block;
}

.dropdown-button {
  background: none;
  border: none;
  font-size: 20px;
  cursor: pointer;
  padding: 8px 12px;
  border-radius: 4px;
  transition: background-color 0.3s;
}

.dropdown-button:hover {
  background-color: #f5f5f5;
}

.dropdown-content {
  position: absolute;
  left: 0;
  top: 100%;
  background-color: white;
  min-width: 800px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
  border-radius: 8px;
  padding: 16px;
  z-index: 1000;
  margin-top: 4px;
  max-height: calc(100vh - 100px);
  overflow-y: auto;
}

/* 搜索表单样式 */
.search-form {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.form-row {
  display: flex;
  gap: 16px;
}

.form-input,
.form-select {
  flex: 1;
}

.search-button-row {
  justify-content: flex-end;
  gap: 10px;
}

/* 确保搜索按钮没有背景色 */
.search-button-row .el-button {
  background-color: transparent !important;
  border: 1px solid #dcdfe6;
  color: #606266;
}

.search-button-row .el-button:hover {
  background-color: #ecf5ff;
  border-color: #c6e2ff;
  color: #409eff;
}

/* 分割线样式 */
.custom-divider {
  margin: 16px 0;
}

/* 主内容区域样式 */
.main-content {
  display: flex;
  gap: 16px;
}

.table-section {
  flex: 1;
  display: flex;
  flex-direction: column;
}

/* 表格容器样式 */
.table-container {
  flex: 1;
  overflow-x: auto;
  margin-bottom: 16px;
}

/* 分页样式 */
.pagination {
  display: flex;
  justify-content: flex-end;
  margin-top: 16px;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .main-content {
    flex-direction: column;
  }

  .side-actions {
    width: 100%;
    max-height: 300px;
    position: static;
  }
}

@media (max-width: 768px) {
  .operation-bar {
    flex-direction: column;
    align-items: stretch;
    gap: 16px;
  }

  .operation-right {
    justify-content: center;
    flex-wrap: wrap;
  }

  .form-row {
    flex-direction: column;
  }
}

/* 滚动条样式优化 */
::-webkit-scrollbar {
  width: 8px;
  height: 8px;
}

::-webkit-scrollbar-track {
  background: #f1f1f1;
  border-radius: 4px;
}

::-webkit-scrollbar-thumb {
  background: #c1c1c1;
  border-radius: 4px;
}

::-webkit-scrollbar-thumb:hover {
  background: #a8a8a8;
}

/* 确保文字清晰可见的样式 */
:deep(.el-input__inner),
:deep(.el-select__input),
:deep(.el-button),
:deep(.el-table__header th),
:deep(.el-table__body td) {
  font-size: 14px;
  line-height: 1.5;
  color: #303133;
}

:deep(.el-table__header th) {
  font-weight: 600;
  background-color: #fafafa;
}
</style>
