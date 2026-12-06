# DeckBridge for Android

![DeckBridge release illustration showing a phone and two processor modules](docs/deckbridge/cover.png)

DeckBridge is an independent [DroidDeck](https://github.com/Droid-Deck/DroidDeck) fork for running the Linux Steam client and compatible PC games on ARM64 Android devices. It selects the x86-64 Steam client through FEX when the phone reports that it lacks ARM LSE atomics. Newer ARM64 devices can use the native client. You can override the selection in Steam settings.

[**Download the signed APK**](https://github.com/nefidude/deckbridge-android/releases) · [Build from source](docs/deckbridge/BUILD.md) · [Report a device result](https://github.com/nefidude/deckbridge-android/issues/new)

## Install and launch

1. Download the APK and SHA-256 file from [GitHub Releases](https://github.com/nefidude/deckbridge-android/releases). Open the APK on your phone and allow installation from your browser or file manager when Android prompts.
2. Open **DeckBridge** and follow the prompts to install the Linux runtime over Wi-Fi. Keep extra space free for Steam, Proton, the x86-64 client, and games.
3. From the Steam tab, open **Steam settings → Steam client** to verify or override the client. On the OPPO A6x 4G, choose **x86-64** if a manual choice is needed. Start a new Steam session to apply changes.
4. Launch Steam and sign in within the official Steam client. On Android 12 and later, follow DeckBridge's child-process setup prompt when it appears. [Upstream setup guidance](DROIDDECK.md#install)

DeckBridge installs as `io.github.nefidude.deckbridge` with its own release signer. Steam downloads from Valve during setup. DeckBridge updates are available on GitHub Releases.

## Minimum and recommended settings

These are starting profiles. CPU translation, GPU drivers, memory, and the game itself affect what will run. The GPU baseline comes from [DroidDeck 0.7.11](https://github.com/Droid-Deck/DroidDeck/blob/0.7.11/README.md#install).

| | Minimum starting point | Recommended starting point |
| --- | --- | --- |
| Android | Android 9+, ARM64 and Vulkan 1.1 | Android 13+, ARM64 with LSE atomics |
| GPU | Snapdragon with Adreno 730 or newer, or a supported Adreno 8xx GPU | Adreno 740 or newer |
| Memory and storage | 6 GB RAM. Reserve 6 GiB for ARM64 Steam or 15 GiB for x86-64 before games | 8 GB RAM or more and 20 GiB free plus game storage |
| Display and frame cap | 540p or 720p, 30 FPS cap | 720p, 30 FPS to start. Try 60 FPS after checking frame pacing |
| Game settings | Low details, anti-aliasing and frame generation off | Low or medium details. Increase settings one at a time |
| Steam client | x86-64 through FEX on phones without LSE | Native ARM64 on phones with LSE |

### OPPO A6x and other entry-level phones

The **OPPO A6x 4G (CPH2819)** has a Snapdragon 685, Adreno 610, and a 4 GB configuration. It falls below the recommended hardware baseline. Start with x86-64, 540p if available, a 30 FPS cap, and low game settings. Expect a longer first launch while Steam and its runtime download. Adreno 6xx, Mali, Xclipse, and PowerVR graphics are experimental in this upstream release. [OPPO specifications](https://www.oppo.com/tr/smartphones/series-a/a6x/specs/) · [Snapdragon 685 CPU investigation](https://github.com/Droid-Deck/DroidDeck/issues/329)

Allow about 20 GiB free on the A6x before installing games. The x86-64 path downloads a separate FEX guest and Steam client, and may install additional Proton builds. These figures are planning estimates. First-run downloads and retries can temporarily use more storage.

![Illustration of two client paths branching from an Android processor](docs/deckbridge/compatibility.png)

The two illustrations are generated release artwork. When reporting a device result, include the phone model, Android version, GPU, Steam client architecture, and which stage worked or failed.

Android robot artwork in the compatibility illustration is adapted from artwork shared by Google under the [Creative Commons Attribution 3.0 license](https://creativecommons.org/licenses/by/3.0/). Android is a trademark of Google LLC.

## Source and credits

DeckBridge 0.1.0 is based on DroidDeck 0.7.11 at [`c6169cb`](https://github.com/Droid-Deck/DroidDeck/tree/c6169cba808d82f4d247b00bf01827506c1db54d). It runs within Android using the upstream Linux runtime, Gamescope, FEX, and Proton. The [upstream README and credits](DROIDDECK.md) list contributors and component sources. The app and fork changes are covered by [GPL-3.0](LICENSE). Steam and Steam Deck are Valve trademarks. DeckBridge is a community project independent of Valve and DroidDeck.
