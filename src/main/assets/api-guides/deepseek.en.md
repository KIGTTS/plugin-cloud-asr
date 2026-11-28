# DeepSeek · Speech recognition

![Activate the service, enter credentials, and test in KIGTTS](setup-flow)

## Activate the service and get credentials

Sign in to the DeepSeek API platform, create a key in **API Keys**, and confirm your account can call speech recognition. Enter the key in the plugin's `API Key` field.

[Provider console](https://platform.deepseek.com/api_keys) · [Official setup guide](https://api-docs.deepseek.com/zh-cn/api/deepseek-api/)

## Connect in KIGTTS

Open the Cloud Speech Recognition plugin settings and add an account for this provider. Enter the connection details, then enable and select the account.

**Credentials to enter** · `API Key`

Use `https://api.deepseek.com/v1/tools/asr`. The plugin detects the language automatically and returns the transcript after each audio segment.

[API reference](https://api-docs.deepseek.com/zh-cn/api/asr/)

## Run a quick test

Select Cloud Speech Recognition in KIGTTS Speech Recognition settings. Open live captions and say a short sentence in the selected language.

## Check the connection

If authentication fails, check the key's account, product access, endpoint, and region. Check usage and quota in the provider console. Keep keys out of screenshots, shared files, and support messages.
