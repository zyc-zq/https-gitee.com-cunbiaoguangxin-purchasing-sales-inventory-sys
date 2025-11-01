#pragma once

#ifndef _ROLE_MAPPER_
#define _ROLE_MAPPER_

#include "Mapper.h"
#include "../../domain/do/Role/RoleDO.h"

/**
 * ½ÇÉ«±í×Ö¶ÎÆ¥ÅäÓ³ÉäÆ÷
 */
class RoleMapper : public Mapper<RoleDO>
{
public:
	RoleDO mapper(ResultSet* resultSet) const override
	{
		RoleDO data;
		data.setId(resultSet->getString(1));
		data.setName(resultSet->getString(2));
		data.setData(resultSet->getString(3));
		data.setRoot(resultSet->getString(4));
		data.setAuth(resultSet->getString(5));
		return data;
	}
};

/**
 *  ½ÇÉ«±í×Ö¶ÎÆ¥ÅäÓ³ÉäÆ÷
 */
class PtrRoleMapper : public Mapper<PtrRoleDO>
{
public:
	PtrRoleDO mapper(ResultSet* resultSet) const override
	{
		auto data = std::make_shared<RoleDO>();
		data->setId(resultSet->getString(1));
		data->setName(resultSet->getString(2));
		data->setData(resultSet->getString(3));
		data->setRoot(resultSet->getString(4));
		data->setAuth(resultSet->getString(5)); 
		return data;
	}
};

/**10/31 É¡Ò»¶¨²»ÒªÉ¾³ı
 * func_perm±í×Ö¶ÎÆ¥ÅäÓ³ÉäÆ÷
 */
class Func_permMapper : public Mapper<Func_permDO>
{
public:
	Func_permDO mapper(ResultSet* resultSet) const override
	{
		Func_permDO data;
		data.setId(resultSet->getString(1));
		data.setMid(resultSet->getString(2));
		data.setName(resultSet->getString(3));
		data.setUrl(resultSet->getString(4));
		data.setSort(resultSet->getString(5));
		data.setIs_enable(resultSet->getString(6));
		data.setRemark(resultSet->getString(7));
		return data;
	}
};

/**10/31 É¡Ò»¶¨²»ÒªÉ¾³ı
 * func_perm±í×Ö¶ÎÆ¥ÅäÓ³ÉäÆ÷
 */
class PtrFunc_permMapper : public Mapper<PtrFunc_permDO>
{
public:
	PtrFunc_permDO mapper(ResultSet* resultSet) const override
	{
		PtrFunc_permDO data = std::make_shared<Func_permDO>();
		data->setId(resultSet->getString(1));
		data->setMid(resultSet->getString(2));
		data->setName(resultSet->getString(3));
		data->setUrl(resultSet->getString(4));
		data->setSort(resultSet->getString(5));
		data->setIs_enable(resultSet->getString(6));
		data->setRemark(resultSet->getString(7));
		return data;
	}
};

/**10/31 É¡Ò»¶¨²»ÒªÉ¾³ı
 * menu±í×Ö¶ÎÆ¥ÅäÓ³ÉäÆ÷
 */
class MenuMapper : public Mapper<MenuDO>
{
public:
	MenuDO mapper(ResultSet* resultSet) const override
	{
		MenuDO data;
		data.setId(resultSet->getString(1));
		data.setPid(resultSet->getString(2));
		data.setName(resultSet->getString(3));
		data.setKey(resultSet->getString(4));
		data.setModel(resultSet->getString(5));
		data.setType(resultSet->getString(6));
		data.setResource(resultSet->getString(7));
		data.setSort(resultSet->getString(8));
		data.setIco(resultSet->getString(9));
		data.setRoot(resultSet->getString(10));
		data.setData(resultSet->getString(11));
		return data;
	}
};

#endif // !_SAMPLE_MAPPER_