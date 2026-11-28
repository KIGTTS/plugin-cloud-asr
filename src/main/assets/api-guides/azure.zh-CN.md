# Microsoft Azure · 语音识别

![开通服务、填入凭据、在 KIGTTS 中验证](setup-flow)

## 开通服务与准备凭据

登录 Azure 门户，在订阅中创建一个 Speech 语音资源。在资源的 **密钥和终结点** 里查到 `Key 1` 或 `Key 2` 和区域短名。将其中一个 Key 填入插件的 `Speech Key`。

[厂商控制台](https://portal.azure.com/) · [官方开通说明](https://learn.microsoft.com/azure/ai-services/speech-service/regions)

## 在 KIGTTS 中接入

打开「云端语音识别」插件设置，添加对应厂商账户。填写连接信息后，启用并选用该账户。

**待填凭据** · `Speech Key`

将默认地址中的 `eastasia` 换成资源的区域短名。地址格式为 `https://<region>.stt.speech.microsoft.com/speech/recognition/conversation/cognitiveservices/v1`。语言代码使用 `zh-CN` 或 `en-US` 等完整区域代码。

[接口文档](https://learn.microsoft.com/azure/ai-services/speech-service/rest-speech-to-text-short)

## 试一次

在 KIGTTS 的「语音识别」中选用云端语音识别，打开聆听字幕，用所选语言说一句短句。

## 排查连接

鉴权失败时，核对密钥所属账号、服务是否开通，以及服务地址和地域。遇到限额时，到厂商控制台查看用量。请勿在截图、分享或反馈中附上密钥。
