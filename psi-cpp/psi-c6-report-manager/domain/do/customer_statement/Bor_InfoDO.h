#ifndef _BOR_INFODO_H_
#define _BOR_INFODO_H_
#include "../DoInclude.h"
class Bor_InfoDO :public BaseDO
{
	//唯一id
	MYSQL_SYNTHESIZE(string, id, Id);

	//所属商品
	MYSQL_SYNTHESIZE(string, goods, Goods);
public:
	Bor_InfoDO() :BaseDO("customer")
	{
		MYSQL_ADD_FIELD_PK("id", "s", id);
		MYSQL_ADD_FIELD("Goods", "s", Goods);
	}
};

typedef std::shared_ptr<Bor_InfoDO> PtrBor_InfoDO;
#endif