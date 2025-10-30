

#include "stdafx.h"
#include"ReviewOrderService.h"
#include"../dao/ReviewOrderDAO.h"
#include"../domain/do/getreturnlistDO.h"
#include"domain/do/LogDO.h"
#include"domain/do/AccountInfoDO.h"
#include <algorithm> // 包含 std::all_of
#include <cctype>
#include"GBKToUTF-8.h"


std::string ReviewOrderService::format(const std::string& fmt /*= "%Y-%m-%d %H:%M:%S"*/)
{
	// 获取当前时间
	auto now = std::chrono::system_clock::now();

	// 格式时间
	std::stringstream ss;
	auto tNow = std::chrono::system_clock::to_time_t(now);
	ss << std::put_time(std::localtime(&tNow), fmt.c_str());
	return ss.str();
}

vector<pair<bool,string>> ReviewOrderService::reviewOrder(const List<ReviewDTO::Wrapper>& dtos)
{
	// 返回体
	vector<pair<bool, string>> ret;

	for (auto& dto : *dtos)
	{
		// 1.参数校验
		// 非空校验
		if (!dto->id || !dto->source)
		{
			ret.push_back({ 0,"this a error data" });
			continue;
		}

		// 有效值校验

		// 检查是否只包含字母和数字的函数
		auto cheak = [&](const string& s)
			{
				return std::all_of(s.begin(), s.end(), [](const char& c) {
					return std::isalnum(static_cast<unsigned char>(c));
					});
			};

		if (!cheak(dto->id) || !cheak(dto->source))
		{
			ret.push_back({ 0,"this a error data" });
			continue;
		}



		// 3.查看单据的信息
		ReviewOrderDAO dao;
		auto res = dao.selectById(dto->id);
		
		
		// 没有找到目标
		if (!res)
		{
			ret.push_back({ 0,"id:" + dto->id + " can't find the order" });
			continue;
		}
		int exam = res->getExamine();

		

		// 查看单据对应的商品信息
		auto list = dao.selectByPid(dto->id);
		if (list.empty())
		{
			ret.push_back({ 0,"id:" + dto->id + " don't have any goods" });
			continue;
		}


		// 查看对应商品的库存信息
		vector<PtrRoomDO> vec_goods;

		for (auto& one : list)
		{
			auto good = one.getGoods();
			auto warehouse = one.getWarehouse();
			
			auto rom = dao.selectGoods(good, warehouse);
			
			// 数据检查
			// 非空检查
			if (!rom)
			{
				ret.push_back({ 0,"id:" + dto->id + " in warehouse:" + warehouse + " can't find the good:" + good });
				continue;
			}

			// 合法性检查，顺便计算修改后的值
			
			// 目标数量
			auto tar_num = one.getNums();
			// 实际库存
			auto act_num = rom->getNums();

			if (exam == 0)
			{// 未审核->审核，需要检查库存是否够用

				if (tar_num > act_num)
				{// 库存不够
					ret.push_back({ 0,"id:" + dto->id + "There is not enough stock of Good " + good + " in Warehouse " + warehouse });
					continue;
				}

				// 计算更新后的库存（但不用真的执行修改逻辑）
				rom->setNums(act_num - tar_num);
			}
			else if (exam == 1)
			{
				rom->setNums(act_num + tar_num);
			}

			vec_goods.push_back(rom);
		}
		if (vec_goods.size() < list.size())
		{
			continue;
		}

		

		// 4.根据审核状态执行不同的处理逻辑

		// 组装DO数据
		BreDO BreData;
		BreData.setId(res->getId());
		BreData.setSource(res->getSource());
		
		bool is_ok = 1;
		if (exam == 1)
		{// 审核 -> 未审核

			// 修改数据
			BreData.setExamine(0);
			is_ok &= dao.update(BreData) == 1;

			// 修改商品库存信息
			for (auto& one : vec_goods)
			{
				is_ok &= dao.update(*one);
				if (is_ok == 0)
					break;
			}

			// 删除原来的资金记录

			auto acc = dao.selectByPC(res->getAccount(), res->getId());
			is_ok&=dao.deleteById<AccountInfoDO>(acc->getId());

			ret.push_back(is_ok ? make_pair(1, "") : make_pair(0, "id:" + dto->id + " update error"));
		}
		else if (exam == 0)
		{// 未审核 -> 审核

			// 修改数据
			// 修改单据审核状态
			BreData.setExamine(1);
			is_ok &= dao.update(BreData) == 1;

			// 修改商品库存信息
			for (auto& one : vec_goods)
			{
				is_ok &= dao.update(*one);
				if (is_ok == 0)
					break;
			}

			// 添加资金记录
			AccountInfoDO AccData;
			// 设置ID
			UuidFacade uf;
			AccData.setId(uf.genUuid());
			cout << "Acc.ID:" << AccData.getId() << endl;
			// 设置所属用户（结算账号）
			AccData.setPid(res->getAccount());

			// 设置所属类
			AccData.setCid(res->getId());
			// 单据类型
			AccData.setType("bre");
			// 方向：入
			AccData.setDirection(1);
			// 金额
			AccData.setMoney(res->getMoney());
			// 设置创建时间
			AccData.setTime(format());

			is_ok &= dao.insert(AccData);
			ret.push_back(is_ok ? make_pair(1, "") : make_pair(0, "id:" + dto->id + " update error"));
		}


		if (is_ok)
		{
			
			// 更新日志
			LogDO LogData;
			// 生成ID
			UuidFacade uf;
			LogData.setId(uf.genUuid());
			// 设置创建人（使用采购退货单的制表人）
			LogData.setUser(res->getUser());
			// 设置创建时间
			LogData.setTime(format());

			// 设置日志内容
			string info = gbk_to_utf8(exam ? "反审核采购退货单" : "审核采购退货单 [ ") + res->getNumber() + " ] ";
			LogData.setInfo(info);

			cout << "Id:" << LogData.getId() << endl;
			cout << "User:" << LogData.getUser() << endl;
			cout << "Time:" << LogData.getTime() << endl;
			cout << "info:" << LogData.getInfo() << endl << endl;


			if (dao.insert(LogData) == 0)
			{
				ret.back().second += " insert log error";
				cout << "insert log error" << endl;
			}
		}
	}
	
	// 5.返回处理结果

	for (auto& temp : ret)
	{
		cout << "first:" << temp.first << "   " << "second" << temp.second << endl;
	}

	return ret;
}

