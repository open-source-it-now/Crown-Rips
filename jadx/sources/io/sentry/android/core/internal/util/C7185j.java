package io.sentry.android.core.internal.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import io.sentry.protocol.C7539D;
import io.sentry.util.thread.InterfaceC7701a;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7185j implements InterfaceC7701a {

    /* JADX INFO: renamed from: a */
    private static final C7185j f28302a = new C7185j();

    /* JADX INFO: renamed from: b */
    public static volatile long f28303b = Process.myTid();

    private C7185j() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.sentry.android.core.internal.util.i
            @Override // java.lang.Runnable
            public final void run() {
                C7185j.f28303b = Process.myTid();
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public static C7185j m31308e() {
        return f28302a;
    }

    @Override // io.sentry.util.thread.InterfaceC7701a
    /* JADX INFO: renamed from: a */
    public String mo31309a() {
        return mo31311c() ? "main" : Thread.currentThread().getName();
    }

    @Override // io.sentry.util.thread.InterfaceC7701a
    /* JADX INFO: renamed from: b */
    public long mo31310b() {
        return Process.myTid();
    }

    @Override // io.sentry.util.thread.InterfaceC7701a
    /* JADX INFO: renamed from: c */
    public boolean mo31311c() {
        return m31314h(Thread.currentThread());
    }

    /* JADX INFO: renamed from: f */
    public boolean m31312f(long j10) {
        return Looper.getMainLooper().getThread().getId() == j10;
    }

    /* JADX INFO: renamed from: g */
    public boolean m31313g(C7539D c7539d) {
        Long lM32603l = c7539d.m32603l();
        return lM32603l != null && m31312f(lM32603l.longValue());
    }

    /* JADX INFO: renamed from: h */
    public boolean m31314h(Thread thread) {
        return m31312f(thread.getId());
    }
}
