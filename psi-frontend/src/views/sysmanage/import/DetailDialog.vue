<!-- src/views/sysmanage/import/DetailDialog.vue -->
<template>
  <el-dialog
    v-model="visible"
    title="模板详情"
    width="500px"
  >
    <el-descriptions :column="1" border>
      <el-descriptions-item label="模板名称">
        {{ formData.templateName || '-' }}
      </el-descriptions-item>

      <el-descriptions-item label="模板编码">
        {{ formData.templateCode || '-' }}
      </el-descriptions-item>

      <el-descriptions-item label="存储方式">
        {{ getStorageTypeText(formData.saveType || '') }}
      </el-descriptions-item>

      <el-descriptions-item label="数据状态">
        <el-tag :type="formData.status === 1 ? 'success' : 'info'">
          {{ getDataStatusText(formData.status || 0) }}
        </el-tag>
      </el-descriptions-item>

      <el-descriptions-item label="文件路径">
        {{ formData.savePath || '-' }}
      </el-descriptions-item>

      <el-descriptions-item label="创建时间">
        {{ formData.createTime || '-' }}
      </el-descriptions-item>

      <el-descriptions-item label="备注">
        {{ formData.remark || '无' }}
      </el-descriptions-item>
    </el-descriptions>

    <!-- 文件预览区域 -->
    <div class="file-preview" v-if="formData.savePath">
      <div class="preview-title">文件预览</div>
      <div class="preview-content">
        <el-button
          type="primary"
          link
          @click="handleDownload"
          :disabled="!formData.id"
        >
          <el-icon><Download /></el-icon>
          下载文件
        </el-button>
        <div class="file-info">
          <span class="file-name">文件: {{ getFileName(formData.savePath) }}</span>
        </div>
      </div>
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
import { downloadTemplate } from '@/apis/sysmanage/import/index'

interface FormData extends Partial<ImportTemplateList> {}

const props = defineProps<{
  visible: boolean
  formData?: ImportTemplateList
}>()

const emit = defineEmits<{
  (e: 'update:visible', value: boolean): void
  (e: 'close'): void
}>()

const visible = ref(props.visible)
const formData = reactive<FormData>({
  ...props.formData
})

// 存储方式文本转换
const getStorageTypeText = (saveType: string): string => {
  const storageTypeMap: { [key: string]: string } = {
    'local': '本地存储',
    'cloud': '云存储',
    'database': '数据库存储',
    'filesystem': '文件系统'
  }
  return storageTypeMap[saveType] || saveType || '未知'
}

// 数据状态文本转换
const getDataStatusText = (status: number): string => {
  const dataStatusMap: { [key: number]: string } = {
    0: '未使用',
    1: '使用中',
  }
  return dataStatusMap[status] || '未知'
}

// 从文件路径中提取文件名
const getFileName = (filePath: string): string => {
  if (!filePath) return '-'
  return filePath.split('/').pop() || filePath.split('\\').pop() || filePath
}

// 下载文件
const handleDownload = async (): Promise<void> => {
  if (!formData.id) return

  try {
    const result = await downloadTemplate(formData.id) as { code: number; message?: string }
    if (result.code === 200) {
      ElMessage({
        type: 'success',
        message: '文件下载成功!'
      })
      // 这里可以添加实际的文件下载逻辑
      console.log('下载文件:', formData.savePath)
    } else {
      ElMessage({
        type: 'warning',
        message: result.message || '下载失败'
      })
    }
  } catch (error) {
    ElMessage({
      type: 'error',
      message: '下载失败，请重试!'
    })
    console.error('Error downloading file:', error)
  }
}

watch(() => props.visible, (val) => {
  visible.value = val
  if (val && props.formData) {
    Object.assign(formData, props.formData)
  }
})

// 监听formData变化
watch(() => props.formData, (newFormData) => {
  if (newFormData) {
    Object.assign(formData, newFormData)
  }
}, { deep: true })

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
  gap: 8px;
}

.file-info {
  display: flex;
  align-items: center;
  gap: 8px;
}

.file-name {
  font-size: 14px;
  color: #909399;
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
