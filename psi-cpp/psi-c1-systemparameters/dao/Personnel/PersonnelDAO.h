#pragma once
/*
 Licensed under the Apache License, Version 2.0 (the "License");
 you may not use this file except in compliance with the License.
 You may obtain a copy of the License at

	  https://www.apache.org/licenses/LICENSE-2.0

 Unless required by applicable law or agreed to in writing, software
 distributed under the License is distributed on an "AS IS" BASIS,
 WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 See the License for the specific language governing permissions and
 limitations under the License.
*/
#ifndef _PERSONNEL_DAO_
#define _PERSONNEL_DAO_
#include "BaseDAO.h"
#include "domain/do/Personnel/PersonnelDO.h"

/**
 * 人员管理数据库操作实现
 */
class PersonnelDAO : public BaseDAO
{
public:
	// 新增数据
	bool insert(const PersonnelFileDO& one);
	// 通过id查询数据
	PtrPersonnelFileDO selectById(const string& id);
	// 通过ID删除数据
	bool deleteById(const string& id);

	// 新增人员实现
	bool insert(const std::shared_ptr<PersonnelFileDO>& po);
	
	bool updateById(const std::shared_ptr<PersonnelFileDO>& po);
	
	bool existsByNumber(const oatpp::String& number);

	//id是否存在
	bool existsById(const oatpp::String& id);

	//frame是否存在
	bool isFrameExist(const oatpp::String& frame);
};




#endif // !_PERSONNEL_DAO_
