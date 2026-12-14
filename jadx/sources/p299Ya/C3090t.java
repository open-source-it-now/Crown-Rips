package p299Ya;

import p575ub.AbstractC9176g;
import p575ub.InterfaceC9172c;

/* JADX INFO: renamed from: Ya.t */
/* JADX INFO: loaded from: classes.dex */
public final class C3090t extends AbstractC3087q implements InterfaceC9172c {

    /* JADX INFO: renamed from: c */
    private final C3088r f11062c;

    /* JADX INFO: renamed from: d */
    private final int f11063d;

    /* JADX INFO: renamed from: e */
    private final byte[] f11064e;

    /* JADX INFO: renamed from: f */
    private final byte[] f11065f;

    /* JADX INFO: renamed from: Ya.t$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private final C3088r f11066a;

        /* JADX INFO: renamed from: b */
        private byte[] f11067b = null;

        /* JADX INFO: renamed from: c */
        private byte[] f11068c = null;

        /* JADX INFO: renamed from: d */
        private byte[] f11069d = null;

        public b(C3088r c3088r) {
            this.f11066a = c3088r;
        }

        /* JADX INFO: renamed from: e */
        public C3090t m12038e() {
            return new C3090t(this);
        }

        /* JADX INFO: renamed from: f */
        public b m12039f(byte[] bArr) {
            this.f11069d = AbstractC3070A.m11891c(bArr);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m12040g(byte[] bArr) {
            this.f11068c = AbstractC3070A.m11891c(bArr);
            return this;
        }

        /* JADX INFO: renamed from: h */
        public b m12041h(byte[] bArr) {
            this.f11067b = AbstractC3070A.m11891c(bArr);
            return this;
        }
    }

    private C3090t(b bVar) {
        super(false, bVar.f11066a.m12006e());
        C3088r c3088r = bVar.f11066a;
        this.f11062c = c3088r;
        if (c3088r == null) {
            throw new NullPointerException("params == null");
        }
        int iM12007f = c3088r.m12007f();
        byte[] bArr = bVar.f11069d;
        if (bArr != null) {
            if (bArr.length == iM12007f + iM12007f) {
                this.f11063d = 0;
                this.f11064e = AbstractC3070A.m11895g(bArr, 0, iM12007f);
                this.f11065f = AbstractC3070A.m11895g(bArr, iM12007f, iM12007f);
                return;
            } else {
                if (bArr.length != iM12007f + 4 + iM12007f) {
                    throw new IllegalArgumentException("public key has wrong size");
                }
                this.f11063d = AbstractC9176g.m39394a(bArr, 0);
                this.f11064e = AbstractC3070A.m11895g(bArr, 4, iM12007f);
                this.f11065f = AbstractC3070A.m11895g(bArr, 4 + iM12007f, iM12007f);
                return;
            }
        }
        if (c3088r.m12005d() != null) {
            this.f11063d = c3088r.m12005d().mo11931a();
        } else {
            this.f11063d = 0;
        }
        byte[] bArr2 = bVar.f11067b;
        if (bArr2 == null) {
            this.f11064e = new byte[iM12007f];
        } else {
            if (bArr2.length != iM12007f) {
                throw new IllegalArgumentException("length of root must be equal to length of digest");
            }
            this.f11064e = bArr2;
        }
        byte[] bArr3 = bVar.f11068c;
        if (bArr3 == null) {
            this.f11065f = new byte[iM12007f];
        } else {
            if (bArr3.length != iM12007f) {
                throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
            }
            this.f11065f = bArr3;
        }
    }

    /* JADX INFO: renamed from: c */
    public C3088r m12030c() {
        return this.f11062c;
    }

    /* JADX INFO: renamed from: d */
    public byte[] m12031d() {
        return AbstractC3070A.m11891c(this.f11065f);
    }

    /* JADX INFO: renamed from: e */
    public byte[] m12032e() {
        return AbstractC3070A.m11891c(this.f11064e);
    }

    /* JADX INFO: renamed from: f */
    public byte[] m12033f() {
        byte[] bArr;
        int iM12007f = this.f11062c.m12007f();
        int i10 = this.f11063d;
        int i11 = 0;
        if (i10 != 0) {
            bArr = new byte[iM12007f + 4 + iM12007f];
            AbstractC9176g.m39396c(i10, bArr, 0);
            i11 = 4;
        } else {
            bArr = new byte[iM12007f + iM12007f];
        }
        AbstractC3070A.m11893e(bArr, this.f11064e, i11);
        AbstractC3070A.m11893e(bArr, this.f11065f, i11 + iM12007f);
        return bArr;
    }

    @Override // p575ub.InterfaceC9172c
    public byte[] getEncoded() {
        return m12033f();
    }
}
