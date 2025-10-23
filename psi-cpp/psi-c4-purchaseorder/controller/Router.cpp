#include "stdafx.h"
#include "Router.h"
#include "ApiHelper.h"
#include "ExamineController.h"
#include "ImDataController.h"
#include "OrderController.h"
#include"PotableController.h"
#include"PotableInfoController.h"
#include"./ ReturnCreateController.h"
#include"ExReportDeController.h"
#include"ExReportSimController.h"
// 如果定义了关闭Swagger文档宏
#ifdef CLOSE_SWAGGER_DOC
// 简化绑定控制器宏定义
#define ROUTER_SIMPLE_BIND(__CLASS__) \
router->addController(__CLASS__::createShared())
#else
// 简化绑定控制器宏定义
#define ROUTER_SIMPLE_BIND(__CLASS__) \
BIND_CONTROLLER(docEndpoints, router, __CLASS__)
#endif

Router::Router(Endpoints* docEndpoints, HttpRouter* router)
{
	this->docEndpoints = docEndpoints;
	this->router = router;
}



void Router::initRouter()
{
	//#TIP :系统扩展路由定义，写在这个后面
	ROUTER_SIMPLE_BIND(PotableController);
	ROUTER_SIMPLE_BIND(PotableInfoController);
	ROUTER_SIMPLE_BIND(ReturnCreateController);
	ROUTER_SIMPLE_BIND(ExamineController);
	ROUTER_SIMPLE_BIND(ImDataController);
	ROUTER_SIMPLE_BIND(OrderController);
	ROUTER_SIMPLE_BIND(ExReportDeController);
	ROUTER_SIMPLE_BIND(ExReportSimController);
}
