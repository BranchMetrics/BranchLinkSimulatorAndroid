package io.branch.branchlinksimulator

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import io.branch.indexing.BranchUniversalObject
import io.branch.referral.util.LinkProperties
import java.util.Date
import java.util.concurrent.TimeUnit

/**
 * Debug only: makes a short link with the SDK, as the SDK TestBed's L1 drivers do, for the L1
 * scenarios that open one. The link carries the extras l1_scenario and l1_run_id as control
 * parameters and $canonical_identifier item/Tree, so this app opens its Tree page, and it expires
 * after a day. The broadcast completes with the link as its data, or "error: <message>":
 *   adb shell am broadcast -n io.branch.branchlinksimulator/.L1CreateLinkReceiver \
 *     --es l1_scenario cold_https --es l1_run_id 1
 */
class L1CreateLinkReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val pending = goAsync()
        val properties = LinkProperties()
            .addControlParameter("l1_scenario", intent.getStringExtra("l1_scenario"))
            .addControlParameter("l1_run_id", intent.getStringExtra("l1_run_id"))
        BranchUniversalObject()
            .setCanonicalIdentifier("item/Tree")
            .setContentExpiration(Date(System.currentTimeMillis() + TimeUnit.DAYS.toMillis(1)))
            .generateShortUrl(context, properties, { url, error ->
                pending.resultData = if (error == null) url else "error: ${error.message}"
                pending.finish()
            }, false)
    }
}
