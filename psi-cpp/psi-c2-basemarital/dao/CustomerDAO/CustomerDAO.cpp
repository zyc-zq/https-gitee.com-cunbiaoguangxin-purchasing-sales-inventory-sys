#include"CustomerDAO.h"

CustomerDO CustomerDAO::selectByCode(const string& customerCode)
{
	return CustomerDO();
}

int CustomerDAO::insert(const CustomerDO& Data)
{
	string sql = "INSERT INTO is_customer(name, number, frame, user, "
		"category, grade, bank, account, tax, data, contacts ,py,more"
		") VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)";

	//根据number防止重复插入--》未完成

	//怎么添加拼音数据———》未完成

	SqlSession sqlSession;

#define GET_STR(a) string a = Data.get##a##Ptr() ? Data.get##a() : ""

	string frame_val = Data.getframePtr() ? Data.getframe() : "0";
	string user_val = Data.getuserPtr() ? Data.getuser() : "0";


	
	GET_STR(name);
	GET_STR(number);
	GET_STR(category);
	GET_STR(grade);
	GET_STR(bank);
	GET_STR(account);
	GET_STR(tax);
	GET_STR(data_);
	GET_STR(contacts);
#undef GET_STR
	// 执行插入操作
	return sqlSession.executeInsert(sql, "%s%s%s%s%s%s%s%s%s%s%s%s%s", 
		name, number, frame_val, user_val, 
		category, grade, bank, account, 
		tax, data_, contacts,std::string(),std::string());


}

int CustomerDAO::modifyCustomer(const CustomerDO& Data)
{
	if (Data.getid().empty())
	{
		return 0;
	}
	string sql = "UPDATE customer SET ";
	SqlParams params;

	list<string> setData;
    if (!Data.getname().empty()) {
        setData.push_back("name = ?");
        SQLPARAMS_PUSH(params, "s", std::string, Data.getname());
    }

    if (!Data.getnumber().empty()) {
        setData.push_back("number = ?");
        SQLPARAMS_PUSH(params, "s", std::string, Data.getnumber());
    }

    if (!Data.getframe().empty()) {
        setData.push_back("frame = ?");
        SQLPARAMS_PUSH(params, "s", std::string, Data.getframe());
    }

    if (!Data.getuser().empty()) {
        setData.push_back("user = ?");
        SQLPARAMS_PUSH(params, "s", std::string, Data.getuser());
    }

    if (!Data.getcategory().empty()) {
        setData.push_back("category = ?");
        SQLPARAMS_PUSH(params, "s", std::string, Data.getcategory());
    }

    if (!Data.getgrade().empty()) {
        setData.push_back("grade = ?");
        SQLPARAMS_PUSH(params, "s", std::string, Data.getgrade());
    }

    if (!Data.getbank().empty()) {
        setData.push_back("bank = ?");
        SQLPARAMS_PUSH(params, "s", std::string, Data.getbank());
    }

    if (!Data.getaccount().empty()) {
        setData.push_back("account = ?");
        SQLPARAMS_PUSH(params, "s", std::string, Data.getaccount());
    }

    if (!Data.gettax().empty()) {
        setData.push_back("tax = ?");
        SQLPARAMS_PUSH(params, "s", std::string, Data.gettax());
    }

    if (!Data.getdata_().empty()) {
        setData.push_back("data = ?");
        SQLPARAMS_PUSH(params, "s", std::string, Data.getdata_());
    }

    if (!Data.getcontacts().empty()) {
        setData.push_back("contacts = ?");
        SQLPARAMS_PUSH(params, "s", std::string, Data.getcontacts());
    }
    int i = 0;
    for (const auto& d: setData) {
        sql += d;
        if (i < setData.size() - 1) {
            sql += ", ";
        }
        i++;
    }
    return sqlSession->executeUpdate(sql, params);
}


int CustomerDAO::deleteCustomer(const list<string>& ids)
{
	string base_sql = "DELETE FROM customer WHERE id = ?";
	for (const auto& id : ids)
	{
		SqlParams params;
		SQLPARAMS_PUSH(params, "s", string, id);
		sqlSession->executeUpdate(base_sql, params);
	}
	return 0;
}
