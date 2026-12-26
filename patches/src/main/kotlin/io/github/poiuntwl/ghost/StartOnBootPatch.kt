package io.github.poiuntwl.ghost

import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceXml

private const val BOOT_PERMISSION = "android.permission.RECEIVE_BOOT_COMPLETED"
private const val BOOT_RECEIVER = "io.github.poiuntwl.ghost.extension.BootReceiver"

@Suppress("unused")
val startOnBootPatch = patch(
    name = "Start on boot",
    description = "Starts Ghost Downloader in the background after the phone restarts or the app is updated, " +
        "so the browser extension can reach it.",
) {
    compatibleWith(COMPATIBILITY_GHOST_DOWNLOADER)

    extendWith("extensions/extension.mpe")

    execute {
        resourceXml("AndroidManifest.xml").use { manifest ->
            // BootReceiver starts this service by name.
            if (manifest.elements("service").none { it.attribute("android:name").orEmpty().endsWith(".service.KeepAliveService") }) {
                throw PatchException("KeepAliveService not found, this app version needs an updated patch")
            }

            if (manifest.elements("uses-permission").none { it.attribute("android:name") == BOOT_PERMISSION }) {
                manifest.root.insertChild(0, "uses-permission") {
                    setAttribute("android:name", BOOT_PERMISSION)
                }
            }

            manifest.elements("application").first().appendChild("receiver") {
                setAttribute("android:name", BOOT_RECEIVER)
                setAttribute("android:exported", "false")
                appendChild("intent-filter") {
                    appendChild("action") { setAttribute("android:name", "android.intent.action.BOOT_COMPLETED") }
                    appendChild("action") { setAttribute("android:name", "android.intent.action.MY_PACKAGE_REPLACED") }
                }
            }
        }
    }
}
