package p250U9;

import p190P9.AbstractC1948K;

/* JADX INFO: renamed from: U9.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2598m {
    /* JADX INFO: renamed from: a */
    public static final void m10088a(int i10) {
        if (i10 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Expected positive parallelism level, but got " + i10).toString());
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC1948K m10089b(AbstractC1948K abstractC1948K, String str) {
        return str != null ? new C2608w(abstractC1948K, str) : abstractC1948K;
    }
}
