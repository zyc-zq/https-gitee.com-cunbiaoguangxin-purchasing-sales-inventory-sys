#pragma once
#ifndef _GOODS_MAPPER_H_
#define _GOODS_MAPPER_H_
#include "Mapper.h"
#include "../../domain/do/GoodsDO.h"
#include "memory"
class GoodsMapper : public Mapper<GoodsDO>
#include "domain/do/GoodsDO.h"

class GoodsMapper : public Mapper<PtrGoodsDO>
{
public:
	GoodsDO mapper(ResultSet* resultSet) const override
	{
		GoodsDO data;
		data.setId(resultSet->getString(1));
		data.setName(resultSet->getString(2));
		data.setNumber(resultSet->getString(3));
		data.setCategory(resultSet->getString(4));
		data.setBrand(resultSet->getString(5));
		data.setUnit(resultSet->getString(6));
		return data;
	}
};
/**
 * 示例表字段匹配映射-创建智能指针对象
 */
class PtrGoodsMapper : public Mapper<PtrGoodsDO>
{
public:
	PtrGoodsDO mapper(ResultSet* resultSet) const override
	{
		PtrGoodsDO goodsDO = std::make_shared<GoodsDO>();
		
		goodsDO->setId(resultSet->getString("id"));
		goodsDO->setName(resultSet->getString("name"));                  // 姓名
		goodsDO->setPy(resultSet->getString("py"));                      // 拼音信息
		goodsDO->setNumber(resultSet->getString("number"));              // 商品编号
		goodsDO->setSpec(resultSet->getString("spec"));                  // 规格型号
		goodsDO->setCategory(resultSet->getString("category"));          // 商品类别
		goodsDO->setBrand(resultSet->getString("brand"));                // 商品品牌
		goodsDO->setUnit(resultSet->getString("unit"));                  // 商品单位
		goodsDO->setBuy(resultSet->getDouble("buy"));                    // 采购价格（double类型）
		goodsDO->setSell(resultSet->getDouble("sell"));                  // 销售价格（double类型）
		goodsDO->setCode(resultSet->getString("code"));                  // 商品条码
		goodsDO->setLocation(resultSet->getString("location"));          // 商品货位
		goodsDO->setStock(resultSet->getDouble("stock"));                // 库存阈值（double类型）
		goodsDO->setType(resultSet->getInt("type"));                     // 产品类型（int类型）
		goodsDO->setData(resultSet->getString("data"));                  // 备注信息
		goodsDO->setImgs(resultSet->getString("imgs"));                  // 商品图像
		goodsDO->setDetails(resultSet->getString("details"));            // 图文详情
		goodsDO->setUnits(resultSet->getString("units"));                // 多单位配置
		goodsDO->setStrategy(resultSet->getString("strategy"));          // 折扣策略
		goodsDO->setSerial(resultSet->getInt("serial"));                 // 序列产品（int类型）
		goodsDO->setBatch(resultSet->getInt("batch"));                   // 批次产品（int类型）
		goodsDO->setValidity(resultSet->getInt("validity"));             // 有效期（int类型）
		goodsDO->setProtect(resultSet->getInt("protect"));               // 保质期（int类型）
		goodsDO->setThreshold(resultSet->getInt("threshold"));           // 预警阀值（int类型）
		goodsDO->setMore(resultSet->getString("more"));                  // 扩展信息
		
		return goodsDO;
		auto data = std::make_shared<GoodsDO>();
		data->setId(resultSet->getString(1));
		data->setName(resultSet->getString(2));
		data->setNumber(resultSet->getString(3));
		data->setCategory(resultSet->getString(4));
		data->setBrand(resultSet->getString(5));
		data->setUnit(resultSet->getString(6));
		return data; 
	}
};

#endif // !_USERMAPPER_H_