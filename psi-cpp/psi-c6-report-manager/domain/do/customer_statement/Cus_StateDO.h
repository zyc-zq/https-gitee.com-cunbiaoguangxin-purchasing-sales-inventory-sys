#ifndef _CUS_STATEDO_H_
#define _CUS_STATEDO_H_
#include "../DoInclude.h"
#include"Bill_DO.h"
#include"Bor_InfoDO.h"
class Cus_StateDO:public BaseDO
{
	//客户id
	MYSQL_SYNTHESIZE(string, id, Id);

	//客户名称
	MYSQL_SYNTHESIZE(string, name, Name);
	//客户所属组织
	MYSQL_SYNTHESIZE(string, frame, Frame);

	//关联单据实例
	CC_SYNTHESIZE(PtrBill_DO, bill_id, Bill_id);

	//关联仓库实例
	CC_SYNTHESIZE(PtrBor_InfoDO, bor_info_id, Bor_Info_Id);

public:
	Cus_StateDO() :BaseDO("customer")
	{
		MYSQL_ADD_FIELD_PK("id", "s", id);
		MYSQL_ADD_FIELD("name", "s", Name);
		MYSQL_ADD_FIELD("frame", "s",Frame);
	}
};

typedef std::shared_ptr<Cus_StateDO> PtrCus_StateDO;
#endif