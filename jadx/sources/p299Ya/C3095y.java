package p299Ya;

import java.io.IOException;
import p575ub.AbstractC9170a;
import p575ub.AbstractC9176g;
import p575ub.InterfaceC9172c;

/* JADX INFO: renamed from: Ya.y */
/* JADX INFO: loaded from: classes.dex */
public final class C3095y extends AbstractC3086p implements InterfaceC9172c {

    /* JADX INFO: renamed from: c */
    private final C3094x f11081c;

    /* JADX INFO: renamed from: d */
    private final byte[] f11082d;

    /* JADX INFO: renamed from: e */
    private final byte[] f11083e;

    /* JADX INFO: renamed from: f */
    private final byte[] f11084f;

    /* JADX INFO: renamed from: i */
    private final byte[] f11085i;

    /* JADX INFO: renamed from: n */
    private volatile C3071a f11086n;

    /* JADX INFO: renamed from: Ya.y$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private final C3094x f11087a;

        /* JADX INFO: renamed from: b */
        private int f11088b = 0;

        /* JADX INFO: renamed from: c */
        private int f11089c = -1;

        /* JADX INFO: renamed from: d */
        private byte[] f11090d = null;

        /* JADX INFO: renamed from: e */
        private byte[] f11091e = null;

        /* JADX INFO: renamed from: f */
        private byte[] f11092f = null;

        /* JADX INFO: renamed from: g */
        private byte[] f11093g = null;

        /* JADX INFO: renamed from: h */
        private C3071a f11094h = null;

        /* JADX INFO: renamed from: i */
        private byte[] f11095i = null;

        public b(C3094x c3094x) {
            this.f11087a = c3094x;
        }

        /* JADX INFO: renamed from: j */
        public C3095y m12068j() {
            return new C3095y(this);
        }

