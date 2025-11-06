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
