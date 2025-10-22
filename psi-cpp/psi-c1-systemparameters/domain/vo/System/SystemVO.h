
#pragma once
/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2023/10/13 21:38:24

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
#ifndef _SYSTEMVO_H_
#define _SYSTEMVO_H_

#include "../../GlobalInclude.h"

#include "domain/dto/System/SystemDTO.h"

#include OATPP_CODEGEN_BEGIN(DTO)


// 查询时的模型
class SystemRespJsonVO : public JsonVO<oatpp::Vector<oatpp::Object<SystemDetailDTO>>> {
    DTO_INIT(SystemRespJsonVO, JsonVO<oatpp::Vector<oatpp::Object<SystemDetailDTO>>>);
    
};

// 保存时的模型
class SystemPutJsonVO : public JsonVO<oatpp::Vector<oatpp::Object<SystemPutDTO>>> {
    DTO_INIT(SystemPutJsonVO, JsonVO<oatpp::Vector<oatpp::Object<SystemPutDTO>>>);
};

 

#include OATPP_CODEGEN_END(DTO)

#endif // !_SYSTEMVO_H_