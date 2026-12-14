package io.sentry.android.core;

import android.app.Activity;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: io.sentry.android.core.l0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7207l0 {

    /* JADX INFO: renamed from: b */
    private static final C7207l0 f28354b = new C7207l0();

    /* JADX INFO: renamed from: a */
    private WeakReference f28355a;

    private C7207l0() {
    }

    /* JADX INFO: renamed from: c */
    public static C7207l0 m31369c() {
        return f28354b;
    }

    /* JADX INFO: renamed from: a */
    public void m31370a(Activity activity) {
        WeakReference weakReference = this.f28355a;
        if (weakReference == null || weakReference.get() == activity) {
            this.f28355a = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public Activity m31371b() {
        WeakReference weakReference = this.f28355a;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public void m31372d(Activity activity) {
        WeakReference weakReference = this.f28355a;
        if (weakReference == null || weakReference.get() != activity) {
            this.f28355a = new WeakReference(activity);
        }
    }
}
