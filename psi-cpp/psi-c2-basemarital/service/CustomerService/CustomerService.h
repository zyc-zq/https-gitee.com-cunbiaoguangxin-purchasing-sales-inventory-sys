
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
	 * @param file 联系人Excel文件（可选）
	 * @return 响应结果
	 */
	std::shared_ptr<CustomerUpdateResponseDTO> updateCustomer(const CustomerDTO::Wrapper& dto);


	/**
	 * 获取客户信息
	 * @param dto 查询条件
	 * @return 响应结果
	 */
	std::shared_ptr<CustomerGetResponseVO> CustomerService::getCustomerInfo(const CustomerGetDTO::Wrapper& dto);
};




#endif // !_CUSTOMERSERVICE_H




