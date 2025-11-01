#include"stdafx.h"
#include "SorDAO.h"
#include"SorMapper.h"

bool SorDAO::importData(const PayloadDTO& payload,const SorImportDTO::Wrapper& dto) {
    //SorDO Do;

    UuidFacade uf;
    //uf.genUuid();
    //stringstream sqlCondition;
    //SqlParams params;
    //string sql = "INSERT INTO `sor` ( \
    //    `id`, `customer`, `time`, `number`, `total`, `actual`,\
    //    `people`, `arrival`, `logistics`, `file`, `data`,\
    //    `examine`, `state`, `user` \
    //    ) VALUES( ?,?,?,?,COALESCE(? , ?),?,\
    //    ?,NULLIF(? , ''),?,?,?\
    //    0,0,?";
    //SQLPARAMS_PUSH(params, "s", std::string, uf.genUuid());
    //SQLPARAMS_PUSH(params, "s", std::string, dto->customer);
    //SQLPARAMS_PUSH(params, "s", std::string, dto->time);
    //SQLPARAMS_PUSH(params, "s", std::string, dto->number);
    //SQLPARAMS_PUSH(params, "d", double, dto->total);
    //SQLPARAMS_PUSH(params, "d", double, dto->actual);
    //SQLPARAMS_PUSH(params, "d", double, dto->actual);
    //SQLPARAMS_PUSH(params, "s", std::string, dto->people);
    //SQLPARAMS_PUSH(params, "s", std::string, dto->arrival);
    //SQLPARAMS_PUSH(params, "s", std::string, dto->logistics);
    //SQLPARAMS_PUSH(params, "s", std::string, dto->file);
    //SQLPARAMS_PUSH(params, "s", std::string, dto->data);
    //SQLPARAMS_PUSH(params, "s", std::string, payload.getUsername());
    auto sor_uuid = uf.genUuid();

    std::string insertSorSQL = "INSERT INTO `sor` ( \
        `id`, `customer`, `time`, `number`, `total`, `actual`,\
        `people`, `arrival`, `logistics`, `file`, `data`,\
        `examine`, `state`, `user` \
        ) VALUES( '" + sor_uuid + "','" + dto->customer + "','" + dto->time + "','" + dto->number + "'," + \
        (dto->total ? std::to_string(dto->total) : std::to_string(dto->actual)) + "," + \
        std::to_string(dto->actual) + ",'" + dto->people + "'," +\
        (dto->arrival->empty() ? "NOW()" : "'" + dto->arrival + "'") + ",'" + \
        dto->logistics + "','" + dto->file + "','" + dto->data + "',0,0,'" +\
        payload.getUsername() + "')";
    //cout << insertSorSQL << '\n';
    if (sqlSession->executeUpdate(insertSorSQL) == 0) {
        //sqlSession->rollbackTransaction();
        return false;
    }
    //cout << "sor get\n";
    for (auto& item : (*dto->items)) {
        std::string insertSorInfoSQL = "INSERT INTO `sor_info` (\
        `id`, `pid`, `goods`, `attr`, `unit`, `warehouse`, `price`, `nums`,\
        `discount`, `dsc`, `total`, `tax`, `tat`, `tpt`, `data`\
        ) VALUES( '" + uf.genUuid() + "','" + sor_uuid + "','" + item->goods + "'," + \
        (item->attr->empty() ? "NULL" : "'" + item->attr + "'") + "," + \
        (item->unit->empty() ? "NULL" : "'" + item->unit + "'") + ",'" + \
        item->warehouse + "'," + std::to_string(item->price) + "," + \
        std::to_string(item->nums) + "," + std::to_string(item->discount) + "," + \
        std::to_string(item->dsc ? item->dsc : 0.0000) + "," + \
        std::to_string(item->total ? item->total : 0.0000) + "," + \
        std::to_string(item->tax) + "," + \
        std::to_string(item->tat ? item->tat : 0.0000) + "," + \
        std::to_string(item->tpt ? item->tpt : 0.0000) + "," + \
        (item->data->empty() ? "NULL" : "'" + item->data + "'") + ")";
        if (sqlSession->executeUpdate(insertSorInfoSQL) == 0) {
            //sqlSession->rollbackTransaction();
            return false;
        }
        //cout << "item get\n";
    }
    return true;
}