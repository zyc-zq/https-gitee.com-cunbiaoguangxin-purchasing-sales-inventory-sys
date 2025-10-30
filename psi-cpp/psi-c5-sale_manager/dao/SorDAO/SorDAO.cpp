#include "SorDAO.h"
bool SorDAO::deleteById(const std::string& id)
{
    if (id.empty()) {
        return false; // 防御性编程：空ID不执行SQL
    }

    // 假设销售订单主表名为 `salenote`，请根据实际表名调整
    std::string sql = R"(DELETE FROM salenote WHERE id = ?)";

    // 执行SQL更新（删除属于更新类操作）
    int affectedRows = sqlSession->executeUpdate(sql, id.c_str());

    return affectedRows > 0;
}