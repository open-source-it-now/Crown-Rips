package p143La;

/* JADX INFO: renamed from: La.l */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1447l {
    /* JADX INFO: renamed from: a */
    static int m5356a(int i10) {
        return i10 + ((i10 >> 31) & 8380417);
    }

    /* JADX INFO: renamed from: b */
    static int m5357b(long j10) {
        return (int) ((j10 - (((long) ((int) (58728449 * j10))) * 8380417)) >>> 32);
    }

    /* JADX INFO: renamed from: c */
    static int m5358c(int i10) {
        return i10 - (((4194304 + i10) >> 23) * 8380417);
    }
}
