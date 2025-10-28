#ifndef _SRE_SERVICE_H_
#define _SRE_SERVICE_H_

#include "domain/dto/SaleReturnOrderDTO.h"           // 对应修改退货单的DTO
#include "domain/query/SaleReturnOrderQuery.h"       // 对应导出查询的Query
#include "domain/vo/SaleReturnOrderVO.h"             // 对应响应VO
#include "domain/vo/BaseJsonVO.h"

class SreService {
public:
    // 接口1：修改销售退货单
    StringJsonVO::Wrapper update(const SreUpdateDTO::Wrapper& dto);

    // 接口2：查询简单报表数据（DO→DTO转换）
    std::vector<SreExportSimpleDTO::Wrapper> querySimpleList(const SreExportSimpleQuery::Wrapper& query);

    // 接口3：查询详细报表数据（主表+明细表 DO→DTO转换）
    std::vector<SreExportDetailDTO::Wrapper> queryDetailList(const SreExportDetailQuery::Wrapper& query);
};

#endif // !_SRE_SERVICE_H_