#pragma once
#ifndef _DINGDANDO_H_
#define _DINGDANDO_H_

#include "./DoInclude.h"
#include "./FileDO.h"

class DingdanDO : public BaseDO {
	// 订单ID
	MYSQL_SYNTHESIZE(string, id, Id);
	// 关联单据
	MYSQL_SYNTHESIZE(string, source, Source);
	// 所属组织
	MYSQL_SYNTHESIZE(string, frame, Frame);
	// 供应商
	MYSQL_SYNTHESIZE(string, supplier, Supplier);
	// 单据时间
	MYSQL_SYNTHESIZE(string, time, Time);
	// 单据编号
	MYSQL_SYNTHESIZE(string, number, Number);
	// 单据金额
	MYSQL_SYNTHESIZE(double, total, Total);
	// 实际金额
	MYSQL_SYNTHESIZE(double, actual, Actual);
	// 关联人员
	MYSQL_SYNTHESIZE(string, people, People);
	// 到货时间
	MYSQL_SYNTHESIZE(string, arrival, Arrival);
	// 物流信息
	MYSQL_SYNTHESIZE(string, logistics, Logistics);
	// 单据附件
	MYSQL_SYNTHESIZE(string, file, File);
	// 备注信息
	MYSQL_SYNTHESIZE(string, data, Data);
	// 扩展信息
	MYSQL_SYNTHESIZE(string, more, More);
	// 审核状态
	MYSQL_SYNTHESIZE(int, examine, Examine);
	// 入库状态
	MYSQL_SYNTHESIZE(int, state, State);
	// 制单人
	MYSQL_SYNTHESIZE(string, user, User);

	// 关联一个文件实体，存储单据附件信息
	CC_SYNTHESIZE(PtrFileDO, fileUrl, FileUrl);
public:
	DingdanDO() : BaseDO("bor") {
		MYSQL_ADD_FIELD_PK("id", "s", id);
		MYSQL_ADD_FIELD("source", "s", source);
		MYSQL_ADD_FIELD("frame", "s", frame);
		MYSQL_ADD_FIELD("supplier", "s", supplier);
		MYSQL_ADD_FIELD("time", "s", time);
		MYSQL_ADD_FIELD("number", "s", number);
		MYSQL_ADD_FIELD("total", "s", total);
		MYSQL_ADD_FIELD("actual", "s", actual);
		MYSQL_ADD_FIELD("people", "s", people);
		MYSQL_ADD_FIELD("arrival", "s", arrival);
		MYSQL_ADD_FIELD("logistics", "s", logistics);
		MYSQL_ADD_FIELD("file", "s", file);
		MYSQL_ADD_FIELD("data", "s", this->data);
		MYSQL_ADD_FIELD("more", "s", more);
		MYSQL_ADD_FIELD("examine", "i", examine);
		MYSQL_ADD_FIELD("state", "i", state);
		MYSQL_ADD_FIELD("user", "s", user);
	}
	
};

// 定义一个订单实体的智能指针
typedef std::shared_ptr<DingdanDO> PtrDingdanDO;

#endif // !_DINGDANDO_H_
