# 腾讯云 · 语音识别

![开通服务、填入凭据、在 KIGTTS 中验证](setup-flow)

## 开通服务与准备凭据

登录腾讯云并完成实名认证。在语音产品控制台开通所需服务，再到 API 密钥管理创建有相应权限的密钥。记录 `SecretId` 和 `SecretKey`。

[厂商控制台](https://console.cloud.tencent.com/cam/capi)

## 在 KIGTTS 中接入

打开「云端语音识别」插件设置，添加对应厂商账户。填写连接信息后，启用并选用该账户。

**待填凭据** · `SecretId` · `SecretKey`

开通 **语音识别** 的一句话识别，服务地址保留 `https://asr.tencentcloudapi.com`。按需要填写语言代码。识别模型可以留空，普通话可选填 `16k_zh`。

[接口文档](https://cloud.tencent.com/document/product/1093/35646)

## 试一次

在 KIGTTS 的「语音识别」中选用云端语音识别，打开聆听字幕，用所选语言说一句短句。

## 排查连接

鉴权失败时，核对密钥所属账号、服务是否开通，以及服务地址和地域。遇到限额时，到厂商控制台查看用量。请勿在截图、分享或反馈中附上密钥。
