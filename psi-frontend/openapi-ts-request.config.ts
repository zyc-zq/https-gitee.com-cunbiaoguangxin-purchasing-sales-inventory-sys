import { defineConfig } from 'openapi-ts-request'

export default defineConfig({
  // 生成的 API 文件输出目录
  serversPath: './src/apis/openapi-apifox',

  // 使用 axios 作为请求库
  requestLibPath: 'axios',

  // Apifox 配置
  apifoxConfig: {
    // 12psi 项目的公开项目id
    projectId: '7280779',

    // 个人用户token 该token为阮喵喵的个人token 将在 2026-01-01 26年元旦失效。
    apifoxToken: 'APS-OJN3agPyUKTinPtCF78EEwvZlyvLSZjs',

    // 语言设置，默认为中文
    local: 'zh-CN',

    // OpenAPI 规范版本
    oasVersion: '3.0',

    // 包含所有标签的接口
    selectedTags: ['*'],

    // API 版本
    apifoxVersion: '2024-03-28'
  }
})
