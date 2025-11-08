<!-- src/views/sysmanage/import/CreateDialog.vue -->
<template>
  <el-dialog
    v-model="visible"
    :title="mode === 'add' ? '新增模板' : '编辑模板'"
    width="500px"
    @close="handleCancel"
  >
    <el-form ref="formRef" :model="formData" :rules="rules" label-width="100px">
      <el-form-item label="选择文件" prop="file">
        <el-upload
          class="upload-demo"
          action="#"
          :auto-upload="false"
          :on-change="handleFileChange"
          :on-remove="handleFileRemove"
          :limit="1"
          accept=".xls,.xlsx"
          :file-list="fileList"
        >
          <el-button type="primary">选择文件</el-button>
          <template #tip>
            <div class="el-upload__tip">
              支持 xls、xlsx 格式，建议选择后编辑类型使模板名称自动加载
            </div>
          </template>
        </el-upload>
        <div v-if="formData.file" class="mt-2">已选文件：{{ formData.file.name }}</div>
      </el-form-item>

      <el-form-item label="模板名称" prop="templateName">
        <el-input v-model="formData.templateName" placeholder="请输入" />
      </el-form-item>

      <el-form-item label="存储方式" prop="saveType">
        <el-input v-model="formData.saveType" placeholder="请输入" />
      </el-form-item>

      <el-form-item v-if="mode === 'edit'" label="数据状态" prop="status">
        <el-select v-model="formData.status" placeholder="请选择">
          <el-option label="使用中" :value="1" />
          <el-option label="未使用" :value="0" />
        </el-select>
      </el-form-item>

      <el-form-item label="备注" prop="remark">
        <el-input v-model="formData.remark" type="textarea" :rows="4" placeholder="请输入" />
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

const props = defineProps<{
  visible: boolean
  formData?: ImportTemplateList
  mode: 'add' | 'edit'
  treeData?: any[]
}>()

const emit = defineEmits<{
  (e: 'update:visible', value: boolean): void
  (e: 'save', form: any): void
  (e: 'cancel'): void
}>()

const visible = ref(props.visible)
const formRef = ref<FormInstance>()
const fileList = ref<UploadFile[]>([])

const formData = reactive({
  templateName: '',
  saveType: 'local',
  status: 1,
  remark: '',
  file: null as File | null,
  ...props.formData
})

const rules = {
  file: [{ required: true, message: '请选择模板文件', trigger: 'change' }],
  templateName: [{ required: true, message: '请输入模板名称', trigger: 'blur' }],
  saveType: [{ required: false, message: '请输入存储方式', trigger: 'blur' }],
  status: [{ required: true, message: '请选择数据状态', trigger: 'change' }]
}

// 监听 visible 变化
watch(
  () => props.visible,
  (val) => {
    visible.value = val
    if (val) {
      // 显示弹窗时重置表单数据
      nextTick(() => {
        Object.assign(formData, {
          templateName: '',
          saveType: 'local',
          status: 1,
          remark: '',
          file: null,
          ...props.formData
        })
        fileList.value = []
      })
    }
  }
)

// 监听 formData 变化（编辑时数据回填）
watch(
  () => props.formData,
  (newFormData) => {
    if (newFormData) {
      Object.assign(formData, newFormData)
    }
  },
  { deep: true }
)

// 同步 visible 变化到父组件
watch(visible, (val) => {
  emit('update:visible', val)
})

const handleFileChange = (file: UploadFile) => {
  if (file.raw) {
    formData.file = file.raw
    // 尝试从文件名提取模板名称（如果模板名称为空）
    if (!formData.templateName && file.name) {
      formData.templateName = file.name.split('.')[0]
    }
  }
}

const handleFileRemove = () => {
  formData.file = null
  fileList.value = []
}

const handleSave = () => {
  formRef.value?.validate((valid) => {
    if (valid) {
      // 构建 FormData 对象
      const submitData = new FormData()

      // 添加文件
      if (formData.file) {
        submitData.append('file', formData.file)
      }

      // 添加其他字段
      submitData.append('templateName', formData.templateName)
      submitData.append('saveType', formData.saveType)
      submitData.append('status', formData.status.toString())
      submitData.append('remark', formData.remark || '')

      emit('save', submitData)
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
