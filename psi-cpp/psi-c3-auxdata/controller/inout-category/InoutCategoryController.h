/*
	负责人：绿皮怪
	时间：2025.10.20
	功能：收支类别管理控制器 - 提供收支类别的CRUD操作接口
*/

#ifndef _INOUTCATEGORY_CONTROLLER_
#define _INOUTCATEGORY_CONTROLLER_

// 引入必要的头文件
#include "domain/vo/BaseJsonVO.h"                    // 基础JSON响应VO
#include "domain/query/inout-category/InoutCategoryQuery.h"  // 查询条件对象
#include "domain/dto/inout-category/InoutCategoryDTO.h"      // 数据传输对象
#include "domain/vo/inout-category/InoutCategoryVO.h"        // 视图对象

// 开始API控制器代码生成宏定义
#include OATPP_CODEGEN_BEGIN(ApiController) //<- Begin Codegen

// 定义此控制器下所有 API 的分组标签（用于API文档分组显示）
#define API_TAG ZH_WORDS_GETTER("inoutCategory.apiTag") // "收支类别"

/**
 * 收支类别管理控制器
 * 功能：提供收支类别的查询、管理等功能
 * 继承：oatpp::web::server::api::ApiController - OAT++框架的API控制器基类
 */
class InoutCategoryController : public oatpp::web::server::api::ApiController
{
	// 声明控制器访问入口（框架宏，用于生成控制器注册代码）
	API_ACCESS_DECLARE(InoutCategoryController);
	
public:
	// ==================== 公共API接口定义 ====================

	// ==================== 接口一：获取收支类别名称列表 ====================
	/**
	 * 接口功能：根据条件查询收支类别名称列表
	 * 请求方式：GET
	 * 请求路径：/inout-categories/names
	 * 返回数据：字符串列表（仅返回类别名称）
	 */
	ENDPOINT_INFO(getCategoryNames) {
		API_DEF_ADD_TITLE(ZH_WORDS_GETTER("inoutCategory.get-names.summary")); // 添加API标题描述
		API_DEF_ADD_AUTH();                                                    // 添加身份验证要求
		API_DEF_ADD_RSP_JSON_WRAPPER(ListJsonVO<String>);                      // 定义返回JSON包装器（字符串列表）
		API_DEF_ADD_TAG(API_TAG);                                              // 添加API分组标签
		// 定义查询参数：类别名称（可选参数）
		API_DEF_ADD_QUERY_PARAMS(String, "name", ZH_WORDS_GETTER("inoutCategory.field.name"), "lvpiguai", false);
	}
	// 接口实现：处理GET请求，返回类别名称列表
	ENDPOINT(API_M_GET, "/inout-categories/names", getCategoryNames, QUERIES(QueryParams, queryParams), API_HANDLER_AUTH_PARAME) {
		API_HANDLER_QUERY_PARAM(query, InoutCategoryQuery, queryParams);  // 解析查询参数为Query对象
		API_HANDLER_RESP_VO(execGetCategoryNames(query));                 // 调用业务逻辑并返回结果
	}

	// ==================== 接口二：分页查询收支类别列表 ====================
	/**
	 * 接口功能：根据条件分页查询收支类别列表
	 * 请求方式：GET
	 * 请求路径：/inout-categories
	 * 返回数据：分页的收支类别列表
	 */
	ENDPOINT_INFO(queryInoutCategory) {
		API_DEF_ADD_TITLE(ZH_WORDS_GETTER("inoutCategory.get-page.summary")); // 添加API标题描述
		API_DEF_ADD_AUTH();                                                   // 添加身份验证要求
		API_DEF_ADD_RSP_JSON_WRAPPER(InoutCategoryPageJsonVO);                // 定义返回JSON包装器（分页VO）
		API_DEF_ADD_TAG(API_TAG);                                             // 添加API分组标签
		API_DEF_ADD_PAGE_PARAMS();                                            // 添加分页参数（page, size等）
		
		// 定义查询参数
		API_DEF_ADD_QUERY_PARAMS(String, "name", ZH_WORDS_GETTER("inoutCategory.field.name"), "lvpiguai", false);  // 类别名称（可选）
		API_DEF_ADD_QUERY_PARAMS(Int32, "type", ZH_WORDS_GETTER("inoutCategory.field.type"), 1, false);       // 收支类型（可选，1=收入, 2=支出）
	}
	// 接口实现：处理GET请求，返回分页的类别列表
	ENDPOINT(API_M_GET, "/inout-categories", queryInoutCategory, QUERIES(QueryParams, queryParams), API_HANDLER_AUTH_PARAME) {
		API_HANDLER_QUERY_PARAM(query, InoutCategoryQuery, queryParams);  // 解析查询参数为Query对象
		API_HANDLER_RESP_VO(execQueryInoutCategory(query));               // 调用业务逻辑并返回结果
	}

	// ==================== 接口三：根据ID查询收支类别详情 ====================
	/**
	 * 接口功能：根据ID查询指定收支类别的详细信息
	 * 请求方式：GET
	 * 请求路径：/inout-categories/{id}
	 * 返回数据：单个收支类别详情
	 */
	ENDPOINT_INFO(queryInoutCategoryById) {
		API_DEF_ADD_TITLE(ZH_WORDS_GETTER("inoutCategory.get-by-id.summary")); // 添加API标题描述
		API_DEF_ADD_AUTH();                                                    // 添加身份验证要求
		API_DEF_ADD_RSP_JSON_WRAPPER(InoutCategoryJsonVO);                      // 定义返回JSON包装器（单个VO）
		API_DEF_ADD_TAG(API_TAG);                                              // 添加API分组标签
		// 定义路径参数：类别ID（必填参数）
		API_DEF_ADD_PATH_PARAMS(String, "id", ZH_WORDS_GETTER("inoutCategory.field.id"), "d934050a...", true);
	}
	// 接口实现：处理GET请求，返回指定ID的类别详情
	ENDPOINT(API_M_GET, "/inout-categories/{id}", queryInoutCategoryById, PATH(String, id), API_HANDLER_AUTH_PARAME) {
		API_HANDLER_RESP_VO(execQueryById(id));  // 调用业务逻辑并返回结果
	}

private:
	// ==================== 私有业务函数声明 ====================
	/**
	 * 获取收支类别名称列表的业务逻辑
	 * @param query 查询条件对象
	 * @return 字符串列表包装器
	 */
	ListJsonVO<String>::Wrapper execGetCategoryNames(const InoutCategoryQuery::Wrapper& query);
	
	/**
	 * 分页查询收支类别列表的业务逻辑
	 * @param query 查询条件对象（包含分页参数）
	 * @return 分页结果包装器
	 */
	InoutCategoryPageJsonVO::Wrapper execQueryInoutCategory(const InoutCategoryQuery::Wrapper& query);
	
	/**
	 * 根据ID查询收支类别详情的业务逻辑
	 * @param id 类别ID
	 * @return 单个类别详情包装器
	 */
	InoutCategoryJsonVO::Wrapper execQueryById(const String& id);
};

// ==================== 清理和结束 ====================
// 清理本文件定义的宏（防止宏污染）
#undef API_TAG

// 结束API控制器代码生成宏定义
#include OATPP_CODEGEN_END(ApiController) //<- End Codegen
#endif // _INOUTCATEGORY_CONTROLLER_