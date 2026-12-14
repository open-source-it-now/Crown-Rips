package p299Ya;

import p575ub.AbstractC9176g;

/* JADX INFO: renamed from: Ya.o */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3085o {

    /* JADX INFO: renamed from: a */
    private final int f11030a;

    /* JADX INFO: renamed from: b */
    private final long f11031b;

    /* JADX INFO: renamed from: c */
    private final int f11032c;

    /* JADX INFO: renamed from: d */
    private final int f11033d;

    /* JADX INFO: renamed from: Ya.o$a */
    protected static abstract class a {

        /* JADX INFO: renamed from: a */
        private final int f11034a;

        /* JADX INFO: renamed from: b */
        private int f11035b = 0;

        /* JADX INFO: renamed from: c */
        private long f11036c = 0;

        /* JADX INFO: renamed from: d */
        private int f11037d = 0;

        protected a(int i10) {
            this.f11034a = i10;
        }

        /* JADX INFO: renamed from: e */
        protected abstract a mo11942e();

        /* JADX INFO: renamed from: f */
        protected a m11995f(int i10) {
            this.f11037d = i10;
            return mo11942e();
        }

        /* JADX INFO: renamed from: g */
        protected a m11996g(int i10) {
            this.f11035b = i10;
            return mo11942e();
        }

        /* JADX INFO: renamed from: h */
        protected a m11997h(long j10) {
            this.f11036c = j10;
            return mo11942e();
        }
    }

    protected AbstractC3085o(a aVar) {
        this.f11030a = aVar.f11035b;
        this.f11031b = aVar.f11036c;
        this.f11032c = aVar.f11034a;
        this.f11033d = aVar.f11037d;
    }

    /* JADX INFO: renamed from: a */
    public final int m11988a() {
        return this.f11033d;
    }

    /* JADX INFO: renamed from: b */
    protected final int m11989b() {
        return this.f11030a;
    }

    /* JADX INFO: renamed from: c */
    protected final long m11990c() {
        return this.f11031b;
    }

    /* JADX INFO: renamed from: d */
    protected byte[] mo11937d() {
        byte[] bArr = new byte[32];
        AbstractC9176g.m39396c(this.f11030a, bArr, 0);
        AbstractC9176g.m39401h(this.f11031b, bArr, 4);
        AbstractC9176g.m39396c(this.f11032c, bArr, 12);
        AbstractC9176g.m39396c(this.f11033d, bArr, 28);
        return bArr;
    }
}
