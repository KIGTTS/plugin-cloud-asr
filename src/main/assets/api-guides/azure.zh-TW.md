# Microsoft Azure · 語音辨識

![開通服務、填入驗證資料、在 KIGTTS 裡測試](setup-flow)

## 開通服務與準備驗證資料

登入 Azure 入口網站，在訂閱中建立 Speech 語音資源。到資源的 **金鑰和端點** 查詢 `Key 1` 或 `Key 2` 及區域簡稱。將任一金鑰填入外掛的 `Speech Key`。

[廠商主控台](https://portal.azure.com/) · [官方開通說明](https://learn.microsoft.com/azure/ai-services/speech-service/regions)

## 在 KIGTTS 設定服務

開啟「雲端語音辨識」外掛設定，新增對應廠商的帳戶。填好連線資訊後，啟用並選用該帳戶。

**需填寫的欄位** · `Speech Key`

將預設網址中的 `eastasia` 換成資源的區域簡稱。網址格式為 `https://<region>.stt.speech.microsoft.com/speech/recognition/conversation/cognitiveservices/v1`。語言代碼請使用 `zh-CN` 或 `en-US` 等完整區域代碼。

[API 文件](https://learn.microsoft.com/azure/ai-services/speech-service/rest-speech-to-text-short)

## 測試連線

在 KIGTTS 的「語音辨識」設定選用雲端語音辨識，再開啟聆聽字幕，用所選語言說一句短句。

## 連線問題排解

如果驗證失敗，請核對金鑰所屬的帳號、服務是否已開通，以及服務的網址和區域。若達到用量上限，請到廠商主控台查看用量。請勿在螢幕截圖、分享內容或回報問題時附上金鑰。
