package com.endroid.clawd.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import com.endroid.clawd.MainActivity
import com.endroid.clawd.R
import com.endroid.clawd.data.ClaudeLauncher
import com.endroid.clawd.data.ClawdMood

class ClawdWidgetProvider : AppWidgetProvider() {

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray,
    ) {
        for (id in appWidgetIds) {
            updateWidget(context, appWidgetManager, id)
        }
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        when (intent.action) {
            ACTION_NEXT_MOOD -> {
                val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                val next = prefs.getInt(KEY_MOOD, 0) + 1
                prefs.edit().putInt(KEY_MOOD, next).apply()
                val mgr = AppWidgetManager.getInstance(context)
                val ids = mgr.getAppWidgetIds(ComponentName(context, ClawdWidgetProvider::class.java))
                onUpdate(context, mgr, ids)
            }
            ACTION_SUMMON -> ClaudeLauncher.summon(context)
        }
    }

    companion object {
        const val PREFS = "clawd_widget"
        const val KEY_MOOD = "mood_ordinal"
        const val ACTION_NEXT_MOOD = "com.endroid.clawd.ACTION_NEXT_MOOD"
        const val ACTION_SUMMON = "com.endroid.clawd.ACTION_SUMMON"

        fun updateWidget(context: Context, manager: AppWidgetManager, id: Int) {
            val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            val mood = ClawdMood.fromOrdinalSafe(prefs.getInt(KEY_MOOD, 0))
            val views = RemoteViews(context.packageName, R.layout.widget_clawd)
            views.setImageViewResource(R.id.widget_clawd, mood.drawableRes)
            views.setTextViewText(R.id.widget_mood, mood.label)

            val next = PendingIntent.getBroadcast(
                context,
                1,
                Intent(context, ClawdWidgetProvider::class.java).setAction(ACTION_NEXT_MOOD),
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
            )
            views.setOnClickPendingIntent(R.id.widget_root, next)

            // Open app on mood label
            val openApp = PendingIntent.getActivity(
                context,
                2,
                Intent(context, MainActivity::class.java),
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
            )
            views.setOnClickPendingIntent(R.id.widget_mood, openApp)

            manager.updateAppWidget(id, views)
        }
    }
}
