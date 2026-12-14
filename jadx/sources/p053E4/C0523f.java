package p053E4;

/* JADX INFO: renamed from: E4.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0523f {

    /* JADX INFO: renamed from: c */
    private static final C0523f f1725c = new a().m2111a();

    /* JADX INFO: renamed from: a */
    private final long f1726a;

    /* JADX INFO: renamed from: b */
    private final long f1727b;

    /* JADX INFO: renamed from: E4.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private long f1728a = 0;

        /* JADX INFO: renamed from: b */
        private long f1729b = 0;

        a() {
        }

        /* JADX INFO: renamed from: a */
        public C0523f m2111a() {
            return new C0523f(this.f1728a, this.f1729b);
        }

        /* JADX INFO: renamed from: b */
        public a m2112b(long j10) {
            this.f1729b = j10;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m2113c(long j10) {
            this.f1728a = j10;
            return this;
        }
    }

    C0523f(long j10, long j11) {
        this.f1726a = j10;
        this.f1727b = j11;
    }

    /* JADX INFO: renamed from: c */
    public static a m2108c() {
        return new a();
    }

    /* JADX INFO: renamed from: a */
    public long m2109a() {
        return this.f1727b;
    }

    /* JADX INFO: renamed from: b */
    public long m2110b() {
        return this.f1726a;
    }
}
