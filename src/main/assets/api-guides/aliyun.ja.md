# Alibaba Cloud · 音声認識

![サービスを有効化して認証情報を入力し、KIGTTS で確認する](setup-flow)

## サービスを有効にして認証情報を取得

**Intelligent Speech Interaction（ISI）**を有効にし、プロジェクトを作成して `AppKey` を取得します。RAM で `CreateToken` 権限のある `AccessKey ID` と `AccessKey Secret` を作成します。プラグインがこれらを使い、一時トークンを取得します。

[サービスのコンソール](https://nls-portal.console.aliyun.com/) · [公式の設定ガイド](https://help.aliyun.com/zh/isi/getting-started/start-here)

## KIGTTS に接続

クラウド音声認識プラグインの設定を開いて、このサービスのアカウントを追加します。接続情報を入力し、アカウントを有効にして選択します。

**入力する認証情報** · `AppKey` · `AccessKey ID` · `AccessKey Secret`

プロジェクトで**一文認識**を有効にし、発話に合う言語モデルを指定します。既定の上海公開 URL は `https://nls-gateway-cn-shanghai.aliyuncs.com/stream/v1/asr` です。変更する場合は該当地域の公開 URL を使用します。

[API リファレンス](https://help.aliyun.com/zh/isi/user-guide/restful-api-2)

## 動作確認

KIGTTS の音声認識設定でクラウド音声認識を選びます。聴き取り字幕を開き、選んだ言語で短い文を話します。

## 接続できないとき

認証に失敗した場合は、キーのアカウント、サービスの利用権限、URL、リージョンを確認します。上限に達した場合はコンソールで使用状況を確認します。画面キャプチャや共有ファイル、問い合わせにキーを含めないでください。
