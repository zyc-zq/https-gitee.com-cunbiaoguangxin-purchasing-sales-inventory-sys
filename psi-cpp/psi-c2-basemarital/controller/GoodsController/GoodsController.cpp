#include "stdafx.h"
#include "GoodsController.h"
#include "../../service/GoodsService/GoodsService.h"
#include "../ApiDeclarativeServicesHelper.h"
#include "ExcelComponent.h"
#include "SimpleDateTimeFormat.h"
// FastDFS需要导入的头
#include "ServerInfo.h"
#include "NacosClient.h"
#include "FastDfsClient.h"

StringJsonVO::Wrapper GoodsController::executeAdd(const GoodsAddDTO::Wrapper& dto)
{
	return StringJsonVO::Wrapper();
}

StringJsonVO::Wrapper GoodsController::executeModify(const GoodsDetailDTO::Wrapper& dto)
{
	return StringJsonVO::Wrapper();
}


ListJsonVO<String>::Wrapper GoodsController::execRemoveGood(const List<String>& ids)
{
	return {};
}

StringJsonVO::Wrapper GoodsController::execUploadOne(const std::shared_ptr<IncomingRequest>& request){
	return {};
};

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> GoodsController::execExportGoods(const GoodsQuery::Wrapper& query)
{
	// 定义一个Service
	GoodsService service;
	// 查询数据
	auto result = service.listAll(query);

	// 将数据写入到Excel中
	auto buff = ExcelComponent().writeVectorToBuff("goods",
		[result](ExcelComponent* ex) {
			// 写入表头
			ex->addHeader({
				ZH_WORDS_GETTER("goods.field.name") ,  //商品名称
				ZH_WORDS_GETTER("goods.field.number") ,  //商品编号
				ZH_WORDS_GETTER("goods.field.specification_model") , //规格型号
				ZH_WORDS_GETTER("goods.field.kinds"), //商品分类
				ZH_WORDS_GETTER("goods.field.brand") , //商品品牌
				ZH_WORDS_GETTER("goods.field.unit") ,  //商品单位
				ZH_WORDS_GETTER("goods.field.code") , //商品条码
				ZH_WORDS_GETTER("goods.field.type"),  //商品类型
				ZH_WORDS_GETTER("goods.field.comment") //备注信息
				});
			// 写入数据
			int row = 2;
			int col = 1;
			for (auto item : *(result->rows.get())) {
				col = 1;
				ex->setCellValue(row, col++, item->name);
				ex->setCellValue(row, col++, item->number);
				ex->setCellValue(row, col++, item->spec);
				ex->setCellValue(row, col++, item->category);
				ex->setCellValue(row, col++, item->brand);
				ex->setCellValue(row, col++, item->unit);
				ex->setCellValue(row, col++, item->code);
				ex->setCellValue(row, col++, std::to_string(item->type));
				ex->setCellValue(row, col, item->data);
				ex->setRowProperties(row++);
			}
		});

	// 组装下发数据
	const char* charData = reinterpret_cast<const char*>(buff.data());
	auto fstring = String(charData, buff.size());

	//// 测试将报表上传到fastdfs
	//ZO_CREATE_DFS_CLIENT_URL(dfs, urlPrefix);
	//string filepath = dfs.uploadFile(charData, buff.size(), "xlsx");
	//// 打印文件上传成功后的下载地址
	//string downloadUrl = urlPrefix + filepath;
	//OATPP_LOGD("Multipart", "download url='%s'", downloadUrl.c_str());

	// 创建响应头
	auto response = createResponse(Status::CODE_200, fstring);

	// 设置响应头信息
	std::string filename = "rp-goods-" + SimpleDateTimeFormat::format() + ".xlsx";
	response->putHeader("Content-Disposition", "attachment; filename=" + filename);
	response->putHeader(Header::CONTENT_TYPE, " application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

	// 影响成功结果
	return response;
}

GoodsListPageJsonVO::Wrapper GoodsController::executeQueryAll(const GoodsQuery::Wrapper& query) {

	return {};
}


GoodsDetailJsonVO::Wrapper GoodsController::executeQueryOne(const oatpp::String& id) {
	
	return {}; 
}

GoodsSpecJsonVO::Wrapper GoodsController::executeGetSpecs(const oatpp::String& id) {
	return {};
}