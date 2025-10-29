#include "stdafx.h"
#include "GoodsController.h"

StringJsonVO::Wrapper GoodsController::executeAdd(const GoodsAddDTO::Wrapper& dto)
{
	return StringJsonVO::Wrapper();
}

StringJsonVO::Wrapper GoodsController::executeModify(const GoodsDetailDTO::Wrapper& dto)
{
	return StringJsonVO::Wrapper();
}

//删除商品（批量）
ListJsonVO<String>::Wrapper GoodsController::execRemoveGood(const List<String>& ids)
{
	//创建返回体
	auto jvo = ListJsonVO<String>::createShared();
	
	if (ids->empty()) {
		//如果传来的参数为空
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}
	//创建服务对象
	GoodsService service;

	//执行删除命令
	if (service.removeGoodsData(ids)) {
		//删除成功
		jvo->success(ids);
	}
	else {
		//没有全部删除就返回失败
		jvo->fail(ids);
	}

	return jvo;
}

//导入商品xlsx
StringJsonVO::Wrapper GoodsController::execUploadOne(const std::shared_ptr<IncomingRequest>& request){
	//1.创建读取xlsx的工具,并初始化
	API_MULTIPART_INIT(container, reader);

	//2.配置读取器
	API_MULTIPART_CONFIG_MEMO_DEFAULT(reader, -1);

	//3.读取数据
	request->transferBody(&reader);

	//container->count()，上传部分的数量，看哪里能用得到
	
	API_MULTIPART_PARSE_FILE_FIELD(container, "file", file);

	//将binary excel转为const char*
	/*auto str = *file.get()*/;
	auto str = file->data();
	std::string Result;

	if (file != nullptr) {
		const char* exceldata = str;
		size_t xlen = file->size();
		
		vector<vector<std::string>> goodsV = ExcelComponent::readIntoVector(exceldata, xlen, ZH_WORDS_GETTER("goodsfile.download.summary"));
		
		//创建服务对象
		GoodsService service;
		//呼唤服务层保存文件信息到数据库,并接收返回值,判断是否返回成功
		Result = service.importExcelGoods(goodsV);
	}

	//创建返回对象
	auto jvo = StringJsonVO::createShared();

	jvo->success("");
	if (Result == "fail")
	jvo->fail("");
	
	return jvo;

};

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> GoodsController::execExportGoods(const GoodsQuery::Wrapper& query)
{
	return {};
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