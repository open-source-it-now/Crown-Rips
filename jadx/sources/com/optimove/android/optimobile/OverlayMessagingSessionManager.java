package com.optimove.android.optimobile;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class OverlayMessagingSessionManager implements AppStateWatcher.AppStateChangedListener {
    private static final String KEY_LAST_SESSION_START = "last_session_start";
    private static final String PREFS_FILE = "optimove_overlay_messaging";
    private static final long SCHEDULE_BUFFER_MS = 1000;
    private boolean appInForeground;
    private final Listener listener;
    private final SharedPreferences prefs;
    private final long sessionLengthMs;
    private final Runnable ticker = new Runnable() { // from class: com.optimove.android.optimobile.OverlayMessagingSessionManager.1
        @Override // java.lang.Runnable
        public void run() {
            OverlayMessagingSessionManager.this.startNewSession();
            OverlayMessagingSessionManager.this.scheduleNextTick();
        }
    };
    private final Handler handler = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface Listener {
        void onSessionStarted();
    }

    OverlayMessagingSessionManager(Context context, long j10, Listener listener) {
        this.sessionLengthMs = j10 * 3600000;
        this.listener = listener;
        this.prefs = context.getApplicationContext().getSharedPreferences(PREFS_FILE, 0);
        OptimobileInitProvider.getAppStateWatcher().registerListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleNextTick() {
        long jMax = Math.max(0L, ((this.prefs.getLong(KEY_LAST_SESSION_START, 0L) + this.sessionLengthMs) + SCHEDULE_BUFFER_MS) - System.currentTimeMillis());
        this.handler.removeCallbacks(this.ticker);
        this.handler.postDelayed(this.ticker, jMax);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startNewSession() {
        this.prefs.edit().putLong(KEY_LAST_SESSION_START, System.currentTimeMillis()).apply();
        this.listener.onSessionStarted();
    }

    @Override // com.optimove.android.optimobile.AppStateWatcher.AppStateChangedListener
    public void appEnteredBackground() {
        this.appInForeground = false;
        this.handler.removeCallbacks(this.ticker);
    }

    @Override // com.optimove.android.optimobile.AppStateWatcher.AppStateChangedListener
    public void appEnteredForeground() {
        this.appInForeground = true;
        long j10 = this.prefs.getLong(KEY_LAST_SESSION_START, 0L);
        boolean z10 = j10 == 0;
        boolean z11 = System.currentTimeMillis() - j10 >= this.sessionLengthMs;
        if (z10 || z11) {
            startNewSession();
        }
        scheduleNextTick();
    }

    void resetSession() {
        this.prefs.edit().remove(KEY_LAST_SESSION_START).apply();
        if (this.appInForeground) {
            this.handler.removeCallbacks(this.ticker);
            startNewSession();
            scheduleNextTick();
        }
    }

    @Override // com.optimove.android.optimobile.AppStateWatcher.AppStateChangedListener
    public void activityAvailable(Activity activity) {
    }

    @Override // com.optimove.android.optimobile.AppStateWatcher.AppStateChangedListener
    public void activityUnavailable(Activity activity) {
    }
}
