package p194Q1;

/* JADX INFO: renamed from: Q1.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2060b {
    /* JADX INFO: renamed from: a */
    public static int m7925a(int i10, int i11) {
        return ((i10 + 31) * 31) + i11;
    }

    /* JADX INFO: renamed from: b */
    public static int m7926b(Object obj, Object obj2) {
        return m7925a(obj == null ? 0 : obj.hashCode(), obj2 != null ? obj2.hashCode() : 0);
    }
}
