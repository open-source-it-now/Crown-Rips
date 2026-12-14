package p178O9;

/* JADX INFO: renamed from: O9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1887a {

    /* JADX INFO: renamed from: a */
    private static final boolean f6769a = false;

    /* JADX INFO: renamed from: b */
    private static final ThreadLocal[] f6770b;

    static {
        ThreadLocal[] threadLocalArr = new ThreadLocal[4];
        for (int i10 = 0; i10 < 4; i10++) {
            threadLocalArr[i10] = new ThreadLocal();
        }
        f6770b = threadLocalArr;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m7351a() {
        return f6769a;
    }
}
