package eu.darken.sdmse.common.updater

import eu.darken.sdmse.common.BuildConfigWrap
import eu.darken.sdmse.common.debug.logging.Logging.Priority.ERROR
import eu.darken.sdmse.common.debug.logging.Logging.Priority.INFO
import eu.darken.sdmse.common.debug.logging.asLog
import eu.darken.sdmse.common.debug.logging.log
import eu.darken.sdmse.common.debug.logging.logTag
import io.github.z4kn4fein.semver.Version

/**
 * Obrix Cleaner: its APKs are published by the release pipeline with tags such as `build-12`.
 * Those are not semver, so the comparison first tries to read a build counter from the tag and
 * falls back to the upstream semver comparison for anything else.
 */
private val BUILD_TAG = Regex("""(?i)^build[-_ ]?(\d+)$""")

fun UpdateChecker.Update.isNewer(): Boolean = try {
    val tagBuild = BUILD_TAG.find(versionName.trim())?.groupValues?.get(1)?.toIntOrNull()
    val currentBuild = BuildConfigWrap.BUILD_NUMBER

    when {
        // Both sides know their build counter: compare those, they increase monotonically.
        tagBuild != null && currentBuild > 0 -> {
            val newer = tagBuild > currentBuild
            log(TAG, INFO) { "Build comparison: remote=$tagBuild local=$currentBuild newer=$newer" }
            newer
        }

        tagBuild != null && currentBuild == 0 -> {
            // Local/IDE build without a counter: cannot tell whether it is newer, stay quiet
            // instead of nagging every user of a manually built APK.
            log(TAG, INFO) { "Local build without build number, skipping update comparison" }
            false
        }

        else -> {
            val current = Version.parse(BuildConfigWrap.VERSION_NAME, strict = false)
            val latest = Version.parse(versionName, strict = false)
            latest > current
        }
    }
} catch (e: Exception) {
    log(TAG, ERROR) { "Failed version check: ${e.asLog()}" }
    false
}

suspend fun UpdateChecker.getUpdate(betaConsent: Boolean): UpdateChecker.Update? {
    if (!isCheckSupported()) {
        log(TAG, INFO) { "Update check is not supported" }
        return null
    }

    val currentChannel = when (BuildConfigWrap.BUILD_TYPE) {
        BuildConfigWrap.BuildType.RELEASE -> if (betaConsent) UpdateChecker.Channel.BETA else UpdateChecker.Channel.PROD
        BuildConfigWrap.BuildType.BETA -> UpdateChecker.Channel.BETA
        BuildConfigWrap.BuildType.DEV -> UpdateChecker.Channel.BETA
    }
    val update = getLatest(currentChannel)

    if (update == null) {
        log(TAG) { "No update available: ($currentChannel)" }
        return null
    }

    if (!update.isNewer()) {
        log(TAG) { "Latest update isn't newer: $update" }
        return null
    }

    if (isDismissed(update)) {
        log(TAG) { "Update was previously dismissed: $update" }
        return null
    }

    return update
}


private val TAG = logTag("Updater", "Checker")
