#include "SorDAO.h"
bool SorDAO::deleteById(const std::string& id)
{
    if (id.empty()) {
        std::cerr << "SorDAO: id is empty string" << std::endl;
        return false;
    }
        std::cout << "SorDAO: Executing delete for id: '" << id << "'" << std::endl;

        SqlParams params;
        std::string sql = "DELETE FROM sor WHERE id = ?";

        // 使用 SQLPARAMS_PUSH 宏安全地添加参数
        SQLPARAMS_PUSH(params, "s", std::string, id);

        // 正确的调用方式
        int affectedRows = sqlSession->executeUpdate(sql, params);

        std::cout << "SorDAO: Affected rows: " << affectedRows << std::endl;
        return affectedRows > 0;
    }


bool SorDAO::approveById(const std::string& id)
{
    if (id.empty()) {
        return false;
    }

    try {
        SqlParams params;
        // 使用 examine 字段表示审核状态，0=未审核，1=已审核
        std::string sql = "UPDATE sor SET examine = 1 WHERE id = ?";

        SQLPARAMS_PUSH(params, "s", std::string, id);

        int affectedRows = sqlSession->executeUpdate(sql, params);
        return affectedRows > 0;
    }
    catch (const std::exception& e) {
        std::cerr << "SorDAO: Approve error: " << e.what() << std::endl;
        return false;
    }
}


bool SorDAO::unapproveById(const std::string& id)
{
    if (id.empty()) {
        return false;
    }

    try {
        SqlParams params;
        // 反审核：将 examine 字段改回 0（未审核）
        std::string sql = "UPDATE sor SET examine = 0 WHERE id = ?";

        SQLPARAMS_PUSH(params, "s", std::string, id);

        int affectedRows = sqlSession->executeUpdate(sql, params);
        return affectedRows > 0;
    }
    catch (const std::exception& e) {
        std::cerr << "SorDAO: Unapprove error: " << e.what() << std::endl;
        return false;
    }
}

bool SorDAO::isOrderApproved(const std::string& id)
{
    if (id.empty()) {
        return false;
    }

    try {
        SqlParams params;
        // 检查订单是否存在且已审核 (examine = 1)
        std::string sql = "SELECT COUNT(*) FROM sor WHERE id = ? AND examine = 1";

        SQLPARAMS_PUSH(params, "s", std::string, id);

        int count = sqlSession->executeQueryNumerical(sql, params);
        return count > 0;
    }
    catch (...) {
        return false;
    }
}