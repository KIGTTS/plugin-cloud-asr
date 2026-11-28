# iFlytek · Speech recognition

![Activate the service, enter credentials, and test in KIGTTS](setup-flow)

## Activate the service and get credentials

Create a WebAPI app in the iFlytek console and add the required service. Get its `AppID`, `APIKey`, and `APISecret`. The plugin calls these fields `App ID`, `API Key`, and `Secret Key`.

[Provider console](https://console.xfyun.cn/)

## Connect in KIGTTS

Open the Cloud Speech Recognition plugin settings and add an account for this provider. Enter the connection details, then enable and select the account.

**Credentials to enter** · `App ID` · `API Key` · `Secret Key`

Add **Streaming Voice Dictation** to the app. Keep the plugin's default endpoint and leave the domain blank for `iat`. Use `zh-CN` or `en-US`. If the handshake fails, check that dictation is active and review the console's IP allowlist.

[API reference](https://www.xfyun.cn/doc/asr/voicedictation/API.html)

## Run a quick test

Select Cloud Speech Recognition in KIGTTS Speech Recognition settings. Open live captions and say a short sentence in the selected language.

## Check the connection

If authentication fails, check the key's account, product access, endpoint, and region. Check usage and quota in the provider console. Keep keys out of screenshots, shared files, and support messages.
