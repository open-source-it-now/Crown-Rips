package com.optimove.android.optimobile;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.core.app.C3550n;
import androidx.work.AbstractC3964x;
import androidx.work.C3926e;
import androidx.work.C3955o;
import androidx.work.EnumC3928g;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p246U5.C2506e;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class SessionHelper implements AppStateWatcher.AppStateChangedListener {
    private static final String EVENT_TYPE_FOREGROUND = "k.fg";
    static AtomicBoolean startNewSession;
    private final WeakReference<Context> mContextRef;

    SessionHelper(Context context) {
        startNewSession = new AtomicBoolean(true);
        this.mContextRef = new WeakReference<>(context.getApplicationContext());
        OptimobileInitProvider.getAppStateWatcher().registerListener(this);
    }

    private void checkNotificationEnablementForStatusChange() {
        Context context = this.mContextRef.get();
        if (context == null) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("optimobile_prefs", 0);
        boolean z10 = sharedPreferences.getBoolean("notifications_enabled", false);
        boolean zM14604a = C3550n.m14603d(context).m14604a();
        if (z10 == zM14604a) {
            return;
        }
        Optimobile.notificationEnablementStatusChanged(context, zM14604a);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("notifications_enabled", zM14604a);
        editorEdit.apply();
    }

    private boolean isLaunchActivity(Context context, Activity activity) {
        ComponentName component;
        ComponentName componentName;
        try {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage == null || (component = launchIntentForPackage.getComponent()) == null || (componentName = activity.getComponentName()) == null) {
                return false;
            }
            return Objects.equals(component.getClassName(), componentName.getClassName());
        } catch (RuntimeException unused) {
            return false;
        }
    }

    @Override // com.optimove.android.optimobile.AppStateWatcher.AppStateChangedListener
    public void activityAvailable(Activity activity) {
        final Context context = this.mContextRef.get();
        if (context != null && startNewSession.getAndSet(false)) {
            if (isLaunchActivity(context, activity)) {
                DeferredDeepLinkHelper.nonContinuationLinkCheckedForSession.set(false);
            }
            Optimobile.trackEvent(context, EVENT_TYPE_FOREGROUND, null);
            Optimobile.executorService.submit(new Runnable() { // from class: com.optimove.android.optimobile.L
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC3964x.m18001g(context).mo3046a(AnalyticsBackgroundEventWorker.TAG);
                }
            });
        }
    }

    @Override // com.optimove.android.optimobile.AppStateWatcher.AppStateChangedListener
    public void appEnteredBackground() throws Throwable {
        final Context context = this.mContextRef.get();
        if (context == null) {
            return;
        }
        final C3926e c3926eM17845a = new C3926e.a().m17848d("ts", System.currentTimeMillis()).m17845a();
        Optimobile.executorService.submit(new Runnable() { // from class: com.optimove.android.optimobile.M
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC3964x.m18001g(context).m18004e(AnalyticsBackgroundEventWorker.TAG, EnumC3928g.REPLACE, (C3955o) ((C3955o.a) ((C3955o.a) new C3955o.a(AnalyticsBackgroundEventWorker.class).m18011f(C2506e.m9655g().m9721H(), TimeUnit.SECONDS)).m18012g(c3926eM17845a)).m18009b());
            }
        });
    }

    @Override // com.optimove.android.optimobile.AppStateWatcher.AppStateChangedListener
    public void appEnteredForeground() {
        checkNotificationEnablementForStatusChange();
    }

    @Override // com.optimove.android.optimobile.AppStateWatcher.AppStateChangedListener
    public void activityUnavailable(Activity activity) {
    }
}
