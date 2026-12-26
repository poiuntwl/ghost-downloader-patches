package io.github.poiuntwl.ghost

import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceXml

@Suppress("unused")
val externalDownloaderPatch = patch(
    name = "Show in external downloader lists",
    description = "Makes browsers such as Vivaldi list Ghost Downloader as an external download manager.",
) {
    compatibleWith(COMPATIBILITY_GHOST_DOWNLOADER)

    execute {
        resourceXml("AndroidManifest.xml").use { manifest ->
            val activity = manifest.elements("activity")
                .firstOrNull { it.attribute("android:name").orEmpty().endsWith(".DraftActivity") }
                ?: throw PatchException("DraftActivity not found, this app version needs an updated patch")

            // Browsers query links without a MIME type, which the original filters do not match.
            // BROWSABLE is left out so the app is not offered as a default browser.
            activity.appendChild("intent-filter") {
                appendChild("action") { setAttribute("android:name", "android.intent.action.VIEW") }
                appendChild("category") { setAttribute("android:name", "android.intent.category.DEFAULT") }
                appendChild("data") { setAttribute("android:scheme", "http") }
                appendChild("data") { setAttribute("android:scheme", "https") }
            }
        }
    }
}
