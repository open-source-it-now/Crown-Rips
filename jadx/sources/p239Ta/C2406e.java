package p239Ta;

/* JADX INFO: renamed from: Ta.e */
/* JADX INFO: loaded from: classes.dex */
public class C2406e {

    /* JADX INFO: renamed from: a */
    private final String f8257a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2404c f8258b;

    /* JADX INFO: renamed from: c */
    private final int f8259c;

    /* JADX INFO: renamed from: d */
    public static final C2406e f8234d = new C2406e("sha2-128f", new a(16, 16, 22, 6, 33, 66), 0);

    /* JADX INFO: renamed from: e */
    public static final C2406e f8235e = new C2406e("sha2-128s", new a(16, 16, 7, 12, 14, 63), 0);

    /* JADX INFO: renamed from: f */
    public static final C2406e f8236f = new C2406e("sha2-192f", new a(24, 16, 22, 8, 33, 66), 0);

    /* JADX INFO: renamed from: g */
    public static final C2406e f8237g = new C2406e("sha2-192s", new a(24, 16, 7, 14, 17, 63), 0);

    /* JADX INFO: renamed from: h */
    public static final C2406e f8238h = new C2406e("sha2-256f", new a(32, 16, 17, 9, 35, 68), 0);

    /* JADX INFO: renamed from: i */
    public static final C2406e f8239i = new C2406e("sha2-256s", new a(32, 16, 8, 14, 22, 64), 0);

    /* JADX INFO: renamed from: j */
    public static final C2406e f8240j = new C2406e("shake-128f", new b(16, 16, 22, 6, 33, 66), 0);

    /* JADX INFO: renamed from: k */
    public static final C2406e f8241k = new C2406e("shake-128s", new b(16, 16, 7, 12, 14, 63), 0);

    /* JADX INFO: renamed from: l */
    public static final C2406e f8242l = new C2406e("shake-192f", new b(24, 16, 22, 8, 33, 66), 0);

    /* JADX INFO: renamed from: m */
    public static final C2406e f8243m = new C2406e("shake-192s", new b(24, 16, 7, 14, 17, 63), 0);

    /* JADX INFO: renamed from: n */
    public static final C2406e f8244n = new C2406e("shake-256f", new b(32, 16, 17, 9, 35, 68), 0);

    /* JADX INFO: renamed from: o */
    public static final C2406e f8245o = new C2406e("shake-256s", new b(32, 16, 8, 14, 22, 64), 0);

    /* JADX INFO: renamed from: p */
    public static final C2406e f8246p = new C2406e("sha2-128f-with-sha256", new a(16, 16, 22, 6, 33, 66), 1);

    /* JADX INFO: renamed from: q */
    public static final C2406e f8247q = new C2406e("sha2-128s-with-sha256", new a(16, 16, 7, 12, 14, 63), 1);

    /* JADX INFO: renamed from: r */
    public static final C2406e f8248r = new C2406e("sha2-192f-with-sha512", new a(24, 16, 22, 8, 33, 66), 2);

    /* JADX INFO: renamed from: s */
    public static final C2406e f8249s = new C2406e("sha2-192s-with-sha512", new a(24, 16, 7, 14, 17, 63), 2);

    /* JADX INFO: renamed from: t */
    public static final C2406e f8250t = new C2406e("sha2-256f-with-sha512", new a(32, 16, 17, 9, 35, 68), 2);

    /* JADX INFO: renamed from: u */
    public static final C2406e f8251u = new C2406e("sha2-256s-with-sha512", new a(32, 16, 8, 14, 22, 64), 2);

    /* JADX INFO: renamed from: v */
    public static final C2406e f8252v = new C2406e("shake-128f-with-shake128", new b(16, 16, 22, 6, 33, 66), 3);

    /* JADX INFO: renamed from: w */
    public static final C2406e f8253w = new C2406e("shake-128s-with-shake128", new b(16, 16, 7, 12, 14, 63), 3);

    /* JADX INFO: renamed from: x */
    public static final C2406e f8254x = new C2406e("shake-192f-with-shake256", new b(24, 16, 22, 8, 33, 66), 4);

    /* JADX INFO: renamed from: y */
    public static final C2406e f8255y = new C2406e("shake-192s-with-shake256", new b(24, 16, 7, 14, 17, 63), 4);

    /* JADX INFO: renamed from: z */
    public static final C2406e f8256z = new C2406e("shake-256f-with-shake256", new b(32, 16, 17, 9, 35, 68), 4);

    /* JADX INFO: renamed from: A */
    public static final C2406e f8233A = new C2406e("shake-256s-with-shake256", new b(32, 16, 8, 14, 22, 64), 4);

    /* JADX INFO: renamed from: Ta.e$a */
    private static class a implements InterfaceC2404c {

        /* JADX INFO: renamed from: a */
        private final int f8260a;

        /* JADX INFO: renamed from: b */
        private final int f8261b;

        /* JADX INFO: renamed from: c */
        private final int f8262c;

        /* JADX INFO: renamed from: d */
        private final int f8263d;

        /* JADX INFO: renamed from: e */
        private final int f8264e;

        /* JADX INFO: renamed from: f */
        private final int f8265f;

        public a(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f8260a = i10;
            this.f8261b = i11;
            this.f8262c = i12;
            this.f8263d = i13;
            this.f8264e = i14;
            this.f8265f = i15;
        }

        @Override // p239Ta.InterfaceC2404c
        /* JADX INFO: renamed from: a */
        public int mo9348a() {
            return this.f8260a;
        }
    }

    /* JADX INFO: renamed from: Ta.e$b */
    private static class b implements InterfaceC2404c {

        /* JADX INFO: renamed from: a */
        private final int f8266a;

        /* JADX INFO: renamed from: b */
        private final int f8267b;

        /* JADX INFO: renamed from: c */
        private final int f8268c;

        /* JADX INFO: renamed from: d */
        private final int f8269d;

        /* JADX INFO: renamed from: e */
        private final int f8270e;

        /* JADX INFO: renamed from: f */
        private final int f8271f;

        public b(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f8266a = i10;
            this.f8267b = i11;
            this.f8268c = i12;
            this.f8269d = i13;
            this.f8270e = i14;
            this.f8271f = i15;
        }

        @Override // p239Ta.InterfaceC2404c
        /* JADX INFO: renamed from: a */
        public int mo9348a() {
            return this.f8266a;
        }
    }

    private C2406e(String str, InterfaceC2404c interfaceC2404c, int i10) {
        this.f8257a = str;
        this.f8258b = interfaceC2404c;
        this.f8259c = i10;
    }

    /* JADX INFO: renamed from: a */
    public int m9350a() {
        return this.f8258b.mo9348a();
    }
}
