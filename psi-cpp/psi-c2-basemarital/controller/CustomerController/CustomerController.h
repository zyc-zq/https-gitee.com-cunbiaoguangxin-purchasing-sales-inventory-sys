#ifndef _CustomerController_H_
#define _CustomerController_H_

#include <ApiHelper.h>
#include <Macros.h>

#include "ServerInfo.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/CustomerQuery/CustomerQuery.h"
#include "domain/vo/CustomerVO/CustomerVO.h"
#include "domain/dto/CustomerDTO/CustomerDTO.h"
#include "service/CustomerService/CustomerService.h"


#include OATPP_CODEGEN_BEGIN(ApiController)
#define API_TAG ZH_WORDS_GETTER("cus.tag")
/**
 * 客户管理控制器
 */

class CustomerController : public oatpp::web::server::api::ApiController 
{

	//定义控制器访问接口
	API_ACCESS_DECLARE(CustomerController);
public:
	// 新增客户接口
	ENDPOINT_INFO(addCustomer)
	{
		API_DEF_ADD_TITLE(ZH_WORDS_GETTER("Customer.get.add"));

		API_DEF_ADD_RSP_JSON_WRAPPER(CustomerAddResponseVO);

		API_DEF_ADD_TAG(ZH_WORDS_GETTER("Customer.get.title"));

		API_DEF_ADD_AUTH();

		info->addResponse<oatpp::Object<CustomerAddResponseVO>>(Status::CODE_200, "application/json");

		info->addResponse<oatpp::Object<CustomerAddResponseVO>>(Status::CODE_400, "application/json");



		//info->addConsumes<oatpp::Object<CustomerDTO>>("application/json");




	}
	ENDPOINT("POST", "/api/customer/add", addCustomer, BODY_DTO(CustomerDTO::Wrapper, dto), API_HANDLER_AUTH_PARAME);


	// 修改客户接口
	ENDPOINT_INFO(updateCustomer)
	{
		API_DEF_ADD_TITLE(ZH_WORDS_GETTER("Customer.get.updata"));

		API_DEF_ADD_RSP_JSON_WRAPPER(CustomerUpdateResponseVO);

		API_DEF_ADD_TAG(ZH_WORDS_GETTER("Customer.get.title"));

		info->addResponse<oatpp::Object<CustomerUpdateResponseVO>>(Status::CODE_200, "application/json");

		//info->addConsumes<oatpp::Object<CustomerDTO>>("application/json");

		API_DEF_ADD_AUTH();
	}
	ENDPOINT("POST", "/api/customer/update", updateCustomer, BODY_DTO(CustomerDTO::Wrapper, dto), API_HANDLER_AUTH_PARAME);


	//�����޸Ŀͻ��ӿ�����
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("cus.modify.summary"),modifyCustomer,StringJsonVO::Wrapper,API_TAG);
	//�����޸Ŀͻ��ӿڶ˵�
	API_HANDLER_ENDPOINT_AUTH(API_M_PUT, "/sys/modify-customer", modifyCustomer, BODY_DTO(CustomerModifyDTO::Wrapper,dto),executeModifyCustomer(dto));

	//  定义导入客户列表文件接口描述，用于批量增加客户@快乐五香蛋
	API_DEF_ENDPOINT_INFO_FILE_AUTH(ZH_WORDS_GETTER("cus.ImportCusfile.summary"), uploadFile, CusFileAddDTO::Wrapper, StringJsonVO::Wrapper, API_TAG);
	//  定义导入文件接口描述@快乐五香蛋
	API_HANDLER_ENDPOINT_AUTH(API_M_POST, "/cus/cusManager/upload", uploadFile, REQUEST(std::shared_ptr<IncomingRequest>, request), execUploadOne(request));

	//  定义下载接口描述,用于下载客户导入文件模板@快乐五香蛋
	API_DEF_ENDPOINT_INFO(
		ZH_WORDS_GETTER("cus.DownloadTemFile.summary"), downloadFile, Void, API_TAG,
		API_DEF_ADD_QUERY_PARAMS(String, "filename", ZH_WORDS_GETTER("cus.DownloadTemFile.summary"),"file/test.xlsx", true);
	);
	//  定义下载接口处理@快乐五香蛋
	API_HANDLER_ENDPOINT_OPTION(API_M_GET, "/cus/cusManager/DownloadTemFile", downloadFile, QUERY(String, filename), return execDownloadFile(filename););

	//����ɾ���ͻ��ӿ�����
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("cus.delete.summary"),deleteCustomer,StringJsonVO::Wrapper,API_TAG);
	//����ɾ���ͻ��ӿڶ˵�
	API_HANDLER_ENDPOINT_AUTH(API_M_DEL, "/sys/delete-customer", deleteCustomer,BODY_DTO(List<String>,ids), executeDeleteCustomer(ids));
	// 查询所有客户接口描述
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("cus.query-all.summary"), queryAllCus, CustomerQuery, CustomerListPageJsonVO::Wrapper, API_TAG);
	// 查询所有客户接口端点
	API_HANDLER_ENDPOINT_QUERY_AUTH(API_M_GET, "/cus", queryAllCus, CustomerQuery, executeQueryAll(query));
	// 定义导出文件接口描述@快乐五香蛋
	API_DEF_ENDPOINT_INFO_QUERY_AUTH(ZH_WORDS_GETTER("cus.DownloadCusFile.summary"), exportFile, CustomerQuery, Void, API_TAG);
	 // 定义导出文件接口@快乐五香蛋
	API_HANDLER_ENDPOINT_OPTION_AUTH(API_M_GET, "/cus/cusManager/DownloadCusFile", exportFile, QUERIES(QueryParams, queryParams),
		API_HANDLER_QUERY_PARAM(userQuery, CustomerQuery, queryParams); return execExportSample(userQuery););

	
private: //定义接口执行函数@快乐五香蛋
	StringJsonVO::Wrapper execUploadOne(std::shared_ptr<IncomingRequest> request);
	// 执行文件下载处理@快乐五香蛋
	std::shared_ptr<OutgoingResponse> execDownloadFile(const String& filename);
	//演示导出数据@快乐五香蛋
	std::shared_ptr<OutgoingResponse> execExportSample(const CustomerQuery::Wrapper& query);
	CustomerListPageJsonVO::Wrapper executeQueryAll(const CustomerQuery::Wrapper& query);
	StringJsonVO::Wrapper executeModifyCustomer(const CustomerModifyDTO::Wrapper& dto);
	StringJsonVO::Wrapper executeDeleteCustomer(const List<String>& ids);
};

  
#undef API_TAG
   
    


#include OATPP_CODEGEN_END(ApiController)


#endif


