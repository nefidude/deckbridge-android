# Build DeckBridge

Use JDK 17, Python 3.11 or newer, Android SDK Platform 34, and Android Build Tools 36.0.0. Point Gradle at the SDK with `sdk.dir` in the ignored `local.properties` or your standard Android SDK environment. Gradle 8.10.2 is used.

The release build compiles the Android app and client-selection code from this repository. The preparation tool takes the native libraries and assets from the exact [DroidDeck 0.7.11 Android release](https://github.com/Droid-Deck/DroidDeck/releases/tag/0.7.11) after checking its SHA-256 against the upstream release checksum. Gradle generates the APK's DEX, manifest, resources, and dex optimization profiles from this checkout. Upstream signing material is excluded. Add-on download digests match the upstream APK. The runtime build recipes and third-party links remain in [DROIDDECK.md](../../DROIDDECK.md) and the pinned upstream source.

```sh
python tools/deckbridge/prepare_runtime.py app/build/deckbridge-runtime
./gradlew -PdeckbridgeRuntime=app/build/deckbridge-runtime :app:assembleRelease :app:testReleaseUnitTest --tests '*SteamClientArchitectureTest'
```

On Windows, use `.\gradlew.bat` in place of `./gradlew`. Use `--apk /path/to/DroidDeck-0.7.11.apk` to reuse an upstream download. The staging directory must be new. Gradle `clean` removes staging directories under `app/build`.

The unsigned build is `app/build/outputs/apk/release/app-release-unsigned.apk`. Align and sign it with your own release key. Use the same package ID and signing key across updates.

```sh
zipalign -P 16 -f 4 app/build/outputs/apk/release/app-release-unsigned.apk DeckBridge-aligned.apk
apksigner sign --ks /path/to/release-keystore.p12 --ks-key-alias deckbridge --out DeckBridge-0.1.0.apk DeckBridge-aligned.apk
apksigner verify --verbose --print-certs DeckBridge-0.1.0.apk
```

For the corresponding native source and build scripts, see [the pinned Android build workflow](https://github.com/Droid-Deck/DroidDeck/blob/c6169cba808d82f4d247b00bf01827506c1db54d/.github/workflows/build.yml), [its release workflow](https://github.com/Droid-Deck/DroidDeck/blob/c6169cba808d82f4d247b00bf01827506c1db54d/.github/workflows/release.yml), and [the upstream build instructions](../../DROIDDECK.md#build).
