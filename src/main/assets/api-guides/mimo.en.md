# Xiaomi MiMo · Speech recognition

![Activate the service, enter credentials, and test in KIGTTS](setup-flow)

## Activate the service and get credentials

Sign in to the **MiMo API Open Platform** with a Xiaomi account. Create a standard pay-as-you-go API key and check access to the speech model. Enter it in the plugin's `API Key` field.

[Provider console](https://platform.xiaomimimo.com/) · [Official setup guide](https://mimo.mi.com/docs/zh-CN/quick-start/summary/first-api-call)

## Connect in KIGTTS

Open the Cloud Speech Recognition plugin settings and add an account for this provider. Enter the connection details, then enable and select the account.

**Credentials to enter** · `API Key`

The default URL is `https://api.xiaomimimo.com/v1/chat/completions` and the model is `mimo-v2.5-asr`. Choose `auto`, `zh` (Chinese), or `en` (English). The transcript appears after each audio segment.

[API reference](https://mimo.mi.com/docs/zh-CN/quick-start/usage-guide/audio/Speech-Recognition)

The plugin waits for each segment to finish and checks MiMo’s 10 MB limit on Base64-encoded input. A truncated transcript is reported as a failed segment.

## Run a quick test

Select Cloud Speech Recognition in KIGTTS Speech Recognition settings. Open live captions and say a short sentence in the selected language.

## Check the connection

If authentication fails, check the key's account, product access, endpoint, and region. Check usage and quota in the provider console. Keep keys out of screenshots, shared files, and support messages.
