package io.branch.branchlinksimulator

import android.content.Context
import io.branch.referral.BranchConfiguration

/** The release build's L1Hooks: the debug build's switches, all off. */
object L1Hooks {
    @Suppress("UNUSED_PARAMETER")
    fun applyLaunchConfig(context: Context, config: BranchConfiguration.Builder) = Unit

    @Suppress("UNUSED_PARAMETER")
    fun useUriCall(context: Context): Boolean = false

    @Suppress("UNUSED_PARAMETER")
    fun appendLog(context: Context, message: String) = Unit
}
