#include "OrganizationDAO.h"
bool OrganizationDAO::insertOrganization(const OrganizationDO& organizationDO)
{
    string id = organizationDO.getId();
    string remark = organizationDO.getData();
    int sort = organizationDO.getSort();
    string pid = organizationDO.getPid();
    string name = organizationDO.getName();
    
    if (id.empty() || sort < 0 || pid.empty() || name.empty())
    {
        return false;
    }
    
    char sqlBuffer[1024] = { 0 };
    string sqlTemplate = "INSERT INTO `frame` (`id`,`pid`,`name`,`sort`,`data`) VALUES(`%s`,`%s`,`%s`,`%d`,`%s`)";
    snprintf(
        sqlBuffer,
        sizeof(sqlBuffer),
        sqlTemplate.c_str(),
        id.c_str(),
        pid.c_str(),
        name.c_str(),
        sort,
        remark.c_str()
    );
    
    SqlSession* session = getSqlSession();
    int affectedRows = session->executeUpdate(sqlBuffer);
    return affectedRows > 0;
}

int OrganizationDAO::updataOrganization(const OrganizationDO& organizationDO)
{
    // Check if id is empty
    string id = organizationDO.getId();
    if (id.empty())
    {
        std::cerr << "Organization ID cannot be empty." << std::endl;
        return 0;
    }
    
    try
    {
        // Get values from OrganizationDO
        string pid = organizationDO.getPid();
        string name = organizationDO.getName();
        int sort = organizationDO.getSort();
        string remark = organizationDO.getData();
        
        // Create update SQL statement
        char sqlBuffer[1024] = { 0 };
        string sqlTemplate = "UPDATE `frame` SET `pid`='%s', `name`='%s', `sort`=%d, `Data`='%s' WHERE `id`='%s'";
        
        snprintf(
            sqlBuffer,
            sizeof(sqlBuffer),
            sqlTemplate.c_str(),
            pid.c_str(),
            name.c_str(),
            sort,
            remark.c_str(),
            id.c_str()
        );
        
        // Execute update
        SqlSession* session = getSqlSession();
        int affectedRows = session->executeUpdate(sqlBuffer);
        
        // Log result
        if (affectedRows > 0)
        {
            std::cout << "Organization with ID " << id << " updated successfully." << std::endl;
        }
        else
        {
            std::cout << "No organization found with ID " << id << "." << std::endl;
        }
        
        return affectedRows;
    }
    catch (const std::exception& e)
    {
        std::cerr << "Error updating organization with ID " << id << ": " << e.what() << std::endl;
        return 0;
    }
}

int OrganizationDAO::removeOrganization(const std::string& id)
{
    if (id.empty())
    {
        std::cerr << "Organization ID cannot be empty." << std::endl;
        return 0;
    }
    
    try
    {
        char sqlBuffer[1024] = { 0 };
        string sqlTemplate = "DELETE FROM `frame` WHERE `id`='%s'";
        
        snprintf(
            sqlBuffer,
            sizeof(sqlBuffer),
            sqlTemplate.c_str(),
            id.c_str()
        );
        
        SqlSession* session = getSqlSession();
        int affectedRows = session->executeUpdate(sqlBuffer);
        
        return affectedRows;
    }
    catch (const std::exception& e)
    {
        std::cerr << "Error deleting organization with ID " << id << ": " << e.what() << std::endl;
        return 0;
    }
}