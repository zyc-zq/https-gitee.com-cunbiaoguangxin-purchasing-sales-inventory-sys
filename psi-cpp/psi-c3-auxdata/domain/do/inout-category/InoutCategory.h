/*
	负责人：绿皮怪
	时间：2025.10.20
*/
#ifndef _INOUTCATEGORY_DO_
#define _INOUTCATEGORY_DO_
#include "../DoInclude.h"

/**
 * 收支类别-实体类
 */
class InoutCategoryDO : public BaseDO
{
	// 编号
	MYSQL_SYNTHESIZE(int, id, Id);	
	// 类别名称
	MYSQL_SYNTHESIZE(string, name, Name);
	// 收支类型
	MYSQL_SYNTHESIZE(int, type, Type);
	// 类别排序
	MYSQL_SYNTHESIZE(int, sort, Sort);
	// 备注信息
	MYSQL_SYNTHESIZE(string, data, Data);
public:
	InoutCategoryDO() : BaseDO("InoutCategory")
	{
		// 注册字段映射关系
		MYSQL_ADD_FIELD_PK("id", "i", id);          // "id"列, 整数(i), 主键
		MYSQL_ADD_FIELD("name", "s", name);        // "name"列, 字符串(s)
		MYSQL_ADD_FIELD("type", "i", type);        // "type"列, 整数(i)
		MYSQL_ADD_FIELD("sort", "i", sort);        // "sort"列, 整数(i)
		MYSQL_ADD_FIELD("data", "s", data);        // "data"列, 字符串(s)
	}
};

// 给InoutCategoryDO智能指针设定一个别名方便使用
typedef std::shared_ptr<InoutCategoryDO> PtrInoutCategoryDO;
#endif // !_INOUTCATEGORY_DO_
