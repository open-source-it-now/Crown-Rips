package p299Ya;

import java.io.IOException;
import p575ub.AbstractC9170a;
import p575ub.InterfaceC9172c;

/* JADX INFO: renamed from: Ya.s */
/* JADX INFO: loaded from: classes.dex */
public final class C3089s extends AbstractC3087q implements InterfaceC9172c {

    /* JADX INFO: renamed from: c */
    private final C3088r f11045c;

    /* JADX INFO: renamed from: d */
    private final byte[] f11046d;

    /* JADX INFO: renamed from: e */
    private final byte[] f11047e;

    /* JADX INFO: renamed from: f */
    private final byte[] f11048f;

    /* JADX INFO: renamed from: i */
    private final byte[] f11049i;

    /* JADX INFO: renamed from: n */
    private volatile long f11050n;

    /* JADX INFO: renamed from: o */
    private volatile C3072b f11051o;

    /* JADX INFO: renamed from: Ya.s$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private final C3088r f11052a;

        /* JADX INFO: renamed from: b */
        private long f11053b = 0;

        /* JADX INFO: renamed from: c */
        private long f11054c = -1;

        /* JADX INFO: renamed from: d */
        private byte[] f11055d = null;

        /* JADX INFO: renamed from: e */
        private byte[] f11056e = null;

        /* JADX INFO: renamed from: f */
        private byte[] f11057f = null;

        /* JADX INFO: renamed from: g */
        private byte[] f11058g = null;

        /* JADX INFO: renamed from: h */
        private C3072b f11059h = null;

        /* JADX INFO: renamed from: i */
        private byte[] f11060i = null;

        /* JADX INFO: renamed from: j */
        private C3094x f11061j = null;

        public b(C3088r c3088r) {
            this.f11052a = c3088r;
        }

        /* JADX INFO: renamed from: k */
        public C3089s m12022k() {
            return new C3089s(this);
        }

