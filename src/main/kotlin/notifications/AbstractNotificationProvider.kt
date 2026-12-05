package notifications

import config.NotificationConfig
import utils.getLogger


abstract class AbstractNotificationProvider<T : NotificationConfig>(private val config: T) {
    protected val logger = getLogger(this::class)
    /**
     * Sends the message and returns whether it was delivered successfully.
     */
    suspend fun sendMessage(message: String): Boolean = try {
        send(message)
    } catch (e: Exception) {
        logger.error("failed to send notification", e)
        false
    }

    protected abstract suspend fun send(message: String): Boolean
}
