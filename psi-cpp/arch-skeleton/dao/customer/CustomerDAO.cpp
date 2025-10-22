#include"CustomerDAO.h"

CustomerDO CustomerDAO::selectByCode(const string& customerCode)
{
	return CustomerDO();
}

int CustomerDAO::insert(const CustomerDO& data_)
{
	string sql = "INSERT INTO is_customer(name, number, frame, user, "
		"category, grade, bank, account, tax, data, contacts ,py"
		") VALUES(?,?,?,?,?,?,?,?,?,?,?,?)";

	//根据number防止重复插入--》未完成

	//怎么添加拼音数据———》未完成

	SqlSession sqlSession;

#define GET_STR(a) string a = data_.get##a##Ptr() ? data_.get##a() : ""

	int frame_val = data_.getframePtr() ? data_.getframe() : 0;
	int user_val = data_.getuserPtr() ? data_.getuser() : 0;
	
	GET_STR(name);
	GET_STR(number);
	GET_STR(category);
	GET_STR(grade);
	GET_STR(bank);
	GET_STR(account);
	GET_STR(tax);
	GET_STR(data);
	GET_STR(contacts);
#undef GET_STR
	// 执行插入操作
	return sqlSession.executeInsert(sql, "%s%s%i%i%s%s%s%s%s%s%s%s", 
		name.c_str(), number.c_str(), frame_val, user_val, 
		category.c_str(), grade.c_str(), bank.c_str(), account.c_str(), 
		tax.c_str(), data.c_str(), contacts.c_str(),"");


}

int CustomerDAO::update(const CustomerDO& data)
{
	return 0;
}


int CustomerDAO::deleteContactByCode(const string& customerCode)
{
	return 0;
}
