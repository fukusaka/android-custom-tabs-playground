# 構成

```
app/src/main/java/com/example/customtabs/
├── MainActivity.kt              画面の切り替え
├── MainScreen.kt                ブラウザ選択、プリセット、ドキュメント、イベントログ
├── OptionsScreen.kt             パラメーターを選ぶ画面
├── SupportScreen.kt             選んだブラウザの対応状況
├── MainViewModel.kt             選択中のブラウザ・設定・接続を保持する（画面回転で失われないようにするため）
├── CustomTabOptions.kt          設定項目とプリセットの定義
├── CustomTabLauncher.kt         設定から CustomTabsIntent を組み立てて開く
├── BrowserFinder.kt             Custom Tabs 対応ブラウザの一覧と既定ブラウザ
├── BrowserCapabilities.kt       ブラウザが宣言している対応機能の問い合わせ
├── ObservedSupport.kt           ブラウザごとに確かめた結果
├── AuthTab.kt                   Auth Tab の起動と結果の表示
├── AuthRedirectActivity.kt      Auth Tab 非対応のブラウザから届くカスタムスキームのリダイレクトを受ける
├── Docs.kt                      アプリから開く GitHub 上のドキュメントの URL
├── CustomTabsConnector.kt       ブラウザへの接続、warmup、セッション作成、mayLaunchUrl、ナビゲーション通知
├── CustomTabActionReceiver.kt   ブラウザから届く PendingIntent を受ける
└── EventLog.kt                  画面に表示するイベントログ（プロセス単位で保持）
```

`AndroidManifest.xml` では、次のものを宣言しています。

- [`<queries>`](https://developer.android.com/guide/topics/manifest/queries-element) で [`CustomTabsService`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsService)：Android 11 以降のパッケージ可視性制限下でも対応ブラウザを一覧にするため
- [`ACCESS_NETWORK_STATE`](https://developer.android.com/reference/android/Manifest.permission#ACCESS_NETWORK_STATE)：[`setNetwork`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setNetwork(android.net.Network)) に渡す現在のネットワークを取得するため
- `AuthRedirectActivity` の intent-filter（スキーム `com.example.customtabs`）：Auth Tab 非対応のブラウザで開いたときも、ログイン後にアプリへ戻れるようにするため
