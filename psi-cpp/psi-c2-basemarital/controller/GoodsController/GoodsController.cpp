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
		//一个都没删除成功，返回空
		jvo->fail(ids);
	}
	else {
		//删除成功了，就返回删除的部分
		jvo->success(ids);
	}

	return jvo;
}

//导入xlsx
StringJsonVO::Wrapper GoodsController::execUploadOne(const std::shared_ptr<IncomingRequest>& request){
	////1.创建读取xlsx的工具,并初始化
	//API_MULTIPART_INIT(container, reader);

	////2.配置读取器
	//API_MULTIPART_CONFIG_MEMO_DEFAULT(reader, -1);

	////3.读取数据
	//request->transferBody(&reader);

	////container->count()，上传部分的数量，看哪里能用得到

	////4.解析数据
	////4.1逐个解析DTO里的字段名，为上传fastdfs和数据库做准备
	////字段是String类型，所以用STR
	//API_MULTIPART_PARSE_FORM_FIELD_STR(container, "filename",filename);
	//API_MULTIPART_PARSE_FORM_FIELD_STR(container, "fileType",fileType);
	//API_MULTIPART_PARSE_FORM_FIELD_STR(container, "saveType",saveType);
	//API_MULTIPART_PARSE_FORM_FIELD_STR(container, "remark",remark);
	////解析文件数据，file就是描述里模型DTO里的，字段名,存储到file里
	////注意: 这里的宏还设置了partfile变量，其为文件本身的名字
	//API_MULTIPART_PARSE_FILE_FIELD(container, "file", file);

	////4.2上传到fastdfs中
	////文件保存路径
	//string filepath = "";
	//
	//if (file) {
	//	//------有文件数据就先上传到fastdfs里-------
	//	
	//	//获取上传的文件名字
	//	string pfn = partfile->getFilename().getValue("");

	//	//判断是否上传了保存是文件的名字，如果都是空，那么就用原来的文件名字
	//	if (!filename || filename.getValue("") == "") filename = pfn;

	//	// 获取文件后缀名
	//	string suffix = "";
	//	//定位.所在的索引
	//	size_t pos = pfn.rfind(".");
	//	//如果有后缀
	//	if (pos != string::npos)
	//		suffix = pfn.substr(pos + 1);
	//	// 上传文件FastDFS
	//	//该宏是为了初始化一个dfs客户端对象，并将dfs服务器的前缀http给搞出来了
	//	ZO_CREATE_DFS_CLIENT_URL(dfs, urlPrefix);
	//	//上传文件到dfs服务器，然后返回文件在服务器的地址
	//	filepath = dfs.uploadFile(file->data(), file->size(), suffix);
	//	// 打印文件上传成功后的下载地址
	//	string downloadUrl = urlPrefix + filepath;
	//	OATPP_LOGD("Multipart", "download url='%s'", downloadUrl.c_str());
	//}

	////4.3处理表单数据，保存到文件数据库，前面已经解析出来了，这里就不解析了
	////构建DTO保存对象
	////不需要文件数据了，只用使用表单数据即可
	//auto fileForm = FileAddFormDTO::createShared();
	//fileForm->filename = filename;
	//fileForm->fileType = fileType;
	//fileForm->saveType = saveType;
	//fileForm->remark = remark;
	////创建服务对象
	//GoodsService service;
	////呼唤服务层保存文件信息到数据库,并接收返回值,判断是否返回成功
	//std::string id = service.importGoodsExcel(fileForm);


	////4.4读取file信息，保存到商品数据库
	////读取file信息
	////读取fastdfs服务器中文件信息，封装成GoodsAddDTO，这里的listDTO数据不够，看能不能使用GoodsAddDTO
	////读取到一条数据，就执行service.addGoods操作
	//auto goodsInfo = GoodsAddDTO::createShared();

	////filepath


	////创建返回对象
	//StringJsonVO::Wrapper jvo;
	////判断文件信息插入数据库，文件内容数据插入数据库状态如何，如果可以的话，还可以加上上传fastdfs最后结果
	////综合三者进行判断返回


	//return jvo;
	return {};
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