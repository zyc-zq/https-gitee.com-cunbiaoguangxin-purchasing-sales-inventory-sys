#include"CustomerDAO.h"
#include "CustomerMapper.h"

inline std::string CustomerDAO::queryConditionBuilder(const CustomerQuery::Wrapper& query, SqlParams& params)
{
	stringstream sqlCondition;
	sqlCondition << " WHERE 1=1";
	if (query->name) {

		sqlCondition << " AND name=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->name.getValue(""));
	}
	if (query->number) {

		sqlCondition << " AND number=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->number.getValue(""));
	}
	if (query->category) {

		sqlCondition << " AND category=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->category.getValue(""));
	}
	if (query->grade) {

		sqlCondition << " AND grade=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->grade.getValue(""));
	}
	if (query->contact_person) {

		sqlCondition << " AND contact_person=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->contact_person.getValue(""));
	}
	if (query->telephone) {

		sqlCondition << " AND telephone=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->telephone.getValue(""));
	}
	if (query->username) {

		sqlCondition << " AND username=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->username.getValue(""));
	}
	if (query->memo) {

		sqlCondition << " AND memo=?";
		SQLPARAMS_PUSH(params, "s", std::string, query->memo.getValue(""));
	}

	return sqlCondition.str();
}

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

	string frame_val = Data.getFramePtr() ? Data.getFrame() : 0;
	string user_val = Data.getUserPtr() ? Data.getUser() : 0;


	
	GET_STR(Name);
	GET_STR(Number);
	GET_STR(Category);
	GET_STR(Grade);
	GET_STR(Bank);
	GET_STR(Account);
	GET_STR(Tax);
	GET_STR(Data_);
	GET_STR(Contacts);
#undef GET_STR
	// 执行插入操作
	return sqlSession.executeInsert(sql, "%s%s%s%s%s%s%s%s%s%s%s%s%s", 
		Name, Number, frame_val, user_val, 
		Category, Grade, Bank, Account, 
		Tax, Data_, Contacts,std::string(),std::string());


}

int CustomerDAO::update(const CustomerDO& Data)
{

	stringstream sql;
	sql << "UPDATE id_customer SET name = ?, number = ?, frame = ?, "
		<< "user = ?, category = ?, bank = ?, grade = ?, account = ? "
		<< "tax = ?, data = ?, contacts = ? WHERE id = ?";


	SqlSession sqlSession;
#define GET_STR(a) string a = Data.get##a##Ptr() ? Data.get##a() : ""

	string frame_val = Data.getFramePtr() ? Data.getFrame() : 0;
	string user_val = Data.getUserPtr() ? Data.getUser() : 0;
	string id_val = Data.getIdPtr() ? Data.getId() : 0;


	GET_STR(Name);
	GET_STR(Number);
	GET_STR(Category);
	GET_STR(Grade);
	GET_STR(Bank);
	GET_STR(Account);
	GET_STR(Tax);
	GET_STR(Data_);
	GET_STR(Contacts);
#undef GET_STR

	// 执行插入操作
	//return sqlSession.executeUpdate(sql, "%s%s%s%s%s%s%s%s%s%s%s%s", name, number, frame_val, user_val, category, bank, grade, account, tax, data, contacts, id_val);
	return 0;
}


int CustomerDAO::deleteContactByCode(const string& customerCode)
{
	return 0;
}

uint64_t CustomerDAO::count(const CustomerQuery::Wrapper& query)
{
	SqlParams params;
	string sql = "SELECT COUNT(*) FROM is_customer ";
	// 构建查询条件
	sql += queryConditionBuilder(query, params);
	// 执行查询
	return sqlSession->executeQueryNumerical(sql, params);
}

std::list<CustomerDO> CustomerDAO::selectWithPage(const CustomerQuery::Wrapper& query)
{
	SqlParams params;
	string sql = "SELECT name,number,category,grade,balance,frame,user,data FROM is_customer ";  //属性 "客户积分" 没找到对应//
	// 构建查询条件
	sql += queryConditionBuilder(query, params);
	// 构建排序语句
	// sql += " ORDER BY IFNULL(`update_time`, `create_time`) DESC, `id` DESC ";
	// 构建分页条件
	sql += " LIMIT " + std::to_string(((query->pageIndex - 1) * query->pageSize)) + "," + std::to_string(query->pageSize);

	// 执行查询
	return sqlSession->executeQuery<CustomerDO>(sql, CustomerMapper(), params);
}
