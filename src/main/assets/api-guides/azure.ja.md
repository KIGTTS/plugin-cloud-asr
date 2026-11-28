# Microsoft Azure · 音声認識

![サービスを有効化して認証情報を入力し、KIGTTS で確認する](setup-flow)

## サービスを有効にして認証情報を取得

Azure ポータルにログインし、サブスクリプションに Speech リソースを作成します。**キーとエンドポイント**で `Key 1` または `Key 2` とリージョン ID を確認し、いずれかのキーを `Speech Key` に入力します。

[サービスのコンソール](https://portal.azure.com/) · [公式の設定ガイド](https://learn.microsoft.com/azure/ai-services/speech-service/regions)

## KIGTTS に接続

クラウド音声認識プラグインの設定を開いて、このサービスのアカウントを追加します。接続情報を入力し、アカウントを有効にして選択します。

**入力する認証情報** · `Speech Key`

既定 URL の `eastasia` をリソースのリージョン ID に置き換えます。URL は `https://<region>.stt.speech.microsoft.com/speech/recognition/conversation/cognitiveservices/v1` です。`zh-CN` や `en-US` のようなロケールを指定します。

[API リファレンス](https://learn.microsoft.com/azure/ai-services/speech-service/rest-speech-to-text-short)

## 動作確認

KIGTTS の音声認識設定でクラウド音声認識を選びます。聴き取り字幕を開き、選んだ言語で短い文を話します。

## 接続できないとき

認証に失敗した場合は、キーのアカウント、サービスの利用権限、URL、リージョンを確認します。上限に達した場合はコンソールで使用状況を確認します。画面キャプチャや共有ファイル、問い合わせにキーを含めないでください。