        /* JADX INFO: renamed from: l */
        public b m12023l(C3072b c3072b) {
            if (c3072b.m11915b() == 0) {
                this.f11059h = new C3072b(c3072b, (1 << this.f11052a.m12002a()) - 1);
                return this;
            }
            this.f11059h = c3072b;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public b m12024m(long j10) {
            this.f11053b = j10;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public b m12025n(long j10) {
            this.f11054c = j10;
            return this;
        }

        /* JADX INFO: renamed from: o */
        public b m12026o(byte[] bArr) {
            this.f11057f = AbstractC3070A.m11891c(bArr);
            return this;
        }

        /* JADX INFO: renamed from: p */
        public b m12027p(byte[] bArr) {
            this.f11058g = AbstractC3070A.m11891c(bArr);
            return this;
        }

        /* JADX INFO: renamed from: q */
        public b m12028q(byte[] bArr) {
            this.f11056e = AbstractC3070A.m11891c(bArr);
            return this;
        }

        /* JADX INFO: renamed from: r */
        public b m12029r(byte[] bArr) {
            this.f11055d = AbstractC3070A.m11891c(bArr);
            return this;
        }
    }

    private C3089s(b bVar) {
        super(true, bVar.f11052a.m12006e());
        C3088r c3088r = bVar.f11052a;
        this.f11045c = c3088r;
        if (c3088r == null) {
            throw new NullPointerException("params == null");
        }
        int iM12007f = c3088r.m12007f();
        byte[] bArr = bVar.f11060i;
        if (bArr != null) {
            if (bVar.f11061j == null) {
                throw new NullPointerException("xmss == null");
            }
            int iM12002a = c3088r.m12002a();
            int i10 = (iM12002a + 7) / 8;
            this.f11050n = AbstractC3070A.m11889a(bArr, 0, i10);
            if (!AbstractC3070A.m11900l(iM12002a, this.f11050n)) {
                throw new IllegalArgumentException("index out of bounds");
            }
            this.f11046d = AbstractC3070A.m11895g(bArr, i10, iM12007f);
            int i11 = i10 + iM12007f;
            this.f11047e = AbstractC3070A.m11895g(bArr, i11, iM12007f);
            int i12 = i11 + iM12007f;
            this.f11048f = AbstractC3070A.m11895g(bArr, i12, iM12007f);
            int i13 = i12 + iM12007f;
            this.f11049i = AbstractC3070A.m11895g(bArr, i13, iM12007f);
            int i14 = i13 + iM12007f;
            try {
                this.f11051o = ((C3072b) AbstractC3070A.m11894f(AbstractC3070A.m11895g(bArr, i14, bArr.length - i14), C3072b.class)).m11919f(bVar.f11061j.m12053g());
                return;
            } catch (IOException e10) {
                throw new IllegalArgumentException(e10.getMessage(), e10);
            } catch (ClassNotFoundException e11) {
                throw new IllegalArgumentException(e11.getMessage(), e11);
            }
        }
        this.f11050n = bVar.f11053b;
        byte[] bArr2 = bVar.f11055d;
        if (bArr2 == null) {
            this.f11046d = new byte[iM12007f];
        } else {
            if (bArr2.length != iM12007f) {
                throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
            }
            this.f11046d = bArr2;
        }
        byte[] bArr3 = bVar.f11056e;
        if (bArr3 == null) {
            this.f11047e = new byte[iM12007f];
        } else {
            if (bArr3.length != iM12007f) {
                throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
            }
            this.f11047e = bArr3;
        }
        byte[] bArr4 = bVar.f11057f;
        if (bArr4 == null) {
            this.f11048f = new byte[iM12007f];
        } else {
            if (bArr4.length != iM12007f) {
                throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
            }
            this.f11048f = bArr4;
        }
        byte[] bArr5 = bVar.f11058g;
        if (bArr5 == null) {
            this.f11049i = new byte[iM12007f];
        } else {
            if (bArr5.length != iM12007f) {
                throw new IllegalArgumentException("size of root needs to be equal size of digest");
            }
            this.f11049i = bArr5;
        }
        C3072b c3072b = bVar.f11059h;
        if (c3072b != null) {
            this.f11051o = c3072b;
        } else {
            if (!AbstractC3070A.m11900l(c3088r.m12002a(), bVar.f11053b) || bArr4 == null || bArr2 == null) {
                c3072b = new C3072b(bVar.f11054c + 1);
                this.f11051o = c3072b;
            } else {
                this.f11051o = new C3072b(c3088r, bVar.f11053b, bArr4, bArr2);
            }
        }
        if (bVar.f11054c >= 0 && bVar.f11054c != this.f11051o.m11915b()) {
            throw new IllegalArgumentException("maxIndex set but not reflected in state");
        }
    }

    /* JADX INFO: renamed from: c */
    public C3088r m12010c() {
        return this.f11045c;
    }

    /* JADX INFO: renamed from: d */
    public byte[] m12011d() {
        byte[] bArrM39374h;
        synchronized (this) {
            try {
                int iM12007f = this.f11045c.m12007f();
                int iM12002a = (this.f11045c.m12002a() + 7) / 8;
                byte[] bArr = new byte[iM12002a + iM12007f + iM12007f + iM12007f + iM12007f];
                AbstractC3070A.m11893e(bArr, AbstractC3070A.m11905q(this.f11050n, iM12002a), 0);
                AbstractC3070A.m11893e(bArr, this.f11046d, iM12002a);
                int i10 = iM12002a + iM12007f;
                AbstractC3070A.m11893e(bArr, this.f11047e, i10);
                int i11 = i10 + iM12007f;
                AbstractC3070A.m11893e(bArr, this.f11048f, i11);
                AbstractC3070A.m11893e(bArr, this.f11049i, i11 + iM12007f);
                try {
                    bArrM39374h = AbstractC9170a.m39374h(bArr, AbstractC3070A.m11904p(this.f11051o));
                } catch (IOException e10) {
                    throw new IllegalStateException("error serializing bds state: " + e10.getMessage(), e10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrM39374h;
    }

    @Override // p575ub.InterfaceC9172c
    public byte[] getEncoded() {
        byte[] bArrM12011d;
        synchronized (this) {
            bArrM12011d = m12011d();
        }
        return bArrM12011d;
    }
}
