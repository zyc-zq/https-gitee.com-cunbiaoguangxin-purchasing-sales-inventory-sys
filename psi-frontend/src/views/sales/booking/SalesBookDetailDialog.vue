<template>
  <el-dialog
    v-model="innerVisible"
    fullscreen
    :close-on-click-modal="false"
    class="sb-detail-dialog"
    title="单据详情"
  >
    <!-- 顶部工具栏 -->
    <div class="toolbar">
      <div class="left">
        <!-- 方形三点按钮 -->
        <el-popover
          placement="bottom-start"
          trigger="click"
          popper-class="customer-pop"
          width="800"
        >
          <template #reference>
            <el-button plain class="square-btn">
              <el-icon><MoreFilled /></el-icon>
            </el-button>
          </template>
          <!-- 客户组件 -->
          <Customer v-model="customerModel" />
        </el-popover>

        <!-- 单据日期 -->
        <el-form-item label="单据日期" class="compact-item">
          <el-date-picker
            v-model="header.documentDate"
            type="date"
            value-format="YYYY-MM-DD"
            placeholder="选择日期"
            style="width: 200px"
          />
        </el-form-item>

        <!-- 单据编号 -->
        <el-form-item label="单据编号" class="compact-item">
          <el-input
            v-model="header.documentNumber"
            placeholder="请输入单据编号"
            style="width: 240px"
          />
        </el-form-item>
      </div>

      <div class="right">
        <el-dropdown>
          <el-button type="primary">
            生成
            <el-icon class="el-icon--right"><ArrowDown /></el-icon>
          </el-button>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item>销售单</el-dropdown-item>
              <el-dropdown-item>采购订单</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>

        <!-- 审核 / 反审核按钮 -->
        <el-button class="ml8" @click="toggleApprove">
          {{ isApproved ? '反审核' : '审核' }}
        </el-button>
      </div>
    </div>

    <!-- 分割线 -->
    <div class="divider"></div>

    <!-- 主体内容 -->
    <div class="main">
      <!-- 表格部分 -->
      <div class="table-wrap">
        <el-table :data="tableData" border height="100%" style="width: 100%">
          <el-table-column type="index" width="50" label="#" align="center" />
          <el-table-column prop="name" label="商品名称" min-width="150" />
          <el-table-column prop="code" label="商品编号" min-width="120" />
          <el-table-column prop="unit" label="单位" width="80" align="center" />
          <el-table-column prop="warehouse" label="仓库" width="120" />
          <el-table-column prop="price" label="单价" width="100" align="right" />
          <el-table-column prop="qty" label="数量" width="100" align="right" />
          <el-table-column prop="amount" label="金额" width="120" align="right" />
          <el-table-column prop="taxRate" label="税率(%)" width="100" align="right" />
          <el-table-column prop="tax" label="税额" width="100" align="right" />
          <el-table-column prop="total" label="价税合计" width="120" align="right" />
          <el-table-column prop="remark" label="备注信息" min-width="160" />
        </el-table>

        <!-- 状态栏 -->
        <div class="table-footer">
          <span>总数量：{{ totalQty }}</span>
          <span> | </span>
          <span>总合计：{{ totalAmount.toFixed(2) }}</span>
        </div>
      </div>

      <div class="divider"></div>

      <!-- 底部表单 -->
      <div class="footer-form">
        <div class="row">
          <el-form-item label="单据金额" class="cell">
            <el-input v-model="footer.documentCost" placeholder="0" />
          </el-form-item>

          <el-form-item label="实际金额" class="cell">
            <el-input v-model="footer.actualAmount" placeholder="0" />
          </el-form-item>

          <el-form-item label="关联人员" class="cell">
            <el-input v-model="footer.relatedPerson" placeholder="请输入关联人员" />
          </el-form-item>

          <el-form-item label="到货日期" class="cell">
            <el-date-picker
              v-model="footer.arrivalDate"
              type="date"
              placeholder="选择日期"
              value-format="YYYY-MM-DD"
              style="width: 100%"
            />
          </el-form-item>

          <el-form-item label="物流信息" class="cell">
            <el-input v-model="footer.logistics" placeholder="请输入物流单号" />
          </el-form-item>
        </div>

        <div class="row">
          <el-form-item label="备注信息" class="cell cell--wide">
            <el-input v-model="footer.remark" placeholder="请输入备注信息" />
          </el-form-item>
        </div>
      </div>

      <!-- 已审核印章 -->
      <transition name="fade-zoom">
        <div v-if="isApproved" class="approved-stamp">已审核</div>
      </transition>
    </div>

    <template #footer>
      <div class="dialog-footer">
        <el-button @click="innerVisible = false">关闭</el-button>
        <el-button type="primary" @click="save">保存</el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref, reactive, computed } from 'vue'
