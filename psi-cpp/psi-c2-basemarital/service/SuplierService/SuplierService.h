#ifndef _SUPLIER_SERVICE_
#define _SUPLIER_SERVICE_

#include "../domain/vo/SupplierVO/SupplierVO.h"
#include "../domain/query/SupplierQuery/SupplierQuery.h"
#include "../domain/dto/SupplierDTO/SupplierDTO.h"

class SupplierService
{
public:
	//通过ID删除数据
	bool removeData(const oatpp::List<oatpp::String>& ids);
	//分页查询所有数据
	SupplierPageDTO::Wrapper listAll(const SupplierQuery::Wrapper& query);
	bool Import(const std::vector<std::vector<std::string>>& datas);
};

#endif // !_SUPLIER_SERVICE_