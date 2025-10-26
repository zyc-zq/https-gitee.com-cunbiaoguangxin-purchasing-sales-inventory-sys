/*
 Copyright Zero One Star. All rights reserved.

 @Author: awei
 @Date: 2025/10/13 21:38:24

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
#include "PersonnelController.h"
#include "service/Personnel/PersonnelService.h"
#include "ExcelComponent.h"
#include "SimpleDateTimeFormat.h"
// FastDFS需要导入的头
#include "ServerInfo.h"
#include "NacosClient.h"
#include "FastDfsClient.h"

#include "domain/dto/Personnel/PersonnelDTO.h"
#include <regex>

#define SET_VO_FAIL(vo, err_code, err_msg) { \
  (vo)->code = (err_code); \
  (vo)->message = (err_msg); \
  (vo)->data = ""; \
}

// 默认值定义
#define DEFAULT_ORG_ID "DEFAULT_ORG"
#define DEFAULT_SEX "女"

PersonnelListPageJsonVO::Wrapper PersonnelController::executeQueryAll(const PersonnelQuery::Wrapper& query)
{
	return{};
}

PersonnelDetailJsonVO::Wrapper PersonnelController::executeQueryOne(const String& id)
{
	return {};
}



// 定义并空实现
PersonnelJsonVO::Wrapper PersonnelController::executeAddPersonnel(const PersonnelAddDTO::Wrapper& dto)
{
	PersonnelService service;
	auto pvo = PersonnelJsonVO::createShared();

	// ---------- 1. 校验必填字段 ----------
	if (!dto || !dto->name || dto->name->empty() ||
		!dto->number || dto->number->empty())
	{
		SET_VO_FAIL(pvo, 9999, "必填字段缺失：姓名、编号");
		return pvo;
	}

	// ---------- 2. 设置默认组织 ----------
	oatpp::String orgId = dto->orgId;
	if (!orgId || orgId->empty())
	{
		orgId = DEFAULT_ORG_ID;
	}

	// ---------- 3. 设置默认性别 ----------
	oatpp::String sex = dto->sex;
	if (!sex || sex->empty())
	{
		sex = DEFAULT_SEX;
	}

	// ---------- 4. 性别校验 ----------
	if (sex != "男" && sex != "女")
	{
		SET_VO_FAIL(pvo, 9999, "性别字段仅允许为“男”或“女”");
		return pvo;
	}

	// ---------- 5. 编号唯一性 ----------
	if (service.checkNumberExists(dto->number))
	{
		SET_VO_FAIL(pvo, 9999, "人员编号已存在");
		return pvo;
	}

	// ---------- 6. 组织存在性 ----------
	if (!service.checkFrameExists(orgId))
	{
		SET_VO_FAIL(pvo, 9999, "所属组织不存在");
		return pvo;
	}

	// ---------- 7. 联系电话 ----------
	if (dto->tel && !dto->tel->empty())
	{
		try
		{
			int telNum = std::stoi(dto->tel->c_str());
			if (telNum <= 0)
			{
				SET_VO_FAIL(pvo, 9999, "联系电话必须为正整数");
				return pvo;
			}
		}
		catch (...)
		{
			SET_VO_FAIL(pvo, 9999, "联系电话格式错误");
			return pvo;
		}
	}

	// ---------- 8. 身份证 ----------
	if (dto->card && !dto->card->empty())
	{
		std::regex idRegex("^[0-9]{17}[0-9Xx]{1}$");
		std::string cardStr = dto->card->c_str();
		if (!std::regex_match(cardStr, idRegex))
		{
			SET_VO_FAIL(pvo, 9999, "身份证号格式错误：前17位为数字，最后一位可为数字或X");
			return pvo;
		}
	}

	// ---------- 9. 地址与备注 ----------
	if (dto->add && dto->add->size() > 255)
	{
		SET_VO_FAIL(pvo, 9999, "联系地址长度超限");
		return pvo;
	}
	if (dto->data && dto->data->size() > 512)
	{
		SET_VO_FAIL(pvo, 9999, "备注长度超限");
		return pvo;
	}

	// ---------- 10. 调用 Service 层添加 ----------
	// 注意：传入默认补全后的 orgId 与 sex
	auto id = service.addPersonnel(dto);

	pvo->code = 10000;
	pvo->message = "操作成功";
	pvo->data = id;

	return pvo;
}


PersonnelJsonVO::Wrapper PersonnelController::executeModPersonnel(const PersonnelEditDTO::Wrapper& dto)
{
	return {};
}


ListJsonVO<String>::Wrapper PersonnelController::execRemovePeople(const List<String>& ids)
{
	// 定义返回数据对象
	auto jvo = ListJsonVO<String>::createShared();
	// 参数校验
	if (ids->empty())
	{
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}
	// 定义一个Service
	PersonnelService service;
	// 执行数据删除
	if (service.removePeopleByIds(ids)) {
		jvo->success(ids);
	}
	else
	{
		jvo->fail(nullptr);
	}
	// 响应结果
	return jvo;
}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> PersonnelController::execExportPeople(const List<String>& ids)
{
	// 定义一个Service
	PersonnelService service;
	// 查询数据
	auto result = service.exportPeopleToExcel(ids);

	// 将数据写入到Excel中
	auto buff = ExcelComponent().writeVectorToBuff("people",
		[result](ExcelComponent* ex) {
			// 写入表头
			ex->addHeader({
				ZH_WORDS_GETTER("personnel.field.id") ,
				ZH_WORDS_GETTER("personnel.field.name") ,
				ZH_WORDS_GETTER("personnel.field.py") ,
				ZH_WORDS_GETTER("personnel.field.number"),
				ZH_WORDS_GETTER("personnel.field.frame") ,
				ZH_WORDS_GETTER("personnel.field.sex") ,
				ZH_WORDS_GETTER("personnel.field.tel") ,
				ZH_WORDS_GETTER("personnel.field.add"),
				ZH_WORDS_GETTER("personnel.field.card") ,
				ZH_WORDS_GETTER("personnel.field.data") ,
				ZH_WORDS_GETTER("personnel.field.more") 
				});
			// 写入数据
			int row = 2;
			int col = 1;
			for (auto item : *(result.get())) {
				col = 1;
				ex->setCellValue(row, col++, item->id ? (item->id) : "");
				ex->setCellValue(row, col++, item->name ? (item->name) : "");
				ex->setCellValue(row, col++, item->py ? (item->py) : "");
				ex->setCellValue(row, col++, item->number ? (item->number) : "");
				ex->setCellValue(row, col++, item->frame ? (item->frame) : "");
				ex->setCellValue(row, col++, item->sex==0? u8"女": u8"男");
				ex->setCellValue(row, col++, item->tel ? (item->tel) : "");
				ex->setCellValue(row, col++, item->add ? (item->add) : "");
				ex->setCellValue(row, col++, item->card ? (item->card) : "");
				ex->setCellValue(row, col++, item->data ? (item->data) : "");
				ex->setCellValue(row, col++, item->more ? (item->more) : "");
				ex->setRowProperties(row++);
			}
		});

	// 组装下发数据
	const char* charData = reinterpret_cast<const char*>(buff.data());
	auto fstring = String(charData, buff.size());

	// 测试将报表上传到fastdfs
	//ZO_CREATE_DFS_CLIENT_URL(dfs, urlPrefix);
	//string filepath = dfs.uploadFile(charData, buff.size(), "xlsx");

	// 打印文件上传成功后的下载地址
	//string downloadUrl = urlPrefix + filepath;
	//OATPP_LOGD("Multipart", "download url='%s'", downloadUrl.c_str());

	// 创建响应头
	auto response = createResponse(Status::CODE_200, fstring);

	// 设置响应头信息
	std::string filename = "people-" + SimpleDateTimeFormat::format() + ".xlsx";
	response->putHeader("Content-Disposition", "attachment; filename=" + filename);
	response->putHeader(Header::CONTENT_TYPE, " application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

	// 影响成功结果
	return response;
}

StringJsonVO::Wrapper PersonnelController::execImportPeople(std::shared_ptr<IncomingRequest> request)
{
	// 1 初始化
	API_MULTIPART_INIT(container, reader);

	// 2 配置读取器
	API_MULTIPART_CONFIG_MEMO_DEFAULT(reader, -1);

	// 3 读取数据
	request->transferBody(&reader);

	// 打印上传总部分数  ？
	OATPP_LOGD("Multipart", "parts_count=%d", container->count());

	// 4 解析数据
	// 获取文件数据 
	API_MULTIPART_PARSE_FILE_FIELD(container, "filename", file);//与传入的filename参数对应
	if (!file) {
		auto jvo = StringJsonVO::createShared();
		jvo->fail("No uploaded file detected");
		return jvo;
	}
	
	std::vector<std::vector<std::string>> rows;
	try {
		rows = ExcelComponent::readIntoVector(file->data(), file->size(), "people");//sheet名字 people
	}
	catch (const std::exception& e) {
		auto jvo = StringJsonVO::createShared();
		jvo->fail("Excel parsing failed: "+std::string(e.what()));
		return jvo;
	}

	if (rows.empty() || rows.size() < 2) {
		auto jvo = StringJsonVO::createShared();
		jvo->fail("Excel does not contain a sheet named 'people' or the 'people' sheet is empty");
		return jvo;
	}
	
	//转换数据	
	oatpp::List<PersonnelImportDTO::Wrapper> peoplelist = oatpp::List<PersonnelImportDTO::Wrapper>::createShared();
	for (int i = 1; i < rows.size(); i++) {
		auto dto = PersonnelImportDTO::createShared();
		dto->name = rows[i][0];
		dto->py = rows[i][1];
		dto->number = rows[i][2];
		dto->frame = rows[i][3];
		dto->sex = (int8_t)(rows[i][4] == u8"男" ? 1 : 0);
		dto->tel = rows[i][5];
		dto->add = rows[i][6];
		dto->card = rows[i][7];
		dto->data = rows[i][8];
		dto->more = rows[i][9];
		peoplelist->push_back(dto);
	}

	// 定义一个Service
	PersonnelService service;
	auto result = service.importPeopleFromExcel(peoplelist);
	int successCnt = result.first;
	int failCnt = result.second;

	// 5 响应结果
	auto jvo = StringJsonVO::createShared();
	if (successCnt) {
		if (failCnt == 0) {
			jvo->success("Successfully imported "+std::to_string(successCnt)+ " personnel records");
		}
		else {
			jvo->success("Successfully imported " + std::to_string(successCnt) + " personnel records, failed to import " + std::to_string(failCnt) + " personnel records");
		}
	}
	else
		jvo->fail("Failed to import "+std::to_string(failCnt) + " personnel records");

	return jvo;
}
