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


//判断字符是否不符合长度
bool isStrOutRange(int minSize, int maxSize, const std::string& str) {
    return str.length() > maxSize || str.length() < minSize;
}

//判断是否全是大写
bool isNotAllSupper(const std::string& str) {
    try {
        if (str.empty()) return false;
        for (unsigned char i : str) {
            if (!std::isupper(i)) return true;
        }
        return false;
    }
    catch (...) {
        return true;
    }

}

//判断是否全是数字
bool isNotAllDigital(const std::string& str) {
    try {
        if (str.empty()) return false;
        for (auto i : str) {
            if (!std::isdigit(static_cast<unsigned char>(i))) return true;
        }
        return false;
    }
    catch (...) {
        return true;
    }

}

//判断是否是正数或0
bool isNegNumber(const std::string& str) {
    try {
        if (str.empty()) return false;
        double number = std::stod(str);
        return number < 0;
    }
    catch (...) {
        return true;
    }

}


//判断double decimal类型数据长度
bool isOutDecimalRange(int precision, int scale, const std::string& str) {
    try {
        size_t pos;
        double value = std::stod(str, &pos);

        // 检查是否完全转换
        if (pos != str.length()) return true;

        // 检查整数部分位数
        std::string integerPart = str.substr(0, str.find('.'));
        if (integerPart.length() > (precision - scale)) return true;

        // 检查小数部分位数
        size_t dotPos = str.find('.');
        if (dotPos != std::string::npos) {
            std::string decimalPart = str.substr(dotPos + 1);
            if (decimalPart.length() > scale) return true;
        }

        return false;
    }
    catch (...) {
        return true;
    }
}

//导入商品xlsx
StringJsonVO::Wrapper GoodsController::execUploadOne(const std::shared_ptr<IncomingRequest>& request){
    //创建返回对象
    auto jvo = StringJsonVO::createShared();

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
    vector<vector<std::string>> goodsV;

	if (file != nullptr) {
		const char* exceldata = str;
		size_t xlen = file->size();
		
		goodsV = ExcelComponent::readIntoVector(exceldata, xlen, ZH_WORDS_GETTER("goodsfile.download.summary"));
		
        int count = 1, row = 1, col = 0;

        //使用遍历两遍的方法
        //1.校验数据
        for (auto i : goodsV) {
            if (count == 1) {
                count++;
                continue;
            }
            col = 0;
            //商品名称
            if (i[col].empty() || isStrOutRange(1, 32, i[col])) {
                std::string result = "The row " + std::to_string(row) +" and col " + std::to_string(col) +" " + goodsV[0][col] + " is wrong!!";
                jvo->fail(result);
                return jvo;
            }
            col++;
            //拼音信息
            if (i[col].empty() || isStrOutRange(1, 32, i[col]) || isNotAllSupper(i[col])) {
                std::string result = "The row " + std::to_string(row) +" and col " + std::to_string(col) +" " + goodsV[0][col] + " is wrong!!";
                jvo->fail(result);
                return jvo;
            }
            col++;
            //商品编号
            if (i[col].empty() || isStrOutRange(1, 32, i[col])) {
                std::string result = "The row " + std::to_string(row) +" and col " + std::to_string(col) +" " + goodsV[0][col] + " is wrong!!";
                jvo->fail(result);
                return jvo;
            }
            col++;
            //商品型号
            if (isStrOutRange(0, 32, i[col])) {
                std::string result = "The row " + std::to_string(row) +" and col " + std::to_string(col) +" " + goodsV[0][col] + " is wrong!!";
                jvo->fail(result);
                return jvo;
            }
            col++;
            //商品类别
            if (i[col].empty() || isStrOutRange(1, 32, i[col])) {
                std::string result = "The row " + std::to_string(row) +" and col " + std::to_string(col) +" " + goodsV[0][col] + " is wrong!!";
                jvo->fail(result);
                return jvo;
            }
            col++;
            //return col要减1！！！！！！！！！！！！！！！！！！
            //商品品牌
            if (isStrOutRange(0, 32, i[col])) {
                std::string result = "The row " + std::to_string(row) +" and col " + std::to_string(col) +" " + goodsV[0][col] + " is wrong!!";
                jvo->fail(result);
                return jvo;
            }
            col++;
            //商品单位
            if (isStrOutRange(1, 32, i[col])) {
                std::string result = "The row " + std::to_string(row) +" and col " + std::to_string(col) +" " + goodsV[0][col] + " is wrong!!";
                jvo->fail(result);
                return jvo;
            }
            col++;
            //商品条码
            if (isStrOutRange(0, 64, i[col])) {
                std::string result = "The row " + std::to_string(row) +" and col " + std::to_string(col) +" " + goodsV[0][col] + " is wrong!!";
                jvo->fail(result);
                return jvo;
            }
            col++;
            //采购价格 double(12,4)
            if (i[col].empty() || isNegNumber(i[col]) || isOutDecimalRange(8, 4, i[col])) {
                std::string result = "The row " + std::to_string(row) +" and col " + std::to_string(col) +" " + goodsV[0][col] + " is wrong!!";
                jvo->fail(result);
                return jvo;
            }
            col++;
            //销售价格 double(12,4)
            if (i[col].empty() || isNegNumber(i[col]) || isOutDecimalRange(8, 4, i[col])) {
                std::string result = "The row " + std::to_string(row) +" and col " + std::to_string(col) +" " + goodsV[0][col] + " is wrong!!";
                jvo->fail(result);
                return jvo;
            }
            col++;
            //库存阈值 double(12,4)
            if (i[col].empty() || isNegNumber(i[col]) || isOutDecimalRange(8, 4, i[col])) {
                std::string result = "The row " + std::to_string(row) +" and col " + std::to_string(col) +" " + goodsV[0][col] + " is wrong!!";
                jvo->fail(result);
                return jvo;
            }
            col++;
            //产品类型 tinyint(1)
            if (std::stoi(i[col]) != 1 && std::stoi(i[col]) != 0) {
                std::string result = "The row " + std::to_string(row) +" and col " + std::to_string(col) +" " + goodsV[0][col] + " is wrong!!";
                jvo->fail(result);
                return jvo;
            }
            col++;
            //more 更多信息
            if (i[col].empty() || isStrOutRange(1, 65535, i[col])) {
                std::string result = "The row " + std::to_string(row) +" and col " + std::to_string(col) +" " + goodsV[0][col] + " is wrong!!";
                jvo->fail(result);
                return jvo;
            }
            col++;
            row++;
        }

		//创建服务对象
		GoodsService service;
		//呼唤服务层保存文件信息到数据库,并接收返回值,判断是否返回成功
		Result = service.importExcelGoods(goodsV);
	}

	jvo->fail(Result);
	if (Result == "success")
	jvo->success("");
	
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