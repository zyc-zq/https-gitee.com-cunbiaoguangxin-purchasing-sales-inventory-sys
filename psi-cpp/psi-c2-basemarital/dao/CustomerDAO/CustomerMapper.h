#ifndef _CUSTOMER_MAPPER_
#define _CUSTOMER_MAPPER_

#include "Mapper.h"
#include "../../domain/do/CustomerDO.h"

/**
 * 示例表字段匹配映射
 */
class CustomerMapper : public Mapper<CustomerDO>
{
public:
	CustomerDO mapper(ResultSet* result) const override
	{
		CustomerDO customer;
		customer.setid(result->getString("id"));
		customer.setname(result->getString("name"));
		customer.setpy(result->getString("py"));
		customer.setnumber(result->getString("number"));
		customer.setframe(result->getString("frame"));
		customer.setuser(result->getString("user"));
		customer.setcategory(result->getString("category"));
		customer.setgrade(result->getString("grade"));
		customer.setbank(result->getString("bank"));
		customer.setaccount(result->getString("account"));
		customer.settax(result->getString("tax"));
		customer.setdata_(result->getString("data"));
		customer.setcontacts(result->getString("contacts"));
		customer.setbalance(result->getDouble("balance"));
		customer.setmore(result->getString("more"));
		return customer;
	}
};

/**
 * 示例表字段匹配映射-创建智能指针对象
 */
class PtrCustomerMapper : public Mapper<CustomerDOPtr>
{
public:
	CustomerDOPtr mapper(ResultSet* result) const override
	{

		auto customer = std::make_shared<CustomerDO>();
		customer->setid(result->getString("id"));
		customer->setname(result->getString("name"));
		customer->setpy(result->getString("py"));
		customer->setnumber(result->getString("number"));
		customer->setframe(result->getString("frame"));
		customer->setuser(result->getString("user"));
		customer->setcategory(result->getString("category"));
		customer->setgrade(result->getString("grade"));
		customer->setbank(result->getString("bank"));
		customer->setaccount(result->getString("account"));
		customer->settax(result->getString("tax"));
		customer->setdata_(result->getString("data"));
		customer->setcontacts(result->getString("contacts"));
		customer->setbalance(result->getDouble("balance"));
		customer->setmore(result->getString("more"));
		
		
		return customer;
	}
};

#endif // !_SAMPLE_MAPPER_