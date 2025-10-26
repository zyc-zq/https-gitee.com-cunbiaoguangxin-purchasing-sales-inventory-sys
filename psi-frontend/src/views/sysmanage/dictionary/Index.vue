<template>
  <div class="menu area">
    <el-tabs tab-position="left" class="demo-tabs">
      <el-tab-pane label="字典管理">
        <Dictionary />
      </el-tab-pane>
      <el-tab-pane label="字典类型管理">
        <DictionaryType />
      </el-tab-pane>
    </el-tabs>
  </div>
</template>

<script lang="ts" setup>
import Dictionary from './dictionary/Dictionary.vue';
import DictionaryType from './type/DictionaryType.vue';
</script>

<style lang="scss" scoped>
:deep(.el-tabs__header) {
  margin: 12px 12px 0 0 !important;
}
</style>
