package com.facebook.imagepipeline.producers;

import p135L2.C1306f;
import p207R2.C2141k;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.s0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4444s0 {

    /* JADX INFO: renamed from: a */
    public static final C4444s0 f17989a = new C4444s0();

    private C4444s0() {
    }

    /* JADX INFO: renamed from: a */
    public static final int m19764a(int i10) {
        return (int) (i10 * 1.3333334f);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m19765b(int i10, int i11, C1306f c1306f) {
        if (c1306f == null) {
            return ((float) m19764a(i10)) >= 2048.0f && m19764a(i11) >= 2048;
        }
        return m19764a(i10) >= c1306f.f4326a && m19764a(i11) >= c1306f.f4327b;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m19766c(C2141k c2141k, C1306f c1306f) {
        if (c2141k == null) {
            return false;
        }
        int iM8208c0 = c2141k.m8208c0();
        return (iM8208c0 == 90 || iM8208c0 == 270) ? m19765b(c2141k.getHeight(), c2141k.getWidth(), c1306f) : m19765b(c2141k.getWidth(), c2141k.getHeight(), c1306f);
    }
}
