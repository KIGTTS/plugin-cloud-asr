# 百度智慧雲 · 語音辨識

![開通服務、填入驗證資料、在 KIGTTS 裡測試](setup-flow)

## 開通服務與準備驗證資料

註冊百度智慧雲帳號並完成實名驗證，到語音技術主控台建立應用程式，為它開通所需的語音功能。在應用程式詳細資料中複製 `API Key` 和 `Secret Key`。外掛會用這組驗證資料換取存取權杖。

[廠商主控台](https://console.bce.baidu.com/ai/#/ai/speech/overview/index) · [官方開通說明](https://cloud.baidu.com/discover/guide-speech-auth.html)

## 在 KIGTTS 設定服務

開啟「雲端語音辨識」外掛設定，新增對應廠商的帳戶。填好連線資訊後，啟用並選用該帳戶。

**需填寫的欄位** · `API Key` · `Secret Key`

選擇 **短語音辨識標準版**，保留服務網址 `https://vop.baidu.com/server_api`。模型 ID 可留空，也可以填入 `1537` 辨識普通話，或填入 `1737` 辨識英語。

[API 文件](https://cloud.baidu.com/discover/api-speech-short.html)

## 測試連線

在 KIGTTS 的「語音辨識」設定選用雲端語音辨識，再開啟聆聽字幕，用所選語言說一句短句。

## 連線問題排解

如果驗證失敗，請核對金鑰所屬的帳號、服務是否已開通，以及服務的網址和區域。若達到用量上限，請到廠商主控台查看用量。請勿在螢幕截圖、分享內容或回報問題時附上金鑰。
