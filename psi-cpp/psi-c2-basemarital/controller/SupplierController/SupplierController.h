#ifndef _SUPPLIERCONTROLLER_H
#define _SUPPLIERCONTROLLER_H
#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/SupplierQuery/SupplierQuery.h"
#include "domain/vo/SupplierVO/SupplierVO.h"
#include "domain/dto/SupplierDTO/SupplierDTO.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("supplier.tag")

class SupplierController : public oatpp::web::server::api::ApiController
{
	//定义控制器访问入口
	API_ACCESS_DECLARE(SupplierController);
public:
	//定义查询供应商的接口描述
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("Supplier.query_all.summary"), queryAllSupplier, SupplierQuery, SupplierListPageJsonVO::Wrapper, API_TAG);
	//定义查询供应商的接口端点
	API_HANDLER_ENDPOINT_QUERY_AUTH(API_M_GET, "/Supplier", queryAllSupplier, SupplierQuery, executeQueryAll(query));

	// 定义获取供应商详细描述
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("Supplier.detail.list"), querySupperlierDetail,SupplierQuery, SupplierDetailJsonVO::Wrapper, API_TAG);
	// 定义获取供应商详情接口
	API_HANDLER_ENDPOINT_AUTH(API_M_GET, "/Supplier/detail", querySupperlierDetail, QUERY(String, name), executeQueryDetail(name));

private:
	//查询所有供应商
	SupplierListPageJsonVO::Wrapper executeQueryAll(const SupplierQuery::Wrapper& query);
	//获取供应商详细信息
	SupplierDetailJsonVO::Wrapper executeQueryDetail(const oatpp::String& name);

};
#undef SUPPLIER_TAG
#include OATPP_CODEGEN_END(ApiController)
#endif