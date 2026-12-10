# 構成

```
app/src/main/java/com/example/customtabs/
├── MainActivity.kt              画面の切り替え
├── MainScreen.kt                ブラウザ選択、プリセット、ドキュメント、イベントログ
├── OptionsScreen.kt             パラメーターを選ぶ画面
├── AuthOptionsScreen.kt         Auth Tab のパラメーターを選ぶ画面
├── AuthResultCard.kt            直近の Auth Tab をどう開き、どう戻ったかのカード
├── SupportScreen.kt             選んだブラウザの対応状況
├── MainViewModel.kt             選択中のブラウザ・設定・接続を保持する（画面回転で失われないようにするため）
├── CustomTabOptions.kt          設定項目とプリセットの定義
├── CustomTabLauncher.kt         設定から CustomTabsIntent を組み立てて開く
├── BrowserFinder.kt             Custom Tabs 対応ブラウザの一覧と既定ブラウザ
├── BrowserCapabilities.kt       ブラウザが宣言している対応機能の問い合わせ
├── ObservedSupport.kt           ブラウザごとに確かめた結果
├── AuthTab.kt                   Auth Tab の設定・起動、戻り方の記録、戻ってきた state の照合
├── AuthRedirectActivity.kt      Auth Tab 非対応のブラウザから届くカスタムスキームのリダイレクトを受ける
├── Docs.kt                      アプリから開く GitHub 上のドキュメントの URL
├── CustomTabsConnector.kt       ブラウザへの接続、warmup、セッション（Auth Tab 用も）の作成、mayLaunchUrl、ナビゲーション通知
├── CustomTabActionReceiver.kt   ブラウザから届く PendingIntent を受ける
└── EventLog.kt                  画面に表示するイベントログ（プロセス単位で保持）

web/                             Auth Tab の確認用に配信するファイル（このフォルダをルートとして配信する）
├── auth/index.html              ログイン役のページ
├── auth/callback.html           https の戻り先（/auth/callback で配信。Auth Tab が戻りを捕まえなかったときだけ表示される）
├── install/index.html           APK のインストールページ（APK・QR コード・ビルド情報は配信時に足す）
├── _headers                     Cloudflare Pages の応答ヘッダー（APK の Content-Type など）
└── .well-known/assetlinks.json  https の戻り先でアプリの所有を確かめるための Digital Asset Links
```

`scripts/deploy-web.sh` は、debug ビルドの APK を足して `web/` を Cloudflare Pages に配信します。

debug ビルドは、`local.properties` の `sharedDebugKeystore` に書いた共有の鍵で署名します（`assetlinks.json` と照合されるようにするため）。鍵はリポジトリに置いていません。

ログイン役のページの URL は、`gradle.properties` の `authBaseUrl` から `BuildConfig.AUTH_BASE_URL` に入ります。

`AndroidManifest.xml` では、次のものを宣言しています。

- [`<queries>`](https://developer.android.com/guide/topics/manifest/queries-element) で [`CustomTabsService`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsService)：Android 11 以降のパッケージ可視性制限下でも対応ブラウザを一覧にするため
- [`ACCESS_NETWORK_STATE`](https://developer.android.com/reference/android/Manifest.permission#ACCESS_NETWORK_STATE)：[`setNetwork`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setNetwork(android.net.Network)) に渡す現在のネットワークを取得するため
- `AuthRedirectActivity` の intent-filter（スキーム `com.example.customtabs`）：Auth Tab 非対応のブラウザで開いたときも、ログイン後にアプリへ戻れるようにするため
