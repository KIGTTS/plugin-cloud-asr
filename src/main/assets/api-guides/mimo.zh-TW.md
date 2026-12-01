# 小米 MiMo · 語音辨識

![開通服務、填入驗證資料、在 KIGTTS 裡測試](setup-flow)

## 開通服務與準備驗證資料

使用小米帳號登入 **MiMo API 開放平台**，在主控台建立按用量計費的 API Key，並確認可呼叫所需的語音模型。將金鑰填入外掛的 `API Key`。

[廠商主控台](https://platform.xiaomimimo.com/) · [官方開通說明](https://mimo.mi.com/docs/zh-CN/quick-start/summary/first-api-call)

## 在 KIGTTS 設定服務

開啟「雲端語音辨識」外掛設定，新增對應廠商的帳戶。填好連線資訊後，啟用並選用該帳戶。

**需填寫的欄位** · `API Key`

預設網址為 `https://api.xiaomimimo.com/v1/chat/completions`，模型為 `mimo-v2.5-asr`。語言可選 `auto`（自動）、`zh`（中文）或 `en`（英語）。說完一段後，請等候這一段的轉寫結果。

[API 文件](https://mimo.mi.com/docs/zh-CN/quick-start/usage-guide/audio/Speech-Recognition)

外掛會等待每段辨識完成，並檢查 Base64 編碼後的請求是否超過 MiMo 的 10 MB 限制。如果伺服器截斷辨識結果，該段會顯示辨識失敗。

## 測試連線

在 KIGTTS 的「語音辨識」設定選用雲端語音辨識，再開啟聆聽字幕，用所選語言說一句短句。

## 連線問題排解

如果驗證失敗，請核對金鑰所屬的帳號、服務是否已開通，以及服務的網址和區域。若達到用量上限，請到廠商主控台查看用量。請勿在螢幕截圖、分享內容或回報問題時附上金鑰。
