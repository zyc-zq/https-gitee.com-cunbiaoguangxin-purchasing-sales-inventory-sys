#pragma once
#ifndef _SUPPLIER_SURVIER_H
#define _SUPPLIER_SURVIER_H

#include "domain/dto/SupplierDTO/SupplierDTO.h"
class SupplierService {

public:
  // 添加供应商
  std::string saveSupplier(const SupplierAddDTO::Wrapper& dto);
  bool updateSupplier(const SupplierUpdateDTO::Wrapper& dto);
};


#endif // !_SUPPLIER_SURVIER_H
