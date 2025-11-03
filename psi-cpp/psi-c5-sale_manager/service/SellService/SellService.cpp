#include "SellService.h"

#include"../../dao/SellDAO/SellDAO.h"
#include"../../dao/SellInfoDAO/SellInfoDAO.h"

SellGenerateReturnDTO::Wrapper SellService::getSellGenerateReturn(const oatpp::String& number)
{
	SellDAO selldao;
	SellInfoDAO sellinfodao;
    auto& res = selldao.selectByNumber(number);
    if (res.empty())return SellGenerateReturnDTO::Wrapper();
	auto& selldo = res.front();//不知道这算不算移动构造会不会半路销毁
	//SellDO selldo;
	auto sellinfodos = sellinfodao.selectByPid(selldo.getId());
	auto dto = SellGenerateReturnDTO::createShared();
    dto->items = {};
    dto->source = selldo.getSource();//存疑
    dto->frame = selldo.getFrame();
    dto->customer = selldo.getCustomer();
    dto->time = selldo.getTime();
    dto->number = selldo.getNumber();
    dto->total = selldo.getTotal();
    dto->actual = selldo.getActual();
    dto->money = selldo.getMoney();
    dto->cost = selldo.getCost();
    dto->account = selldo.getAccount();
    dto->people = selldo.getPeople();
    dto->logistics = selldo.getLogistics();
    dto->file = selldo.getFile();
    dto->data = selldo.getData();
    dto->more = selldo.getMore();
    dto->examine = selldo.getExamine();
    dto->nucleus = selldo.getNucleus();
    dto->cse = selldo.getCse();
    dto->invoice = selldo.getInvoice();
    dto->check = selldo.getCheck();
    dto->user = selldo.getUser();
    for (auto& tmp : sellinfodos) {
        auto sellinfodto = SellToSreInfoDTO::createShared();
        sellinfodto->source = tmp.getSource();
        sellinfodto->goods = tmp.getGoods();
        sellinfodto->attr = tmp.getAttr();
        sellinfodto->unit = tmp.getUnit();
        sellinfodto->warehouse = tmp.getWarehouse();
        sellinfodto->batch = tmp.getBatch();
        sellinfodto->mfd = tmp.getMfd();
        sellinfodto->price = tmp.getPrice();
        sellinfodto->nums = tmp.getNums();
        sellinfodto->serial = tmp.getSerial();
        sellinfodto->discount = tmp.getDiscount();
        sellinfodto->dsc = tmp.getDsc();
        sellinfodto->total = tmp.getTotal();
        sellinfodto->tax = tmp.getTax();
        sellinfodto->tat = tmp.getTat();
        sellinfodto->tpt = tmp.getTpt();
        sellinfodto->data = tmp.getData();
        dto->items->push_back(sellinfodto);
    }
	return dto;
}
