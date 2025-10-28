

#include "stdafx.h"
#include"ReviewOrderService.h"
#include"../dao/ReviewOrderDAO.h"
#include"../domain/do/getreturnlistDO.h"
#include <algorithm> // 包含 std::all_of
#include <cctype>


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

		// 2.组装DO数据
		BreDO data;
		ZO_STAR_DOMAIN_DTO_TO_DO(data, dto, Id, id, Source, source);

		// 3.查询单据的审核状态
		ReviewOrderDAO dao;
		auto res = dao.selectById(dto->id);
		auto list = dao.selectByPid(dto->id);
		// 没有找到目标
		if (!res || list.empty())
		{
			ret.push_back({ 0,"id:" + dto->id + " can't find the order" });
			continue;
		}


		int exam = res->getExamine();

		// 4.根据审核状态执行不同的处理逻辑
		if (exam == 1)
		{// 审核 -> 未审核


			// 检查数据是否合法

			// 检查库存



			// 检查余额


			// 修改数据
			data.setExamine(0);
			bool is_ok = dao.update(data) == 1;

			ret.push_back(is_ok ? make_pair(1, "") : make_pair(0, "id:" + dto->id + " update error"));

		}
		else if (exam == 0)
		{// 未审核 -> 审核

			// 检查数据是否合法

			// 检查库存



			// 修改数据
			data.setExamine(1);
			bool is_ok = dao.update(data) == 1;

			ret.push_back(is_ok ? make_pair(1, "") : make_pair(0, "id:" + dto->id + " update error"));

		}
	}
	
	// 5.返回处理结果

	for (auto& temp : ret)
	{
		cout << "first:" << temp.first << "   " << "second" << temp.second << endl;
	}

	return ret;
}

