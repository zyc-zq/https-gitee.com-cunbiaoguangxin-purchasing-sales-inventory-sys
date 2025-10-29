
#pragma once
#ifndef _SRE_MAPPER_H_
#define _SRE_MAPPER_H_

#include "Mapper.h"                  // 项目基础 Mapper 类
#include "domain/do/SreDO.h"        // 销售退货单主表 DO

/**
 * 销售退货单数据映射器（将 ResultSet 映射为 PtrSreDO）
 */
//class SreMapper : public Mapper<PtrSreDO> {
//public:
//	/**
//	 * 实现 Mapper 的核心方法：从 ResultSet 提取字段并构建 SreDO 对象
//	 * @param resultSet 数据库查询结果集
//	 * @return 映射后的销售退货单智能指针对象
//	 */
//	PtrSreDO mapper(ResultSet* resultSet) const override {
//		auto sreDO = std::make_shared<SreDO>();
//
//		//// 使用 MYSQL_SYNTHESIZE 宏生成的 setter 方法
//		//SreDO->setId(resultSet->getString("id"));
//		//sreDO->setSource(resultSet->getString("source"));
//		//sreDO->setFrame(resultSet->getString("frame"));
//		//sreDO->setCustomer(resultSet->getString("customer"));
//		//sreDO->setTime(resultSet->getString("time"));
//		//sreDO->setNumber(resultSet->getString("number"));
//		//sreDO->setTotal(resultSet->getString("total"));
//		//sreDO->setActual(resultSet->getDouble("actual"));
//		//sreDO->setMoney(resultSet->getDouble("money"));
//		//sreDO->setCost(resultSet->getDouble("cost"));
//		//sreDO->setAccount(resultSet->getString("account"));
//		//sreDO->setPeople(resultSet->getString("people"));
//		//sreDO->setLogistics(resultSet->getString("logistics"));
//		//sreDO->setFile(resultSet->getString("file"));
//		//sreDO->setData(resultSet->getString("data"));
//		//sreDO->setMore(resultSet->getString("more"));
//
//		//// 使用 getInt 获取 tinyint 字段，然后转换为 char
//		//sreDO->setExamine(static_cast<char>(resultSet->getInt("examine")));
//		//sreDO->setNucleus(static_cast<char>(resultSet->getInt("nucleus")));
//		//sreDO->setCse(static_cast<char>(resultSet->getInt("cse")));
//		//sreDO->setInvoice(static_cast<char>(resultSet->getInt("invoice")));
//		//sreDO->setCheck(static_cast<char>(resultSet->getInt("check")));
//		//sreDO->setUser(resultSet->getString("user"));
//
//		return sreDO;
//	}
//};

#endif // !_SRE_MAPPER_H_