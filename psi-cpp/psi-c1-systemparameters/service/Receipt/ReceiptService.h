#ifndef _RECEIPTSERVICE_H
#define _RECEIPTSERVICE_H
#pragma once
#include"..\..\domain\dto\Receipt\ReceiptDTO.h"
#include"..\..\domain\query\Receipt\ReceiptQuery.h"
#include"..\..\dao\Receipt\ReceiptDAO.h"
#include "../../../arch-skeleton/Macros.h"
#include"..\..\domain\do\Receipt\ReceiptDO.h"
class ReceiptService
{
public:

//分页查询单据编号
	ReceiptPageDTO::Wrapper listAll(const ReceiptQuery::Wrapper& query);

//新增(获取)单据编号
	std::string addNumber(const ReceiptAddNumberDTO::Wrapper& dot);
//删除单据编号
	bool  removeNumber(const ReceiptgetDTO::Wrapper& dto);


};




#endif // !_RECEIPTSERVICE_H


