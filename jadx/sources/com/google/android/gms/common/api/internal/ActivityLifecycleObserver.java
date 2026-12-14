package com.google.android.gms.common.api.internal;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ActivityLifecycleObserver {
    /* JADX INFO: renamed from: of */
    public static final ActivityLifecycleObserver m22334of(Activity activity) {
        return new zab(zaa.zaa(activity));
    }

    public abstract ActivityLifecycleObserver onStopCallOnce(Runnable runnable);
}
