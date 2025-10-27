#ifndef _RETURNORDERSERVICE_H_
#define _RETURNORDERSERVICE_H_
#include "../domain/vo/ReturnOrderVO.h"
#include "../domain/dto/ReturnOrderDTO.h"

/**
 * 修改采购退货单服务实现
 */
class returnorderservice
{
public:
	// 修改数据
	bool updateData(const returnorderDetailDTO::Wrapper& dto);
};

#endif // !_RETURNORDERSERVICE_H_

