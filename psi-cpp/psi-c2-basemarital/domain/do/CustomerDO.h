#ifndef _CUSTOMERDO_H
#define _CUSTOMERDO_H

#include"Doinclude.h"
/**
 * 客户数据对象
 */
class CustomerDO : public BaseDO
{
public:
	//自增id
	MYSQL_SYNTHESIZE(string, id, id);
	// 客户编号
	MYSQL_SYNTHESIZE(string, number, number);
	// 客户名称
	MYSQL_SYNTHESIZE(string, name, name);
	// 所属组织
	MYSQL_SYNTHESIZE(string, frame, frame);
	// 所属用户群
	MYSQL_SYNTHESIZE(string, user, user);
	// 客户类别
	MYSQL_SYNTHESIZE(string, category, category);
	// 客户等级
	MYSQL_SYNTHESIZE(string, grade, grade);
	// 开户银行
	MYSQL_SYNTHESIZE(string, bank, bank);
	// 银行账号
	MYSQL_SYNTHESIZE(string, account, account);
	// 纳税号码
	MYSQL_SYNTHESIZE(string, tax, tax);
	// 备注信息
	MYSQL_SYNTHESIZE(string, data_, data_);
	// 联系资料
	MYSQL_SYNTHESIZE(string, contacts, contacts);
	//拼音简写
	MYSQL_SYNTHESIZE(string, py, py);
	// 账户余额
	MYSQL_SYNTHESIZE(double, balance, balance);
	// 扩展信息
	MYSQL_SYNTHESIZE(string, more, more);


public:
	CustomerDO() :BaseDO("Customer") {
		MYSQL_ADD_FIELD_NULLABLE("id", "s", id, false);
		MYSQL_ADD_FIELD_PK("number", "s", number);
		MYSQL_ADD_FIELD_NULLABLE("name", "s", name, false);
		MYSQL_ADD_FIELD_NULLABLE("frame", "s", frame, false);
		MYSQL_ADD_FIELD_NULLABLE("user", "s", user, false);
		MYSQL_ADD_FIELD_NULLABLE("category", "s", category, false);
		MYSQL_ADD_FIELD_NULLABLE("grade", "s", grade, false);
		MYSQL_ADD_FIELD("bank", "s", bank);
		MYSQL_ADD_FIELD("account", "s", account);
		MYSQL_ADD_FIELD("tax", "s", tax);
		MYSQL_ADD_FIELD("data", "s", data_);
		MYSQL_ADD_FIELD("contacts", "s", contacts);
		MYSQL_ADD_FIELD_NULLABLE("py", "s", py, false);
		MYSQL_ADD_FIELD("balance", "d", balance);
		MYSQL_ADD_FIELD("more", "s", more);
	}
};

typedef std::shared_ptr<CustomerDO> CustomerDOPtr;



#endif // !_CUSTOMERDO_H
