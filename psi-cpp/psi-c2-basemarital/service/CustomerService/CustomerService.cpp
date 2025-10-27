#include "CustomerService.h"

std::shared_ptr<CustomerAddResponseVO> CustomerService::addCustomer(const CustomerDTO::Wrapper& dto)
{
CustomerDO _do;
ZO_STAR_DOMAIN_DTO_TO_DO(_do,dto,name,name,number,number,frame,frame,user,user,category,category,grade,grade,bank,bank,account,account,tax,tax,data_,data_,py,py,balance,balance,more,more,contacts,contacts);

CustomerDAO dao;

UuidFacade u(1);
auto id = u.genUuid();
_do.setid(id);

dao.insert(_do);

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

std::shared_ptr<CustomerGetResponseVO> CustomerService::getCustomerInfo(const CustomerGetDTO::Wrapper& dto)
{
	auto res = std::make_shared<CustomerGetResponseVO>();

	res->data = CustomerGetResponseDTO::createShared();

	CustomerDAO dao;

	string id_ = dto->id;

	CustomerDO _do = dao.selectByCode(id_);

	if (_do.getidPtr() == nullptr)
	{
		return res;
	}

	ZO_STAR_DOMAIN_DO_TO_DTO(res->data, _do, id, id, name, name, number, number, frame, frame, user, user, category, category, grade, grade, bank, bank, account, account, tax, tax, data_, data_, contacts, contacts,py,py,balance,balance,more,more);

	return res;
}
