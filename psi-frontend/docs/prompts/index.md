# 杂项提示词

## 01 制作满足 requestOpenApiTsRequestShim 的 CustomRequestOptions 类型

我正在使用 openapi-ts-request.config.ts 来自定义包装一个接口请求工具。

- 仓库： https://github.com/openapi-ui/openapi-ts-request

我简单模仿了别的请求库，得知为了让接口请求能够和 `openapi-ts-request` 生成的接口相适配，需要自己写一个垫片，做好接口请求的转换写法。即 `src\apis\openapi-ts-request-shim.ts` 文件。

请你阅读 `openapi-ts-request-shim.ts` 和本项目已经有的接口请求工具和类型：

- src\apis\http.ts
- src\plugins\http.ts
- src\apis\type.ts

请你在 `openapi-ts-request-shim.ts` 内编写 `CustomRequestOptions` 类型，实现对本项目接口请求工具的类型兼容，实现 requestOpenApiTsRequestShim 函数可以二次包装本项目的接口请求工具，进而对接生成 openapi-ts-request 工具生成的一些列接口。

## 02 为 `src\components\ReIcon` 组件编写使用用例

1. 阅读 `src\views\sample\re-icon-iconify-test\index.vue` 代码使用案例。
2. 适当的阅读 `.claude\agents\migrate-iconify.md` 文档，重点以代码使用，组件使用为方向去阅读文档。
3. 完整阅读 `src\components\ReIcon` 文件夹的代码，明确清楚那些内容可以被复用使用。
4. 模仿 `src\components\normaltable\README.md` ，增加 `src\components\ReIcon\README.md` 文档。为 `src\components\ReIcon` 组件编写使用文档。要求如下：
   - 完整说明有哪些组件和函数可以使用。
   - 给出经可能充足的，完整的例子。
   - 不需要你提供如何接入的教程，只需要说明如何使用。
   - 必须以相对路径的方式导入这些组件和工具，文档必须说明清楚。
   - 文档最后将 `.claude\agents\migrate-iconify.md` 文档提供的参考链接，补充到该文件的最底部。
5. 模仿 `src\components\normaltable\type.ts` 类型文件格式，增加 `src\components\ReIcon\type.ts` 文件。
6. 模仿 `src\components\operationbuttons\index.ts` ，增加 `src\components\ReIcon\index.ts` 文件。