import { MoreFilled, ArrowDown } from '@element-plus/icons-vue'
import Customer from '@/components/goodSearchConpoent/Customer.vue'

/* props & emits */
interface Props {
  visible: boolean
  record?: any
}
const props = defineProps<Props>()
const emit = defineEmits(['update:visible', 'save'])

/* v-model:visible */
const innerVisible = computed({
  get: () => props.visible,
  set: (v) => emit('update:visible', v)
})

/* 客户组件 */
const customerModel = ref({})
const header = reactive({
  documentDate: '',
  documentNumber: ''
})

/* 表格数据 */
const tableData = ref([
  {
    name: '小米',
    code: '0001',
    unit: 'kg',
    warehouse: '仓库A',
    qty: 1,
    price: 15,
    amount: 15,
    taxRate: 13,
    tax: 1.95,
    total: 16.95,
    remark: ''
  }
])

/* 合计 */
const totalQty = computed(() =>
  tableData.value.reduce((sum, row) => sum + (Number(row.qty) || 0), 0)
)
const totalAmount = computed(() =>
  tableData.value.reduce((sum, row) => sum + (Number(row.total) || 0), 0)
)

/* 底部表单 */
const footer = reactive({
  documentCost: '16.95',
  actualAmount: '1',
  relatedPerson: 'NTJK_test_DD001',
  arrivalDate: '',
  logistics: '',
  remark: ''
})

/* 审核状态 */
const isApproved = ref(true)
const toggleApprove = () => {
  isApproved.value = !isApproved.value
}

/* 保存 */
const save = () => {
  emit('save', {
    header,
    customer: customerModel.value,
    tableData: tableData.value,
    footer,
    isApproved: isApproved.value
  })
  innerVisible.value = false
}
</script>

<style scoped>
.sb-detail-dialog :deep(.el-dialog__body) {
  display: flex;
  flex-direction: column;
  height: calc(100vh - 60px); /* 全屏高度 - 标题栏 */
  padding: 0 16px;
  box-sizing: border-box;
}

/* 顶部工具栏 */
/* 工具栏固定高度 */
.toolbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 12px 0;
  flex-shrink: 0;
}
.toolbar .left {
  display: flex;
  align-items: center;
  gap: 12px;
}
.square-btn {
  width: 36px;
  height: 36px;
  border: 1px solid #dcdfe6;
}
.ml8 {
  margin-left: 8px;
}

/* 分割线 */
.divider {
  border-top: 1px solid #ebeef5;
}

/* 主体区域 */
.main {
  flex: 1;
  display: flex;
  flex-direction: column;
  min-height: 0;
  overflow: hidden;
}

/* 表格区：占大比例 */
.table-wrap {
  flex: 1 1 auto; /* 自动占满剩余空间 */
  display: flex;
  flex-direction: column;
  border: 1px solid #ebeef5;
  border-radius: 6px;
  overflow: auto;
  background: #fff;
  min-height: 0; /* 非常关键：让 flex 子项可以被压缩 */
}

/* 表格底部统计栏 */
.table-footer {
  text-align: right;
  padding: 6px 16px;
  border-top: 1px solid #ebeef5;
  background: #f9fafb;
  font-size: 13px;
  color: #606266;
}

/* 底部表单固定高度 */
.footer-form {
  flex-shrink: 0; /* 不被挤压 */
  height: auto; /* 由内容决定高度 */
  margin-top: 10px;
  background: #f8f9fb;
  border: 1px solid #ebeef5;
  border-radius: 6px;
  padding: 12px;
}

.footer-form .row {
  display: grid;
  grid-template-columns: repeat(5, 1fr);
  gap: 12px;
}
.footer-form .cell--wide {
  grid-column: 1 / -1;
}
/* 统一输入框高度 */
.footer-form :deep(.el-input__wrapper) {
  height: 36px;
}

/* 审核印章位置随全屏调整 */
.approved-stamp {
  position: absolute;
  bottom: 40px;
  right: 80px;
  color: #e74c3c;
  font-weight: 700;
  font-size: 40px;
  border: 4px solid #e74c3c;
  border-radius: 10px;
  padding: 10px 20px;
  transform: rotate(-15deg);
  opacity: 0.8;
  box-shadow: 0 2px 8px rgba(231, 76, 60, 0.4);
  background-color: rgba(255, 255, 255, 0.6);
}

/* 动画 */
.fade-zoom-enter-active,
.fade-zoom-leave-active {
  transition: all 0.3s ease;
}
.fade-zoom-enter-from,
.fade-zoom-leave-to {
  transform: scale(0.8);
  opacity: 0;
}

/* 底部按钮 */
.dialog-footer {
  display: flex;
  justify-content: flex-end;
  padding: 10px 0;
  gap: 10px;
}
</style>
