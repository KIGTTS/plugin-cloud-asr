# Xiaomi MiMo · 音声認識

![サービスを有効化して認証情報を入力し、KIGTTS で確認する](setup-flow)

## サービスを有効にして認証情報を取得

小米アカウントで **MiMo API オープンプラットフォーム**にログインします。従量課金用 API キーを作成し、対象の音声モデルを利用できることを確認して `API Key` に入力します。

[サービスのコンソール](https://platform.xiaomimimo.com/) · [公式の設定ガイド](https://mimo.mi.com/docs/zh-CN/quick-start/summary/first-api-call)

## KIGTTS に接続

クラウド音声認識プラグインの設定を開いて、このサービスのアカウントを追加します。接続情報を入力し、アカウントを有効にして選択します。

**入力する認証情報** · `API Key`

既定の URL は `https://api.xiaomimimo.com/v1/chat/completions`、モデルは `mimo-v2.5-asr` です。言語は `auto`（自動）、`zh`（中国語）、`en`（英語）から選べます。音声区間ごとに転写が表示されます。

[API リファレンス](https://mimo.mi.com/docs/zh-CN/quick-start/usage-guide/audio/Speech-Recognition)

プラグインは区間ごとの結果を待ち、Base64 エンコード後の音声が MiMo の 10 MB 制限を超えないか確認します。途中で切れた結果は失敗として表示します。

## 動作確認

KIGTTS の音声認識設定でクラウド音声認識を選びます。聴き取り字幕を開き、選んだ言語で短い文を話します。

## 接続できないとき

認証に失敗した場合は、キーのアカウント、サービスの利用権限、URL、リージョンを確認します。上限に達した場合はコンソールで使用状況を確認します。画面キャプチャや共有ファイル、問い合わせにキーを含めないでください。
