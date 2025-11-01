#include"stdafx.h"
#include "SorDAO.h"
#include"SorMapper.h"
#include"id/UuidFacade.h"

bool SorDAO::importData(const PayloadDTO& payload,const SorImportDTO::Wrapper& dto,std::string& sor_uuid) {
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
    sor_uuid = uf.genUuid();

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

    return true;
}