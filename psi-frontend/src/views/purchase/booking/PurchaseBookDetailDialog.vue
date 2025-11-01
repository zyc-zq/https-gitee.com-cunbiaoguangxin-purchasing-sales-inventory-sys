<template>
  <el-dialog
    v-model="innerVisible"
    fullscreen
    :close-on-click-modal="false"
    class="pb-detail-dialog"
    title="采购订单详情"
  >
    <div v-if="record" class="detail-content">
      <el-descriptions :column="2" border>
        <el-descriptions-item label="所属组织">{{ record.org }}</el-descriptions-item>
        <el-descriptions-item label="供应商">{{ record.supplier }}</el-descriptions-item>
        <el-descriptions-item label="单据时间">{{ record.date }}</el-descriptions-item>
        <el-descriptions-item label="单据编号">{{ record.orderNo }}</el-descriptions-item>
        <el-descriptions-item label="单据金额">¥{{ record.amount.toLocaleString() }}</el-descriptions-item>
        <el-descriptions-item label="实际金额">¥{{ record.realAmount.toLocaleString() }}</el-descriptions-item>
        <el-descriptions-item label="到货日期">{{ record.arrivalDate || '未设置' }}</el-descriptions-item>
        <el-descriptions-item label="关联人员">{{ record.contact }}</el-descriptions-item>
        <el-descriptions-item label="审核状态">{{ record.auditStatus }}</el-descriptions-item>
        <el-descriptions-item label="入库状态">{{ record.stockStatus }}</el-descriptions-item>
        <el-descriptions-item label="制单人">{{ record.maker }}</el-descriptions-item>
        <el-descriptions-item label="备注" :span="2">{{ record.remark || '无' }}</el-descriptions-item>
      </el-descriptions>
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
  save: [payload: any]
}>()

const innerVisible = computed({
  get: () => props.visible,
  set: (val) => emit('update:visible', val)
})

const handleSave = () => {
  emit('save', props.record)
}
</script>

<style scoped>
.pb-detail-dialog {
  /* 可以添加自定义样式 */
}

.detail-content {
  padding: 20px 0;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
}
</style>



