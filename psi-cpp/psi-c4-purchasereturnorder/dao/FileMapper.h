#pragma once

#ifndef _FILEMAPPER_H_
#define _FILEMAPPER_H_
#include "Mapper.h"
#include "../domain/do/FileDO.h"

class FileViewMapper : public Mapper<PtrFileViewDO>
{
public:
	PtrFileViewDO mapper(ResultSet* resultSet) const override
	{
		PtrFileViewDO file = std::make_shared<FileViewDO>();
		file->setId(resultSet->getString("id"));
		file->setName(resultSet->getString("name"));
		file->setFileType(resultSet->getString("file_type"));
		file->setSaveType(resultSet->getString("save_type"));
		file->setSavePath(resultSet->getString("save_path"));
		file->setRemark(resultSet->getString("remark"));
		file->setStatus(resultSet->getInt("status"));
		file->setFileTypeName(resultSet->getString("file_type_name"));
		file->setSaveTypeName(resultSet->getString("save_type_name"));
		return file;
	}
};

#endif // !_FILEMAPPER_H_