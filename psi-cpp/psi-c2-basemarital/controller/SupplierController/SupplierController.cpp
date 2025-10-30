#include "stdafx.h"
#include "SupplierController.h"
<<<<<<< HEAD
#include "../../service/SuplierService/SuplierService.h"
#include "../ApiDeclarativeServicesHelper.h"
#include "ExcelComponent.h"
#include "SimpleDateTimeFormat.h"
// FastDFS��Ҫ�����ͷ
#include "ServerInfo.h"
#include "NacosClient.h"
#include "FastDfsClient.h"

#include "service/SuplierService/SuplierService.h"
=======
#include "../../service/SupplierService/SupplierService.h"
>>>>>>> origin/c2-supplier_get-chenchen

ListJsonVO<oatpp::web::server::api::ApiController::String>::Wrapper SupplierController::execRemove(const List<String> ids)
{
	//���巵�����ݶ���
	auto jvo = ListJsonVO<String>::createShared();
	//����У��
	if (ids->empty())
	{
		jvo->init(nullptr, RS_PARAMS_INVALID);
		return jvo;
	}
	//����һ��Service
	SupplierService service;
	//ִ������ɾ��
	if (service.removeData(ids)) {
		jvo->success(ids);
	}
	else
	{
		jvo->fail(nullptr);
	}
	return jvo;
}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> SupplierController::executeExport(const SupplierQuery::Wrapper& query)
{
	//����һ��service
	SupplierService service;
	//��ѯ����
	auto result = service.listAll(query);
	//������д�뵽Excel��
	auto buff = ExcelComponent().writeVectorToBuff("supplier",
		[result](ExcelComponent* ex) {
			//д���ͷ
			ex->addHeader({
				 ZH_WORDS_GETTER("supplier.field.id"),
				 ZH_WORDS_GETTER("supplier.field.name"),
				 ZH_WORDS_GETTER("supplier.field.py"),
				 ZH_WORDS_GETTER("supplier.field.number"),
				 ZH_WORDS_GETTER("supplier.field.frame"),
				 ZH_WORDS_GETTER("supplier.field.user"),
				 ZH_WORDS_GETTER("supplier.field.category"),
				 ZH_WORDS_GETTER("supplier.field.rate"),
				 ZH_WORDS_GETTER("supplier.field.bank"),
				 ZH_WORDS_GETTER("supplier.field.account"),
				 ZH_WORDS_GETTER("supplier.field.tax"),
				 ZH_WORDS_GETTER("supplier.field.data"),
				 ZH_WORDS_GETTER("supplier.field.contacts"),
				 ZH_WORDS_GETTER("supplier.field.balance"),
				 ZH_WORDS_GETTER("supplier.field.more")
				});
			//д������
			int row = 2;
			int col = 1;
			for (auto item : *(result->rows.get())) {
				col = 1;
				ex->setCellValue(row, col++, item->id);
				ex->setCellValue(row, col++, item->name);
				ex->setCellValue(row, col++, item->py);
				ex->setCellValue(row, col++, item->number);
				ex->setCellValue(row, col++, item->frame);
				ex->setCellValue(row, col++, item->user);
				ex->setCellValue(row, col++, item->category);
				ex->setCellValue(row, col++, std::to_string(item->rate));
				ex->setCellValue(row, col++, item->bank);
				ex->setCellValue(row, col++, item->account);
				ex->setCellValue(row, col++, item->tax);
				ex->setCellValue(row, col++, item->data);
				ex->setCellValue(row, col++, item->contacts);
				ex->setCellValue(row, col++, std::to_string(item->balance));
				ex->setCellValue(row, col++, item->more);

			}
		});
	//��װ
	const char* charData = reinterpret_cast<const char*>(buff.data());
	auto fstring = String(charData, buff.size());

	//�������ϴ���fastdfs
	ZO_CREATE_DFS_CLIENT_URL(dfs, urlPrefix);
	string filepath = dfs.uploadFile(charData, buff.size(), "xlsx");
	//��ӡ�ļ��ϴ��ɹ�������ص�ַ
	string downloadUrl = urlPrefix + filepath;
	OATPP_LOGD("Multipart", "download url='%s'", downloadUrl.c_str());

	auto response = createResponse(Status::CODE_200, fstring);

	std::string filename = "rp-supplier-" + SimpleDateTimeFormat::format() + ".xlsx";
	response->putHeader("Content-Disposition", "attachment; filename=" + filename);
	response->putHeader(Header::CONTENT_TYPE, "application/vnd.openxmlformats-officedocument.spredsheetml.sheet");

	return response;
}

