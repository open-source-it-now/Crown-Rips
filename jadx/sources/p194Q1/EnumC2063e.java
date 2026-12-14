package p194Q1;

/* JADX INFO: renamed from: Q1.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC2063e {
    YES,
    NO,
    UNSET;

    /* JADX INFO: renamed from: Q1.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f7121a;

        static {
            int[] iArr = new int[EnumC2063e.values().length];
            f7121a = iArr;
            try {
                iArr[EnumC2063e.YES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7121a[EnumC2063e.NO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7121a[EnumC2063e.UNSET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static EnumC2063e m7929c(boolean z10) {
        return z10 ? YES : NO;
    }

    /* JADX INFO: renamed from: a */
    public boolean m7930a() {
        int i10 = a.f7121a[ordinal()];
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2) {
            return false;
        }
        if (i10 == 3) {
            throw new IllegalStateException("No boolean equivalent for UNSET");
        }
        throw new IllegalStateException("Unrecognized TriState value: " + this);
    }

    /* JADX INFO: renamed from: b */
    public boolean m7931b() {
        return this != UNSET;
    }
}
