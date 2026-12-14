package io.sentry.android.core.internal.util;

import android.os.SystemClock;
import io.sentry.transport.InterfaceC7651o;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7181f implements InterfaceC7651o {

    /* JADX INFO: renamed from: a */
    private static final InterfaceC7651o f28300a = new C7181f();

    private C7181f() {
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC7651o m31303b() {
        return f28300a;
    }

    @Override // io.sentry.transport.InterfaceC7651o
    /* JADX INFO: renamed from: a */
    public long mo31068a() {
        return SystemClock.uptimeMillis();
    }
}
