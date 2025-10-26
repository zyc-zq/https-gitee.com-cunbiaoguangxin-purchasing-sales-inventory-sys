#pragma once


#ifndef _REVIEWORDER_MAPPER_
#define _REVIEWORDER_MAPPER_

#include "Mapper.h"
#include "../domain/do/getreturnlistDO.h"
/**
 * …Û∫À∂©µ•±Ì◊÷∂Œ∆•≈‰”≥…‰
 */
class ReviewOrderMapper : public Mapper<BreDO>
{
public:
	BreDO mapper(ResultSet* resultSet) const override
	{
		BreDO data;

		cout << "in ReviewMapper resultSet: ";
		cout << resultSet->getString("id") << " ";
		cout << resultSet->getString("source") << " ";
		cout << resultSet->getInt("examine") << endl;

		data.setId(resultSet->getString("id"));
		data.setSource(resultSet->getString("source"));

		data.setExamine(resultSet->getInt("examine"));


		return data;
	}
};

/**
 * …Û∫À∂©µ•±Ì◊÷∂Œ∆•≈‰”≥…‰-¥¥Ω®÷«ƒ‹÷∏’Î∂‘œÛ
 */
class PtrReviewOrderMapper : public Mapper<PtrBreDO>
{
public:
	PtrBreDO mapper(ResultSet* resultSet) const override
	{
		auto data = std::make_shared<BreDO>();

		cout << "in Ptr ReviewMapper resultSet: ";
		cout <<"id "<< resultSet->getString("id") << endl;
		cout <<"source "<< resultSet->getString("source") << endl;
		cout <<"examine "<< resultSet->getInt("examine") << endl;

		data->setId(resultSet->getString("id"));
		data->setSource(resultSet->getString("source"));

		data->setExamine(resultSet->getInt("examine"));
		return data;
	}
};

#endif // !_REVIEWORDER_MAPPER_