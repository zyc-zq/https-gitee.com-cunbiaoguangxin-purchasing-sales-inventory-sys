#pragma once
#ifndef _SALESINCOMESTATEMENT_DO_
#define _SALESINCOMESTATEMENT_DO_
#include"../DoInclude.h"
class SalesIncomeStatementDO : public BaseDO
{
	MYSQL_SYNTHESIZE(string, id, Id);
public:
	SalesIncomeStatementDO() :BaseDO("SalesIncomeStatementDO")
	{
		MYSQL_ADD_FIELD_PK("id", "s", id);
	}
};
typedef std::shared_ptr<SalesIncomeStatementDO>PreSdrDO;
class SalesIncomeStatementViewDO :public SalesIncomeStatementDO
{





};
typedef std::shared_ptr<SalesIncomeStatementViewDO> PtrSdrViewDO;
#endif