#include "CustomerService.h"

std::shared_ptr<CustomerAddResponseVO> CustomerService::addCustomer(const CustomerDTO::Wrapper& dto)
{
	CustomerDO _do;
ZO_STAR_DOMAIN_DTO_TO_DO(_do,dto,Name,name,Number,number,Frame,frame,User,user,Category,category,Grade,grade,Bank,bank,Account,account,Tax,tax,Data_,data_,Py,py,Balance,balance,More,more,Contacts,contacts);

CustomerDAO dao;

UuidFacade u(1);
auto id = u.genUuid();
_do.setId(id);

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

	if (_do.getIdPtr() == nullptr)
	{
		return res;
	}

	ZO_STAR_DOMAIN_DO_TO_DTO(res->data, _do, id, Id, name, Name, number, Number, frame, Frame, user, User, category, Category, grade, Grade, bank, Bank, account, Account, tax, Tax, data_, Data_, contacts, Contacts,py,Py,balance,Balance,more,More);

	return res;
}
