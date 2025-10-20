#pragma once
#ifndef _PRODUCTINVENTORYTRANSACTIONSREPORTCONTRLLER_H_
#define	_PRODUCTINVENTORYTRANSACTIONSREPORTCONTRLLER_H_

#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/product_inventory_transactions_report/ProductInventoryTransactionsReportQuery.h"
#include "domain/dto/product_inventory_transactions_report/ProductInventoryTransactionsReportDTO.h"
#include "domain/vo/product_inventory_transactions_report/ProductInventoryTransactionsReportVO.h"


#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("product_inventory_transactions_report.tags.t1")
#define API_TAG2 ZH_WORDS_GETTER("product_inventory_transactions_report.tags.t2")

class ProductInventoryTransactionsReportController : public oatpp::web::server::api::ApiController
{
	// 定义控制器访问入口
	API_ACCESS_DECLARE(ProductInventoryTransactionsReportController);
	//  定义接口
public:
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("product_inventory_transactions_report.summary"), getProductInventoryTransactionsReport, ProductInventoryTransactionsReportQuery, ProductInventoryTransactionsReportVO::Wrapper, "default");
	ENDPOINT(API_M_GET, "report/product_inventory_transactions", getProductInventoryTransactionsReport, QUERIES(QueryParams, queryParams), API_HANDLER_AUTH_PARAME) {
		API_HANDLER_QUERY_PARAM(query, ProductInventoryTransactionsReportQuery, queryParams);
		API_HANDLER_RESP_VO(execProductInventoryTransactionsReportQuery(query));
	};

	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("product_inventory_transactions_report.export.summary"), exportProductInventoryTransactionsReport, ProductInventoryTransactionsReportQuery, Void, "default");
	ENDPOINT(API_M_GET, "report/product_inventory_transactions/export", exportProductInventoryTransactionsReport, QUERIES(QueryParams, queryParams), API_HANDLER_AUTH_PARAME) {
		API_HANDLER_QUERY_PARAM(query, ProductInventoryTransactionsReportQuery, queryParams);
		execExportProductInventoryTransactionsReportQuery(query);
		return nullptr;
	};
	
private:
	ProductInventoryTransactionsReportVO::Wrapper execProductInventoryTransactionsReportQuery(const ProductInventoryTransactionsReportQuery::Wrapper & query);
	std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> execExportProductInventoryTransactionsReportQuery(const ProductInventoryTransactionsReportQuery::Wrapper & query);

};


#include OATPP_CODEGEN_END(ApiController)

#endif // !_PRODUCTINVENTORYTRANSACTIONSREPORTCONTRLLER_H_