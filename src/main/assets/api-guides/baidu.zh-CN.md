# 百度智能云 · 语音识别

![开通服务、填入凭据、在 KIGTTS 中验证](setup-flow)

## 开通服务与准备凭据

注册百度智能云账号并完成实名认证，进入语音技术控制台创建应用，为应用开通所需的语音能力。在应用详情里复制 `API Key` 和 `Secret Key`。插件会用这组凭据换取访问令牌。

[厂商控制台](https://console.bce.baidu.com/ai/#/ai/speech/overview/index) · [官方开通说明](https://cloud.baidu.com/discover/guide-speech-auth.html)

## 在 KIGTTS 中接入

打开「云端语音识别」插件设置，添加对应厂商账户。填写连接信息后，启用并选用该账户。

**待填凭据** · `API Key` · `Secret Key`

选择 **短语音识别标准版**，保留服务地址 `https://vop.baidu.com/server_api`。模型 ID 可以留空，也可指定 `1537` 识别普通话或 `1737` 识别英语。

[接口文档](https://cloud.baidu.com/discover/api-speech-short.html)

## 试一次

在 KIGTTS 的「语音识别」中选用云端语音识别，打开聆听字幕，用所选语言说一句短句。

## 排查连接

鉴权失败时，核对密钥所属账号、服务是否开通，以及服务地址和地域。遇到限额时，到厂商控制台查看用量。请勿在截图、分享或反馈中附上密钥。
