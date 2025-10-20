#include "oatpp/parser/json/mapping/ObjectMapper.hpp"

#include "oatpp/web/server/HttpConnectionHandler.hpp"

#include "oatpp/network/Server.hpp"
#include "oatpp/network/tcp/server/ConnectionProvider.hpp"

#include "oatpp/core/macro/codegen.hpp"
#include <PageDTO.h>

/* Begin DTO code-generation */
#include OATPP_CODEGEN_BEGIN(DTO)

class AddDeleteOrderDTO : public oatpp::DTO {
	DTO_INIT(AddDeleteOrderoDTO, DTO);

	DTO_FIELD(Int32, id);
	

	DTO_FIELD(Int32, supplier);
	DTO_FIELD(Int32, number);

};

/* End DTO code-generation */
#include OATPP_CODEGEN_END(DTO)