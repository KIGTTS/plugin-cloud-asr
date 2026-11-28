# Tencent Cloud · Speech recognition

![Activate the service, enter credentials, and test in KIGTTS](setup-flow)

## Activate the service and get credentials

Sign in to Tencent Cloud and complete identity verification. Activate the speech product in its console, then create an authorized key in API Key Management. Keep the `SecretId` and `SecretKey`.

[Provider console](https://console.cloud.tencent.com/cam/capi)

## Connect in KIGTTS

Open the Cloud Speech Recognition plugin settings and add an account for this provider. Enter the connection details, then enable and select the account.

**Credentials to enter** · `SecretId` · `SecretKey`

Enable **Automatic Speech Recognition** for Sentence Recognition. Keep `https://asr.tencentcloudapi.com`. Set the language code as needed and leave the model blank for the default, or use `16k_zh` for Mandarin.

[API reference](https://cloud.tencent.com/document/product/1093/35646)

## Run a quick test

Select Cloud Speech Recognition in KIGTTS Speech Recognition settings. Open live captions and say a short sentence in the selected language.

## Check the connection

If authentication fails, check the key's account, product access, endpoint, and region. Check usage and quota in the provider console. Keep keys out of screenshots, shared files, and support messages.
