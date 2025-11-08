<!-- src/views/sysmanage/import/DetailDialog.vue -->
<template>
  <el-dialog v-model="visible" title="模板详情" width="500px">
    <el-descriptions :column="1" border>
      <el-descriptions-item label="模板名称">
        {{ formData.templateName || '' }}
      </el-descriptions-item>

      <el-descriptions-item label="存储方式">
        {{ formData.saveType || '' }}
      </el-descriptions-item>

      <el-descriptions-item label="数据状态">
        <el-tag :type="formData.status === 1 ? 'success' : 'info'">
          {{ getDataStatusText(formData.status || 0) }}
        </el-tag>
      </el-descriptions-item>

      <el-descriptions-item label="备注">
        {{ formData.remark || '' }}
      </el-descriptions-item>
    </el-descriptions>

    <!-- 文件预览区域 -->
    <div class="file-preview" v-if="formData.savePath || formData.downloadUrl">
      <div class="preview-title">文件操作</div>
      <el-button type="primary" @click="handleDownload" :disabled="!formData.downloadUrl">
        <el-icon><Download /></el-icon>
        下载文件
      </el-button>
    </div>

    <template #footer>
      <div class="dialog-footer">
        <el-button @click="handleClose">关闭</el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script lang="ts" setup>
import { ref, reactive, watch } from 'vue'
import { ElMessage } from 'element-plus'
import { Download } from '@element-plus/icons-vue'
import type { ImportTemplateList } from '@/apis/sysmanage/import/type'

const props = defineProps<{
  visible: boolean
  formData?: ImportTemplateList
}>()

const emit = defineEmits<{
  (e: 'update:visible', value: boolean): void
  (e: 'close'): void
}>()

const visible = ref(props.visible)
const formData = reactive<ImportTemplateList>({
  ...props.formData
})

// 数据状态文本转换
const getDataStatusText = (status: number): string => {
  const dataStatusMap: { [key: number]: string } = {
    0: '未使用',
    1: '使用中'
  }
  return dataStatusMap[status] || '未知'
}

// 下载文件
const handleDownload = async (): Promise<void> => {
  if (formData.downloadUrl) {
    try {
      // 创建隐藏的a标签进行下载
      const link = document.createElement('a')
      link.href = formData.downloadUrl
      link.target = '_blank'

      document.body.appendChild(link)
      link.click()
      document.body.removeChild(link)

      ElMessage.success('开始下载文件')
    } catch (error) {
      console.error('下载失败:', error)
      ElMessage.error('下载失败，请重试')
    }
    return
  }

  // 如果没有 downloadUrl，使用原有的逻辑
  if (!formData.id) {
    ElMessage.warning('无法下载：缺少文件信息')
    return
  }
}

watch(
  () => props.visible,
  (val) => {
    visible.value = val
    if (val && props.formData) {
      Object.assign(formData, props.formData)
    }
  }
)

// 监听formData变化
watch(
  () => props.formData,
  (newFormData) => {
    if (newFormData) {
      Object.assign(formData, newFormData)
    }
  },
  { deep: true }
)

const handleClose = () => {
  emit('update:visible', false)
  emit('close')
}
</script>

<style scoped>
.dialog-footer {
  display: flex;
  justify-content: flex-end;
}

.file-preview {
  margin-top: 20px;
  padding: 16px;
  border: 1px solid #e4e7ed;
  border-radius: 4px;
  background-color: #fafafa;
}

.preview-title {
  font-weight: bold;
  margin-bottom: 12px;
  color: #606266;
}

.preview-content {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.file-info {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.file-name {
  font-size: 14px;
  color: #909399;
  word-break: break-all;
}

:deep(.el-descriptions) {
  margin-bottom: 0;
}

:deep(.el-descriptions__label) {
  width: 100px;
  font-weight: normal;
}

:deep(.el-descriptions__content) {
  color: #606266;
}
</style>