        /* JADX INFO: renamed from: k */
        public b m12069k(C3071a c3071a) {
            this.f11094h = c3071a;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public b m12070l(int i10) {
            this.f11088b = i10;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public b m12071m(int i10) {
            this.f11089c = i10;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public b m12072n(byte[] bArr) {
            this.f11092f = AbstractC3070A.m11891c(bArr);
            return this;
        }

        /* JADX INFO: renamed from: o */
        public b m12073o(byte[] bArr) {
            this.f11093g = AbstractC3070A.m11891c(bArr);
            return this;
        }

        /* JADX INFO: renamed from: p */
        public b m12074p(byte[] bArr) {
            this.f11091e = AbstractC3070A.m11891c(bArr);
            return this;
        }

        /* JADX INFO: renamed from: q */
        public b m12075q(byte[] bArr) {
            this.f11090d = AbstractC3070A.m11891c(bArr);
            return this;
        }
    }

    private C3095y(b bVar) {
        super(true, bVar.f11087a.m12052f());
        C3094x c3094x = bVar.f11087a;
        this.f11081c = c3094x;
        if (c3094x == null) {
            throw new NullPointerException("params == null");
        }
        int iM12054h = c3094x.m12054h();
        byte[] bArr = bVar.f11095i;
        if (bArr != null) {
            int iM12048b = c3094x.m12048b();
            int iM39394a = AbstractC9176g.m39394a(bArr, 0);
            if (!AbstractC3070A.m11900l(iM12048b, iM39394a)) {
                throw new IllegalArgumentException("index out of bounds");
            }
            this.f11082d = AbstractC3070A.m11895g(bArr, 4, iM12054h);
            int i10 = 4 + iM12054h;
            this.f11083e = AbstractC3070A.m11895g(bArr, i10, iM12054h);
            int i11 = i10 + iM12054h;
            this.f11084f = AbstractC3070A.m11895g(bArr, i11, iM12054h);
            int i12 = i11 + iM12054h;
            this.f11085i = AbstractC3070A.m11895g(bArr, i12, iM12054h);
            int i13 = i12 + iM12054h;
            try {
                C3071a c3071a = (C3071a) AbstractC3070A.m11894f(AbstractC3070A.m11895g(bArr, i13, bArr.length - i13), C3071a.class);
                if (c3071a.m11910b() != iM39394a) {
                    throw new IllegalStateException("serialized BDS has wrong index");
                }
                this.f11086n = c3071a.m11913h(bVar.f11087a.m12053g());
                return;
            } catch (IOException e10) {
                throw new IllegalArgumentException(e10.getMessage(), e10);
            } catch (ClassNotFoundException e11) {
                throw new IllegalArgumentException(e11.getMessage(), e11);
            }
        }
        byte[] bArr2 = bVar.f11090d;
        if (bArr2 == null) {
            this.f11082d = new byte[iM12054h];
        } else {
            if (bArr2.length != iM12054h) {
                throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
            }
            this.f11082d = bArr2;
        }
        byte[] bArr3 = bVar.f11091e;
        if (bArr3 == null) {
            this.f11083e = new byte[iM12054h];
        } else {
            if (bArr3.length != iM12054h) {
                throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
            }
            this.f11083e = bArr3;
        }
        byte[] bArr4 = bVar.f11092f;
        if (bArr4 == null) {
            this.f11084f = new byte[iM12054h];
        } else {
            if (bArr4.length != iM12054h) {
                throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
            }
            this.f11084f = bArr4;
        }
        byte[] bArr5 = bVar.f11093g;
        if (bArr5 == null) {
            this.f11085i = new byte[iM12054h];
        } else {
            if (bArr5.length != iM12054h) {
                throw new IllegalArgumentException("size of root needs to be equal size of digest");
            }
            this.f11085i = bArr5;
        }
        C3071a c3071a2 = bVar.f11094h;
        if (c3071a2 != null) {
            this.f11086n = c3071a2;
        } else if (bVar.f11088b >= (1 << c3094x.m12048b()) - 2 || bArr4 == null || bArr2 == null) {
            c3071a2 = new C3071a(c3094x, (1 << c3094x.m12048b()) - 1, bVar.f11088b);
            this.f11086n = c3071a2;
        } else {
            this.f11086n = new C3071a(c3094x, bArr4, bArr2, (C3080j) new C3080j.b().m11968l(), bVar.f11088b);
        }
        if (bVar.f11089c >= 0 && bVar.f11089c != this.f11086n.m11911c()) {
            throw new IllegalArgumentException("maxIndex set but not reflected in state");
        }
    }

    /* JADX INFO: renamed from: c */
    public C3094x m12057c() {
        return this.f11081c;
    }

    /* JADX INFO: renamed from: d */
    public byte[] m12058d() {
        byte[] bArrM39374h;
        synchronized (this) {
            try {
                int iM12054h = this.f11081c.m12054h();
                byte[] bArr = new byte[iM12054h + 4 + iM12054h + iM12054h + iM12054h];
                AbstractC9176g.m39396c(this.f11086n.m11910b(), bArr, 0);
                AbstractC3070A.m11893e(bArr, this.f11082d, 4);
                int i10 = 4 + iM12054h;
                AbstractC3070A.m11893e(bArr, this.f11083e, i10);
                int i11 = i10 + iM12054h;
                AbstractC3070A.m11893e(bArr, this.f11084f, i11);
                AbstractC3070A.m11893e(bArr, this.f11085i, i11 + iM12054h);
                try {
                    bArrM39374h = AbstractC9170a.m39374h(bArr, AbstractC3070A.m11904p(this.f11086n));
                } catch (IOException e10) {
                    throw new RuntimeException("error serializing bds state: " + e10.getMessage());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrM39374h;
    }

    @Override // p575ub.InterfaceC9172c
    public byte[] getEncoded() {
        byte[] bArrM12058d;
        synchronized (this) {
            bArrM12058d = m12058d();
        }
        return bArrM12058d;
    }
}
