#include "stdafx.h"  
#include "SuplierService.h"  
#include "../../dao/SuplierDAO/SuplierDAO.h"  
#include "id/UuidFacade.h"  
#include "SimpleDateTimeFormat.h"  

bool SupplierService::removeData(const oatpp::List<oatpp::String>& ids)  
{  
   SupplierDAO dao;  
   std::list<std::string> datas;  
   for (auto one : *ids.get())  
       datas.emplace_back(one.getValue({}));  
   int rows = dao.deleteByIds<SupplierDO>(datas);  
   if (rows == ids->size())  
       return true;  
   return false;  
}  

SupplierPageDTO::Wrapper SupplierService::listAll(const SupplierQuery::Wrapper& query)  
{  
   //构建返回对象  
   auto pages = SupplierPageDTO::createShared();  
   pages->pageIndex = query->pageIndex;  
   pages->pageSize = query->pageSize;  

   //查询数据总条数  
   SupplierDAO dao;  
   uint64_t count = dao.count(query);  
   if (count <= 0)  
   {  
       return pages;  
   }  

   //分页查询数据  
   pages->total = count;  
   pages->calcPages();  
   list<SupplierDO> result = dao.selectWithPage(query);  
   //将DO转换为DTO  
   for (SupplierDO& sub : result)  
   {  
       auto dto = SupplierDTO::createShared();  
       ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, id, Id, name, Name, py, Py, number, Number, 
           frame, Frame, user, User, category, Category, rate, Rate, bank, Bank, account, Account,
           tax, Tax, data, Data, contacts, Contacts, balance, Balance, more, More);
       pages->addData(dto);   
   }
   return pages;  
}

bool SupplierService::Import(const std::vector<std::vector<std::string>>& datas)
{  
    if (datas.size() < 2)
    {
        return false;
    }
   SupplierDO supplierDo;  
   SupplierDAO supplierDao;  
   bool status = true;
   for (auto data : datas)  
   {  
       if (status) {
           status = false;
       }
       else
       {
           int i = 0;
           UuidFacade uf;
           supplierDo.setId(uf.genUuid());
           supplierDo.setName(data[i++]);
           supplierDo.setPy(data[i++]);
           supplierDo.setNumber(data[i++]);
           supplierDo.setFrame(data[i++]);
           supplierDo.setUser(data[i++]);
           supplierDo.setCategory(data[i++]);
           supplierDo.setRate(stof(data[i++]));
       }
       if (!supplierDao.insert(supplierDo))
       {
           return false;
       }
   }  
   return true; 
}