#pragma once
#ifndef _PROCUREMENT_ORDER_TRACKING_DO_H_
#define _PROCUREMENT_ORDER_TRACKING_DO_H_

#include "../DoInclude.h"

/**
 * 采购订单跟踪数据对象
 * 映射数据库视图procurement_order_tracking_view，用于跟踪采购订单执行状态
 * 采用按需映射设计，只包含DTO展示所需的核心字段，优化查询性能
 * 数据来源：bor表（订单主表） + bor_info表（订单详情） + goods表 + supplier表 + warehouse表
 */
class ProcurementOrderTrackingDO :public BaseDO
{
private:
	// ==================== 订单基础信息字段 ====================
	// 来自bor表，标识采购订单的基本属性和状态
	MYSQL_SYNTHESIZE(string, frame, Frame);                    // 所属组织（组织架构ID）
	MYSQL_SYNTHESIZE(string, supplierName, SupplierName);      // 供应商名称（关联查询得出）
	MYSQL_SYNTHESIZE(datetime, time, Time);                    // 单据时间（下单日期时间）
	MYSQL_SYNTHESIZE(string, number, Number);                  // 单据编号（采购订单号）
	MYSQL_SYNTHESIZE(datetime, arrival, Arrival);              // 到货日期（预计到货时间）
	MYSQL_SYNTHESIZE(string, data, Data);                      // 备注信息（订单备注）

	// ==================== 商品信息字段 ====================
	// 来自bor_info表和goods表，描述采购商品的详细信息
	MYSQL_SYNTHESIZE(string, goodsName, GoodsName);            // 商品名称（关联查询得出）
	MYSQL_SYNTHESIZE(string, attr, Attr);                      // 辅助属性（如颜色、尺寸等）
	MYSQL_SYNTHESIZE(string, warehouseName, WarehouseName);    // 仓库名称（目标入库仓库）
	MYSQL_SYNTHESIZE(string, unit, Unit);                      // 计量单位

	// ==================== 金额和数量信息字段 ====================
	// 来自bor_info表，用于成本计算和库存管理
	MYSQL_SYNTHESIZE(double, price, Price);                    // 单价（采购单价）
	MYSQL_SYNTHESIZE(double, nums, Nums);                      // 数量（订购数量）
	MYSQL_SYNTHESIZE(double, total, Total);                    // 金额（订单金额 = 单价 × 数量）

	// ==================== 计算字段 ====================
	// 通过SQL计算得出的跟踪统计信息
	MYSQL_SYNTHESIZE(double, unreceivedNums, UnreceivedNums);  // 未入库数量（待收货数量）
	MYSQL_SYNTHESIZE(double, unreceivedAmount, UnreceivedAmount); // 未入库金额（待收货金额）

