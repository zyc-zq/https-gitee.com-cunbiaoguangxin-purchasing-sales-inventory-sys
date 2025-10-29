#ifndef _SUPPLIER_DAO_H
#define _SUPPLIER_DAO_H

#include"BaseDAO.h"
#include"domain/do/SupplierDO.h"

/*
  操作Suplier表的dao
*/
class SupplierDAO : public BaseDAO
{
public:

  // 做数据校验需要的
  PtrSupplierDO selectByUser(const std::string& user);
};


#endif // !_SUPLIER_DAO_H
