package io.github.haigerman.firstlight

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/**
 * Knöpfe der Benachrichtigung „Nächster Wecker“. Läuft als Broadcast,
 * damit es auch auf dem Sperrbildschirm ohne Entsperren funktioniert.
 */
class NotificationActionReceiver : BroadcastReceiver() {
    companion object {
        const val ACTION_CANCEL_SNOOZE = "io.github.haigerman.firstlight.CANCEL_SNOOZE"
    }

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == ACTION_CANCEL_SNOOZE) {
            // Beendet nur das laufende Schlummern; ein täglicher Wecker bleibt für den nächsten Tag gestellt.
            AlarmScheduler.cancelSnooze(context)
        }
    }
}