	// ==================== 状态信息字段 ====================
	// 状态描述字段，用于前端展示和筛选
	MYSQL_SYNTHESIZE(string, state, State);                    // 入库状态（如：未入库、部分入库、全部入库）

public:
	/**
	 * 构造函数，初始化数据库字段映射
	 * 映射到procurement_order_tracking_view视图，该视图包含订单跟踪所需的关联数据
	 */
	ProcurementOrderTrackingDO() : BaseDO("procurement_order_tracking_view")
	{
		// ==================== 订单基础信息字段映射 ====================
		// 对应视图中的订单主表信息
		MYSQL_ADD_FIELD("frame", "s", frame);                              // 所属组织（字符串类型）
		MYSQL_ADD_FIELD_NULLABLE("supplier_name", "s", supplierName, true); // 供应商名称（可空字段）
		MYSQL_ADD_FIELD("time", "dt", time);                                // 单据时间（日期时间类型）
		MYSQL_ADD_FIELD("number", "s", number);                              // 单据编号（字符串类型）
		MYSQL_ADD_FIELD_NULLABLE("arrival", "dt", arrival, true);           // 到货日期（可空日期时间）
		MYSQL_ADD_FIELD_NULLABLE("data", "s", data, true);                  // 备注信息（可空字段）

		// ==================== 商品信息字段映射 ====================
		// 对应视图中的商品关联信息
		MYSQL_ADD_FIELD_NULLABLE("goods_name", "s", goodsName, true);       // 商品名称（可空字段）
		MYSQL_ADD_FIELD_NULLABLE("attr", "s", attr, true);                  // 辅助属性（可空字段）
		MYSQL_ADD_FIELD_NULLABLE("warehouse_name", "s", warehouseName, true); // 仓库名称（可空字段）
		MYSQL_ADD_FIELD("unit", "s", unit);                                  // 计量单位（字符串类型）

		// ==================== 金额和数量字段映射 ====================
		// 对应视图中的金额数量信息
		MYSQL_ADD_FIELD("price", "d", price);                                // 单价（双精度浮点数）
		MYSQL_ADD_FIELD("nums", "d", nums);                                  // 数量（双精度浮点数）
		MYSQL_ADD_FIELD("total", "d", total);                                // 金额（双精度浮点数）

		// ==================== 计算字段映射 ====================
		// 对应视图中的计算统计字段
		MYSQL_ADD_FIELD("unreceived_nums", "d", unreceivedNums);            // 未入库数量（双精度浮点数）
		MYSQL_ADD_FIELD("unreceived_amount", "d", unreceivedAmount);        // 未入库金额（双精度浮点数）

		// ==================== 状态字段映射 ====================
		// 对应视图中的状态描述信息
		MYSQL_ADD_FIELD("state", "s", state);                                // 入库状态（字符串类型）
	}
};

// 定义智能指针类型
typedef std::shared_ptr<ProcurementOrderTrackingDO> PtrProcurementOrderTrackingDO;

/**
 * 采购订单跟踪视图对象
 * 继承自ProcurementOrderTrackingDO，添加高级统计和分析功能
 * 用于更复杂的订单跟踪分析，如完成率统计、时间分析等
 */
class ProcurementOrderTrackingViewDO : public ProcurementOrderTrackingDO {
private:
	// ==================== 扩展计算字段 ====================
	// 通过SQL复杂计算得出，用于高级统计和分析
	MYSQL_SYNTHESIZE(double, receivedRate, ReceivedRate);        // 入库完成率（已入库数量/订购数量）
	MYSQL_SYNTHESIZE(string, completionStatus, CompletionStatus); // 完成状态描述（如：未开始、进行中、已完成等）
	MYSQL_SYNTHESIZE(datetime, startArrival, StartArrival);      // 到货开始时间（实际到货时间范围）
	MYSQL_SYNTHESIZE(datetime, endArrival, EndArrival);          // 到货结束时间（实际到货时间范围）

public:
	/**
	 * 构造函数，初始化扩展字段映射
	 * 继承基础字段映射，添加高级统计分析所需的计算字段
	 */
	ProcurementOrderTrackingViewDO() : ProcurementOrderTrackingDO()
	{
		// ==================== 扩展字段映射 ====================
		// 这些字段通常通过SQL窗口函数、CASE语句或复杂计算得出
		MYSQL_ADD_FIELD("received_rate", "d", receivedRate);                      // 入库完成率（双精度浮点数）
		MYSQL_ADD_FIELD("completion_status", "s", completionStatus);              // 完成状态描述（字符串类型）
		MYSQL_ADD_FIELD_NULLABLE("start_arrival", "dt", startArrival, true);       // 到货开始时间（可空日期时间）
		MYSQL_ADD_FIELD_NULLABLE("end_arrival", "dt", endArrival, true);           // 到货结束时间（可空日期时间）
	}
};

// 定义智能指针类型
typedef std::shared_ptr<ProcurementOrderTrackingViewDO> PtrProcurementOrderTrackingViewDO;

#endif // !_PROCUREMENT_ORDER_TRACKING_DO_H_