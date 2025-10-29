#ifndef _SOR_MAPPER_H_
#define _SOR_MAPPER_H_

#include "Mapper.h"
#include "domain/do/SorDO.h"

/*
实现mapper的映射，将resultSet映射为一个智能指针的对象SorDO
*/
class SorMapper : public Mapper<PtrSorDO> {
public:
	PtrSorDO mapper(ResultSet* resultSet) const override;

};

#endif