# generate_service_files.ps1
# 这个脚本会为 service 层的指定模块，批量创建目录和标准的 .h/.cpp 文件。

# --- 配置区 ---
# 在这里列出所有需要创建的 service 模块目录名
# 这个列表应该和 controller 层的目录保持一致
$targetModules = @(
    "attachment",
    "auxattr",
    "barcode",
    "common-func",
    "goods-category",
    "inout-category"
)
# --- 配置区结束 ---

# 函数：将 kebab-case 或 single-word 转换为 PascalCase (无需修改)
function ConvertTo-PascalCase {
    param ([string]$InputString)
    $parts = $InputString.Split('-')
    $result = ""
    foreach ($part in $parts) {
        $result += $part.Substring(0, 1).ToUpper() + $part.Substring(1)
    }
    return $result
}

Write-Host "开始执行 Service 层文件生成脚本..." -ForegroundColor Green

# 构建 Service 层的根目录
$serviceBasePath = Join-Path -Path $PSScriptRoot -ChildPath "psi-c3-auxdata/service"

# 循环处理每一个目标模块
foreach ($moduleName in $targetModules) {
    
    Write-Host "`n--- 正在处理模块: $moduleName ---"

    $modulePath = Join-Path -Path $serviceBasePath -ChildPath $moduleName

    # 1. 安全地创建目录：如果目录不存在，则创建它
    if (-not (Test-Path $modulePath)) {
        New-Item -ItemType Directory -Path $modulePath | Out-Null
        Write-Host "  ✅ 已创建目录: $moduleName"
    } else {
        Write-Host "  🟡 目录已存在，已跳过创建目录步骤。"
    }

    # 2. 准备类名和文件名
    $pascalCaseName = ConvertTo-PascalCase $moduleName
    $className = "$($pascalCaseName)Service"
    $headerFileName = "$($className).h"
    $sourceFileName = "$($className).cpp"
    
    $headerPath = Join-Path $modulePath $headerFileName
    $sourcePath = Join-Path $modulePath $sourceFileName

    # 为 .h 文件准备标准的 Service 类模板
    $headerContent = @"
#pragma once

class $className {
public:

};
"@

    # 为 .cpp 文件准备模板内容
    $sourceContent = @"
#include "$headerFileName"
"@

    # 3. 安全地创建文件：如果文件不存在，则创建
    if (-not (Test-Path $headerPath)) {
        Set-Content -Path $headerPath -Value $headerContent
        Write-Host "  ✅ 已创建文件: $headerFileName"
    } else {
        Write-Host "  🟡 文件已存在，已跳过: $headerFileName"
    }
    
    if (-not (Test-Path $sourcePath)) {
        Set-Content -Path $sourcePath -Value $sourceContent
        Write-Host "  ✅ 已创建文件: $sourceFileName"
    } else {
        Write-Host "  🟡 文件已存在，已跳过: $sourceFileName"
    }
}

Write-Host "`n脚本执行完毕！Service 层脚手架已搭建。" -ForegroundColor Green