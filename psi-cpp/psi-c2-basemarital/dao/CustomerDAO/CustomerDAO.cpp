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

	string frame_val = std::to_string(Data.getframePtr() ? Data.getframe() : 0);
	string user_val = std::to_string(Data.getuserPtr() ? Data.getuser() : 0);


	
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

int CustomerDAO::update(const CustomerDO& Data)
{

	stringstream sql;
	sql << "UPDATE id_customer SET name = ?, number = ?, frame = ?, "
		<< "user = ?, category = ?, bank = ?, grade = ?, account = ? "
		<< "tax = ?, data = ?, contacts = ? WHERE id = ?";


	SqlSession sqlSession;
#define GET_STR(a) string a = Data.get##a##Ptr() ? Data.get##a() : ""

	string frame_val = std::to_string(Data.getframePtr() ? Data.getframe() : 0);
	string user_val = std::to_string(Data.getuserPtr() ? Data.getuser() : 0);
	string id_val = std::to_string(Data.getidPtr() ? Data.getid() : 0);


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
	//return sqlSession.executeUpdate(sql, "%s%s%s%s%s%s%s%s%s%s%s%s", name, number, frame_val, user_val, category, bank, grade, account, tax, data, contacts, id_val);
	return 0;
}


int CustomerDAO::deleteContactByCode(const string& customerCode)
{
	return 0;
}
