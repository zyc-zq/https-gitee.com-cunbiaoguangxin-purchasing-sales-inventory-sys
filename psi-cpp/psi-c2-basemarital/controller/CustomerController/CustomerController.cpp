#include "stdafx.h"
#include "CustomerController.h"


StringJsonVO::Wrapper CustomerController::execUploadOne(std::shared_ptr<IncomingRequest> request)
{
	return {};
}


std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse> CustomerController::execDownloadFile(const String& filename)
{
	return {};
}

std::shared_ptr<oatpp::web::server::api::ApiController::OutgoingResponse>  CustomerController::execExportSample(const CustomerQuery::Wrapper& query)
{
	return {};
}


