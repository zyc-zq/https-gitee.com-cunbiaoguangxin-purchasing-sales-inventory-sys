#include "stdafx.h"
#include "PersonnelController.h"

ListJsonVO<String>::Wrapper PersonnelController::execRemovePeople(const List<String>& ids)
{
	return {};
}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> PersonnelController::execExportPeople(const List<String>& ids)
{
	auto response = createResponse(Status::CODE_200, "hello");
	return response;
}

StringJsonVO::Wrapper PersonnelController::execImportPeople(std::shared_ptr<IncomingRequest> request)
{
	return {};
}

