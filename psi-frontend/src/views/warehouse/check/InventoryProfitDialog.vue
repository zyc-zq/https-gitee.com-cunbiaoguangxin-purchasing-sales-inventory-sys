<template>
  <el-dialog v-model="visible" title="盘点库存" width="420px" @close="handleClose">
    <transition name="el-fade-in">
      <template v-if="visible">
        <div v-if="mode === 'select'" class="exportGroup">
          <div class="item" @click="onBuildEntry">
            <el-icon><Document /></el-icon>
            <p>盘盈单</p>
          </div>
          <div class="item" @click="onBuildExtry">
            <el-icon><Document /></el-icon>
            <p>盘亏单</p>
          </div>
        </div>

        <div v-else class="profitList">
          <el-table :data="tableData || []" style="width: 100%">
            <el-table-column prop="goods" label="商品ID" width="120" />
            <el-table-column prop="attr" label="属性" />
            <el-table-column prop="warehouse" label="仓库" width="100" />
            <el-table-column prop="unit" label="单位" width="80" />
            <el-table-column prop="nums" label="数量" width="120" />
          </el-table>
          <div style="text-align: right; margin-top: 12px">
            <el-button @click="handleClose">关闭</el-button>
            <el-button type="primary" @click="handleConfirm">生成</el-button>
          </div>
        </div>
      </template>
    </transition>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref, watch } from 'vue'
import { Document } from '@element-plus/icons-vue'

interface Props {
  modelValue?: boolean
  mode?: 'select' | 'list'
  tableData?: any[]
}

const props = withDefaults(defineProps<Props>(), {
  modelValue: false,
  mode: 'select',
  tableData: () => []
})

const emit = defineEmits<{
  (e: 'update:modelValue', v: boolean): void
  (e: 'build-entry'): void
  (e: 'build-extry'): void
  (e: 'confirm', data: any[]): void
  (e: 'close'): void
}>()

const visible = ref<boolean>(props.modelValue)

watch(
  () => props.modelValue,
  (v) => {
    visible.value = v
  }
)

watch(visible, (v) => {
  emit('update:modelValue', v)
})

const mode = props.mode
const tableData = props.tableData

function onBuildEntry() {
  emit('build-entry')
  visible.value = false
}

function onBuildExtry() {
  emit('build-extry')
  visible.value = false
}

function handleConfirm() {
  emit('confirm', tableData || [])
  visible.value = false
}

function handleClose() {
  emit('close')
  visible.value = false
}
</script>

<style scoped lang="scss">
.exportGroup {
  display: flex;
  justify-content: space-around;
  padding: 20px 0;
}
.item {
  display: flex;
  flex-direction: column;
  align-items: center;
  cursor: pointer;
}
.item p {
  margin: 8px 0 0;
}
</style>
