# 文字コードをUTF8に設定
$OutputEncoding = [System.Text.Encoding]::UTF8

# Javaファイルのリストを取得
$javaFiles = Get-ChildItem *.java

foreach ($file in $javaFiles) {
    # ファイルの1行目から package 宣言を探す
    $packageLine = Get-Content $file.FullName | Select-String -Pattern "^package\s+([\w\.]+);" | Select-Object -First 1

    if ($packageLine) {
        # パッケージ名を取得 (例: com.clustersprj.voicechat)
        $packageName = $packageLine.Matches.Groups[1].Value
        
        # ドットをスラッシュ（フォルダ区切り）に変換
        $packagePath = $packageName.Replace('.', '\')
        $targetDir = "src\main\java\$packagePath"

        # フォルダが存在しない場合は作成
        if (!(Test-Path $targetDir)) {
            New-Item -ItemType Directory -Path $targetDir -Force | Out-Null
            Write-Host "ディレクトリ作成: $targetDir" -ForegroundColor Cyan
        }

        # ファイルを移動
        Move-Item $file.FullName $targetDir
        Write-Host "移動完了: $($file.Name) -> $targetDir" -ForegroundColor Green
    } else {
        Write-Host "警告: $($file.Name) に package 宣言が見つかりません。移動をスキップします。" -ForegroundColor Yellow
    }
}

# リソースファイルの整理
if (Test-Path "plugin.yml") {
    $resourceDir = "src\main\resources"
    if (!(Test-Path $resourceDir)) { New-Item -ItemType Directory -Path $resourceDir -Force | Out-Null }
    Move-Item "plugin.yml" $resourceDir
    Write-Host "移動完了: plugin.yml -> $resourceDir" -ForegroundColor Green
}

Write-Host "`n整理が完了しました。" -ForegroundColor White
pause