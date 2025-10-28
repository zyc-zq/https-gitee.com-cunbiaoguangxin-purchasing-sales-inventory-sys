#ifndef _CUSTOMERDAO_H
#define _CUSTOMERDAO_H



#include"CustomerMapper.h"
#include "domain/do/CustomerDO.h"
#include <list>
#include"BaseDAO.h"
/**
 * 客户数据访问接口
 */
class CustomerDAO : public BaseDAO
{
public:
	/**
	 * 通过客户编号查询客户
	 * @param customerCode 客户编号
	 * @return 客户数据对象
	 */
	CustomerDO selectByCode(const string& customerCode);

	/**
	 * 插入客户数据
	 * @param data 客户数据
	 * @return 影响行数
	 */
	int insert(const CustomerDO& data);

	/**
	 * 更新客户数据
	 * @param data 客户数据
	 * @return 影响行数
	 */
	int modifyCustomer(const CustomerDO& data);

	/**
	 * 删除客户（支持批量）
	 * @param ids 客户id
	 * @return 影响行数
	 */
	int deleteCustomer(const list<string>& ids);
};



#endif // !_CUSTOMERDAO_H
