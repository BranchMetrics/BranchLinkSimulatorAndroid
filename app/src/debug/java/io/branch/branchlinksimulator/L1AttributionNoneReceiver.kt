package io.branch.branchlinksimulator

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import io.branch.referral.Branch
import io.branch.referral.Defines

/**
 * Debug only: sets the attribution level to NONE while the app runs, for the L1 scenarios that
 * switch to it between two requests. The broadcast completes with data "NONE" once the SDK has
 * applied it:
 *   adb shell am broadcast -n io.branch.branchlinksimulator/.L1AttributionNoneReceiver
 */
class L1AttributionNoneReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val pending = goAsync()
        Branch.getInstance().setConsumerProtectionAttributionLevel(Defines.BranchAttributionLevel.NONE) { _, _, _ ->
            pending.resultData = Defines.BranchAttributionLevel.NONE.name
            pending.finish()
        }
    }
}
