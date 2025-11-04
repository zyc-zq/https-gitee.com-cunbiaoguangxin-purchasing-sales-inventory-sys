#pragma once
/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2022/10/25 14:26:52

 Licensed under the Apache License, Version 2.0 (the "License");
 you may not use this file except in compliance with the License.
 You may obtain a copy of the License at

      https://www.apache.org/licenses/LICENSE-2.0

 Unless required by applicable law or agreed to in writing, software
 distributed under the License is distributed on an "AS IS" BASIS,
 WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 See the License for the specific language governing permissions and
 limitations under the License.
*/
#include "stdafx.h"
#include "dao/DetailReportDAO.h"
#include "dao/DetailReportMapper.h"

std::string DetailReportDAO::queryConditionBuilder(const DetailReportQuery::Wrapper& query, SqlParams& params)
{
    stringstream sqlCondition;
    sqlCondition << " WHERE 1=1";

    // 商品名称
    if (query->name) {
        sqlCondition << " AND goods_name=?";
        SQLPARAMS_PUSH(params, "s", std::string, query->name.getValue(""));
    }

    // 规格型号
    if (query->spec) {
        sqlCondition << " AND spec=?";
        SQLPARAMS_PUSH(params, "s", std::string, query->spec.getValue("")); // 改为空字符串默认值
    }

    // 辅助属性
    if (query->attr) {
        sqlCondition << " AND attr=?";
        SQLPARAMS_PUSH(params, "s", std::string, query->attr.getValue(""));
    }

    // 单位
    if (query->unit) {
        sqlCondition << " AND unit=?";
        SQLPARAMS_PUSH(params, "s", std::string, query->unit.getValue(""));
    }

    // 仓库
    if (query->warehouse) {
        sqlCondition << " AND warehouse=?";
        SQLPARAMS_PUSH(params, "s", std::string, query->warehouse.getValue("")); // 改为空字符串默认值
    }

    // 数值类型字段统一使用0.0作为默认值
    auto getDoubleValue = [](auto field) {
        return field ? field.getValue(0.0) : 0.0;
    };

    // 单价
    if (query->price) {
        sqlCondition << " AND price=?";
        SQLPARAMS_PUSH(params, "d", double, getDoubleValue(query->price));
    }

    // 数量
    if (query->nums) {
        sqlCondition << " AND nums=?";
        SQLPARAMS_PUSH(params, "d", double, getDoubleValue(query->nums));
    }

    //// 入库数量
    //if (query->handle) {
    //    sqlCondition << " AND handle=?";
    //    SQLPARAMS_PUSH(params, "d", double, getDoubleValue(query->handle));
    //}

    // 折扣率
    if (query->discount) {
        sqlCondition << " AND discount=?";
        SQLPARAMS_PUSH(params, "d", double, getDoubleValue(query->discount));
    }

    // 折扣额
    if (query->dsc) {
        sqlCondition << " AND dsc=?";
        SQLPARAMS_PUSH(params, "d", double, getDoubleValue(query->dsc));
    }

    // 金额
    if (query->total) {
        sqlCondition << " AND total=?";
        SQLPARAMS_PUSH(params, "d", double, getDoubleValue(query->total));
    }

    // 税率
    if (query->tax) {
        sqlCondition << " AND tax=?";
        SQLPARAMS_PUSH(params, "d", double, getDoubleValue(query->tax));
    }

    // 税额
    if (query->tat) {
        sqlCondition << " AND tat=?";
        SQLPARAMS_PUSH(params, "d", double, getDoubleValue(query->tat));
    }

    // 价税合计
    if (query->tpt) {
        sqlCondition << " AND tpt=?";
        SQLPARAMS_PUSH(params, "d", double, getDoubleValue(query->tpt));
    }

    // 备注信息
    if (query->data) {
        sqlCondition << " AND data=?";
        SQLPARAMS_PUSH(params, "s", std::string, query->data.getValue(""));
    }
    return sqlCondition.str();
}

uint64_t DetailReportDAO::count(const DetailReportQuery::Wrapper& query)
{
    SqlParams params;
    string sql = "SELECT COUNT(*) FROM bre_info ";
    // 构建查询条件
    sql += queryConditionBuilder(query, params);
    // 执行查询
    return sqlSession->executeQueryNumerical(sql, params);
}

std::shared_ptr<BreInfoDo> DetailReportDAO::selectOne(const DetailReportQuery::Wrapper& query)
{
    SqlParams params;
    
    // 修改后的 SQL（添加空格）
    string sql = "SELECT b.id, b.pid, b.goods, g.name AS goods_name, g.spec AS goods_spec, "
        "b.attr, b.unit, b.warehouse, b.price, b.nums, b.discount, b.dsc, "
        "b.total, b.tax, b.tat, b.tpt, b.data "  // 末尾添加空格
        "FROM bre_info b "  // 末尾添加空格
        "LEFT JOIN goods g ON b.pid = g.id";
    


    // 构建查询条件
    sql += queryConditionBuilder(query, params);
    sql += " LIMIT 1";

    // 执行查询
    auto result = sqlSession->executeQuery<std::shared_ptr<BreInfoDo>, PtrExReportDeMapper>(
        sql, PtrExReportDeMapper(), params);

    if (result.empty()) {
        throw std::runtime_error("No record found");
    }
    return result.front();
}
//    std::cout << "=== 详细调试 ===" << std::endl;
//    std::cout << "SQL: " << sql << std::endl;
//   
//    // 1. 先执行原始查询，查看返回的所有数据
//    auto rawResults = sqlSession->executeQuery<std::shared_ptr<BreInfoDo>, PtrExReportDeMapper>(
//        sql, PtrExReportDeMapper(), params);
//    if (rawResults.empty()) {
//        std::cout << "查询返回空结果集!" << std::endl;
//        throw std::runtime_error("No record found");
//    }
//
//    auto& firstRow = rawResults.front();
//    std::cout << "原始结果所有字段:" << std::endl;
//    std::cout << "  name: " << firstRow->getName() << std::endl;
//    std::cout << "  spec: " << firstRow->getSpec() << std::endl;
//
//    // 2. 再执行对象映射
//    auto result = sqlSession->executeQuery<std::shared_ptr<BreInfoDo>, PtrExReportDeMapper>(
//        sql, PtrExReportDeMapper(), params);
//
//    if (result.empty()) {
//        throw std::runtime_error("No record found");
//    }
//
//    auto firstResult = result.front();
//
//    // 3. 检查映射后的对象
//    std::cout << "映射后对象字段值:" << std::endl;
//    std::cout << "  id: " << firstResult->getId() << std::endl;
//    std::cout << "  name: " << firstResult->getName() << std::endl;
//    std::cout << "  spec: " << firstResult->getSpec() << std::endl; // 关联ID
//    
//
//    return firstResult;
//}


