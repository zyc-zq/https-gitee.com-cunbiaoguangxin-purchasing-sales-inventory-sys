#pragma once
#include"../DoInclude.h"
class CostDO :BaseDO
{
	//Ψһ��ʶ
    MYSQL_SYNTHESIZE(string, id, Id);
	//��������
	MYSQL_SYNTHESIZE(string, type, Type);
	//������
	MYSQL_SYNTHESIZE(string, class, Class);
	//����ʱ��
	MYSQL_SYNTHESIZE(string, time, Time);
	//������֧
	MYSQL_SYNTHESIZE(string, iet, Iet);
	//���
	MYSQL_SYNTHESIZE(double,money, Money);
	//��ע
	MYSQL_SYNTHESIZE(string, data, Data);
	//������
	MYSQL_SYNTHESIZE(double, settle, Settle);
	//����״̬
	MYSQL_SYNTHESIZE(int, state, State);
public:
	CostDO() :BaseDO("Cost")
    {
		MYSQL_ADD_FIELD_PK("id", "s", Id);
		MYSQL_ADD_FIELD("type", "s", Type);
		MYSQL_ADD_FIELD("class", "s", Class);
		MYSQL_ADD_FIELD("datetime", "dt",DateTime);
		MYSQL_ADD_FIELD("iet", "s", Iet);
		MYSQL_ADD_FIELD("money", "d", Money);
		MYSQL_ADD_FIELD("data", "s", Data);
		MYSQL_ADD_FIELD("settle", "d", Settle);
		MYSQL_ADD_FIELD("state", "i", State);
    }
};
typedef std::shared_ptr<CostDO> PtrCostDO;
#endif // COST_DO_H