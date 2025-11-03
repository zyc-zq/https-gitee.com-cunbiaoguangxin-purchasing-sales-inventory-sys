#include "stdafx.h"
#include "SaleReturnOrderController.h"
#include "../../service/SreService/SreService.h"

//判断info关键字段非空  (数据库内的非空字段+仓库+批次)
static bool is_sreinfo_notnull(const SingleInfoDTO::Wrapper& dto) {
    return dto->unit && dto->price && dto->nums && dto->discount && dto->dsc && dto->total && dto->goods && dto->warehouse && dto->batch;
}

//判断sre关键字段非空
static bool is_sre_notnull(const SreAddDTO::Wrapper& dto) {
    bool notnull = 
        dto->frame && dto->customer && dto->time && dto->number && dto->user
     && dto->totalMoney && dto->actual && dto->money && dto->cost && dto->infos
     && dto->examine && dto->nucleus && dto->cse && dto->invoice && dto->check;
    if (notnull) {
        for (auto& one : *dto->infos) {
            if (!is_sreinfo_notnull(one)) return false;
        }
        return true;
    }
    return false;
}

//判断sreinfo所有字段的有效性(不支持价格，数量<0)
static bool is_sreinfo_valid(const SingleInfoDTO::Wrapper& dto) {
    if (dto->source && dto->source->size() > 32) return false;
    if (dto->goods->empty() || dto->goods->size() > 32) return false;
    if (dto->attr && dto->attr->size() > 64) return false;
    if (dto->unit->empty() || dto->unit->size() > 32) return false;
    if (dto->warehouse->empty() || dto->warehouse->size() > 32) return false;
    if (dto->batch->empty() || dto->batch->size() > 32) return false;
    if (dto->mfd && dto->mfd->size() > 30) return false;                //暂时不解析时间
    if (dto->price.getPtr() == nullptr || dto->price < 0 || dto->price > 1e13) return false;
    if (dto->nums.getPtr() == nullptr || dto->nums < 0 || dto->nums > 1e13) return false;
    if (dto->discount.getPtr() == nullptr || dto->discount < 0 || dto->discount > 1e6) return false;
    if (dto->dsc.getPtr() == nullptr || dto->dsc < 0 || dto->dsc > 1e13) return false;
    if (dto->total.getPtr() == nullptr || dto->total < 0 || dto->total > 1e13) return false;
    if (dto->data && dto->data->size() > 256) return false;
    return true;
}


//判断sre所有字段的有效性
static bool is_sre_valid(const SreAddDTO::Wrapper& dto) {
    if (dto->source && dto->source->size() > 32) return false;
    if (dto->frame->empty() || dto->frame->size() > 32) return false;
    if (dto->customer->empty() || dto->customer->size() > 32) return false;
    if (dto->time->empty() || dto->time->size() > 30) return false;         //暂时不解析时间
    if (dto->number->empty() || dto->number->size() > 32) return false;
    if (dto->actual.getPtr() == nullptr || dto->actual < 0 || dto->actual > 1e17) return false;
    if (dto->money.getPtr() == nullptr || dto->money < 0 || dto->money > 1e17) return false;
    if (dto->cost.getPtr() == nullptr || dto->cost < 0 || dto->cost > 1e17) return false;
    if (dto->account && dto->account->size() > 32) return false;
    if (dto->people && dto->people->size() > 32) return false;
    if (dto->logistics && dto->logistics->size() > 65535) return false;
    if (dto->file && dto->file->size() > 65535) return false;
    if (dto->data && dto->data->size() > 256) return false;
    if (dto->more && dto->more->size() > 65535) return false;
    if (dto->examine.getPtr() == nullptr || dto->examine < 0 || dto->examine > 1) return false;
    if (dto->nucleus.getPtr() == nullptr || dto->nucleus < 0 || dto->nucleus > 2) return false;
    if (dto->cse.getPtr() == nullptr || dto->cse < 0 || dto->cse > 3) return false;
    if (dto->invoice.getPtr() == nullptr || dto->invoice < 0 || dto->invoice > 3) return false;
    if (dto->check.getPtr() == nullptr || dto->check < 0 || dto->check > 1) return false;
    if (dto->user->empty() || dto->user->size() > 32) return false;
    for (const auto& one : *dto->infos) {
        if (!is_sreinfo_valid(one)) {
            return false;
        }
    }
    return true;
}

//退货单分页查询数据
SreListJsonVO::Wrapper SaleReturnOrderController::execSreQueryList(const SreListQuery::Wrapper& query) {
     SreService service;
     auto result = service.listAll(query);
     auto jvo = SreListJsonVO::createShared();
     jvo->success(result);
     return jvo;
}

//退货单详情查询数据
SreDetailJsonVO::Wrapper SaleReturnOrderController::execSreQueryDetail(const SreDetailQuery::Wrapper& query) {
    SreService service;
    auto result = service.getDetail(query);
    auto jvo = SreDetailJsonVO::createShared();
    jvo->success(result);
    return jvo;
}

