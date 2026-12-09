package com.fimall.googleloc.data

/**
 * Packages this module is allowed to hook. The scope.list is the user-facing
 * suggestion list; this whitelist is the second gate in code.
 */
object Targets {
    const val GMS = "com.google.android.gms"

    /** Google consumer processes: presentation getters only. */
    val GOOGLE_CONSUMER = setOf(
        "com.android.chrome",
        "com.android.vending",
        "com.google.android.apps.maps",
        "com.google.android.googlequicksearchbox",
        "com.google.android.gm",
        "com.google.android.youtube",
        "com.google.android.apps.photos",
    )

    /** Meta / X family: presentation getters only, gated by the third-party switch. */
    val THIRD_PARTY = setOf(
        "com.facebook.katana",      // Facebook
        "com.facebook.orca",        // Messenger
        "com.facebook.lite",        // Facebook Lite
        "com.instagram.android",    // Instagram
        "com.instagram.barcelona",  // Threads
        "com.whatsapp",             // WhatsApp
        "com.whatsapp.w4b",         // WhatsApp Business
        "com.twitter.android",      // X
    )

    val ALL = GOOGLE_CONSUMER + GMS + THIRD_PARTY
}
