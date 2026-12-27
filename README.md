# Ghost Downloader Patches

Unofficial patches for [Ghost Downloader](https://github.com/XiaoYouChR/Ghost-Downloader-3) on Android, for use with Morphe Manager:

- **Start on boot:** starts the app in the background after a restart or an app update.
- **Show in external downloader lists:** makes browsers such as Vivaldi list it as an external download manager.

## How to use

1. Add this repo as a source in Morphe Manager: https://github.com/poiuntwl/ghost-downloader-patches

   <a href="https://morphe.software/add-source?github=poiuntwl/ghost-downloader-patches"><img src=".github/assets/add-to-morphe.svg" alt="Add to Morphe" height="48"></a>
2. Download the official APK from [Ghost Downloader releases](https://github.com/XiaoYouChR/Ghost-Downloader-3/releases).
3. Patch it in Morphe Manager.

Update the same way. The updater inside the app downloads the unpatched official APK, so don't use it.

## Patches

<!-- PATCHES_START -->
> **[v1.0.0](https://github.com/poiuntwl/ghost-downloader-patches/releases/tag/v1.0.0)**&nbsp;&nbsp;&middot;&nbsp;&nbsp;`main`&nbsp;&nbsp;&middot;&nbsp;&nbsp;**2 patches** across **1 app**&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Full details](PATCHES.md)

| # | App | Patches | Version | Package |
|---|---|---|---|---|
| 1 | [**Ghost Downloader**](PATCHES.md#ghost-downloader-comxychrghostdownloader) | 2 | `4.7.1` | [`com.xychr.ghostdownloader`](https://play.google.com/store/apps/details?id=com.xychr.ghostdownloader) |
<!-- PATCHES_END -->

## Development

Every push to `main` builds the patches, applies them to the latest official APK and checks the result (`.github/scripts/verify.sh`). `feat:`, `fix:` and `bump:` commits then publish a release.

New app versions are picked up daily (`.github/workflows/app_version.yml`): if the patches still apply to the new APK, it is added as supported and a release is published. Morphe Manager then shows it as an app update. If they no longer apply, the run fails and nothing is published.

## License

[GNU General Public License v3.0](LICENSE), with the additional terms in [NOTICE](NOTICE). Made from the [Morphe patches template](https://github.com/MorpheApp/morphe-patches-template).
