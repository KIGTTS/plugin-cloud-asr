# Baidu AI Cloud · 音声認識

![サービスを有効化して認証情報を入力し、KIGTTS で確認する](setup-flow)

## サービスを有効にして認証情報を取得

Baidu AI Cloud の本人確認を済ませ、音声技術コンソールでアプリを作成し、必要な音声機能を有効にします。アプリ詳細から `API Key` と `Secret Key` を取得します。プラグインがこれらでアクセストークンを発行します。

[サービスのコンソール](https://console.bce.baidu.com/ai/#/ai/speech/overview/index) · [公式の設定ガイド](https://cloud.baidu.com/discover/guide-speech-auth.html)

## KIGTTS に接続

クラウド音声認識プラグインの設定を開いて、このサービスのアカウントを追加します。接続情報を入力し、アカウントを有効にして選択します。

**入力する認証情報** · `API Key` · `Secret Key`

**短時間音声認識の標準版**を有効にし、`https://vop.baidu.com/server_api` を使用します。モデル ID は空欄のままか、普通話には `1537`、英語には `1737` を指定します。

[API リファレンス](https://cloud.baidu.com/discover/api-speech-short.html)

## 動作確認

KIGTTS の音声認識設定でクラウド音声認識を選びます。聴き取り字幕を開き、選んだ言語で短い文を話します。

## 接続できないとき

認証に失敗した場合は、キーのアカウント、サービスの利用権限、URL、リージョンを確認します。上限に達した場合はコンソールで使用状況を確認します。画面キャプチャや共有ファイル、問い合わせにキーを含めないでください。
