#pragma once
#pragma once
#ifndef _SELL_VIEW_DO_
#define _SELL_VIEW_DO_
#include "DoInclude.h"
#include "domain/query/SellQuery.h"  
#include "domain/do/SellInfoDO.h"

//   这里为了避免未定义问题实现了SellDO和SellInfoDO，将下面两个类删除再#include你们实现的就行，替换时最后面有注意事项
class SellDO : public BaseDO {
public:
    // 销售单ID
    MYSQL_SYNTHESIZE(string, id, Id);
    // 关联单据
    MYSQL_SYNTHESIZE(string, source, Source);
    // 所属组织
    MYSQL_SYNTHESIZE(string, frame, Frame);
    // 客户
    MYSQL_SYNTHESIZE(string, customer, Customer);
    // 单据时间
    MYSQL_SYNTHESIZE(string, time, Time);
    // 单据编号
    MYSQL_SYNTHESIZE(string, number, Number);
    // 单据金额
    MYSQL_SYNTHESIZE(double, total, Total);
    // 实际金额
    MYSQL_SYNTHESIZE(double, actual, Actual);
    // 实付金额
    MYSQL_SYNTHESIZE(double, money, Money);
    // 单据费用
    MYSQL_SYNTHESIZE(double, cost, Cost);
    // 结算账户
    MYSQL_SYNTHESIZE(string, account, Account);
    // 关联人员
    MYSQL_SYNTHESIZE(string, people, People);
    // 物流信息
    MYSQL_SYNTHESIZE(string, logistics, Logistics);
    // 单据附件
    MYSQL_SYNTHESIZE(string, file, File);
    // 备注信息
    MYSQL_SYNTHESIZE(string, data, Data);
    // 扩展信息
    MYSQL_SYNTHESIZE(string, more, More);
    // 审核状态（0未审核/1已审核）
    MYSQL_SYNTHESIZE(int, examine, Examine);
    // 核销状态
    MYSQL_SYNTHESIZE(int, nucleus, Nucleus);
    // 费用状态
    MYSQL_SYNTHESIZE(int, cse, Cse);
    // 发票状态
    MYSQL_SYNTHESIZE(int, invoice, Invoice);
    // 核对状态
    MYSQL_SYNTHESIZE(int, check, Check);
    // 制单人
    MYSQL_SYNTHESIZE(string, user, User);
public:
    SellDO() : BaseDO("sell")
    {
        MYSQL_ADD_FIELD_PK("id", "s", id);
        MYSQL_ADD_FIELD("source", "s", source);
        MYSQL_ADD_FIELD("frame", "s", frame);
        MYSQL_ADD_FIELD("customer", "s", customer);
        MYSQL_ADD_FIELD("time", "dt", time);
        MYSQL_ADD_FIELD("number", "s", number);
        MYSQL_ADD_FIELD("total", "d", total);
        MYSQL_ADD_FIELD("actual", "d", actual);
        MYSQL_ADD_FIELD("money", "d", money);
        MYSQL_ADD_FIELD("cost", "d", cost);
        MYSQL_ADD_FIELD("account", "s", account);
        MYSQL_ADD_FIELD("people", "s", people);
        MYSQL_ADD_FIELD("logistics", "s", logistics);
        MYSQL_ADD_FIELD("file", "s", file);
        MYSQL_ADD_FIELD("data", "s", data);
        MYSQL_ADD_FIELD("more", "s", more);
        MYSQL_ADD_FIELD("examine", "i", examine);
        MYSQL_ADD_FIELD("nucleus", "i", nucleus);
        MYSQL_ADD_FIELD("cse", "i", cse);
        MYSQL_ADD_FIELD("invoice", "i", invoice);
        MYSQL_ADD_FIELD("check", "i", check);
        MYSQL_ADD_FIELD("user", "s", user);
    }
};

