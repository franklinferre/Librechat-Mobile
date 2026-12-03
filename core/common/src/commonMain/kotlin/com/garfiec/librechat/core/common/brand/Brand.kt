package com.garfiec.librechat.core.common.brand

/**
 * Identity constants of the LID.IA white-label build. Values that name the app or the
 * server it is bound to live here, so a rebrand touches one file.
 */
object Brand {
    const val APP_NAME = "LID.IA"

    /** The only LibreChat server this build talks to. See [ServerLock]. */
    const val LOCKED_SERVER_URL = "https://chat.lideri.cloud"

    const val DEEP_LINK_SCHEME = "liderichat"

    /** Product token for the User-Agent header. */
    const val USER_AGENT_PRODUCT = "LideriChat"

    /** Folder name used when saving media to the device gallery or files. */
    const val MEDIA_FOLDER = "LID.IA"

    // PENDENTE-PUBLICACAO: set to the published privacy policy URL before store release.
    // NOTE: https://lideri.cloud/privacidade returned 404 at commit time — publish the page there.
    val PRIVACY_POLICY_URL: String? = "https://lideri.cloud/privacidade"

    // PENDENTE-SUPORTE: Lideri's support inbox for Settings › About › Report a problem. While null the
    // row is hidden; upstream's support address (the original author's) must never ship in this app.
    val SUPPORT_EMAIL: String? = "suporte@lideri.cloud"
}
