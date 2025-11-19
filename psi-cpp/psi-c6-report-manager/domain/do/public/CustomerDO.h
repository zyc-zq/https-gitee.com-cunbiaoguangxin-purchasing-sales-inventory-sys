#pragma once
#ifndef CUSTOMER_DO_H
#define CUSTOMER_DO_H

#include "../DoInclude.h"

class CustomerDO : public BaseDO
{
    // Ö÷¼üID
    MYSQL_SYNTHESIZE(string, id, Id);
    // ¿Í»§Ãû³Æ
    MYSQL_SYNTHESIZE(string, name, Name);

public:
    CustomerDO() : BaseDO("customer")
    {
        MYSQL_ADD_FIELD_PK("id", "s", id);
        MYSQL_ADD_FIELD("name", "s", name);  // ¿Í»§Ãû³Æ
    }
};
<<<<<<< HEAD
typedef std::shared_ptr<CustomerDO> PtrCustomerDO;
=======

>>>>>>> remotes/origin/c6-v1.0-è€å‡¡å¤«ä¿—å­
#endif // CUSTOMER_DO_H