# AutoEgypt Market — Android app

An Android app that shows the AutoEgypt Market used-cars marketplace. The
marketplace UI is the static site bundled inside the APK, so the app opens
instantly and works with **no internet connection at all** — the app declares no
INTERNET permission.

## How it works

- `MainActivity` hosts a `WebView` and loads `file:///android_asset/index.html`.
- Everything the page needs is packaged under `app/src/main/assets/`: the HTML,
  the CSS, `app.js`, the nine car photos in `img/`, and the IBM Plex Sans Arabic
  webfont (16 woff2 files served by a local `fonts.css`), so nothing is fetched
  at runtime.
- JavaScript and DOM storage are enabled, because the site keeps the listings a
  user adds in `localStorage`; they survive closing the app.
- The system back button walks back through the page history before leaving the
  app, and any non-bundled link is handed to the system instead of being loaded
  inside the WebView.
- The page is Arabic and RTL, and its `<meta name="viewport">` makes it render at
  phone width rather than desktop width.

Package name is `com.autoegypt.market`, so it installs alongside the native Java
version of the app (`com.example.usedcars`) without replacing it.

## Rebuilding the bundled site

The site is served from the web deployment. To refresh the bundle, copy these
into `app/src/main/assets/`, keeping the same relative paths:

```
index.html
styles.css
app.js
img/*.jpg
fonts.css
fonts/*.woff2
```

`fonts.css` is the Google Fonts stylesheet with every `https://fonts.gstatic.com/...`
URL rewritten to a local `fonts/...` path, so the page keeps its Arabic typeface
offline. The Google Fonts `<link>` tags are removed from `index.html` and replaced
by `<link rel="stylesheet" href="fonts.css">`.

## Build

```bash
./gradlew assembleDebug
```

The APK is written to `app/build/outputs/apk/debug/app-debug.apk`. Requires JDK 17
and Android SDK Platform 34.
