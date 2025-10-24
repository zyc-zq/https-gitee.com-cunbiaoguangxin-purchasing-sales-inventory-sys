#pragma once
#include "domain/do/Receipt/ReceiptDo.h"
#include"Mapper.h"


class ReceiptMapper : public Mapper<numberDO>
{
public:
	/**
	* ÖØÐ´Ðéº¯Êý
	*/
	numberDO mapper(ResultSet* resultSet)const override
	{
		numberDO data;
		if (!resultSet)
		{
			throw std::invalid_argument("ResultSet is null");
		}
		/**
		* Ó³Éä×Ö¶Î
		*/
		try
		{
			if (!resultSet->isNull("id"))data.setID(resultSet->getUInt64("id"));
			if (!resultSet->isNull("number_type"))data.setNumber_type(resultSet->getString("number_type"));
			if (!resultSet->isNull("create_time"))data.setCreate_time(resultSet->getString("create_time"));
			if (!resultSet->isNull("number"))data.setID(resultSet->getInt("number"));

		}
		catch (const std::exception& e)
		{

		}
		return data;
	}
};