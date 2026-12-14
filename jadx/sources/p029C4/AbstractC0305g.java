package p029C4;

/* JADX INFO: renamed from: C4.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0305g {

    /* JADX INFO: renamed from: C4.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        OK,
        TRANSIENT_ERROR,
        FATAL_ERROR,
        INVALID_PAYLOAD
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC0305g m1150a() {
        return new C0300b(a.FATAL_ERROR, -1L);
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC0305g m1151d() {
        return new C0300b(a.INVALID_PAYLOAD, -1L);
    }

    /* JADX INFO: renamed from: e */
    public static AbstractC0305g m1152e(long j10) {
        return new C0300b(a.OK, j10);
    }

    /* JADX INFO: renamed from: f */
    public static AbstractC0305g m1153f() {
        return new C0300b(a.TRANSIENT_ERROR, -1L);
    }

    /* JADX INFO: renamed from: b */
    public abstract long mo1142b();

    /* JADX INFO: renamed from: c */
    public abstract a mo1143c();
}
