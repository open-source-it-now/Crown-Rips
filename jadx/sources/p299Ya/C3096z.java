package p299Ya;

import p575ub.AbstractC9176g;
import p575ub.InterfaceC9172c;

/* JADX INFO: renamed from: Ya.z */
/* JADX INFO: loaded from: classes.dex */
public final class C3096z extends AbstractC3086p implements InterfaceC9172c {

    /* JADX INFO: renamed from: c */
    private final C3094x f11096c;

    /* JADX INFO: renamed from: d */
    private final int f11097d;

    /* JADX INFO: renamed from: e */
    private final byte[] f11098e;

    /* JADX INFO: renamed from: f */
    private final byte[] f11099f;

    /* JADX INFO: renamed from: Ya.z$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private final C3094x f11100a;

        /* JADX INFO: renamed from: b */
        private byte[] f11101b = null;

        /* JADX INFO: renamed from: c */
        private byte[] f11102c = null;

        /* JADX INFO: renamed from: d */
        private byte[] f11103d = null;

        public b(C3094x c3094x) {
            this.f11100a = c3094x;
        }

        /* JADX INFO: renamed from: e */
        public C3096z m12084e() {
            return new C3096z(this);
        }

        /* JADX INFO: renamed from: f */
        public b m12085f(byte[] bArr) {
            this.f11103d = AbstractC3070A.m11891c(bArr);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m12086g(byte[] bArr) {
            this.f11102c = AbstractC3070A.m11891c(bArr);
            return this;
        }

        /* JADX INFO: renamed from: h */
        public b m12087h(byte[] bArr) {
            this.f11101b = AbstractC3070A.m11891c(bArr);
            return this;
        }
    }

    private C3096z(b bVar) {
        super(false, bVar.f11100a.m12052f());
        C3094x c3094x = bVar.f11100a;
        this.f11096c = c3094x;
        if (c3094x == null) {
            throw new NullPointerException("params == null");
        }
        int iM12054h = c3094x.m12054h();
        byte[] bArr = bVar.f11103d;
        if (bArr != null) {
            if (bArr.length == iM12054h + iM12054h) {
                this.f11097d = 0;
                this.f11098e = AbstractC3070A.m11895g(bArr, 0, iM12054h);
                this.f11099f = AbstractC3070A.m11895g(bArr, iM12054h, iM12054h);
                return;
            } else {
                if (bArr.length != iM12054h + 4 + iM12054h) {
                    throw new IllegalArgumentException("public key has wrong size");
                }
                this.f11097d = AbstractC9176g.m39394a(bArr, 0);
                this.f11098e = AbstractC3070A.m11895g(bArr, 4, iM12054h);
                this.f11099f = AbstractC3070A.m11895g(bArr, 4 + iM12054h, iM12054h);
                return;
            }
        }
        if (c3094x.m12051e() != null) {
            this.f11097d = c3094x.m12051e().mo11931a();
        } else {
            this.f11097d = 0;
        }
        byte[] bArr2 = bVar.f11101b;
        if (bArr2 == null) {
            this.f11098e = new byte[iM12054h];
        } else {
            if (bArr2.length != iM12054h) {
                throw new IllegalArgumentException("length of root must be equal to length of digest");
            }
            this.f11098e = bArr2;
        }
        byte[] bArr3 = bVar.f11102c;
        if (bArr3 == null) {
            this.f11099f = new byte[iM12054h];
        } else {
            if (bArr3.length != iM12054h) {
                throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
            }
            this.f11099f = bArr3;
        }
    }

    /* JADX INFO: renamed from: c */
    public C3094x m12076c() {
        return this.f11096c;
    }

    /* JADX INFO: renamed from: d */
    public byte[] m12077d() {
        return AbstractC3070A.m11891c(this.f11099f);
    }

    /* JADX INFO: renamed from: e */
    public byte[] m12078e() {
        return AbstractC3070A.m11891c(this.f11098e);
    }

    /* JADX INFO: renamed from: f */
    public byte[] m12079f() {
        byte[] bArr;
        int iM12054h = this.f11096c.m12054h();
        int i10 = this.f11097d;
        int i11 = 0;
        if (i10 != 0) {
            bArr = new byte[iM12054h + 4 + iM12054h];
            AbstractC9176g.m39396c(i10, bArr, 0);
            i11 = 4;
        } else {
            bArr = new byte[iM12054h + iM12054h];
        }
        AbstractC3070A.m11893e(bArr, this.f11098e, i11);
        AbstractC3070A.m11893e(bArr, this.f11099f, i11 + iM12054h);
        return bArr;
    }

    @Override // p575ub.InterfaceC9172c
    public byte[] getEncoded() {
        return m12079f();
    }
}
