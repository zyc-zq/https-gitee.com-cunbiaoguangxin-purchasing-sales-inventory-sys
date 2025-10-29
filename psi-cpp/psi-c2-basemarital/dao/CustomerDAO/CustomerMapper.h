#ifndef _CUSTOMER_MAPPER_
#define _CUSTOMER_MAPPER_

#include "Mapper.h"
#include "../../domain/do/CustomerDO.h"

/**
 * 商品表字段匹配映射
 */
class CustomerMapper : public Mapper<CustomerDO>
{
public:
	CustomerDO mapper(ResultSet* resultSet) const override
	{
		CustomerDO data;

		data.setName(resultSet->getString("name"));
		data.setNumber(resultSet->getString("number"));
		data.setCategory(resultSet->getString("category"));
		data.setGrade(resultSet->getString("grade"));
		data.setBalance(resultSet->getDouble("balance"));
		//--------------客户积分--------------------//
		data.setFrame(resultSet->getString("frame"));
		data.setUser(resultSet->getString("user"));
		data.setData_(resultSet->getString("data"));

		return data;
	}
};

/**
 * 商品表字段匹配映射-创建智能指针对象
 */
class PtrCustomerMapper : public Mapper<PtrCustomerDO>
{
public:
	PtrCustomerDO mapper(ResultSet* resultSet) const override
	{
		auto data = std::make_shared<CustomerDO>();

		data->setName(resultSet->getString("name"));
		data->setNumber(resultSet->getString("number"));
		data->setCategory(resultSet->getString("category"));
		data->setGrade(resultSet->getString("grade"));
		data->setBalance(resultSet->getDouble("balance"));
		//---------------客户积分--------------------//
		data->setFrame(resultSet->getString("frame"));
		data->setUser(resultSet->getString("user"));
		data->setData_(resultSet->getString("data"));

		return data;
	}
};

#endif // !_CUSTOMER_MAPPER_