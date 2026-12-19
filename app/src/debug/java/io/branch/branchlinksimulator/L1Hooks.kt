package io.branch.branchlinksimulator

import android.content.Context
import android.util.Log
import io.branch.referral.BranchConfiguration
import io.branch.referral.Defines
import java.io.File
import java.util.Properties

/**
 * Debug only, for the SDK repos' L1 wire tests: the SDK log their scripts read, and switches read from
 * files/l1_launch.properties, which the scripts write with run-as before a launch, as for the SDK
 * TestBed's L1Hooks. Without that file, no switch changes anything. The release build has a copy that
 * does nothing.
 */
object L1Hooks {
    private const val FILE = "l1_launch.properties"
    private const val LOG_FILE = "branchlogs.txt"

    /**
     * Appends an SDK log line to files/branchlogs.txt. The scripts delete it before each scenario; it
     * is kept when the process restarts, so a scenario can span two.
     */
    fun appendLog(context: Context, message: String) {
        synchronized(this) { File(context.filesDir, LOG_FILE).appendText(message + "\n") }
    }

    /** Applies the file's attribution_level: NONE, MINIMAL, REDUCED or FULL. */
    fun applyLaunchConfig(context: Context, config: BranchConfiguration.Builder) {
        read(context).getProperty("attribution_level")?.let {
            config.setAttributionLevel(Defines.BranchAttributionLevel.valueOf(it))
        }
    }

    /** True for deep_link_call=uri: requestDeepLinkData gets the intent's data instead of the activity. */
    fun useUriCall(context: Context): Boolean = read(context).getProperty("deep_link_call") == "uri"

    private fun read(context: Context): Properties {
        val properties = Properties()
        val file = File(context.filesDir, FILE)
        if (file.exists()) {
            try {
                file.inputStream().use { properties.load(it) }
            } catch (e: Exception) {
                Log.w("BranchSDK_Tester", "Unreadable $FILE: $e")
            }
        }
        return properties
    }
}
