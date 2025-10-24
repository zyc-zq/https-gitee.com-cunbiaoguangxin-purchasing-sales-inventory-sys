#pragma once
#ifndef _CUSTOMER_DO_
#define _CUSTOMER_DO_
#include "../DoInclude.h"

/**
 * 客户信息数据对象
 */
class CustomerDO : public BaseDO
{
	// ID
	MYSQL_SYNTHESIZE(string, id, Id);
	// 客户名称
	MYSQL_SYNTHESIZE(string, name, Name);
	// 拼音信息
	MYSQL_SYNTHESIZE(string, py, Py);
	// 客户编号
	MYSQL_SYNTHESIZE(string, number, Number);
	// 所属组织
	MYSQL_SYNTHESIZE(string, frame, Frame);
	// 所属用户
	MYSQL_SYNTHESIZE(string, user, User);
	// 客户类别
	MYSQL_SYNTHESIZE(string, category, Category);
	// 客户等级
	MYSQL_SYNTHESIZE(string, grade, Grade);
	// 开户银行
	MYSQL_SYNTHESIZE(string, bank, Bank);
	// 银行账号
	MYSQL_SYNTHESIZE(string, account, Account);
	// 纳税号码
	MYSQL_SYNTHESIZE(string, tax, Tax);
	// 备注信息
	MYSQL_SYNTHESIZE(string, data, Data);
	// 联系资料
	MYSQL_SYNTHESIZE(string, contacts, Contacts);
	// 应收款余额
	MYSQL_SYNTHESIZE(double, balance, Balance);
	// 扩展信息
	MYSQL_SYNTHESIZE(string, more, More);
public:
	CustomerDO() : BaseDO("customer")
	{
		MYSQL_ADD_FIELD_PK("id", "s", id);
		MYSQL_ADD_FIELD("name", "s", name);
		MYSQL_ADD_FIELD("py", "s", py);
		MYSQL_ADD_FIELD("number", "s", number);
		MYSQL_ADD_FIELD("frame", "s", frame);
		MYSQL_ADD_FIELD("user", "s", user);
		MYSQL_ADD_FIELD("category", "s", category);
		MYSQL_ADD_FIELD("grade", "s", grade);
		MYSQL_ADD_FIELD("bank", "s", bank);
		MYSQL_ADD_FIELD("account", "s", account);
		MYSQL_ADD_FIELD("tax", "s", tax);
		MYSQL_ADD_FIELD("data", "s", data);
		MYSQL_ADD_FIELD("contacts", "s", contacts);
		MYSQL_ADD_FIELD("balance", "d", balance);
		MYSQL_ADD_FIELD("more", "s", more);
	}
};

// 为CustomerDO对象指针设定一个别名，使用
typedef std::shared_ptr<CustomerDO> PtrCustomerDO;
#endif // !_CUSTOMER_DO_