# Baidu AI Cloud · Speech recognition

![Activate the service, enter credentials, and test in KIGTTS](setup-flow)

## Activate the service and get credentials

Verify your Baidu AI Cloud account, create an app in the Speech console, and enable the required speech capability. Copy the app's `API Key` and `Secret Key`. The plugin exchanges them for an access token.

[Provider console](https://console.bce.baidu.com/ai/#/ai/speech/overview/index) · [Official setup guide](https://cloud.baidu.com/discover/guide-speech-auth.html)

## Connect in KIGTTS

Open the Cloud Speech Recognition plugin settings and add an account for this provider. Enter the connection details, then enable and select the account.

**Credentials to enter** · `API Key` · `Secret Key`

Enable **Standard Short Speech Recognition** and keep `https://vop.baidu.com/server_api`. Leave Model ID blank, or set `1537` for Mandarin or `1737` for English.

[API reference](https://cloud.baidu.com/discover/api-speech-short.html)

## Run a quick test

Select Cloud Speech Recognition in KIGTTS Speech Recognition settings. Open live captions and say a short sentence in the selected language.

## Check the connection

If authentication fails, check the key's account, product access, endpoint, and region. Check usage and quota in the provider console. Keep keys out of screenshots, shared files, and support messages.
