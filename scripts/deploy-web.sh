#!/usr/bin/env bash
# web/ に debug ビルドの APK・QR コード・ビルド情報を足して、Cloudflare Pages に配信する。
#
# 必要なもの:
#   - local.properties の sharedDebugKeystore（assetlinks.json に書いた指紋の鍵）
#   - qrencode（brew install qrencode）
#   - Node.js（wrangler を npx で動かす。初回は npx wrangler login が要る）
set -euo pipefail

cd "$(dirname "$0")/.."

PROJECT=android-custom-tabs-playground
APK=app/build/outputs/apk/debug/app-debug.apk
SITE=build/site

prop() { sed -n "s/^$1=//p" "$2" | tail -1; }

base_url=$(prop authBaseUrl gradle.properties)
base_url=${base_url%/}
if [[ -z "$(prop sharedDebugKeystore local.properties 2>/dev/null)" ]]; then
  echo "local.properties に sharedDebugKeystore がありません。マシンごとの鍵で署名した APK は assetlinks.json と一致しないため配信しません。" >&2
  exit 1
fi
command -v qrencode >/dev/null || { echo "qrencode が必要です: brew install qrencode" >&2; exit 1; }

./gradlew :app:assembleDebug

# 署名の指紋が assetlinks.json と違えば、配信しても https の戻り先の確認に失敗する
build_tools=$(ls -d "${ANDROID_HOME:?ANDROID_HOME を設定してください}"/build-tools/* | sort -V | tail -1)
cert=$("$build_tools/apksigner" verify --print-certs "$APK" | sed -n 's/.*SHA-256 digest: //p' | head -1)
cert_colon=$(echo "$cert" | tr '[:lower:]' '[:upper:]' | sed 's/../&:/g; s/:$//')
if ! grep -q "$cert_colon" web/.well-known/assetlinks.json; then
  echo "APK の署名 ($cert_colon) が web/.well-known/assetlinks.json にありません。" >&2
  exit 1
fi

rm -rf "$SITE"
mkdir -p "$(dirname "$SITE")"
cp -R web "$SITE"
cp "$APK" "$SITE/install/custom-tabs-playground.apk"
qrencode -t SVG -m 2 -o "$SITE/install/qr.svg" "$base_url/install/"

commit=$(git rev-parse --short HEAD)
git diff --quiet HEAD -- || commit="$commit（未コミットの変更あり）"
version=$(sed -n 's/.*versionName = "\(.*\)".*/\1/p' app/build.gradle.kts | head -1)
cat > "$SITE/install/build-info.json" <<JSON
{
  "versionName": "$version",
  "commit": "$commit",
  "builtAt": "$(date '+%Y-%m-%d %H:%M %Z')",
  "certificateSha256": "$cert_colon"
}
JSON

npx --yes wrangler@latest pages deploy "$SITE" --project-name="$PROJECT" --branch main --commit-dirty=true
echo "インストールページ: $base_url/install/"
