package p190P9;

import p250U9.C2571E;

/* JADX INFO: renamed from: P9.p0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2018p0 {

    /* JADX INFO: renamed from: a */
    private static final C2571E f7015a = new C2571E("REMOVED_TASK");

    /* JADX INFO: renamed from: b */
    private static final C2571E f7016b = new C2571E("CLOSED_EMPTY");

    /* JADX INFO: renamed from: c */
    public static final long m7833c(long j10) {
        if (j10 <= 0) {
            return 0L;
        }
        if (j10 >= 9223372036854L) {
            return Long.MAX_VALUE;
        }
        return j10 * 1000000;
    }
}
