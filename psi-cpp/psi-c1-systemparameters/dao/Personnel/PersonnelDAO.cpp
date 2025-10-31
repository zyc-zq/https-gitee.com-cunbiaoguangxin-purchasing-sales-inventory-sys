#include "stdafx.h"
#include "PersonnelDAO.h"
#include "PersonnelMapper.h"
#include "id/UuidFacade.h"

bool PersonnelDAO::insert(const PersonnelFileDO& one)
{
    SqlSession session;
    std::string sql = R"(
        INSERT INTO people
        (`id`,`name`, `py`, `number`, `frame`, `sex`, `tel`, `add`, `card`, `data`, `more`)
        SELECT ?, ?, ?, ?, f.id, ?, ?, ?, ?, ?, ?
        FROM frame f
        WHERE f.name = ?
    )";
    
    // 构造参数列表
    SqlParams params;
    SQLPARAMS_PUSH(params, "s", std::string, one.getId());
    SQLPARAMS_PUSH(params, "s", std::string, one.getName());
    SQLPARAMS_PUSH(params, "s", std::string, one.getPy());
    SQLPARAMS_PUSH(params, "s", std::string, one.getNumber());
    SQLPARAMS_PUSH(params, "i", int, static_cast<int>(one.getSex()));
    SQLPARAMS_PUSH(params, "s", std::string, one.getTel());
    SQLPARAMS_PUSH(params, "s", std::string, one.getAdd());
    SQLPARAMS_PUSH(params, "s", std::string, one.getCard());
    SQLPARAMS_PUSH(params, "s", std::string, one.getData());
    SQLPARAMS_PUSH(params, "s", std::string, one.getMore());
    SQLPARAMS_PUSH(params, "s", std::string, one.getFrame());
    int result = session.executeUpdate(sql, params);
    return result > 0;
}

bool PersonnelDAO::updateById(const std::shared_ptr<PersonnelFileDO>& po)
{
    SqlSession session;
    std::string sql = R"(
        UPDATE people
        SET name=?, py=?, number=?, frame=?, sex=?, tel=?, add=?, card=?, data=?, more=?
        WHERE id=?
    )";

    SqlParams params;
    SQLPARAMS_PUSH(params, "s", std::string, po->getName());
    SQLPARAMS_PUSH(params, "s", std::string, po->getPy());
    SQLPARAMS_PUSH(params, "s", std::string, po->getNumber());
    SQLPARAMS_PUSH(params, "s", std::string, po->getFrame());
    SQLPARAMS_PUSH(params, "i", int, static_cast<int>(po->getSex()));
    SQLPARAMS_PUSH(params, "s", std::string, po->getTel());
    SQLPARAMS_PUSH(params, "s", std::string, po->getAdd());
    SQLPARAMS_PUSH(params, "s", std::string, po->getCard());
    SQLPARAMS_PUSH(params, "s", std::string, po->getData());
    SQLPARAMS_PUSH(params, "s", std::string, po->getMore());
    SQLPARAMS_PUSH(params, "s", std::string, po->getId());

    int result = session.executeUpdate(sql, params);
    return result > 0;
}

bool PersonnelDAO::existsByNumber(const oatpp::String& number)
{
    if (!number || number->empty()) return false;
    SqlSession session;
    std::string sql = "SELECT COUNT(*) FROM people WHERE `number`=?";

    SqlParams params;
    SQLPARAMS_PUSH(params, "s", std::string, number->c_str());
    uint64_t count = session.executeQueryNumerical(sql, params);
    return count > 0;
}

PtrPersonnelFileDO PersonnelDAO::selectById(const string& id)
{
    std::string sql = R"(
        SELECT 
            p.`id`,
            p.`name`,
            p.`py`,
            p.`number`,
            f.`name` AS `frame`,
            p.`sex`,
            p.`tel`,
            p.`add`,
            p.`card`,
            p.`data`,
            p.`more`
        FROM people p
        LEFT JOIN frame f ON p.`frame` = f.`id`
        WHERE p.`id` = ?
    )";
    return sqlSession->executeQueryOne<PtrPersonnelFileDO>(sql, PtrPersonnelFileMapper(), "%s", id);
}


bool PersonnelDAO::deleteById(const string& id)
{
    string sql = "DELETE FROM people WHERE `id`=?";
    return sqlSession->executeUpdate(sql, "%s", id);
}

bool PersonnelDAO::insert(const std::shared_ptr<PersonnelFileDO>& po)
{
    if (!po) return false;
    return insert(*po); // 调用上面的重载
}

bool PersonnelDAO::existsById(const oatpp::String& id)
{
    if (!id || id->empty()) return false;
    SqlSession session;
    std::string sql = "SELECT COUNT(*) FROM people WHERE `id`=?";

    SqlParams params;
    SQLPARAMS_PUSH(params, "s", std::string, id->c_str());
    uint64_t count = session.executeQueryNumerical(sql, params);
    return count > 0;
}

bool PersonnelDAO::isFrameExist(const oatpp::String& frame)
{
    if (!frame || frame->empty()) return false;
    SqlSession session;
    std::string sql = "SELECT COUNT(*) FROM frame WHERE `name`=?";

    SqlParams params;
    SQLPARAMS_PUSH(params, "s", std::string, frame->c_str());
    uint64_t count = session.executeQueryNumerical(sql, params);
    return count > 0;
}
