#ifndef _RETURNORDERCHECKMAPPER_H_
#define _RETURNORDERCHECKMAPPER_H_

#include "Mapper.h"
#include "../domain/do/ReturnorderInfoDO.h"

/**
 * 采购退货单详情字段匹配映射
 */
class BreMapper : public Mapper<BreInfoDo>
{
public:
	BreInfoDo mapper(ResultSet* resultSet) const override
	{
		BreInfoDo DATA;
		DATA.setId(resultSet->getString("id"));
		DATA.setPid(resultSet->getString("pid"));
		DATA.setSource(resultSet->getString("source"));
		DATA.setGoods(resultSet->getString("goods"));
		DATA.setAttr(resultSet->getString("attr"));
		DATA.setUnit(resultSet->getString("unit"));
		DATA.setWarehouse(resultSet->getString("warehouse"));
		DATA.setBatch(resultSet->getString("batch"));
		DATA.setMfd(resultSet->getString("mfd"));
		DATA.setPrice(resultSet->getDouble("price"));
		DATA.setNums(resultSet->getDouble("nums"));
		DATA.setSerial(resultSet->getString("serial"));
		DATA.setDiscount(resultSet->getDouble("discount"));
		DATA.setDsc(resultSet->getDouble("dsc"));
		DATA.setTotal(resultSet->getDouble("total"));
		DATA.setTax(resultSet->getDouble("tax"));
		DATA.setTat(resultSet->getDouble("tat"));
		DATA.setTpt(resultSet->getDouble("tpt"));
		DATA.setData(resultSet->getString("data"));
		return DATA;
	}
};
#endif // _RETURNCHECKMAPPER_H_