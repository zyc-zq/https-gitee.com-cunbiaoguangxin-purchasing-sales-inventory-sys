<template>
  <section class="root-container">
    <div class="header">
      <div class="title">
        <i class="el-icon-setting title-icon"></i>
        常用功能配置
      </div>
      <div class="button-group">
        <el-button type="primary" icon="el-icon-check" @click="saveConfig">保存配置</el-button>
        <el-button icon="el-icon-refresh" @click="refreshPage">刷新</el-button>
      </div>
    </div>

    <div class="content-wrapper">
      <div class="section mt-1">
        <div class="section-header">
          <i class="el-icon-house"></i>
          <span class="section-title">首页</span>
        </div>
        <el-divider direction="vertical" />
        <el-checkbox-group v-model="selectedFunctions">
          <div class="checkbox-group">
            <el-checkbox label="首页" border />
          </div>
        </el-checkbox-group>
      </div>

      <div class="section mt-2">
        <div class="section-header">
          <i class="el-icon-shopping-cart-2"></i>
          <span class="section-title">采购</span>
        </div>
        <el-divider direction="vertical" />
        <el-checkbox-group v-model="selectedFunctions">
          <div class="checkbox-group">
            <el-checkbox label="采购订单" border />
            <el-checkbox label="采购订单报表" border />
            <el-checkbox label="采购单" border />
            <el-checkbox label="采购单报表" border />
            <el-checkbox label="采购退货单" border />
            <el-checkbox label="采购退货单报表" border />
          </div>
        </el-checkbox-group>
      </div>

      <div class="section mt-3">
        <div class="section-header">
          <i class="el-icon-sell"></i>
          <span class="section-title">销售</span>
        </div>
        <el-divider direction="vertical" />
        <el-checkbox-group v-model="selectedFunctions">
          <div class="checkbox-group">
            <el-checkbox label="销售订单" border />
            <el-checkbox label="销售订单报表" border />
            <el-checkbox label="销售单" border />
            <el-checkbox label="销售单报表" border />
            <el-checkbox label="销售退货单" border />
            <el-checkbox label="销售退货单报表" border />
          </div>
        </el-checkbox-group>
      </div>

      <div class="section mt-4">
        <div class="section-header">
          <i class="el-icon-office-building"></i>
          <span class="section-title">仓库</span>
        </div>
        <el-divider direction="vertical" />
        <el-checkbox-group v-model="selectedFunctions">
          <div class="checkbox-group">
            <el-checkbox label="仓库查询" border />
            <el-checkbox label="批次查询" border />
            <el-checkbox label="序列查询" border />
            <el-checkbox label="库存盘点" border />
            <el-checkbox label="调拨单" border />
            <el-checkbox label="调拨单报表" border />
            <el-checkbox label="其它入库单" border />
            <el-checkbox label="其它入库单报表" border />
            <el-checkbox label="其它出库单" border />
            <el-checkbox label="其它出库单报表" border />
          </div>
        </el-checkbox-group>
      </div>

      <div class="section mt-5">
        <div class="section-header">
          <i class="el-icon-money"></i>
          <span class="section-title">资金</span>
        </div>
        <el-divider direction="vertical" />
        <el-checkbox-group v-model="selectedFunctions">
          <div class="checkbox-group">
            <el-checkbox label="收款单" border />
            <el-checkbox label="收款单报表" border />
            <el-checkbox label="付款单" border />
            <el-checkbox label="付款单报表" border />
            <el-checkbox label="核销单" border />
            <el-checkbox label="核销单报表" border />
            <el-checkbox label="转账单" border />
            <el-checkbox label="转账单报表" border />
            <el-checkbox label="其它收入单" border />
            <el-checkbox label="其它收入单报表" border />
            <el-checkbox label="其它支出单" border />
            <el-checkbox label="其它支出单报表" border />
            <el-checkbox label="购销费用" border />
            <el-checkbox label="购销费用报表" border />
            <el-checkbox label="购销发票" border />
            <el-checkbox label="购销发票报表" border />
          </div>
        </el-checkbox-group>
      </div>

      <div class="section mt-6">
        <div class="section-header">
          <i class="el-icon-data-analysis"></i>
          <span class="section-title">报表</span>
        </div>
        <el-divider direction="vertical" />
        <el-checkbox-group v-model="selectedFunctions">
          <div class="checkbox-group">
            <el-checkbox label="采购订单跟踪表" border />
            <el-checkbox label="采购明细表" border />
            <el-checkbox label="采购汇总表" border />
            <el-checkbox label="采购付款表" border />
            <el-checkbox label="采购排行表" border />
            <el-checkbox label="销售订单跟踪表" border />
            <el-checkbox label="销售明细表" border />
            <el-checkbox label="销售汇总表" border />
            <el-checkbox label="销售收款表" border />
            <el-checkbox label="销售利润表" border />
            <el-checkbox label="销售排行表" border />
            <el-checkbox label="商品库存余额表" border />
            <el-checkbox label="商品收发明细表" border />
            <el-checkbox label="商品收发汇总表" border />
            <el-checkbox label="现金银行报表" border />
            <el-checkbox label="应收账款明细表" border />
            <el-checkbox label="应付账款明细表" border />
            <el-checkbox label="客户对账表" border />
            <el-checkbox label="供应商对账单" border />
            <el-checkbox label="其它收支明细表" border />
            <el-checkbox label="利润表" border />
            <el-checkbox label="往来单位欠款表" border />
          </div>
        </el-checkbox-group>
      </div>

      <div class="section mt-7">
        <div class="section-header">
          <i class="el-icon-setting"></i>
          <span class="section-title">系统参数</span>
        </div>
        <el-divider direction="vertical" />
        <el-checkbox-group v-model="selectedFunctions">
          <div class="checkbox-group">
            <el-checkbox label="客户管理" border />
            <el-checkbox label="供应商管理" border />
            <el-checkbox label="商品管理" border />
            <el-checkbox label="仓库管理" border />
            <el-checkbox label="资金账户" border />
            <el-checkbox label="收支类别" border />
            <el-checkbox label="商品类别" border />
            <el-checkbox label="条码管理" border />
            <el-checkbox label="辅助属性" border />
            <el-checkbox label="常用功能" border />
            <el-checkbox label="系统设置" border />
            <el-checkbox label="组织机构" border />
            <el-checkbox label="用户角色" border />
            <el-checkbox label="用户管理" border />
            <el-checkbox label="人员管理" border />
            <el-checkbox label="操作日志" border />
            <el-checkbox label="结账管理" border />
            <el-checkbox label="数据核准" border />
            <el-checkbox label="数据备份" border />
          </div>
        </el-checkbox-group>
      </div>

      <div class="section mt-8">
        <div class="section-header">
          <i class="el-icon-cpu"></i>
          <span class="section-title">系统配置</span>
        </div>
        <el-divider direction="vertical" />
        <el-checkbox-group v-model="selectedFunctions">
          <div class="checkbox-group">
            <el-checkbox label="表单字段" border />
            <el-checkbox label="菜单管理" border />
          </div>
        </el-checkbox-group>
      </div>
    </div>
  </section>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElMessageBox, ElMessage } from 'element-plus'

