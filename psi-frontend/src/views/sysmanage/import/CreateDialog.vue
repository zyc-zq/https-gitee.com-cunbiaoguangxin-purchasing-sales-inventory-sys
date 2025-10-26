<!-- src/views/sysmanage/import/CreateDialog.vue -->
<template>
  <el-dialog
    v-model="visible"
    :title="mode === 'add' ? '新增模板' : '编辑模板'"
    width="500px"
    @close="handleCancel"
  >
    <el-form
      ref="formRef"
      :model="formData"
      :rules="rules"
      label-width="100px"
    >
      <el-form-item label="选择文件" prop="file">
        <el-upload
          class="upload-demo"
          action="#"
          :auto-upload="false"
          :on-change="handleFileChange"
          :limit="1"
          accept=".doc,.docx,.xls,.xlsx,.pdf"
        >
          <el-button type="primary">选择文件</el-button>
          <template #tip>
            <div class="el-upload__tip">支持 doc、docx、xls、xlsx、pdf 格式，建议选择后编辑类型使模板名称自动加载</div>
          </template>
        </el-upload>
        <div v-if="formData.file" class="mt-2">
          已选文件：{{ formData.file.name }}
        </div>
      </el-form-item>

      <el-form-item label="模板名称" prop="templateName">
        <el-input v-model="formData.templateName" placeholder="请输入" />
      </el-form-item>

      <el-form-item label="编码类型" prop="charset">
        <el-select v-model="formData.charset" placeholder="请选择">
          <el-option label="utf-8" value="utf-8" />
          <el-option label="gbk" value="gbk" />
          <el-option label="gb2312" value="gb2312" />
        </el-select>
      </el-form-item>

      <el-form-item label="模板类型" prop="templateType">
        <el-select v-model="formData.templateType" placeholder="请选择">
          <el-option label="word" value="word" />
          <el-option label="excel" value="excel" />
          <el-option label="pdf" value="pdf" />
        </el-select>
      </el-form-item>

      <el-form-item label="备注" prop="remark">
        <el-input
          v-model="formData.remark"
          type="textarea"
          rows="4"
          placeholder="请输入"
        />
      </el-form-item>
    </el-form>

    <template #footer>
      <div class="dialog-footer">
        <el-button @click="handleCancel">取消</el-button>
        <el-button type="primary" @click="handleSave">
          {{ mode === 'add' ? '添加' : '保存' }}
        </el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script lang="ts" setup>
import { ref, reactive, watch, nextTick } from 'vue'
import type { FormInstance, UploadFile } from 'element-plus'
import type { ImportTemplateList } from '@/apis/sysmanage/import/type'

// 使用与主页面一致的数据类型
interface FormData extends Partial<ImportTemplateList> {
  file?: UploadFile
  charset?: string
  templateType?: string
}

const props = defineProps<{
  visible: boolean
  formData?: ImportTemplateList
  mode: 'add' | 'edit'
  treeData?: any[]
}>()

const emit = defineEmits<{
  (e: 'update:visible', value: boolean): void
  (e: 'save', form: FormData): void
  (e: 'cancel'): void
}>()

const visible = ref(props.visible)
const formRef = ref<FormInstance>()
const formData = reactive<FormData>({
  templateName: '',
  templateCode: '',
  saveType: 'local',
  status: 1,
  remark: '',
  charset: 'utf-8',
  templateType: 'word',
  ...props.formData
})

const rules = {
  file: [{ required: true, message: '请选择模板文件', trigger: 'blur' }],
  templateName: [{ required: true, message: '请输入模板名称', trigger: 'blur' }],
  charset: [{ required: true, message: '请选择编码类型', trigger: 'change' }],
  templateType: [{ required: true, message: '请选择模板类型', trigger: 'change' }]
}

// 监听 visible 变化
watch(() => props.visible, (val) => {
  visible.value = val
  if (val) {
    // 显示弹窗时重置表单数据
    nextTick(() => {
      Object.assign(formData, {
        templateName: '',
        templateCode: '',
        saveType: 'local',
        status: 1,
        remark: '',
        charset: 'utf-8',
        templateType: 'word',
        file: undefined,
        ...props.formData
      })
    })
  }
})

// 监听 formData 变化（编辑时数据回填）
watch(() => props.formData, (newFormData) => {
  if (newFormData) {
    Object.assign(formData, newFormData)
  }
}, { deep: true })

// 同步 visible 变化到父组件
watch(visible, (val) => {
  emit('update:visible', val)
})

const handleFileChange = (file: UploadFile) => {
  formData.file = file
  // 尝试从文件名提取模板名称
  if (!formData.templateName && file.name) {
    formData.templateName = file.name.split('.')[0]
  }
}

const handleSave = () => {
  formRef.value?.validate((valid) => {
    if (valid) {
      emit('save', { ...formData })
    }
  })
}

const handleCancel = () => {
  visible.value = false
  emit('cancel')
}
</script>

<style scoped>
.dialog-footer {
  display: flex;
  justify-content: flex-end;
}

.mt-2 {
  margin-top: 8px;
}
</style>
