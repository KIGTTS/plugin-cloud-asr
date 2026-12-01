# DeepSeek · 語音辨識

![開通服務、填入驗證資料、在 KIGTTS 裡測試](setup-flow)

## 開通服務與準備驗證資料

登入 DeepSeek API 開放平台，在 **API Keys** 頁面建立金鑰，並確認帳號有權呼叫語音辨識。將金鑰填入外掛的 `API Key`。

[廠商主控台](https://platform.deepseek.com/api_keys) · [官方開通說明](https://api-docs.deepseek.com/zh-cn/api/deepseek-api/)

## 在 KIGTTS 設定服務

開啟「雲端語音辨識」外掛設定，新增對應廠商的帳戶。填好連線資訊後，啟用並選用該帳戶。

**需填寫的欄位** · `API Key`

服務網址使用 `https://api.deepseek.com/v1/tools/asr`。外掛會自動辨識語言。說完一段後，請等候完整的轉寫結果。

[API 文件](https://api-docs.deepseek.com/zh-cn/api/asr/)

## 測試連線

在 KIGTTS 的「語音辨識」設定選用雲端語音辨識，再開啟聆聽字幕，用所選語言說一句短句。

## 連線問題排解

如果驗證失敗，請核對金鑰所屬的帳號、服務是否已開通，以及服務的網址和區域。若達到用量上限，請到廠商主控台查看用量。請勿在螢幕截圖、分享內容或回報問題時附上金鑰。
