#include "InoutCategoryController.h"

// ==================== 收支类别控制器实现 ====================

/**
 * 获取收支类别名称列表的业务逻辑实现
 * @param query 查询条件对象
 * @return 字符串列表包装器
 */
ListJsonVO<String>::Wrapper InoutCategoryController::execGetCategoryNames(const InoutCategoryQuery::Wrapper& query)
{
	// TODO: 实现获取类别名称列表的业务逻辑
	// 目前返回空列表
	auto result = ListJsonVO<String>::createShared();
	result->setStatus(RS_SUCCESS);
	result->data = oatpp::List<oatpp::String>::createShared();
	return result;
}

/**
 * 分页查询收支类别列表的业务逻辑实现
 * @param query 查询条件对象（包含分页参数）
 * @return 分页结果包装器
 */
InoutCategoryPageJsonVO::Wrapper InoutCategoryController::execQueryInoutCategory(const InoutCategoryQuery::Wrapper& query)
{
	// TODO: 实现分页查询类别列表的业务逻辑
	// 目前返回空分页结果
	auto result = InoutCategoryPageJsonVO::createShared();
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
InoutCategoryJsonVO::Wrapper InoutCategoryController::execQueryById(const String& id)
{
	// TODO: 实现根据ID查询类别详情的业务逻辑
	// 目前返回空结果
	auto result = InoutCategoryJsonVO::createShared();
	result->setStatus(RS_SUCCESS);
	result->data = nullptr; // 返回空数据
	return result;
}

/**
 * 新增单个收支类别的业务逻辑实现
 * @param dto 要新增的 InoutCategoryAddDTO 对象
 * @return 新增后的 InoutCategoryDTO 包装器（InoutCategoryJsonVO）
 */
InoutCategoryJsonVO::Wrapper InoutCategoryController::execCreateInoutCategory(const InoutCategoryAddDTO::Wrapper& dto)
{
	// TODO: 这里应调用 Service/DAO 完成持久化并填充返回对象
	// 当前提供最小可用实现以解决链接错误：返回空的 InoutCategoryDTO 包装器
	auto result = InoutCategoryJsonVO::createShared();
	result->setStatus(RS_SUCCESS);

	// 创建返回的 DTO（目前为空），以后可根据 dto 内容赋值或由 Service 返回真实对象
	auto created = InoutCategoryDTO::createShared();
	result->data = created;

	return result;
}

/**
 * 修改单个收支类别的业务逻辑实现（接口五）
 * @param dto 要修改的 InoutCategoryPutDTO 对象
 * @return 修改后的 InoutCategoryDTO 包装器（InoutCategoryJsonVO）
 *
 * 注意：当前提供最小可用实现以解决链接并让端点可调用。
 * 后续应替换为 Service/DAO 层调用以执行实际更新并返回真实数据。
 */
InoutCategoryJsonVO::Wrapper InoutCategoryController::execUpdateInoutCategory(const InoutCategoryPutDTO::Wrapper& dto)
{
	auto result = InoutCategoryJsonVO::createShared();
	result->setStatus(RS_SUCCESS);

	// 最小实现：返回一个空的 InoutCategoryDTO（后续替换为真实更新结果）
	auto updated = InoutCategoryDTO::createShared();
	// 如果需要，可以从 dto 拷贝字段到 updated，例如：
	// if(dto && dto->id) updated->id = dto->id;
	result->data = updated;

	return result;
}
/**
 * 删除单个收支类别的业务逻辑实现（接口六）
 */
InoutCategoryJsonVO::Wrapper InoutCategoryController::execDeleteInoutCategory(const String& id)
{
	auto result = InoutCategoryJsonVO::createShared();

	// 校验 id（最小校验）
	if (id->empty()) {
		result->setStatus(RS_FAIL);
		result->data = nullptr;
		return result;
	}
	// TODO: 调用 Service/DAO 执行实际删除逻辑，例如：
	// bool ok = InoutCategoryService::getInstance()->removeById(atoi(id->c_str()));
	// 根据 ok 设置不同返回状态和消息。
	// 当前提供最小可用实现：返回成功（前端按行删除场景）
	result->setStatus(RS_SUCCESS);
	result->data = nullptr;
	return result;
}






