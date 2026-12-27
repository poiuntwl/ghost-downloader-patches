package io.github.poiuntwl.ghost

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

internal val COMPATIBILITY_GHOST_DOWNLOADER = Compatibility(
    name = "Ghost Downloader",
    packageName = "com.xychr.ghostdownloader",
    apkFileType = ApkFileType.APK,
    appIconColor = 0x7B5CFF,
    signatures = setOf("8e425bc8686068d7dbda1dc23fea18e299d40e1f66ab8ea23b4d84a03368b584"),
    targets = listOf(
        AppTarget(
            version = "4.7.3",
            description = "Get the APK from github.com/XiaoYouChR/Ghost-Downloader-3/releases",
        ),
        AppTarget(version = null, isExperimental = true),
    ),
)
