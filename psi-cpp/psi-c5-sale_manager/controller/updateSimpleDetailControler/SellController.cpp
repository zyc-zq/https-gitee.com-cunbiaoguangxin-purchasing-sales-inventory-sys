#include "stdafx.h"
#include "SellController.h"
StringJsonVO::Wrapper   SellController::executeModify(const SellUpdateDTO::Wrapper& dto) {
	return 0;
}
std::shared_ptr<oatpp::web::protocol::http::outgoing::Response>  SellController::executequerysimple(const SellExportSimpleDTO::Wrapper& dto) {
	return {};
};
std::shared_ptr<oatpp::web::protocol::http::outgoing::Response>  SellController::executequerymore(const SellExportDetailDTO::Wrapper& dto) {
	
    return {};
};