// 选中的功能列表
const selectedFunctions = ref<string[]>([])

// 保存配置
const saveConfig = async () => {
  try {
    console.log('选中的功能:', selectedFunctions.value)
    
    await new Promise(resolve => setTimeout(resolve, 1000))
    
    ElMessage({
      message: '配置保存成功',
      type: 'success',
    })
  } catch (error) {
    ElMessage.error('保存失败，请重试')
    console.error('保存失败:', error)
  }
}

// 刷新页面
const refreshPage = () => {
  ElMessageBox.confirm('确定要刷新页面吗？未保存的更改将丢失。', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning',
  }).then(() => {
    selectedFunctions.value = []
    ElMessage({
      type: 'success',
      message: '页面已刷新',
    })
  }).catch(() => {
    // 用户取消操作
  })
}

onMounted(() => {
  setTimeout(() => {
    selectedFunctions.value = ['首页', '采购订单', '销售单', '仓库查询']
  }, 500)
})
</script>

<style scoped>
.root-container {
  display: flex;
  flex-direction: column;
  min-height: 100vh;
  padding: 20px;
  background: linear-gradient(135deg, #f5f7fa 0%, #e4efe9 100%);
  box-sizing: border-box;
  position: relative;
  overflow-x: hidden;
}

/* 添加一些背景装饰元素 */
.root-container::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  height: 300px;
  background: linear-gradient(135deg, rgba(64, 158, 255, 0.05) 0%, rgba(103, 194, 58, 0.05) 100%);
  z-index: 0;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 25px;
  padding: 15px 25px;
  background: white;
  border-radius: 12px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.08);
  position: relative;
  z-index: 1;
}

.title {
  font-size: 22px;
  font-weight: 600;
  color: #2c3e50;
  display: flex;
  align-items: center;
}

.title-icon {
  margin-right: 10px;
  color: #409eff;
  font-size: 24px;
}

.button-group {
  display: flex;
  gap: 12px;
}

.content-wrapper {
  position: relative;
  z-index: 1;
}

.section {
  background: white;
  border-radius: 12px;
  padding: 20px 25px;
  margin-bottom: 18px;
  box-shadow: 0 4px 15px rgba(0, 0, 0, 0.06);
  transition: transform 0.3s ease, box-shadow 0.3s ease;
  border-left: 4px solid #409eff;
}

.section:hover {
  transform: translateY(-3px);
  box-shadow: 0 6px 20px rgba(0, 0, 0, 0.1);
}

.section-header {
  display: flex;
  align-items: center;
  margin-bottom: 10px;
}

.section-header i {
  margin-right: 8px;
  color: #409eff;
  font-size: 18px;
}

.section-title {
  font-weight: 600;
  color: #2c3e50;
  font-size: 18px;
}

.checkbox-group {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
  margin-top: 12px;
}

:deep(.el-checkbox) {
  transition: transform 0.2s ease;
}

:deep(.el-checkbox:hover) {
  transform: scale(1.03);
}

:deep(.el-checkbox.is-bordered) {
  border-radius: 8px;
  padding: 10px 15px 10px 10px;
}

:deep(.el-checkbox.is-bordered.is-checked) {
  border-color: #409eff;
  background-color: rgba(64, 158, 255, 0.05);
}

:deep(.el-divider--vertical) {
  height: 1.5em;
  margin: 0 15px;
}

.mt-1 { margin-top: 5px; }
.mt-2 { margin-top: 10px; }
.mt-3 { margin-top: 15px; }
.mt-4 { margin-top: 20px; }
.mt-5 { margin-top: 25px; }
.mt-6 { margin-top: 30px; }
.mt-7 { margin-top: 35px; }
.mt-8 { margin-top: 40px; }

/* 响应式设计 */
@media (max-width: 768px) {
  .root-container {
    padding: 15px;
  }
  
  .header {
    flex-direction: column;
    gap: 15px;
    align-items: flex-start;
  }
  
  .section {
    padding: 15px 20px;
  }
  
  .checkbox-group {
    gap: 8px;
  }
  
  :deep(.el-checkbox.is-bordered) {
    padding: 8px 12px 8px 8px;
  }
}
</style>