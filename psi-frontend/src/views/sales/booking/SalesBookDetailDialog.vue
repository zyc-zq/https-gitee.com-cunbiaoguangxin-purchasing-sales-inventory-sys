<template>
  <el-dialog
    v-model="visible"
    title="单据详情"
    width="96%"
    top="4vh"
    :close-on-click-modal="false"
    class="sales-detail-dialog"
  >
    <!-- 头部三项 -->
    <div class="detail-header">
      <el-form :inline="true" label-width="80px">
        <el-form-item label="客户">
          <el-input v-model="header.customer" disabled />
        </el-form-item>
        <el-form-item label="单据日期">
          <el-date-picker v-model="header.date" type="date" disabled />
        </el-form-item>
        <el-form-item label="单据编号">
          <el-input v-model="header.orderNo" disabled />
        </el-form-item>
      </el-form>

      <!-- 右上角按钮：生成（下拉） / 反审核（占位） -->
      <div class="right-actions">
        <el-dropdown trigger="click">
          <el-button type="primary">生成</el-button>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item @click="noop">销售单</el-dropdown-item>
              <el-dropdown-item @click="noop">采购订单</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
        <el-button class="ml8" @click="noop">反审核</el-button>
      </div>
    </div>

    <!-- 明细表格（示例，用你的字段渲染） -->
    <el-table :data="detailRows" border height="420">
      <el-table-column prop="productName" label="商品名称" width="160" />
      <el-table-column prop="productCode" label="商品编号" width="140" />
      <el-table-column prop="unit" label="单位" width="80" />
      <el-table-column prop="warehouse" label="仓库" width="120" />
      <el-table-column prop="price" label="单价" width="100" />
      <el-table-column prop="quantity" label="数量" width="90" />
      <el-table-column prop="amount" label="金额" width="110" />
      <el-table-column prop="taxRate" label="税率(%)" width="100" />
      <el-table-column prop="taxAmount" label="税额" width="100" />
      <el-table-column prop="total" label="价税合计" width="120" />
      <el-table-column prop="remark" label="备注信息" />
    </el-table>

    <!-- 底部区域（示例：金额/人员/到货/附件/备注） -->
    <div class="detail-footer">
      <el-form label-width="90px" :inline="true" class="footer-form">
        <el-form-item label="单据金额">
          <el-input v-model="footer.billAmount" disabled />
        </el-form-item>
        <el-form-item label="实际金额">
          <el-input v-model="footer.realAmount" disabled />
        </el-form-item>
        <el-form-item label="关联人员">
          <el-input v-model="footer.contact" disabled />
        </el-form-item>
        <el-form-item label="到货日期">
          <el-date-picker v-model="footer.deliveryDate" type="date" disabled />
        </el-form-item>
        <el-form-item label="物流信息">
          <el-input v-model="footer.logistics" disabled />
        </el-form-item>
        <el-form-item label="单据附件">
          <el-button disabled>点击上传</el-button>
        </el-form-item>
        <el-form-item label="备注信息" class="remark-item">
          <el-input v-model="footer.remark" type="textarea" :rows="2" disabled />
        </el-form-item>
      </el-form>
    </div>
  </el-dialog>
</template>

<script setup lang="ts">
import { computed, reactive } from 'vue'

type OrderRow = {
  org?: string
  customer?: string
  date?: string
  orderNo?: string
  amount?: number
  realAmount?: number
  deliveryDate?: string
  contact?: string
  auditStatus?: string
  stockStatus?: string
  maker?: string
  remark?: string
  // 你明细所需的更多字段……
  [k: string]: any
}

const props = defineProps<{
  modelValue: boolean
  row?: OrderRow // 父表当前行
  // 明细数据（可选：没有就从 row 中自组装）
  details?: any[]
}>()

const emit = defineEmits<{
  (e: 'update:modelValue', v: boolean): void
}>()

const visible = computed({
  get: () => props.modelValue,
  set: (v) => emit('update:modelValue', v)
})

/** 头部信息（用传入行的字段兜底） */
const header = reactive({
  customer: props.row?.customer ?? '',
  date: props.row?.date ?? '',
  orderNo: props.row?.orderNo ?? ''
})

/** 明细（这里演示：如果父组件不给 details，就用一条从 row 推断的示例） */
const detailRows = computed(() => {
  if (props.details && props.details.length) return props.details
  return [
    {
      productName: props.row?.productName ?? '示例商品',
      productCode: props.row?.productCode ?? '0001',
      unit: '件',
      warehouse: '',
      price: props.row?.amount ?? 0,
      quantity: 1,
      amount: props.row?.amount ?? 0,
      taxRate: 13,
      taxAmount: ((props.row?.amount ?? 0) * 0.13).toFixed(2),
      total: ((props.row?.amount ?? 0) * 1.13).toFixed(2),
      remark: props.row?.remark ?? ''
    }
  ]
})

/** 底部信息 */
const footer = reactive({
  billAmount: props.row?.amount ?? 0,
  realAmount: props.row?.realAmount ?? 0,
  contact: props.row?.contact ?? '',
  deliveryDate: props.row?.deliveryDate ?? '',
  logistics: '',
  remark: props.row?.remark ?? ''
})

const noop = () => {}
</script>

<style scoped>
.sales-detail-dialog :deep(.el-dialog__body) {
  padding-top: 8px;
}
.detail-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 10px;
}
.right-actions {
  display: flex;
  align-items: center;
}
.ml8 {
  margin-left: 8px;
}

.detail-footer {
  margin-top: 10px;
  padding: 10px;
  background: #f7f8fa;
  border: 1px solid #ebeef5;
  border-radius: 4px;
}
.footer-form .remark-item {
  width: 100%;
  display: block;
}
.footer-form .remark-item :deep(.el-textarea) {
  width: 50%;
}
</style>
