#include "CustomerService.h"

std::shared_ptr<CustomerAddResponseVO> CustomerService::addCustomer(const CustomerDTO::Wrapper& dto)
{
	CustomerDO _do;
	ZO_STAR_DOMAIN_DTO_TO_DO(_do,dto,name,name,number,number,frame,frame,user,user,category,category,grade,grade,bank,bank,account,account,tax,tax,data_,data_);

	CustomerDAO dao;

	auto id = dao.insert(_do);

	auto res = std::make_shared<CustomerAddResponseVO>(); 
	
	res->data = CustomerAddResponseDTO::createShared();
	res->data->Id = id;

	return res;
}

std::shared_ptr<CustomerUpdateResponseDTO> CustomerService::updateCustomer(const CustomerDTO::Wrapper& dto)
{
	/*CustomerDO _do;
	ZO_STAR_DOMAIN_DTO_TO_DO(_do, dto, name, name, number, number, frame, frame, user, user, category, category, grade, grade, bank, bank, account, account, tax, tax, data, data,id,id);

	CustomerDAO dao;*/

	

	return std::shared_ptr<CustomerUpdateResponseDTO>();
}
