package com.facebook.common.time;

import p182P1.InterfaceC1898c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class AwakeTimeSinceBootClock implements InterfaceC1898c {
    private static final AwakeTimeSinceBootClock INSTANCE = new AwakeTimeSinceBootClock();

    private AwakeTimeSinceBootClock() {
    }

    public static AwakeTimeSinceBootClock get() {
        return INSTANCE;
    }

    @Override // p182P1.InterfaceC1898c, p182P1.InterfaceC1897b
    public /* bridge */ /* synthetic */ long now() {
        return super.now();
    }

    @Override // p182P1.InterfaceC1898c, p182P1.InterfaceC1897b
    public long nowNanos() {
        return System.nanoTime();
    }
}
