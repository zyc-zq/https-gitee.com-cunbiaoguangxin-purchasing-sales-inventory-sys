<template>
    <div class="purchase-order-form">
      <!-- 顶部操作栏 -->
      <div class="toolbar">
        <div class="toolbar-left">
          <!-- 左上角搜索组件 -->
          <GoodSearchForm
            v-model="searchModel"
            class="mr-8"
            @search="onGoodSearch"
            ref="goodSearchRef"
          />
        </div>
        <div class="toolbar-right">
          <div class="btn-join">
            <OperationButtons
              :show-add="false"
              :show-batch="true"
              :show-refresh="false"
              :table-columns="columns"
              @batch="onBatch"
              @import-data="onImportData"
            />
            <el-button :loading="refreshing" type="primary" @click="onRefresh">刷新</el-button>
          </div>
        </div>
      </div>
  
      <!-- 表格 + 固定横向滚动条 + 状态栏 -->
      <div class="table-section">
        <!-- 表格滚动容器 -->
        <div ref="tableWrapper" class="table-wrapper">
          <el-table
            ref="tableRef"
            :data="pagedData"
            border
            style="width: 100%"
            :header-cell-style="{ background: '#fafafa' }"
            @selection-change="handleSelectionChange"
          >
            <!-- 左侧固定选择列 -->
            <el-table-column fixed="left" type="selection" width="48" align="center" />
  
            <!-- 所属组织 -->
            <el-table-column
              prop="org"
              label="所属组织"
              width="120"
              align="center"
              header-align="center"
            />
  
            <!-- 供应商 -->
            <el-table-column
              prop="supplier"
              label="供应商"
              width="120"
              align="center"
              header-align="center"
            />
  
            <!-- 单据时间（可排序） -->
            <el-table-column label="单据时间" width="130" align="center" header-align="center">
              <template #header>
                <div class="header-sortable">
                  <span class="col-title">单据时间</span>
                  <div class="sort-vertical">
                    <el-icon
                      :class="{ active: sortKey === 'billTime' && sortOrder === 'asc' }"
                      @click.stop="sortTable('billTime', 'asc')"
                      ><ArrowUp
                    /></el-icon>
                    <el-icon
                      :class="{ active: sortKey === 'billTime' && sortOrder === 'desc' }"
                      @click.stop="sortTable('billTime', 'desc')"
                      ><ArrowDown
                    /></el-icon>
                  </div>
                </div>
              </template>
              <template #default="{ row }">
                {{ row.billTime }}
              </template>
            </el-table-column>
  
            <!-- 单据编号（可排序） -->
            <el-table-column label="单据编号" width="200" align="center" header-align="center">
              <template #header>
                <div class="header-sortable">
                  <span class="col-title">单据编号</span>
                  <div class="sort-vertical">
                    <el-icon
                      :class="{ active: sortKey === 'billNo' && sortOrder === 'asc' }"
                      @click.stop="sortTable('billNo', 'asc')"
                      ><ArrowUp
                    /></el-icon>
                    <el-icon
                      :class="{ active: sortKey === 'billNo' && sortOrder === 'desc' }"
                      @click.stop="sortTable('billNo', 'desc')"
                      ><ArrowDown
                    /></el-icon>
                  </div>
                </div>
              </template>
              <template #default="{ row }">
                {{ row.billNo }}
              </template>
            </el-table-column>
  
            <!-- 单据金额（可排序） -->
            <el-table-column label="单据金额" width="130" align="center" header-align="center">
              <template #header>
                <div class="header-sortable">
                  <span class="col-title">单据金额</span>
                  <div class="sort-vertical">
                    <el-icon
                      :class="{ active: sortKey === 'billAmount' && sortOrder === 'asc' }"
                      @click.stop="sortTable('billAmount', 'asc')"
                      ><ArrowUp
                    /></el-icon>
                    <el-icon
                      :class="{ active: sortKey === 'billAmount' && sortOrder === 'desc' }"
                      @click.stop="sortTable('billAmount', 'desc')"
                      ><ArrowDown
                    /></el-icon>
                  </div>
                </div>
              </template>
              <template #default="{ row }">
                {{ formatNumber(row.billAmount) }}
              </template>
            </el-table-column>
  
            <!-- 实际金额（可排序） -->
            <el-table-column label="实际金额" width="130" align="center" header-align="center">
              <template #header>
                <div class="header-sortable">
                  <span class="col-title">实际金额</span>
                  <div class="sort-vertical">
                    <el-icon
                      :class="{ active: sortKey === 'realAmount' && sortOrder === 'asc' }"
                      @click.stop="sortTable('realAmount', 'asc')"
                      ><ArrowUp
                    /></el-icon>
                    <el-icon
                      :class="{ active: sortKey === 'realAmount' && sortOrder === 'desc' }"
                      @click.stop="sortTable('realAmount', 'desc')"
                      ><ArrowDown
                    /></el-icon>
                  </div>
                </div>
              </template>
              <template #default="{ row }">
                {{ formatNumber(row.realAmount) }}
              </template>
            </el-table-column>
  
            <!-- 单据付款（可排序） -->
            <el-table-column label="单据付款" width="130" align="center" header-align="center">
              <template #header>
                <div class="header-sortable">
                  <span class="col-title">单据付款</span>
                  <div class="sort-vertical">
                    <el-icon
                      :class="{ active: sortKey === 'paymentAmount' && sortOrder === 'asc' }"
                      @click.stop="sortTable('paymentAmount', 'asc')"
                      ><ArrowUp
                    /></el-icon>
                    <el-icon
                      :class="{ active: sortKey === 'paymentAmount' && sortOrder === 'desc' }"
                      @click.stop="sortTable('paymentAmount', 'desc')"
                      ><ArrowDown
                    /></el-icon>
                  </div>
                </div>
              </template>
              <template #default="{ row }">
                {{ formatNumber(row.paymentAmount) }}
              </template>
            </el-table-column>
  
            <!-- 核销金额（可排序） -->
            <el-table-column label="核销金额" width="130" align="center" header-align="center">
              <template #header>
                <div class="header-sortable">
                  <span class="col-title">核销金额</span>
                  <div class="sort-vertical">
                    <el-icon
                      :class="{ active: sortKey === 'writeoffAmount' && sortOrder === 'asc' }"
                      @click.stop="sortTable('writeoffAmount', 'asc')"
                      ><ArrowUp
                    /></el-icon>
                    <el-icon
                      :class="{ active: sortKey === 'writeoffAmount' && sortOrder === 'desc' }"
                      @click.stop="sortTable('writeoffAmount', 'desc')"
                      ><ArrowDown
                    /></el-icon>
                  </div>
                </div>
              </template>
              <template #default="{ row }">
                {{ formatNumber(row.writeoffAmount) }}
              </template>
            </el-table-column>
  
            <!-- 单据费用（可排序） -->
            <el-table-column label="单据费用" width="130" align="center" header-align="center">
              <template #header>
                <div class="header-sortable">
                  <span class="col-title">单据费用</span>
                  <div class="sort-vertical">
                    <el-icon
                      :class="{ active: sortKey === 'feeAmount' && sortOrder === 'asc' }"
                      @click.stop="sortTable('feeAmount', 'asc')"
                      ><ArrowUp
                    /></el-icon>
                    <el-icon
                      :class="{ active: sortKey === 'feeAmount' && sortOrder === 'desc' }"
                      @click.stop="sortTable('feeAmount', 'desc')"
                      ><ArrowDown
                    /></el-icon>
                  </div>
                </div>
              </template>
              <template #default="{ row }">
                {{ formatNumber(row.feeAmount) }}
              </template>
            </el-table-column>
  
            <!-- 关联人员 -->
            <el-table-column
              prop="relatedPerson"
              label="关联人员"
              width="130"
              align="center"
              header-align="center"
            />
  
            <!-- 审核状态（黑白文字） -->
            <el-table-column label="审核状态" width="100" align="center" header-align="center">
              <template #default="{ row }">
                <span>{{ row.auditStatus }}</span>
              </template>
            </el-table-column>
  
            <!-- 入库状态 -->
            <el-table-column label="入库状态" width="120" align="center" header-align="center">
              <template #default="{ row }">
                <span>{{ row.stockStatus }}</span>
              </template>
            </el-table-column>
  
            <!-- 核销状态：已核销 / 部分核销 时带小表格弹出 -->
            <el-table-column label="核销状态" width="120" align="center" header-align="center">
              <template #default="{ row }">
                <div class="status-with-trigger" v-if="row.writeoffStatus">
                  <span>{{ row.writeoffStatus }}</span>
                  <el-popover
                    v-if="row.writeoffStatus === '已核销' || row.writeoffStatus === '部分核销'"
                    placement="bottom"
                    trigger="click"
                    width="520"
                  >
                    <div class="inner-pop-table">
                      <table>
                        <thead>
                          <tr>
                            <th>单据类型</th>
                            <th>单据时间</th>
                            <th>单据编号</th>
                            <th>核销金额</th>
                          </tr>
                        </thead>
                        <tbody>
                          <tr v-for="(d, i) in row.writeoffDetails" :key="i">
                            <td>{{ d.billType }}</td>
                            <td>{{ d.billTime }}</td>
                            <td>{{ d.billNo }}</td>
                            <td class="num">{{ formatNumber(d.amount) }}</td>
                          </tr>
                          <tr v-if="!row.writeoffDetails || row.writeoffDetails.length === 0">
                            <td colspan="4" class="empty">暂无数据</td>
                          </tr>
                        </tbody>
                      </table>
                    </div>
                    <template #reference>
                      <el-button link class="mini-trigger">
                        <el-icon><ArrowDown /></el-icon>
                      </el-button>
                    </template>
                  </el-popover>
                </div>
              </template>
            </el-table-column>
  
            <!-- 费用状态：未结算 时可展开 -->
            <el-table-column label="费用状态" width="120" align="center" header-align="center">
              <template #default="{ row }">
                <div class="status-with-trigger" v-if="row.feeStatus">
                  <span>{{ row.feeStatus }}</span>
                  <el-popover
                    v-if="row.feeStatus === '未结算'"
                    placement="bottom"
                    trigger="click"
                    width="520"
                  >
                    <div class="inner-pop-table">
                      <table>
                        <thead>
                          <tr>
                            <th>支出类别</th>
                            <th>金额</th>
                            <th>结算金额</th>
                            <th>结算状态</th>
                          </tr>
                        </thead>
                        <tbody>
                          <tr v-for="(d, i) in row.feeDetails" :key="i">
                            <td>{{ d.expenseType }}</td>
                            <td class="num">{{ formatNumber(d.amount) }}</td>
                            <td class="num">{{ formatNumber(d.settleAmount) }}</td>
                            <td>{{ d.settleStatus }}</td>
                          </tr>
                          <tr v-if="!row.feeDetails || row.feeDetails.length === 0">
                            <td colspan="4" class="empty">暂无数据</td>
                          </tr>
                        </tbody>
                      </table>
                    </div>
                    <template #reference>
                      <el-button link class="mini-trigger">
                        <el-icon><ArrowDown /></el-icon>
                      </el-button>
                    </template>
                  </el-popover>
                </div>
              </template>
            </el-table-column>
  
            <!-- 发票状态：已开具 时可展开 -->
            <el-table-column label="发票状态" width="120" align="center" header-align="center">
              <template #default="{ row }">
                <div class="status-with-trigger" v-if="row.invoiceStatus">
                  <span>{{ row.invoiceStatus }}</span>
                  <el-popover
                    v-if="row.invoiceStatus === '已开具'"
                    placement="bottom"
                    trigger="click"
                    width="520"
                  >
                    <div class="inner-pop-table">
                      <table>
                        <thead>
                          <tr>
                            <th>开票日期</th>
                            <th>发票号码</th>
                            <th>发票抬头</th>
                            <th>发票金额</th>
                          </tr>
                        </thead>
                        <tbody>
                          <tr v-for="(d, i) in row.invoiceDetails" :key="i">
                            <td>{{ d.invoiceDate }}</td>
                            <td>{{ d.invoiceNo }}</td>
                            <td>{{ d.invoiceTitle }}</td>
                            <td class="num">{{ formatNumber(d.invoiceAmount) }}</td>
                          </tr>
                          <tr v-if="!row.invoiceDetails || row.invoiceDetails.length === 0">
                            <td colspan="4" class="empty">暂无数据</td>
                          </tr>
                        </tbody>
                      </table>
                    </div>
                    <template #reference>
                      <el-button link class="mini-trigger">
                        <el-icon><ArrowDown /></el-icon>
                      </el-button>
                    </template>
                  </el-popover>
                </div>
              </template>
            </el-table-column>
  
            <!-- 核对状态（普通文字） -->
            <el-table-column
              prop="checkStatus"
              label="核对状态"
              width="100"
              align="center"
              header-align="center"
            />
  
            <!-- 到货日期 -->
            <el-table-column
              prop="arrivalDate"
              label="到货日期"
              width="130"
              align="center"
              header-align="center"
            />
  
            <!-- 制单人 -->
            <el-table-column
              prop="maker"
              label="制单人"
              width="100"
              align="center"
              header-align="center"
            />
  
            <!-- 备注信息 -->
            <el-table-column
              prop="remark"
              label="备注信息"
              width="160"
              align="center"
              header-align="center"
              :show-overflow-tooltip="true"
            />
  
            <!-- 操作列 -->
            <el-table-column fixed="right" label="相关操作" width="170" align="center">
              <template #default="scope">
                <div class="op-row">
                  <el-button size="small" class="op-btn op-gray" @click="openDetail(scope.row)">
                    详情
                  </el-button>
                  <el-button size="small" class="op-btn op-gray" @click="onDelete(scope.row)">
                    删除
                  </el-button>
                  <el-dropdown trigger="click">
                    <el-button size="small" class="op-btn op-gray op-more">
                      <el-icon><ArrowDown /></el-icon>
                    </el-button>
                    <template #dropdown>
                      <el-dropdown-menu class="info-dropdown">
                        <el-dropdown-item>单据号：{{ scope.row.billNo }}</el-dropdown-item>
                        <el-dropdown-item>供应商：{{ scope.row.supplier }}</el-dropdown-item>
                        <el-dropdown-item
                          >金额：{{ formatNumber(scope.row.billAmount) }}</el-dropdown-item
                        >
                      </el-dropdown-menu>
                    </template>
                  </el-dropdown>
                </div>
              </template>
            </el-table-column>
          </el-table>
        </div>
  
        <!-- 中：我们的自定义横向拖动条 -->
        <div ref="xScroll" class="x-scroll">
          <div ref="xInner" class="x-scroll-inner"></div>
        </div>
  
        <!-- 底部状态栏 -->
        <div class="status-bar">
          <div class="status-left">
            <el-pagination
              background
              layout="prev, pager, next, sizes, jumper, total"
              :total="tableData.length"
              v-model:current-page="currentPage"
              v-model:page-size="pageSize"
              :page-sizes="[10, 20, 30, 50, 100]"
            />
          </div>
          <div class="status-right">
            <span>总单据金额：{{ totalBillAmount.toLocaleString() }}</span>
            <span class="ml-24">总实际金额：{{ totalRealAmount.toLocaleString() }}</span>
            <span class="ml-24">总单据付款：{{ totalPayment.toLocaleString() }}</span>
            <span class="ml-24">总核销金额：{{ totalWriteoff.toLocaleString() }}</span>
            <span class="ml-24">总单据费用：{{ totalFee.toLocaleString() }}</span>
          </div>
        </div>
      </div>
  
      <!-- 采购单详情弹窗 -->
      <PurchaseOrderDetailDialog
        v-model:visible="detailVisible"
        :record="currentRow"
        @save="handleDetailSave"
      />
    </div>
  </template>
  
  <script setup lang="ts">
  import { ref, reactive, computed, onMounted, onBeforeUnmount, nextTick, type Ref } from 'vue'
  import { ElMessage, ElMessageBox } from 'element-plus'
  import { ArrowUp, ArrowDown } from '@element-plus/icons-vue'
  import PurchaseOrderDetailDialog from './PurchaseOrderDetailDialog.vue'
  
  import GoodSearchForm from '@/components/goodSearchConpoent/GoodSearchForm.vue'
  import OperationButtons from '@/components/operationbuttons/OperationButtons.vue'
  
  /** 表格行结构 */
  interface WriteoffDetail {
    billType: string
    billTime: string
    billNo: string
    amount: number
  }
  
  interface FeeDetail {
    expenseType: string
    amount: number
    settleAmount: number
    settleStatus: string
  }
  
  interface InvoiceDetail {
    invoiceDate: string
    invoiceNo: string
    invoiceTitle: string
    invoiceAmount: number
  }
  
  interface RowData {
    org: string
    supplier: string
    billTime: string
    billNo: string
    billAmount: number
    realAmount: number
    paymentAmount: number
    writeoffAmount: number
    feeAmount: number
    relatedPerson: string
    auditStatus: string
    stockStatus: string
    writeoffStatus: string
    feeStatus: string
    invoiceStatus: string
    checkStatus: string
    arrivalDate: string
    maker: string
    remark: string
    writeoffDetails?: WriteoffDetail[]
    feeDetails?: FeeDetail[]
    invoiceDetails?: InvoiceDetail[]
  }
  
  /* 示例数据：你可以等接接口以后直接替换 */
  const tableData = ref<RowData[]>([
    {
      org: '默认组织',
      supplier: '郑州方之花医药科技有限公司',
      billTime: '2025-10-30',
      billNo: 'CGDD2510302238442',
      billAmount: 720781,
      realAmount: 702335.5,
      paymentAmount: 675731.5,
      writeoffAmount: 675430.5,
      feeAmount: 0,
      relatedPerson: '张三',
      auditStatus: '已审核',
      stockStatus: '已入库',
      writeoffStatus: '已核销',
      feeStatus: '无需结算',
      invoiceStatus: '未开具',
      checkStatus: '已核对',
      arrivalDate: '2025-11-01',
      maker: '管理员',
      remark: '',
      writeoffDetails: [
        {
          billType: '采购退货单',
          billTime: '2025-10-30',
          billNo: 'CGTHD2510302238442',
          amount: 31
        }
      ]
    },
    {
      org: '默认组织',
      supplier: '北京华康医药有限公司',
      billTime: '2025-10-30',
      billNo: 'CGDD251030111001',
      billAmount: 98,
      realAmount: 97,
      paymentAmount: 97,
      writeoffAmount: 0,
      feeAmount: 0,
      relatedPerson: '李四',
      auditStatus: '已审核',
      stockStatus: '部分入库',
      writeoffStatus: '部分核销',
      feeStatus: '无需结算',
      invoiceStatus: '未开具',
      checkStatus: '未核对',
      arrivalDate: '2025-11-05',
      maker: '管理员',
      remark: '',
      writeoffDetails: [
        { billType: '采购付款单', billTime: '2025-10-29', billNo: 'FK2510290001', amount: 50 },
        { billType: '采购付款单', billTime: '2025-10-30', billNo: 'FK2510300006', amount: 30 }
      ]
    },
    {
      org: '默认组织',
      supplier: '上海康宁医疗器械公司',
      billTime: '2025-10-29',
      billNo: 'CGDD251029888000',
      billAmount: 3000,
      realAmount: 3000,
      paymentAmount: 2500,
      writeoffAmount: 0,
      feeAmount: 200,
      relatedPerson: '王五',
      auditStatus: '未审核',
      stockStatus: '未入库',
      writeoffStatus: '未核销',
      feeStatus: '未结算',
      invoiceStatus: '已开具',
      checkStatus: '未核对',
      arrivalDate: '',
      maker: '管理员',
      remark: '演示',
      feeDetails: [{ expenseType: '物流费', amount: 200, settleAmount: 0, settleStatus: '未结算' }],
      invoiceDetails: [
        {
          invoiceDate: '2025-10-29',
          invoiceNo: 'FP20251029001',
          invoiceTitle: '湖北点可云科技有限公司',
          invoiceAmount: 3000
        }
      ]
    }
  ])
  
  // 给 OperationButtons 用的列描述（不是表格必须按这个渲染）
  const columns = [
    { prop: 'org', label: '所属组织', width: 120 },
    { prop: 'supplier', label: '供应商', width: 120 },
    { prop: 'billTime', label: 