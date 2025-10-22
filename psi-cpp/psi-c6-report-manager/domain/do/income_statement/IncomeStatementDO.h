#pragma once
#ifndef _INCOMESTATEMENT_DO_
#define _INCOMESTATEMENT_DO_
#include"../DoInclude.h"
class IncomeStatementDO : public BaseDO
{
	MYSQL_SYNTHESIZE(string, id, Id);
public:
	IncomeStatementDO() :BaseDO("IncomeStatementDO")
	{
		MYSQL_ADD_FIELD_PK("id", "s", id);
	}
};
typedef std::shared_ptr<IncomeStatementDO>PreSdrDO;
class IncomeStatementViewDO :public IncomeStatementDO
{





};
typedef std::shared_ptr<IncomeStatementViewDO> PtrSdrViewDO;
#endif