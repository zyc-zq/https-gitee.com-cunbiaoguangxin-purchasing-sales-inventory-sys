
#ifndef _SUPPLIER_CONTROLLER_H
#define _SUPPLIER_CONTROLLER_H
#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/GoodsQuery/GoodsQuery.h"
#include "domain/vo/CustomerVO/CustomerVO.h"

#include "domain/GlobalInclude.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("tag")

class SupplierController : public oatpp::web::server::api::ApiController
{
	API_ACCESS_DECLARE(SupplierController);
public:
	// 新增供应商描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("text.addSupplier"), addSupplier, StringJsonVO::Wrapper, API_TAG);
	// 新增供应商端点
	API_HANDLER_ENDPOINT_AUTH(API_M_POST, "/Supplier", addSupplier, BODY_DTO(SupplierAddDTO::Wrapper, dto), executeAddSupplier(dto));

	// 修改供应商信息描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("text.updateSuppiler"), updateSupplier, StringJsonVO::Wrapper, API_TAG);
	// 修改供应商信息端点
	API_HANDLER_ENDPOINT_AUTH(API_M_PUT, "/Supplier", updateSupplier, BODY_DTO(SupplierUpdateDTO::Wrapper, dto), executeupdateSupplier(dto));
	

private:
	// 新增供应商的实现接口
	StringJsonVO::Wrapper executeAddSupplier(const SupplierAddDTO::Wrapper& dto);
	StringJsonVO::Wrapper executeupdateSupplier(const SupplierUpdateDTO::Wrapper& dto);
};

#include OATPP_CODEGEN_END(ApiController)
#undef API_TAG

#endif // !_SUPPLIER_CONTROLLER_H