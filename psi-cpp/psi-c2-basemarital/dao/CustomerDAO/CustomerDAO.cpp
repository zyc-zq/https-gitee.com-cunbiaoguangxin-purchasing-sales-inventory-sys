#include"CustomerDAO.h"

CustomerDO CustomerDAO::selectByCode(const string& customerCode)
{
	string sql = "SELECT id,name, py,number, frame, user, category, grade, bank, "
		"account, tax, data, contacts,balance,more "
		"FROM customer WHERE `id` = ?";
	
	SqlSession sqlSession;

	return sqlSession.executeQueryOne<CustomerDO>(sql, CustomerMapper(), "%s", customerCode);
	
	

}

int CustomerDAO::insert(const CustomerDO& Data)
{
	string sql = "INSERT INTO customer(name, number, frame, user, "
		"category, grade, bank, account, tax, data, contacts ,py,more,id,balance"
		") VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	//根据number防止重复插入--》未完成

	//怎么添加拼音数据———》未完成

	SqlSession sqlSession;

#define GET_STR(a) string a = Data.get##a##Ptr() ? Data.get##a() : ""

	GET_STR(id);
	GET_STR(frame);
	GET_STR(user);
	GET_STR(py);
	GET_STR(more);
	GET_STR(name);
	GET_STR(number);
	GET_STR(category);
	GET_STR(grade);
	GET_STR(bank);
	GET_STR(account);
	GET_STR(tax);
	GET_STR(data_);
	GET_STR(contacts);

	auto balance =std::to_string( Data.getbalancePtr() ? Data.getbalance() : 0.0);
#undef GET_STR
	// 执行插入操作
	return sqlSession.executeUpdate(sql, "%s%s%s%s%s%s%s%s%s%s%s%s%s%s%s", 
		name, number, frame, user, 
		category, grade, bank, account, 
		tax, data_, contacts,py,more,id,balance);


}

int CustomerDAO::update(const CustomerDO& Data)
{
	return 0;
}


int CustomerDAO::deleteContactByCode(const string& customerCode)
{
	return 0;
}

bool CustomerDAO::isExist(const string& customerCode)
{
	assert(false, "Not Implemented yet");
	return false;
}
