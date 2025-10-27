
#ifndef _CUSTOMERSERVICE_H
#define _CUSTOMERSERVICE_H


#include "domain/dto/CustomerDTO/CustomerDTO.h"
#include "oatpp/web/mime/multipart/Part.hpp"
#include"domain/do/CustomerDO.h"
#include <memory>
#include"dao/CustomerDAO/CustomerDAO.h"
#include"domain/vo/CustomerVO/CustomerVO.h"
using namespace oatpp::web::mime::multipart;

/**
 * 客户服务接口
 */
class CustomerService
{
public:
	/**
	 * 新增客户
	 * @param dto 客户信息
	 * @return 响应结果
	 */
	std::shared_ptr<CustomerAddResponseVO> addCustomer(const CustomerDTO::Wrapper& dto);

	/**
	 * 修改客户
	 * @param dto 客户信息
	 * @return 响应结果
	 */
	std::string modifyCustomer(const CustomerModifyDTO::Wrapper& dto);
	/**
	 * 删除客户
	 * @param dto 客户信息
	 * @return 响应结果
	 */
	std::string deleteCustomer(const oatpp::List<oatpp::String>& ids);
};




#endif // !_CUSTOMERSERVICE_H




