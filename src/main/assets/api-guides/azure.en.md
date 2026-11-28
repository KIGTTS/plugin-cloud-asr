# Microsoft Azure · Speech recognition

![Activate the service, enter credentials, and test in KIGTTS](setup-flow)

## Activate the service and get credentials

Sign in to the Azure portal and create a Speech resource in your subscription. Open **Keys and Endpoint** to find either `Key 1` or `Key 2` and the region ID. Enter one key in `Speech Key`.

[Provider console](https://portal.azure.com/) · [Official setup guide](https://learn.microsoft.com/azure/ai-services/speech-service/regions)

## Connect in KIGTTS

Open the Cloud Speech Recognition plugin settings and add an account for this provider. Enter the connection details, then enable and select the account.

**Credentials to enter** · `Speech Key`

Replace `eastasia` in the default endpoint with your resource's region ID. The URL has the form `https://<region>.stt.speech.microsoft.com/speech/recognition/conversation/cognitiveservices/v1`. Use a locale such as `zh-CN` or `en-US`.

[API reference](https://learn.microsoft.com/azure/ai-services/speech-service/rest-speech-to-text-short)

## Run a quick test

Select Cloud Speech Recognition in KIGTTS Speech Recognition settings. Open live captions and say a short sentence in the selected language.

## Check the connection

If authentication fails, check the key's account, product access, endpoint, and region. Check usage and quota in the provider console. Keep keys out of screenshots, shared files, and support messages.
