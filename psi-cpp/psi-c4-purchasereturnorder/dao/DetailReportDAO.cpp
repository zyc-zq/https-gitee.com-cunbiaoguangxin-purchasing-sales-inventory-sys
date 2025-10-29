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
    string sql = "SELECT COUNT(*) FROM ex_report_sim ";
    // 构建查询条件
    sql += queryConditionBuilder(query, params);
    // 执行查询
    return sqlSession->executeQueryNumerical(sql, params);
}

std::shared_ptr<BreInfoDo> DetailReportDAO::selectOne(const DetailReportQuery::Wrapper& query)
{
    SqlParams params;
    string sql = "SELECT b.id, b.pid, b.goods,g.spec,b.attr, b.unit, b.warehouse,b.price, b.nums, b.discount, b.dsc, b.total,b.tax, b.tat, b.tpt, b.data "
        "g.name AS goods_name "
        "g.spec AS goods_spec"// 从goods表获取name字段
        "FROM bor_info b "        // 主表是bre_info
        "LEFT JOIN goods g ON b.pid = g.id ";  // 关联goods表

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
