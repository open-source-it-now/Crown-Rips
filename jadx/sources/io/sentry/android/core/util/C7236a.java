package io.sentry.android.core.util;

import android.content.Context;

/* JADX INFO: renamed from: io.sentry.android.core.util.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7236a {

    /* JADX INFO: renamed from: a */
    private volatile Object f28434a = null;

    /* JADX INFO: renamed from: b */
    private final a f28435b;

    /* JADX INFO: renamed from: io.sentry.android.core.util.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        Object mo31143a(Context context);
    }

    public C7236a(a aVar) {
        this.f28435b = aVar;
    }

    /* JADX INFO: renamed from: a */
    public Object m31471a(Context context) {
        if (this.f28434a == null) {
            synchronized (this) {
                try {
                    if (this.f28434a == null) {
                        this.f28434a = this.f28435b.mo31143a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f28434a;
    }
}
