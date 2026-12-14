package com.facebook.common.time;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
import p182P1.InterfaceC1897b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class RealtimeSinceBootClock implements InterfaceC1897b {

    /* JADX INFO: renamed from: a */
    private static final RealtimeSinceBootClock f17380a = new RealtimeSinceBootClock();

    private RealtimeSinceBootClock() {
    }

    public static RealtimeSinceBootClock get() {
        return f17380a;
    }

    @Override // p182P1.InterfaceC1897b
    public long now() {
        return SystemClock.elapsedRealtime();
    }

    @Override // p182P1.InterfaceC1897b
    public long nowNanos() {
        return TimeUnit.MILLISECONDS.toNanos(now());
    }
}
