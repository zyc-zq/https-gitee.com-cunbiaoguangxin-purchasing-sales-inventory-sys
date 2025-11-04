#pragma once

/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2023/09/18 15:01:29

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
#ifndef _SIMPLEREPORT_DTO_H_
#define _SIMPLEREPORT_DTO_H_

#include "../GlobalInclude.h"
#include OATPP_CODEGEN_BEGIN(DTO)

/**
 * 示例分页传输对象
 */
class SimpleReportDTO : public oatpp::DTO
{
    DTO_INIT(SimpleReportDTO, DTO);
    // 所属组织
    DTO_FIELD(String, frame);
    DTO_FIELD_INFO(frame) {
        info->description = ZH_WORDS_GETTER("bre.field.frame");
    }

    // 供应商
    DTO_FIELD(String, supplier);
    DTO_FIELD_INFO(supplier) {
        info->description = ZH_WORDS_GETTER("bre.field.supplier");
    }

    // 单据时间
    DTO_FIELD(String, time);
    DTO_FIELD_INFO(time) {
        info->description = ZH_WORDS_GETTER("bre.field.time");
    }

    // 单据编号
    DTO_FIELD(String, number);
    DTO_FIELD_INFO(number) {
        info->description = ZH_WORDS_GETTER("bre.field.number");
    }

    // 单据金额
    DTO_FIELD(Float64, total);
    DTO_FIELD_INFO(total) {
        info->description = ZH_WORDS_GETTER("bre.field.total");
    }

    // 实际金额
    DTO_FIELD(Float64, actual);
    DTO_FIELD_INFO(actual) {
        info->description = ZH_WORDS_GETTER("bre.field.actual");
    }

    // 单据收款  是否需要多表联查？？？
    DTO_FIELD(Float64, money);
    DTO_FIELD_INFO(money) {
        info->description = ZH_WORDS_GETTER("bre.field.money");
    }

    // 核销金额  是否需要多表联查？？？  再别的表里吗？
    DTO_FIELD(Float64, money1);
    DTO_FIELD_INFO(money1) {
        info->description = ZH_WORDS_GETTER("bre.field.money1");
    }

    // 单据费用
    DTO_FIELD(Float64, cost);
    DTO_FIELD_INFO(cost) {
        info->description = ZH_WORDS_GETTER("bre.field.cost");
    }

    //关联人员
    DTO_FIELD(String, people);
    DTO_FIELD_INFO(people) {
        info->description = ZH_WORDS_GETTER("bre.field.people");
    }

    // 审核状态
    DTO_FIELD(Int32, examine);
    DTO_FIELD_INFO(examine) {
        info->description = ZH_WORDS_GETTER("bre.field.examine");
    }

    // 核销状态
    DTO_FIELD(Int32, nucleus);
    DTO_FIELD_INFO(nucleus) {
        info->description = ZH_WORDS_GETTER("bre.field.nucleus");
    }

    // 费用状态
    DTO_FIELD(Int32, cse);
    DTO_FIELD_INFO(cse) {
        info->description = ZH_WORDS_GETTER("bre.field.cse");
    }

    // 发票状态
    DTO_FIELD(Int32, invoice);
    DTO_FIELD_INFO(invoice) {
        info->description = ZH_WORDS_GETTER("bre.field.invoice");
    }

    // 核对状态
    DTO_FIELD(Int32, check);
    DTO_FIELD_INFO(check) {
        info->description = ZH_WORDS_GETTER("bre.field.check");
    }

    // 制单人
    DTO_FIELD(String, user);
    DTO_FIELD_INFO(user) {
        info->description = ZH_WORDS_GETTER("bre.field.user");
    }

    // 备注信息
    DTO_FIELD(String, data);
    DTO_FIELD_INFO(data) {
        info->description = ZH_WORDS_GETTER("bre.field.data");
    }
    // 关联一个PayloadDTO负载数据对象
    CC_SYNTHESIZE(const PayloadDTO*, _payload, Payload);
};

/**
 * 示例传输对象
 */
class ExReportSimDTO : public SimpleReportDTO
{
    DTO_INIT(ExReportSimDTO, SimpleReportDTO);
    // 编号
    DTO_FIELD(String, id);
    DTO_FIELD_INFO(id) {
        info->description = ZH_WORDS_GETTER("sample.field.id");
    }
};

/**
 * 示例分页传输对象
 */
class ExReportSimPageDTO : public PageDTO<ExReportSimDTO::Wrapper>
{
    DTO_INIT(ExReportSimPageDTO, PageDTO<ExReportSimDTO::Wrapper>);
};

#include OATPP_CODEGEN_END(DTO)

#endif // !_FILEDTO_H_