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
#include "SimpleReportDAO.h"
#include "SimpleReportMapper.h"
#include "domain/do/getreturnlistD0.h"

std::string SimpleReportDAO::queryConditionBuilder(const ExReportSimQuery::Wrapper& query, SqlParams& params)
{
    stringstream sqlCondition;
    sqlCondition << " WHERE 1=1";

    // 所属组织
    if (query->frame) {
        sqlCondition << " AND frame=?";
        SQLPARAMS_PUSH(params, "s", std::string, query->frame.getValue(""));
    }

    // 供应商
    if (query->supplier) {
        sqlCondition << " AND supplier=?";
        SQLPARAMS_PUSH(params, "s", std::string, query->supplier.getValue(""));
    }

    // 单据时间
    if (query->time) {
        sqlCondition << " AND time=?";
        SQLPARAMS_PUSH(params, "s", string, query->time.getValue(""));
    }

    // 单据编号
    if (query->number) {
        sqlCondition << " AND number=?";
        SQLPARAMS_PUSH(params, "s", std::string, query->number.getValue(""));
    }

    // 单据金额
    if (query->total) {
        sqlCondition << " AND total=?";
        SQLPARAMS_PUSH(params, "d", double, query->total.getValue(0.0));
    }

    // 实际金额
    if (query->actual) {
        sqlCondition << " AND actual=?";
        SQLPARAMS_PUSH(params, "d", double, query->actual.getValue(0.0));
    }

    // 单据收款
    if (query->money) {
        sqlCondition << " AND money=?";
        SQLPARAMS_PUSH(params, "d", double, query->money.getValue(0));
    }

    // 核销金额
    if (query->money1) {
        sqlCondition << " AND money1=?";
        SQLPARAMS_PUSH(params, "d", double, query->money1.getValue(0));
    }

    // 单据费用
    if (query->cost) {
        sqlCondition << " AND cost=?";
        SQLPARAMS_PUSH(params, "d", double, query->cost.getValue(0));
    }

    // 关联人员
    if (query->people) {
        sqlCondition << " AND people=?";
        SQLPARAMS_PUSH(params, "s", std::string, query->people.getValue(""));
    }


    // 审核状态
    if (query->examine) {
        sqlCondition << " AND examine=?";
        SQLPARAMS_PUSH(params, "i", int, query->examine.getValue(0));
    }



    // 核销状态
    if (query->nucleus) {
        sqlCondition << " AND nucleus=?";
        SQLPARAMS_PUSH(params, "i", int, query->nucleus.getValue(0));
    }


    // 费用状态
    if (query->cse) {
        sqlCondition << " AND cse=?";
        SQLPARAMS_PUSH(params, "i", int, query->cse.getValue(0));
    }

    // 发票状态
    if (query->invoice) {
        sqlCondition << " AND invoice=?";
        SQLPARAMS_PUSH(params, "i", int, query->invoice.getValue(0));
    }


    // 核对状态
    if (query->check) {
        sqlCondition << " AND 'check'=?";
        SQLPARAMS_PUSH(params, "i", int, query->check.getValue(0));
    }

    

    // 制单人
    if (query->user) {
        sqlCondition << " AND user=?";
        SQLPARAMS_PUSH(params, "s", std::string, query->user.getValue(""));
    }

    // 备注信息
    if (query->data) {
        sqlCondition << " AND data=?";
        SQLPARAMS_PUSH(params, "s", std::string, query->data.getValue(""));
    }

    return sqlCondition.str();
}

uint64_t SimpleReportDAO::count(const ExReportSimQuery::Wrapper& query)
{
    SqlParams params;
    string sql = "SELECT COUNT(*) FROM bre ";
    // 构建查询条件
    sql += queryConditionBuilder(query, params);
    // 执行查询
    return sqlSession->executeQueryNumerical(sql, params);
}

std::list<BreDO> SimpleReportDAO::selectWithPage(const ExReportSimQuery::Wrapper& query)
{
    SqlParams params;
   /* string sql = "SELECT b.id,b.frame,b.supplier,b.time,b.number,b.total,b.actual,b.money,g.money1,b.cost,b.people,b.examine,b.nucleus,b.cse,b.invoice,b.check,b.user,b.data FROM bre b "
        "LEFT JOIN bre_bill g ON b.id=g.id";*/
    
    string sql = "SELECT b.id,b.frame,b.supplier,b.time,b.number,b.total,b.actual,b.money,g.money,b.cost,b.people,b.examine,b.nucleus,b.cse,b.invoice,b.check,b.user,b.data "
        " FROM bre b LEFT JOIN bre_bill g ON b.source = g.pid";  // 关联goods表";
    // 构建查询条件
    sql += queryConditionBuilder(query, params);
    // 构建排序语句
    sql += " ORDER BY IFNULL(b.time, b.id) DESC, id DESC ";
   
   

    //// 方案2：直接按id排序（若无需时间排序）
    //sql += " ORDER BY id DESC ";

    // 构建分页条件
    sql += " LIMIT " + std::to_string(((query->pageIndex - 1) * query->pageSize)) + "," + std::to_string(query->pageSize);

    // 执行查询
    return sqlSession->executeQuery<BreDO>(sql, SimpleReportMapper(), params);
}

//std::list<ExReportSimDO> ExReportSimDAO::selectByNumber(const string& number)
//{
//    string sql = "SELECT id,frame,supplier,time,number,total,actual,arrival,examine,state,people,user,data,create_by,create_time,update_by,update_time FROM ex_report_sim WHERE number LIKE CONCAT('%',?,'%')";
//    return sqlSession->executeQuery<ExReportSimDO>(sql, ExReportSimMapper(), "%s", number);
//}

/*
PtrPurchaseDingDanDO ExReportSimDAO::selectById(std::string id)
{
    string sql = "SELECT id,frame,supplier,time,number,total,actual,arrival,examine,state,people,user,data,create_by,create_time,update_by,update_time FROM ex_report_sim WHERE id=?";
    return sqlSession->executeQueryOne<PtrPurchaseDingDanDO>(sql, PtrExReportSimMapper(), "%s", id);
}*/