/*
* 重复定义，建议使用 domain/do/SellInfoDO.h 文件
* 
class SellInfoDO : public BaseDO {
    // 明细ID（主键）
    MYSQL_SYNTHESIZE(string, id, Id);
    // 所属销售单ID（关联 sell 表的 id）
    MYSQL_SYNTHESIZE(string, pid, Pid);
    // 关联的商品ID
    MYSQL_SYNTHESIZE(string, goods, Goods);
    // 商品辅助属性（如规格、颜色）
    MYSQL_SYNTHESIZE(string, attr, Attr);
    // 计量单位
    MYSQL_SYNTHESIZE(string, unit, Unit);
    // 所属仓库
    MYSQL_SYNTHESIZE(string, warehouse, Warehouse);
    // 商品批次号
    MYSQL_SYNTHESIZE(string, batch, Batch);
    // 生产日期
    MYSQL_SYNTHESIZE(string, mfd, Mfd);
    // 销售单价
    MYSQL_SYNTHESIZE(double, price, Price);
    // 销售数量
    MYSQL_SYNTHESIZE(double, nums, Nums);
    // 商品序列号（多个用逗号分隔）
    MYSQL_SYNTHESIZE(string, serial, Serial);
    // 折扣率（百分比）
    MYSQL_SYNTHESIZE(double, discount, Discount);
    // 折扣金额
    MYSQL_SYNTHESIZE(double, dsc, Dsc);
    // 明细总金额（未折扣）
    MYSQL_SYNTHESIZE(double, total, Total);
    // 税率（百分比）
    MYSQL_SYNTHESIZE(double, tax, Tax);
    // 税额
    MYSQL_SYNTHESIZE(double, tat, Tat);
    // 价税合计（折扣后）
    MYSQL_SYNTHESIZE(double, tpt, Tpt);
    // 备注信息
    MYSQL_SYNTHESIZE(string, data, Data);
public:
    // 构造函数：指定对应的数据表名 "sell_info"，并映射所有字段
    SellInfoDO() : BaseDO("sell_info")
    {
        MYSQL_ADD_FIELD_PK("id", "s", id);       // 主键字段：id（字符串类型）
        MYSQL_ADD_FIELD("pid", "s", pid);        // 外键：所属销售单ID
        MYSQL_ADD_FIELD("goods", "s", goods);    // 商品ID
        MYSQL_ADD_FIELD("attr", "s", attr);      // 辅助属性
        MYSQL_ADD_FIELD("unit", "s", unit);      // 单位
        MYSQL_ADD_FIELD("warehouse", "s", warehouse); // 仓库
        MYSQL_ADD_FIELD("batch", "s", batch);    // 批次号
        MYSQL_ADD_FIELD("mfd", "dt", mfd);       // 生产日期（日期类型）
        MYSQL_ADD_FIELD("price", "d", price);    // 单价（小数类型）
        MYSQL_ADD_FIELD("nums", "d", nums);      // 数量（小数类型）
        MYSQL_ADD_FIELD("serial", "s", serial);  // 序列号
        MYSQL_ADD_FIELD("discount", "d", discount); // 折扣率
        MYSQL_ADD_FIELD("dsc", "d", dsc);        // 折扣金额
        MYSQL_ADD_FIELD("total", "d", total);    // 明细总金额
        MYSQL_ADD_FIELD("tax", "d", tax);        // 税率
        MYSQL_ADD_FIELD("tat", "d", tat);        // 税额
        MYSQL_ADD_FIELD("tpt", "d", tpt);        // 价税合计
        MYSQL_ADD_FIELD("data", "s", data);      // 备注
    }
};


// 注意事项：：注意这里的智能指针类型名称为  PtrSellInfoDO 和 PtrSellDO，如果名字有冲突，请自行修改
typedef std::shared_ptr<SellInfoDO> PtrSellInfoDO;
*/
typedef std::shared_ptr<SellDO> PtrSellDO;


class SellViewDO : public SellDO, public SellInfoDO {
public:

    // 1. 客户相关（列表/报表场景需用）
    MYSQL_SYNTHESIZE(string, customerName, CustomerName); // 客户ID对应的客户名称（关联customer表）

    // 2. 仓库相关（报表场景需用）
    MYSQL_SYNTHESIZE(string, warehouseName, WarehouseName); // 仓库ID对应的仓库名称（关联warehouse表）

    // 3. 商品明细（详情/报表场景需用）
    MYSQL_SYNTHESIZE(std::vector<PtrSellInfoDO>, items, Items); // 商品明细列表（关联sell_info表）

    // 4. 状态名称（所有场景可能需用）
    MYSQL_SYNTHESIZE(string, examineStatusName, ExamineStatusName); // 审核状态编码对应的名称（关联examine_dict表）

public:
    // 构造函数：复用父类SellDO的构造（自动关联sell表字段）
    SellViewDO() : SellDO() {}

    //// 便捷构造：从主表DO初始化，快速填充核心字段
    //explicit SellViewDO(PtrSellDO mainDO) {
    //  if (mainDO) {
    //        this->id = mainDO->id;
    //        this->number = mainDO->number;
    //        this->customer = mainDO->customer;
    //        this->time = mainDO->time;
    //        this->total = mainDO->total;
    //        this->examine = mainDO->examine;
    //        // ... 其他主表字段按需复制（根据SellDO的实际字段补充）
    //    }
    //}
};

// 定义一个用户实体的智能指针
typedef std::shared_ptr<SellViewDO> PtrSellViewDO;

#endif // !_SELL_VIEW_DO_