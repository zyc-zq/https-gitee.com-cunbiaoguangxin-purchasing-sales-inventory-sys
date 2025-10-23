#include "InoutCategoryController.h"

// ==================== 收支类别控制器实现 ====================

/**
 * 获取收支类别名称列表的业务逻辑实现
 * @param query 查询条件对象
 * @return 类别简单对象列表的VO包装器
 */
InoutCategorySimpleListVO::Wrapper InoutCategoryController::execQueryCategoryNames(const InoutCategoryQuery::Wrapper& query)
{
	// TODO: 实现获取类别名称列表的业务逻辑

	auto result = InoutCategorySimpleListVO::createShared(); //
	result->setStatus(RS_SUCCESS);
	result->data = oatpp::List<InoutCategorySimpleDTO::Wrapper>::createShared(); // data 内部还是 DTO 列表

	return result;
}

/**
 * 分页查询收支类别列表的业务逻辑实现
 * @param query 查询条件对象（包含分页参数）
 * @return 分页结果包装器
 */
InoutCategoryPageVO::Wrapper InoutCategoryController::execQueryPage(const InoutCategoryPageQuery::Wrapper& query)
{
	// TODO: 实现分页查询类别列表的业务逻辑

	auto result = InoutCategoryPageVO::createShared();
	result->setStatus(RS_SUCCESS);

	// 创建空的分页数据
	auto pageData = InoutCategoryPageDTO::createShared();
	pageData->rows = oatpp::List<InoutCategoryDTO::Wrapper>::createShared();
	pageData->pageIndex = 1;
	pageData->pageSize = 10;
	pageData->total = v_int64(0);
	pageData->pages = v_int64(0);

	result->data = pageData;
	return result;
}

/**
 * 根据ID查询收支类别详情的业务逻辑实现
 * @param id 类别ID
 * @return 单个类别详情包装器
 */
InoutCategoryDetailVO::Wrapper InoutCategoryController::execQueryById(const String& id)
{
	// TODO: 实现根据ID查询类别详情的业务逻辑

	auto result = InoutCategoryDetailVO::createShared();
	result->setStatus(RS_SUCCESS);

	// 返回一个空的对象
	result->data = InoutCategoryDetailDTO::createShared();

	return result;
}

/**
 * 新增单个收支类别的业务逻辑实现
 * @param dto 要新增的 InoutCategoryAddDTO 对象
 * @return 新增后的 InoutCategoryDetailVO 包装器
 */
InoutCategoryDetailVO::Wrapper InoutCategoryController::execAddInoutCategory(const InoutCategoryAddDTO::Wrapper& dto)
{
	// TODO: 这里应调用 Service/DAO 完成持久化并填充返回对象

	auto result = InoutCategoryDetailVO::createShared();
	result->setStatus(RS_SUCCESS);

	// 返回一个空的对象
	result->data = InoutCategoryDetailDTO::createShared();

	return result;
}

/**
 * 修改单个收支类别的业务逻辑实现
 * @param dto 要修改的 InoutCategoryUpdateDTO 对象
 * @return 修改后的 InoutCategoryDetailVO 包装器
 */
InoutCategoryDetailVO::Wrapper InoutCategoryController::execModifyInoutCategory(const InoutCategoryUpdateDTO::Wrapper& dto)
{
	// TODO: 调用 Service/DAO 执行实际更新逻辑

	auto result = InoutCategoryDetailVO::createShared();
	result->setStatus(RS_SUCCESS);

	// 返回一个空的对象
	result->data = InoutCategoryDetailDTO::createShared();

	return result;
}
/**
 * 删除单个收支类别的业务逻辑实现
 */
BooleanJsonVO::Wrapper InoutCategoryController::execRemoveInoutCategory(const String& id)
{
	// TODO: 调用 Service/DAO 执行实际删除逻辑

	auto result = BooleanJsonVO::createShared();
	result->setStatus(RS_SUCCESS);
	result->data = true; // 假设删除成功

	return result;
}