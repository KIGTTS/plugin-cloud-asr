# DeepSeek · 语音识别

![开通服务、填入凭据、在 KIGTTS 中验证](setup-flow)

## 开通服务与准备凭据

登录 DeepSeek API 开放平台，在 **API Keys** 页面创建密钥，并确认账号可以调用语音识别。将密钥复制到插件的 `API Key`。

[厂商控制台](https://platform.deepseek.com/api_keys) · [官方开通说明](https://api-docs.deepseek.com/zh-cn/api/deepseek-api/)

## 在 KIGTTS 中接入

打开「云端语音识别」插件设置，添加对应厂商账户。填写连接信息后，启用并选用该账户。

**待填凭据** · `API Key`

服务地址使用 `https://api.deepseek.com/v1/tools/asr`。插件会自动识别语言。说完一段后等待完整转写。

[接口文档](https://api-docs.deepseek.com/zh-cn/api/asr/)

## 试一次

在 KIGTTS 的「语音识别」中选用云端语音识别，打开聆听字幕，用所选语言说一句短句。

## 排查连接

鉴权失败时，核对密钥所属账号、服务是否开通，以及服务地址和地域。遇到限额时，到厂商控制台查看用量。请勿在截图、分享或反馈中附上密钥。
