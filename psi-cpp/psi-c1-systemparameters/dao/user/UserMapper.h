#pragma once
/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2025/07/19 15:17:39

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
#ifndef _USERMAPPER_H_
#define _USERMAPPER_H_
#include "Mapper.h"
#include "domain/do/user/UserDO.h"
#include "domain/do/File/FileDO.h"
class UserMapper : public Mapper<PtrUserDO>
{
public:
	PtrUserDO mapper(ResultSet* resultSet) const override
	{
		PtrUserDO userDO = std::make_shared<UserDO>();
		userDO->setId(resultSet->getString("id"));          // 主键id
		userDO->setName(resultSet->getString("name"));      // 用户名称（替换原nickname）
		userDO->setPy(resultSet->getString("py"));          // 拼音信息
		userDO->setTel(resultSet->getString("tel"));        // 手机号码
		userDO->setFrame(resultSet->getString("frame"));    // 所属组织（默认'0'）
		userDO->setRole(resultSet->getString("role"));      // 所属角色
		userDO->setUser(resultSet->getString("user"));      // 登录账号
		userDO->setPwd(resultSet->getString("pwd"));        // 登录密码
		userDO->setToken(resultSet->getString("token"));    // 秘钥信息
		userDO->setExpire(resultSet->getInt("expire"));     // 秘钥时效
		userDO->setData(resultSet->getString("data"));      // 备注信息
		userDO->setMore(resultSet->getString("more"));      // 扩展信息
		userDO->setImg(resultSet->getString("img"));        // 头像关联annex.id
		// 头像文件信息
		if (!userDO->getImg().empty()) {
			PtrFileDO fd = std::make_shared<FileDO>();
			fd->setId(userDO->getImg());               // FileDO.id = annex.id（即user.img）
			fd->setName(resultSet->getString("avatar_name"));    // 附件文件名（annex.name的别名）
			fd->setSavePath(resultSet->getString("avatar_save_path"));  // 附件存储路径（annex.save_path的别名）
			userDO->setFile(fd);  // 将附件信息设置到UserDO
		}

		return userDO;
	}
};
// 整数映射器：将ResultSet结果（单行单列）映射为int
class IntMapper : public Mapper<int>
{
public:
	int mapper(ResultSet* resultSet) const override
	{
		// COUNT(1)查询结果为单行单列，直接读取第一列的整数值
		// 若结果集为空（无匹配记录），返回0（符合COUNT语义）
		if (resultSet->next()) {
			// 读取第一列的整数（假设结果集中只有一列，即COUNT(1)的结果）
			return resultSet->getInt(1); // 注意：ResultSet列索引可能从1开始（取决于底层实现）
		}
		else {
			return 0; // 无记录时返回0
		}
	}
};
#endif // !_USERMAPPER_H_