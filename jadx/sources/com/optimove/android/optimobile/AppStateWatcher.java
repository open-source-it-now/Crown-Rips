package com.optimove.android.optimobile;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class AppStateWatcher implements Application.ActivityLifecycleCallbacks {
    private static final String TAG = "com.optimove.android.optimobile.AppStateWatcher";
    private int runningActivities;
    private final List<AppStateChangedListener> listeners = new ArrayList(2);
    private WeakReference<Activity> currentActivityRef = new WeakReference<>(null);
    private boolean appInForeground = false;

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface AppStateChangedListener {
        void activityAvailable(Activity activity);

        void activityUnavailable(Activity activity);

        void appEnteredBackground();

        void appEnteredForeground();
    }

    AppStateWatcher() {
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m25089a(AppStateWatcher appStateWatcher) {
        if (appStateWatcher.runningActivities == 0) {
            appStateWatcher.appInForeground = false;
            for (AppStateChangedListener appStateChangedListener : appStateWatcher.listeners) {
                Optimobile.log(TAG, "appEnteredBackground");
                appStateChangedListener.appEnteredBackground();
            }
        }
    }

    private boolean isOptimobileInvisibleActivity(Activity activity) {
        return activity.getComponentName().getClassName().equals(PushOpenInvisibleActivity.class.getName());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (isOptimobileInvisibleActivity(activity)) {
            return;
        }
        Optimobile.log(TAG, "activityUnavailable");
        Iterator<AppStateChangedListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().activityUnavailable(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.runningActivities--;
        Optimobile.handler.postDelayed(new Runnable() { // from class: com.optimove.android.optimobile.a
            @Override // java.lang.Runnable
            public final void run() {
                AppStateWatcher.m25089a(this.f22485a);
            }
        }, 700L);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        int i10 = this.runningActivities + 1;
        this.runningActivities = i10;
        if (1 == i10 && !this.appInForeground) {
            Optimobile.log(TAG, "appEnteredForeground");
            this.appInForeground = true;
            Iterator<AppStateChangedListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().appEnteredForeground();
            }
        }
        if (this.currentActivityRef.get() != activity) {
            Optimobile.log(TAG, "activityAvailable");
            this.currentActivityRef = new WeakReference<>(activity);
            Iterator<AppStateChangedListener> it2 = this.listeners.iterator();
            while (it2.hasNext()) {
                it2.next().activityAvailable(activity);
            }
        }
    }

    void registerListener(AppStateChangedListener appStateChangedListener) {
        this.listeners.add(appStateChangedListener);
        if (this.appInForeground) {
            appStateChangedListener.appEnteredForeground();
        }
        Activity activity = this.currentActivityRef.get();
        if (activity != null) {
            appStateChangedListener.activityAvailable(activity);
        }
    }

    public void unregisterListener(AppStateChangedListener appStateChangedListener) {
        this.listeners.remove(appStateChangedListener);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }
}
