#pragma once
#include "DoInclude.h"

/**
 * ���۵����ݶ���SellDO��

 *
 * 瀵瑰簲鏁版嵁搴撹〃锛歴ell
 * 鐢ㄤ簬灏佽閿€鍞崟鐨勫熀纭€淇℃�?
 */
class SellDO : public BaseDO {
    // 字段定义（与数据库字段一一对应�?
    // 閿€鍞崟ID锛堜富閿級
    MYSQL_SYNTHESIZE(std::string, id, Id);
    // 鍏宠仈鍗曟嵁
    MYSQL_SYNTHESIZE(std::string, source, Source);
    // 所属组�?
    MYSQL_SYNTHESIZE(std::string, frame, Frame);
    // 瀹㈡�?
    MYSQL_SYNTHESIZE(std::string, customer, Customer);
    // 鍗曟嵁鏃堕棿
    MYSQL_SYNTHESIZE(std::string, time, Time);
    // 鍗曟嵁缂栧彿
    MYSQL_SYNTHESIZE(std::string, number, Number);
    // 鍗曟嵁閲戦
    MYSQL_SYNTHESIZE(double, total, Total);
    // 瀹為檯閲戦
    MYSQL_SYNTHESIZE(double, actual, Actual);
    // 瀹炴敹閲戦
    MYSQL_SYNTHESIZE(double, money, Money);
    // 鍗曟嵁璐圭敤
    MYSQL_SYNTHESIZE(double, cost, Cost);
    // 缁撶畻璐︽埛
    MYSQL_SYNTHESIZE(std::string, account, Account);
    // 鍏宠仈浜哄憳
    MYSQL_SYNTHESIZE(std::string, people, People);
    // 鐗╂祦淇℃伅
    MYSQL_SYNTHESIZE(std::string, logistics, Logistics);
    // 鍗曟嵁闄勪欢
    MYSQL_SYNTHESIZE(std::string, file, File);
    // ��ע��Ϣ
    MYSQL_SYNTHESIZE(std::string, data, Data);
    // ��չ��Ϣ
    MYSQL_SYNTHESIZE(std::string, more, More);
    // ���״̬��0:δ��� | 1:����ˣ�
    MYSQL_SYNTHESIZE(int, examine, Examine);
    // ����״̬��0��δ����|1�����ֺ���|2���Ѻ�����
    MYSQL_SYNTHESIZE(int, nucleus, Nucleus);
    // 费用状态（0：未结算|1：部分结算|2：已结算|3：无需结算�?
    MYSQL_SYNTHESIZE(int, cse, Cse);
    // 鍙戠エ鐘舵€侊紙0锛氭湭寮€鍙戠エ|1锛氶儴鍒嗗紑绁▅2锛氬凡寮€绁�?锛氭棤闇€寮€鍏凤級
    MYSQL_SYNTHESIZE(int, invoice, Invoice);
    // 核对状态（0：未核对|1：已核对�?
    MYSQL_SYNTHESIZE(int, check, Check);
    // 制单�?
    MYSQL_SYNTHESIZE(std::string, user, User);

public:
    // 鏋勯€犲嚱鏁帮紝缁戝畾琛ㄥ悕 sell
    SellDO() : BaseDO("sell") {
        MYSQL_ADD_FIELD_PK("id", "s", id);
        MYSQL_ADD_FIELD("source", "s", source);
        MYSQL_ADD_FIELD_NULLABLE("frame", "s", frame, false);
        MYSQL_ADD_FIELD_NULLABLE("customer", "s", customer, false);
        MYSQL_ADD_FIELD_NULLABLE("`time`", "dt", time, false);
        MYSQL_ADD_FIELD_NULLABLE("`number`", "s", number, false);
        MYSQL_ADD_FIELD_NULLABLE("total", "d", total, false);
        MYSQL_ADD_FIELD_NULLABLE("actual", "d", actual, false);
        MYSQL_ADD_FIELD_NULLABLE("money", "d", money, false);
        MYSQL_ADD_FIELD_NULLABLE("cost", "d", cost, false);
        MYSQL_ADD_FIELD("account", "s", account);
        MYSQL_ADD_FIELD("people", "s", people);
        MYSQL_ADD_FIELD("logistics", "s", logistics);
        MYSQL_ADD_FIELD("file", "s", file);
        MYSQL_ADD_FIELD("data", "s", this->data);
        MYSQL_ADD_FIELD("more", "s", more);
        MYSQL_ADD_FIELD_NULLABLE("examine", "ui", examine, false);
        MYSQL_ADD_FIELD_NULLABLE("nucleus", "ui", nucleus, false);
        MYSQL_ADD_FIELD_NULLABLE("cse", "ui", cse, false);
        MYSQL_ADD_FIELD_NULLABLE("invoice", "ui", invoice, false);
        MYSQL_ADD_FIELD_NULLABLE("`check`", "ui", check, false);
        MYSQL_ADD_FIELD_NULLABLE("`user`", "s", user, false);
    }
};

class SaleOrderViewDO : public SellDO {
    // 商品名称集合（前端展示用�?
    MYSQL_SYNTHESIZE(std::vector<std::string>, goodsNames, GoodsNames);
};

typedef std::shared_ptr<SellDO> PtrSellDO;
