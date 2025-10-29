#include "stdafx.h"
#include "service/DetailReportService.h"
#include "../dao/DetailReportDAO.h"
#include "id/UuidFacade.h"
#include "SimpleDateTimeFormat.h"


DetailReportDTO::Wrapper DetailReportService::selectOne(const DetailReportQuery::Wrapper& query)
{
    // 查询单条数据
    DetailReportDAO dao;
    auto result = dao.selectOne(query); 

    // 如果没有数据，返回空指针
    if (!result)
    {
        return nullptr;
    }

    // 转换数据到DTO
    auto dto = DetailReportDTO::createShared();
    BreInfoDo& sub = *result; // 解引用shared_ptr

    // 主键字段 - 确保ExReportDeDTO有这些成员
    /*ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, id, Id);*/
    // 如果不需要pid字段，可以注释掉下面这行
    // ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, pid, Pid);

    // 业务字段 - 根据实际存在的字段进行映射
    ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, name, Goods);
    // 如果没有spec字段，可以注释掉下面这行
    /*ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, spec, Spec);*/
    
    ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, attr, Attr);
    ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, unit, Unit);
    ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, warehouse, Warehouse);
    ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, price, Price);
    ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, nums, Nums);
    
    ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, discount, Discount);
    ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, dsc, Dsc);
    ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, total, Total);
    ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, tax, Tax);
    ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, tat, Tat);
    ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, tpt, Tpt);
    ZO_STAR_DOMAIN_DO_TO_DTO(dto, sub, data, Data);
 
   
      

    return dto;
}