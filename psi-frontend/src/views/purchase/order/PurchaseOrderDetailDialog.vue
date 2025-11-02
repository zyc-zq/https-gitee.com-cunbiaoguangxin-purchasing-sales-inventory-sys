<template>
  <el-dialog
    v-model="innerVisible"
    fullscreen
    :close-on-click-modal="false"
    class="po-detail-dialog"
    title="采购单详情"
  >
    <div v-if="record" class="detail-content">
      <el-descriptions :column="2" border>
        <el-descriptions-item label="所属组织">{{ record.org }}</el-descriptions-item>
        <el-descriptions-item label="供应商">{{ record.supplier }}</el-descriptions-item>
        <el-descriptions-item label="单据时间">{{ record.billTime }}</el-descriptions-item>
        <el-descriptions-item label="单据编号">{{ record.billNo }}</el-descriptions-item>
        <el-descriptions-item label="单据金额">
          {{ formatNumber(record.billAmount) }}
        </el-descriptions-item>
        <el-descriptions-item label="实际金额">
          {{ formatNumber(record.realAmount) }}
        </el-descriptions-item>
        <el-descriptions-item label="单据付款">
          {{ formatNumber(record.paymentAmount) }}
        </el-descriptions-item>
        <el-descriptions-item label="核销金额">
          {{ formatNumber(record.writeoffAmount) }}
        </el-descriptions-item>
        <el-descriptions-item label="单据费用">
          {{ formatNumber(record.feeAmount) }}
        </el-descriptions-item>
        <el-descriptions-item label="关联人员">{{ record.relatedPerson }}</el-descriptions-item>
        <el-descriptions-item label="审核状态">{{ record.auditStatus }}</el-descriptions-item>
        <el-descriptions-item label="入库状态">{{ record.stockStatus }}</el-descriptions-item>
        <el-descriptions-item label="核销状态">{{ record.writeoffStatus }}</el-descriptions-item>
        <el-descriptions-item label="费用状态">{{ record.feeStatus }}</el-descriptions-item>
        <el-descriptions-item label="发票状态">{{ record.invoiceStatus }}</el-descriptions-item>
        <el-descriptions-item label="核对状态">{{ record.checkStatus }}</el-descriptions-item>
        <el-descriptions-item label="到货日期">{{ record.arrivalDate || '未设置' }}</el-descriptions-item>
        <el-descriptions-item label="制单人">{{ record.maker }}</el-descriptions-item>
        <el-descriptions-item label="备注" :span="2">{{ record.remark || '无' }}</el-descriptions-item>
      </el-descriptions>

      <!-- 核销明细 -->
      <div v-if="record.writeoffDetails && record.writeoffDetails.length > 0" class="detail-section">
        <h3>核销明细</h3>
        <el-table :data="record.writeoffDetails" border style="width: 100%">
          <el-table-column prop="billType" label="单据类型" width="150" />
          <el-table-column prop="billTime" label="单据时间" width="130" />
          <el-table-column prop="billNo" label="单据编号" width="200" />
          <el-table-column prop="amount" label="核销金额" width="130" align="right">
            <template #default="{ row }">
              {{ formatNumber(row.amount) }}
            </template>
          </el-table-column>
        </el-table>
      </div>

      <!-- 费用明细 -->
      <div v-if="record.feeDetails && record.feeDetails.length > 0" class="detail-section">
        <h3>费用明细</h3>
        <el-table :data="record.feeDetails" border style="width: 100%">
          <el-table-column prop="expenseType" label="支出类别" width="150" />
          <el-table-column prop="amount" label="金额" width="130" align="right">
            <template #default="{ row }">
              {{ formatNumber(row.amount) }}
            </template>
          </el-table-column>
          <el-table-column prop="settleAmount" label="结算金额" width="130" align="right">
            <template #default="{ row }">
              {{ formatNumber(row.settleAmount) }}
            </template>
          </el-table-column>
          <el-table-column prop="settleStatus" label="结算状态" width="120" />
        </el-table>
      </div>

      <!-- 发票明细 -->
      <div v-if="record.invoiceDetails && record.invoiceDetails.length > 0" class="detail-section">
        <h3>发票明细</h3>
        <el-table :data="record.invoiceDetails" border style="width: 100%">
          <el-table-column prop="invoiceDate" label="开票日期" width="130" />
          <el-table-column prop="invoiceNo" label="发票号码" width="150" />
          <el-table-column prop="invoiceTitle" label="发票抬头" />
          <el-table-column prop="invoiceAmount" label="发票金额" width="130" align="right">
            <template #default="{ row }">
              {{ formatNumber(row.invoiceAmount) }}
            </template>
          </el-table-column>
        </el-table>
      </div>
    </div>

    <template #footer>
      <div class="dialog-footer">
        <el-button @click="innerVisible = false">关闭</el-button>
        <el-button type="primary" @click="handleSave">保存</el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue'
import { ElMessage } from 'element-plus'

interface Props {
  visible: boolean
  record?: any
}

const props = withDefaults(defineProps<Props>(), {
  visible: false,
  record: null
})

const emit = defineEmits<{
  'update:visible': [value: boolean]
  save: []
}>()

/* v-model:visible */
const innerVisible = computed({
  get: () => props.visible,
  set: (v) => emit('update:visible', v)
})

/* 保存 */
const handleSave = () => {
  emit('save')
  innerVisible.value = false
}

/* 工具函数：数字加千分位 */
const formatNumber = (n: number | undefined | null) => {
  const num = Number(n ?? 0)
  return Number.isFinite(num) ? num.toLocaleString() : '0'
}
</script>

<style scoped>
.po-detail-dialog {
  :deep(.el-dialog__body) {
    padding: 20px;
  }
}

.detail-content {
  .detail-section {
    margin-top: 24px;
  }

  h3 {
    margin-bottom: 12px;
    font-size: 16px;
    font-weight: 600;
    color: #303133;
  }
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
}
</style>


