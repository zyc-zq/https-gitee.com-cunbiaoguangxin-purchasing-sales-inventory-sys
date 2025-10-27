#include"SuplierService.h"
#include "id/UuidFacade.h"
#include "domain/do/SupplierDO.h"
#include "dao/SuplierDAO/SuplierDAO.h"
std::string SupplierService::saveSupplier(const SupplierAddDTO::Wrapper& dto)
{
  // 生成uuid
  UuidFacade uf;
  auto id = uf.genUuid();

  // dto 转换成do
  SupplierDO sdo; 

  sdo.setId(id);

  if (dto->name) sdo.setName(dto->name.getValue({})); 
  if (dto->number) sdo.setNumber(dto->number.getValue({})); 
  if (dto->category) sdo.setCategory(dto->category.getValue({})); 
  if (dto->rate) sdo.setRate(dto->rate.getValue({})); 
  if (dto->bank) sdo.setBank(dto->bank.getValue({})); 
  if (dto->account) sdo.setAccount(dto->account.getValue({})); 
  if (dto->tax) sdo.setTax(dto->tax.getValue({})); 
  if (dto->data) sdo.setData(dto->data.getValue({})); 
  if (dto->contacts) sdo.setContacts(dto->contacts.getValue({}));

  // 保存数据
  SupplierDAO sd;
  if (sd.insert(sdo)) return id;
  return "";
}