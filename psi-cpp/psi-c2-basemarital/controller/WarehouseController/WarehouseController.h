#include "ApiHelper.h"
#include "domain/vo/BaseJsonVO.h"
#include "domain/query/WarehouseQuery/WarehouseQuery.h"
#include "domain/dto/WarehouseDTO/WarehouseDTO.h"
#include "domain/vo/WarehouseVo/WarehouseVo.h"

#include OATPP_CODEGEN_BEGIN(ApiController)

#define API_TAG ZH_WORDS_GETTER("cus.tag")

class WarehouseController : public oatpp::web::server::api::ApiController
{
	API_ACCESS_DECLARE(WarehouseController);
public:


	/*		修改仓库信息		*/	
	// 3.1 定义修改接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("basemarital.warehouse.update"), update, StringJsonVO::Wrapper, API_TAG);
	// 3.2 定义修改接口处理
	API_HANDLER_ENDPOINT_AUTH(API_M_PUT, "/psi-c2-basemarital/warehouse/update", update, BODY_DTO(WarehouseUpdateDTO::Wrapper, dto), execUpdate(dto, authObject->getPayload()));

	/*		删除仓库信息		*/
	// 3.1 定义删除接口描述
	API_DEF_ENDPOINT_INFO_AUTH(ZH_WORDS_GETTER("basemarital.warehouse.remove"), remove, ListJsonVO<String>::Wrapper, API_TAG);
	// 3.2 定义删除接口处理
	API_HANDLER_ENDPOINT_AUTH(API_M_DEL, "/psi-c2-basemarital/warehouse/remove", remove, BODY_DTO(List<String>, ids), execRemove(ids));

private:

	// 3.3 演示修改数据
	StringJsonVO::Wrapper execUpdate(const WarehouseUpdateDTO::Wrapper& dto, const PayloadDTO& payload);
	// 3.3 演示删除数据
	ListJsonVO<String>::Wrapper execRemove(const List<String>& ids);

};


// 取消API控制器使用宏
#include OATPP_CODEGEN_END(ApiController) //<- End Codegen