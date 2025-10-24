#include "stdafx.h"
#include "FundsController.h"

AccountDetailJsonVO::Wrapper FundsController::excuteQueryDetail(const String& id)
{
	return{};
}
StringJsonVO::Wrapper FundsController::excuteAdd(const AddAccountDTO::Wrapper& dto)
{
	return{};
}
StringJsonVO::Wrapper FundsController::excuteModify(const AccountDetailDTO::Wrapper& dto)
{
	return{};
}

FundsPageJsonVO::Wrapper FundsController::execQueryFunds(const FundsQuery::Wrapper& query)
{
	return FundsPageJsonVO::Wrapper();
}

ListJsonVO<String>::Wrapper FundsController::execRemoveFund(const List<String>& ids)
{
	return {};
}