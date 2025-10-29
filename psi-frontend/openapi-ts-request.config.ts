import { defineConfig } from 'openapi-ts-request'

/**
 * @see https://github.com/openapi-ui/openapi-ts-request/blob/main/README.md
 */
export default defineConfig({
  // 生成的 API 文件输出目录
  serversPath: './src/apis/openapi-apifox',

  // 使用 axios 作为请求库
  // TODO: 设计成适用于本项目的请求库写法
  requestLibPath: 'axios',

  // 在apifox内点击导出 点击打开url 使用本地生成的url地址
  schemaPath: 'http://127.0.0.1:4523/export/openapi/3?version=3.1'
})
