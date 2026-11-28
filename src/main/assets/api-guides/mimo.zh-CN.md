# 小米 MiMo · 语音识别

![开通服务、填入凭据、在 KIGTTS 中验证](setup-flow)

## 开通服务与准备凭据

使用小米账号登录 **MiMo API 开放平台**，在控制台创建普通按量计费 API Key，并确认可调用对应语音模型。把密钥填入插件的 `API Key`。

[厂商控制台](https://platform.xiaomimimo.com/) · [官方开通说明](https://mimo.mi.com/docs/zh-CN/quick-start/summary/first-api-call)

## 在 KIGTTS 中接入

打开「云端语音识别」插件设置，添加对应厂商账户。填写连接信息后，启用并选用该账户。

**待填凭据** · `API Key`

默认地址为 `https://api.xiaomimimo.com/v1/chat/completions`，模型为 `mimo-v2.5-asr`。语言可选 `auto`（自动）、`zh`（中文）或 `en`（英语）。说完一段后等待该段的转写结果。

[接口文档](https://mimo.mi.com/docs/zh-CN/quick-start/usage-guide/audio/Speech-Recognition)

插件会等待每段识别完成，并检查 Base64 编码后的请求是否超过 MiMo 的 10 MB 限制。若服务端截断了识别结果，该段会报告失败。

## 试一次

在 KIGTTS 的「语音识别」中选用云端语音识别，打开聆听字幕，用所选语言说一句短句。

## 排查连接

鉴权失败时，核对密钥所属账号、服务是否开通，以及服务地址和地域。遇到限额时，到厂商控制台查看用量。请勿在截图、分享或反馈中附上密钥。
