package com.facebook.react.uimanager;

/* JADX INFO: renamed from: com.facebook.react.uimanager.K */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4812K {

    /* JADX INFO: renamed from: a */
    public static final C4812K f19252a = new C4812K();

    /* JADX INFO: renamed from: b */
    private static int f19253b = 1;

    private C4812K() {
    }

    /* JADX INFO: renamed from: a */
    public static final synchronized int m20995a() {
        int i10;
        i10 = f19253b;
        f19253b = i10 + 10;
        return i10;
    }
}
