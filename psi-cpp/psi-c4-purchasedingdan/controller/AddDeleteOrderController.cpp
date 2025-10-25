#include "stdafx.h"

#include "AddDeleteOrderController.h"
#include "service/AddDeleteServer.h"
#include "domain/vo/AddDeleteOrderVO.h"

AddOrderJsonVO::Wrapper AddDeleteOrderController::execAddOrder(const AddOrderDTO::Wrapper& dto)
{
    AddDeleteServer ads;
    auto jvo = AddOrderJsonVO::createShared();
    auto id = ads.saveData(dto);
    if (id == "") {
        jvo->fail(id);
    }
    else {
        jvo->success(id);
    }
    return jvo;
}

ListJsonVO<String>::Wrapper AddDeleteOrderController::execDeleteOrder(const List<String>& dto)
{
    return {};
}
