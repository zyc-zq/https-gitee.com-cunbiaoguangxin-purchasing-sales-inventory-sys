#include "CustomerService.h"

std::shared_ptr<CustomerAddResponseVO> CustomerService::addCustomer(const CustomerDTO::Wrapper& dto)
{
	CustomerDO _do;
	//ZO_STAR_DOMAIN_DTO_TO_DO(_do,dto,name,name,number,number,frame,frame,user,user,category,category,grade,grade,bank,bank,account,account,tax,tax,data_,data_);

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

CustomerListPageDTO::Wrapper CustomerService::listAll(const CustomerQuery::Wrapper& query)
{
	// 构建返回对象
	auto pages = CustomerListPageDTO::createShared();
	pages->pageIndex = query->pageIndex;
	pages->pageSize = query->pageSize;

	// 查询数据总条数
	CustomerDAO dao;
	uint64_t count = dao.count(query);
	if (count <= 0)
	{
		return pages;
	}

	// 分页查询数据
	pages->total = count;
	pages->calcPages();
	list<CustomerDO> result = dao.selectWithPage(query);
	// 将DO转换成DTO
	for (CustomerDO& sub : result)
	{
		auto dto = CustomerListDTO::createShared();
		dto->balance = std::to_string(sub.getBalance());  //balance需要把double类型转为string
		ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, number, Number, name, Name, category, Category, grade, Grade, frame, Frame, user, User, data_, Data_);
		pages->addData(dto);
	}
	return pages;
}
