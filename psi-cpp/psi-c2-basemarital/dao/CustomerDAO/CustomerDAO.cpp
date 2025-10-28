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

	GET_STR(Id);
	GET_STR(Frame);
	GET_STR(User);
	GET_STR(Py);
	GET_STR(More);
	GET_STR(Name);
	GET_STR(Number);
	GET_STR(Category);
	GET_STR(Grade);
	GET_STR(Bank);
	GET_STR(Account);
	GET_STR(Tax);
	GET_STR(Data_);
	GET_STR(Contacts);

	auto balance =std::to_string( Data.getBalancePtr() ? Data.getBalance() : 0.0);
#undef GET_STR
	// 执行插入操作
	return sqlSession.executeUpdate(sql, "%s%s%s%s%s%s%s%s%s%s%s%s%s%s%s", 
		Name, Number, Frame, User, 
		Category, Grade, Bank, Account, 
		Tax, Data_, Contacts,Py,More,Id,balance);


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
