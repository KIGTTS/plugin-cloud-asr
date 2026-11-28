# Alibaba Cloud · Speech recognition

![Activate the service, enter credentials, and test in KIGTTS](setup-flow)

## Activate the service and get credentials

Activate **Intelligent Speech Interaction (ISI)**, create a project, and copy its `AppKey`. In RAM, create an `AccessKey ID` and `AccessKey Secret` authorized for `CreateToken`. The plugin uses them to obtain a short-lived token.

[Provider console](https://nls-portal.console.aliyun.com/) · [Official setup guide](https://help.aliyun.com/zh/isi/getting-started/start-here)

## Connect in KIGTTS

Open the Cloud Speech Recognition plugin settings and add an account for this provider. Enter the connection details, then enable and select the account.

**Credentials to enter** · `AppKey` · `AccessKey ID` · `AccessKey Secret`

Enable **Short Sentence Recognition** in the project and select a model for the spoken language. The default public Shanghai endpoint is `https://nls-gateway-cn-shanghai.aliyuncs.com/stream/v1/asr`. Use the public endpoint for your region if you change it.

[API reference](https://help.aliyun.com/zh/isi/user-guide/restful-api-2)

## Run a quick test

Select Cloud Speech Recognition in KIGTTS Speech Recognition settings. Open live captions and say a short sentence in the selected language.

## Check the connection

If authentication fails, check the key's account, product access, endpoint, and region. Check usage and quota in the provider console. Keep keys out of screenshots, shared files, and support messages.
