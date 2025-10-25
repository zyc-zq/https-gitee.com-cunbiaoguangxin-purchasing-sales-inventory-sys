/*
@author: AC
@date:2025/10/17
@file:PeriodDO.h
*/

#include "PeriodController.h"
#include "domain/vo/period/PeriodVO.h"
#include "service/period/PeriodService.h"
#include "ResultStatus.h"

// 结账操作
PeriodJsonVO::Wrapper PeriodController::execSavePeriod(const SavePeriodDTO::Wrapper& dto, const PayloadDTO& payload) {
	std::string checkData = dto->data ? dto->data->c_str() : "";
	// 检查日期是否为空
	if (checkData.empty()) {
		PeriodJsonVO::Wrapper resVO = PeriodJsonVO::createShared();
		resVO->init("", RS_PARAMS_INVALID);	// 上传参数异常
		return resVO;
	}
	// 检查日期是否合法
	// ....暂未实现

	PeriodService service;
	bool saveSuccess = service.savePeriod(dto, payload);
	PeriodJsonVO::Wrapper resVO = PeriodJsonVO::createShared();
	if (saveSuccess) {
		resVO->success(checkData);
	}
	else {
		resVO->init("", ResultStatus(u8"结账失败", 9999));
	}
	return resVO;
}



// 反结账操作
PeriodJsonVO::Wrapper PeriodController::execDeletePeriod(const PayloadDTO& payload) {
	PeriodService service;
	bool saveSuccess = service.cancelPeriod(payload);
	PeriodJsonVO::Wrapper resVO = PeriodJsonVO::createShared();
	if (saveSuccess) {
		resVO->success(u8"反结账成功");
	}
	else {
		resVO->init("", ResultStatus(u8"反结账失败", 9999));
	}
	return resVO;
}


// 分页查询实现
/*PeriodRecordPageRespVO::Wrapper PeriodController::execQueryPeriods(const PeriodRecordPageReqDTO::Wrapper& dto) {
    // 创建响应VO对象（初始化状态为成功）
    auto respVO = PeriodRecordPageRespVO::createShared();
    respVO->state = "success";  // 默认成功状态

    // 处理分页参数
    int32_t pageIndex = dto->pageIndex ? *dto->pageIndex : 1;  // 页码默认1
    int32_t pageSize = dto->pageSize ? *dto->pageSize : 20;    // 每页条数默认30
    if (pageIndex < 1) pageIndex = 1;
    if (pageSize < 1 || pageSize > 300) pageSize = 30;  // 限制最大条数为300

    // 调用服务层获取分页数据
    PeriodService service;

    std::shared_ptr<PeriodPageResult> res = service.queryPeriods(pageIndex, pageSize);
    auto periodList = res->records;
	auto totalCount = res->total;

    // 转换DO列表为VO列表（将数据库实体转换为前端展示实体）
    auto recordList = oatpp::List<PeriodRecordVO::Wrapper>::createShared();
    for (const auto& periodDO : periodList) {
        auto recordVO = PeriodRecordVO::createShared();
        // 填充VO字段
        recordVO->date = periodDO.getDate();        // 日期直接复用
        recordVO->time = periodDO.getTime();        // 时间直接复用
        recordVO->user = periodDO.getUser();		// 操作人直接复用

        recordList->push_back(recordVO);
    }

    // 填充响应VO的总记录数和数据列表
    respVO->count = oatpp::Int64(totalCount);  // 总记录数
    respVO->info = recordList;                 // 当前页数据列表

    // 返回响应对象
    return respVO;
}*/

PeriodRecordPageRespVO::Wrapper PeriodController::execQueryPeriods(const PeriodRecordPageReqDTO::Wrapper& dto) {
    auto respVO = PeriodRecordPageRespVO::createShared();
    respVO->state = "success";

    int32_t pageIndex = dto->pageIndex ? *dto->pageIndex : 1;
    int32_t pageSize = dto->pageSize ? *dto->pageSize : 20;
    if (pageIndex < 1) pageIndex = 1;
    if (pageSize < 1 || pageSize > 300) pageSize = 30;

    PeriodService service;
    auto res = service.queryPeriods(pageIndex, pageSize);
    auto& periodList = res->records;  // 智能指针列表
    auto totalCount = res->total;

    auto recordList = oatpp::List<PeriodRecordVO::Wrapper>::createShared();
    // 遍历智能指针列表
    for (const auto& periodDO : periodList) {
        auto recordVO = PeriodRecordVO::createShared();
        recordVO->date = periodDO->getDate();
        recordVO->time = periodDO->getTime();
        recordVO->user = periodDO->getUser();

        recordList->push_back(recordVO);
    }

    respVO->count = oatpp::Int64(totalCount);
    respVO->info = recordList;

    return respVO;
}