//退货单
SreAddJsonVO::Wrapper SaleReturnOrderController::execSreAddList(const SreAddDTO::Wrapper& dto) {
	auto jvo = SreAddJsonVO::createShared();
    SreService service;

    if (!is_sre_notnull(dto)) {
        jvo->init(nullptr, RS_PARAMS_INVALID);
        return jvo;
    }
    if (!is_sre_valid(dto)) {
        jvo->init(nullptr, RS_PARAMS_INVALID);
        return jvo;
    }

    string id = service.addList(dto);
    jvo->success(id);
	return jvo;
}
// 执行函数：修改销售退货单
StringJsonVO::Wrapper SaleReturnOrderController::executeUpdateSre(const SreUpdateDTO::Wrapper& sreUpdateDto) {
    auto resp = StringJsonVO::createShared();
    resp->code = 200;
    resp->message = "修改销售退货单接口暂未实现业务逻辑";
    resp->data = "";
    return resp;
}

//  执行函数：导出简单报表 空实现
std::shared_ptr<oatpp::web::protocol::http::outgoing::Response> SaleReturnOrderController::executeExportSreSimple(const SreExportSimpleQuery::Wrapper& query) {
    return {};
}

//= 执行函数：导出详细报表 空实现
std::shared_ptr<oatpp::web::protocol::http::outgoing::Response> SaleReturnOrderController::executeExportSreDetail(const SreExportDetailQuery::Wrapper& query) {
    return {};
}

ImportResponseVO::Wrapper SaleReturnOrderController::executeImport(const SreImportDTO::Wrapper& dto) {
    return {};
}

BatchOperationVO::Wrapper SaleReturnOrderController::executeAudit(const SreAuditDTO::Wrapper& dto) {
    return {};
}

//销售退货单的核对/反核对
BatchOperationVO::Wrapper SaleReturnOrderController::executeCheck(const SreCheckDTO::Wrapper& dto) {
	auto result = BatchOperationVO::createShared();
	
	// 校验输入参数
	if (!dto || !dto->ids || dto->ids->size() == 0) {
		result->code = 400;
		result->message = ZH_WORDS_GETTER("saleReturnOrder.checkOrder.false");
		result->successCount = 0;
		result->failureCount = 0;
		return result;
	}
	
	// 创建 Service 实例
	SreService service;
	
	// 初始化计数器
	int successCount = 0;
	int failureCount = 0;
	auto failedIds = oatpp::Vector<oatpp::String>::createShared();
	
	// 遍历需要核对的退货单ID
	for (const auto& id : *dto->ids) {
		if (!id || id->empty()) {
			failureCount++;
			failedIds->push_back("EMPTY_ID");
			continue;
		}
		
		try {
			// 调用 Service 层的核对方法
			bool checked = service.checkById(id->c_str(), dto->checkStatus);
			if (checked) {
				successCount++;
			} else {
				failureCount++;
				failedIds->push_back(id);
			}
		}
		catch (const std::exception& e) {
			// 捕获异常，记录失败
			failureCount++;
			failedIds->push_back(id);
			OATPP_LOGE("SaleReturnOrderController", "Check return order failed: id=%s, error=%s", 
				id->c_str(), e.what());
		}
	}
	
	// 设置返回结果
	result->code = 200;
	result->message = dto->checkStatus ? ZH_WORDS_GETTER("saleReturnOrder.checkOrder.check") : ZH_WORDS_GETTER("saleReturnOrder.checkOrder.uncheck");
	result->successCount = successCount;
	result->failureCount = failureCount;
	result->failureIds = failedIds;
	
	return result;
}

//销售退货单的删除
DelSaleReturnResultVO::Wrapper SaleReturnOrderController::DelSaleReturn(const DelSaleReturnDTO::Wrapper& dto) {
	auto result = DelSaleReturnResultVO::createShared();
	
	// 校验输入参数
	if (!dto || !dto->returnIds || dto->returnIds->size() == 0) {
		result->successCount = 0;
		result->failureCount = 1;
		result->failedReturnIds = { "EMPTY_INPUT" };
		return result;
	}
	
	// 创建 Service 实例
	SreService service;
	
	// 初始化计数器
	int successCount = 0;
	int failureCount = 0;
	auto failedIds = oatpp::List<oatpp::String>::createShared();
	
	// 遍历所有要删除的退货单ID
	for (const auto& returnId : *dto->returnIds) {
		if (!returnId || returnId->empty()) {
			failureCount++;
			failedIds->push_back("EMPTY_ID");
			continue;
		}
		
		try {
			// 调用 Service 层的删除方法
			bool deleted = service.removeById(returnId->c_str());
			if (deleted) {
				successCount++;
			} else {
				failureCount++;
				failedIds->push_back(returnId);
			}
		}
		catch (const std::exception& e) {
			// 捕获异常，记录失败
			failureCount++;
			failedIds->push_back(returnId);
			OATPP_LOGE("SaleReturnOrderController", "Delete return order failed: id=%s, error=%s", 
				returnId->c_str(), e.what());
		}
	}
	
	// 设置返回结果
	result->successCount = successCount;
	result->failureCount = failureCount;
	result->failedReturnIds = failedIds;
	
	return result;
}