#include "SellService.h"

#include"../../dao/SellDAO/SellDAO.h"
#include"../../dao/SellInfoDAO/SellInfoDAO.h"

SellGenerateReturnDTO SellService::getSellGenerateReturn(const oatpp::String& number)
{
	SellDAO selldao;
	SellInfoDAO sellinfodao;
    auto& res = selldao.selectByNumber(number);
    if (res.empty())return SellGenerateReturnDTO();
	auto& selldo = res.front();//不知道这算不算移动构造会不会半路销毁
	//SellDO selldo;
	auto sellinfodos = sellinfodao.selectBySource(selldo.getId());
	SellGenerateReturnDTO dto;
    dto.source = selldo.getSource();//存疑
    dto.frame = selldo.getFrame();
    dto.customer = selldo.getCustomer();
    dto.time = selldo.getTime();
    dto.number = selldo.getNumber();
    dto.total = selldo.getTotal();
    dto.actual = selldo.getActual();
    dto.money = selldo.getMoney();
    dto.cost = selldo.getCost();
    dto.account = selldo.getAccount();
    dto.people = selldo.getPeople();
    dto.logistics = selldo.getLogistics();
    dto.file = selldo.getFile();
    dto.data = selldo.getData();
    dto.more = selldo.getMore();
    dto.examine = selldo.getExamine();
    dto.nucleus = selldo.getNucleus();
    dto.cse = selldo.getCse();
    dto.invoice = selldo.getInvoice();
    dto.check = selldo.getCheck();
    dto.user = selldo.getUser();

    for (auto& tmp : sellinfodos) {
        SellToSreInfoDTO sellinfodo;
        sellinfodo.source = tmp.getSource();
        sellinfodo.goods = tmp.getGoods();
        sellinfodo.attr = tmp.getAttr();
        sellinfodo.unit = tmp.getUnit();
        sellinfodo.warehouse = tmp.getWarehouse();
        sellinfodo.batch = tmp.getBatch();
        sellinfodo.mfd = tmp.getMfd();
        sellinfodo.price = tmp.getPrice();
        sellinfodo.nums = tmp.getNums();
        sellinfodo.serial = tmp.getSerial();
        sellinfodo.discount = tmp.getDiscount();
        sellinfodo.dsc = tmp.getDsc();
        sellinfodo.total = tmp.getTotal();
        sellinfodo.tax = tmp.getTax();
        sellinfodo.tat = tmp.getTat();
        sellinfodo.tpt = tmp.getTpt();
        sellinfodo.data = tmp.getData();
        dto.items->push_back(sellinfodo);
    }
	return dto;
}
