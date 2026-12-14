package p053E4;

/* JADX INFO: renamed from: E4.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0522e {

    /* JADX INFO: renamed from: c */
    private static final C0522e f1720c = new a().m2105a();

    /* JADX INFO: renamed from: a */
    private final long f1721a;

    /* JADX INFO: renamed from: b */
    private final long f1722b;

    /* JADX INFO: renamed from: E4.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private long f1723a = 0;

        /* JADX INFO: renamed from: b */
        private long f1724b = 0;

        a() {
        }

        /* JADX INFO: renamed from: a */
        public C0522e m2105a() {
            return new C0522e(this.f1723a, this.f1724b);
        }

        /* JADX INFO: renamed from: b */
        public a m2106b(long j10) {
            this.f1723a = j10;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m2107c(long j10) {
            this.f1724b = j10;
            return this;
        }
    }

    C0522e(long j10, long j11) {
        this.f1721a = j10;
        this.f1722b = j11;
    }

    /* JADX INFO: renamed from: c */
    public static a m2102c() {
        return new a();
    }

    /* JADX INFO: renamed from: a */
    public long m2103a() {
        return this.f1721a;
    }

    /* JADX INFO: renamed from: b */
    public long m2104b() {
        return this.f1722b;
    }
}
