#include "stdafx.h"
#include "dao/CustomerDAO/CustomerDAO.h"
#include "CustomerService.h"

std::shared_ptr<CustomerAddResponseVO> CustomerService::addCustomer(const CustomerDTO::Wrapper& dto)
{
//CustomerDO _do;
//ZO_STAR_DOMAIN_DTO_TO_DO(_do,dto,name,name,number,number,frame,frame,user,user,category,category,grade,grade,bank,bank,account,account,tax,tax,data_,data_);
//
//CustomerDAO dao;
//
//auto id = dao.insert(_do);
//
//auto res = std::make_shared<CustomerAddResponseVO>(); 
//	
//res->data = CustomerAddResponseDTO::createShared();
//res->data->Id = id;
//
//return res;
	return { };
}

std::string CustomerService::modifyCustomer(const CustomerModifyDTO::Wrapper& dto)
{
	CustomerDO DO;
	ZO_STAR_DOMAIN_DTO_TO_DO(DO, dto, name, name, number, number, frame, frame, user, user, category, category, grade, grade, bank, bank, account, account, tax, tax, id,id);

	CustomerDAO dao;
	if (dao.modifyCustomer(DO) > 0)
	{
		return DO.getid();
	}
	

	return {};
}

std::string CustomerService::deleteCustomer(const oatpp::List<oatpp::String>& ids)
{
	CustomerDAO dao;
	list<string> li;
	for (auto it{ids->begin()};it != ids->end();++it)
	{
		li.emplace_back(it->getValue(""));
	}
	
	return std::to_string(dao.deleteCustomer(li));
}