StringJsonVO::Wrapper SupplierController::executeImport(std::shared_ptr<IncomingRequest> request)
{	
	//��ʼ��
	API_MULTIPART_INIT(container, reader);

	//���ö�ȡ��
	API_MULTIPART_CONFIG_MEMO_DEFAULT(reader, -1);

	//��ȡ����
	request->transferBody(&reader);

	//��ӡ�ϴ��ܲ��ַ���
	OATPP_LOGD("Multipart", "parts_count=%d", container->count());

	API_MULTIPART_PARSE_FILE_FIELD(container, "file", file);
	API_MULTIPART_PARSE_FORM_FIELD_STR(container, "filename", filename);
	string filepath = "";
	if (file)      
	{
		string pfn = partfile->getFilename().getValue("");
		if (!filename || filename.getValue("") == "")filename = pfn;
		string suffix = "";
		size_t pos = pfn.rfind(".");
		if (pos != string::npos)
			suffix = pfn.substr(pos + 1);
		ZO_CREATE_DFS_CLIENT_URL(dfs, urlPrefix);
		filepath = dfs.uploadFile(file->data(), file->size(), suffix);
		string downloadUrl = urlPrefix + filepath;
		OATPP_LOGD("Multipart", "download url='%s'", downloadUrl.c_str());
	}

	if (!file)
	{
		auto jvo = StringJsonVO::createShared();
		jvo->fail("�ļ�Ϊ��");
		return jvo;
	}
	auto excel = ExcelComponent().readIntoVector(file->data(), file->size(), filename);
	SupplierService service;
	bool status = service.Import(excel);

	auto jvo = StringJsonVO::createShared();
	if (status)
	{
		jvo->success(filename.getValue(""));
	}
	else
	{
		jvo->fail("");
	}
	return jvo;
}


StringJsonVO::Wrapper SupplierController::executeAddSupplier(const SupplierAddDTO::Wrapper& dto)
{
	SupplierService sse;
	auto jvo = StringJsonVO::createShared();
	// ��������
	auto id = sse.saveSupplier(dto);

	// ����ɹ�
	if (id != "")
		jvo->success(id);
	else
		jvo->fail({});
	return jvo;
}


StringJsonVO::Wrapper SupplierController::executeupdateSupplier(const SupplierUpdateDTO::Wrapper& dto)
{
	SupplierService sse;
	auto jvo = StringJsonVO::createShared();

	auto bl = sse.updateSupplier(dto);

	if (bl)
		jvo->success("");
	else
		jvo->fail({});
	return jvo;
}

SupplierListPageJsonVO::Wrapper SupplierController::executeQueryAll(const SupplierQuery::Wrapper& query)
{
	// 创建服务对象
	SupplierService service;
	// 调用服务层获取分页数据
	auto pageData = service.listSuppliers(query);

	auto PageJson = SupplierListPageJsonVO::createShared();
	// 判断结果
	if (pageData && pageData->total > 0)
		PageJson->success(pageData);
	else
		PageJson->fail(SupplierListPageDTO::createShared());
	return PageJson;

}

SupplierDetailJsonVO::Wrapper SupplierController::executeQueryDetail(const oatpp::String& name)
{
	SupplierService service;
	auto DetailJson = SupplierDetailJsonVO::createShared();

	// 调用服务层
	auto detail = service.getSupplierDetail(name);

	if (detail)
		DetailJson->success(detail);
	else
		DetailJson->fail(SupplierDetailDTO::createShared());

	return DetailJson;
}