package p119Ja;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.WeakHashMap;
import la.InterfaceC8232j;
import p035Ca.C0427a;
import p575ub.AbstractC9170a;
import p600wb.AbstractC9315a;

/* JADX INFO: renamed from: Ja.k */
/* JADX INFO: loaded from: classes.dex */
public class C1142k extends AbstractC1141j {

    /* JADX INFO: renamed from: r */
    private static a f3719r;

    /* JADX INFO: renamed from: s */
    private static a[] f3720s;

    /* JADX INFO: renamed from: b */
    private final byte[] f3721b;

    /* JADX INFO: renamed from: c */
    private final C1145n f3722c;

    /* JADX INFO: renamed from: d */
    private final C1136e f3723d;

    /* JADX INFO: renamed from: e */
    private final int f3724e;

    /* JADX INFO: renamed from: f */
    private final byte[] f3725f;

    /* JADX INFO: renamed from: i */
    private final Map f3726i;

    /* JADX INFO: renamed from: n */
    private final int f3727n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC8232j f3728o;

    /* JADX INFO: renamed from: p */
    private int f3729p;

    /* JADX INFO: renamed from: q */
    private C1143l f3730q;

    /* JADX INFO: renamed from: Ja.k$a */
    private static class a {

        /* JADX INFO: renamed from: a */
        private final int f3731a;

        a(int i10) {
            this.f3731a = i10;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && ((a) obj).f3731a == this.f3731a;
        }

        public int hashCode() {
            return this.f3731a;
        }
    }

    static {
        a aVar = new a(1);
        f3719r = aVar;
        a[] aVarArr = new a[129];
        f3720s = aVarArr;
        aVarArr[1] = aVar;
        int i10 = 2;
        while (true) {
            a[] aVarArr2 = f3720s;
            if (i10 >= aVarArr2.length) {
                return;
            }
            aVarArr2[i10] = new a(i10);
            i10++;
        }
    }

    public C1142k(C1145n c1145n, C1136e c1136e, int i10, byte[] bArr, int i11, byte[] bArr2) {
        super(true);
        this.f3722c = c1145n;
        this.f3723d = c1136e;
        this.f3729p = i10;
        this.f3721b = AbstractC9170a.m39372f(bArr);
        this.f3724e = i11;
        this.f3725f = AbstractC9170a.m39372f(bArr2);
        this.f3727n = 1 << (c1145n.m4333c() + 1);
        this.f3726i = new WeakHashMap();
        this.f3728o = AbstractC1133b.m4272d(c1145n);
    }

    /* JADX INFO: renamed from: b */
    private byte[] m4312b(int i10) {
        int iM4333c = 1 << m4324n().m4333c();
        if (i10 >= iM4333c) {
            AbstractC1147p.m4340a(m4317f(), this.f3728o);
            AbstractC1147p.m4342c(i10, this.f3728o);
            AbstractC1147p.m4341b((short) -32126, this.f3728o);
            AbstractC1147p.m4340a(AbstractC1146o.m4339d(m4322l(), m4317f(), i10 - iM4333c, m4320j()), this.f3728o);
            byte[] bArr = new byte[this.f3728o.mo4276e()];
            this.f3728o.mo4273a(bArr, 0);
            return bArr;
        }
        int i11 = i10 * 2;
        byte[] bArrM4315c = m4315c(i11);
        byte[] bArrM4315c2 = m4315c(i11 + 1);
        AbstractC1147p.m4340a(m4317f(), this.f3728o);
        AbstractC1147p.m4342c(i10, this.f3728o);
        AbstractC1147p.m4341b((short) -31869, this.f3728o);
        AbstractC1147p.m4340a(bArrM4315c, this.f3728o);
        AbstractC1147p.m4340a(bArrM4315c2, this.f3728o);
        byte[] bArr2 = new byte[this.f3728o.mo4276e()];
        this.f3728o.mo4273a(bArr2, 0);
        return bArr2;
    }

    /* JADX INFO: renamed from: d */
    private byte[] m4313d(a aVar) {
        byte[] bArrM4312b;
        synchronized (this.f3726i) {
            try {
                bArrM4312b = (byte[]) this.f3726i.get(aVar);
                if (bArrM4312b == null) {
                    bArrM4312b = m4312b(aVar.f3731a);
                    this.f3726i.put(aVar, bArrM4312b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrM4312b;
    }

    /* JADX INFO: renamed from: i */
    public static C1142k m4314i(Object obj) throws Throwable {
        Throwable th;
        if (obj instanceof C1142k) {
            return (C1142k) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            if (dataInputStream.readInt() != 0) {
                throw new IllegalStateException("expected version 0 lms private key");
            }
            C1145n c1145nM4331e = C1145n.m4331e(dataInputStream.readInt());
            C1136e c1136eM4291f = C1136e.m4291f(dataInputStream.readInt());
            byte[] bArr = new byte[16];
            dataInputStream.readFully(bArr);
            int i10 = dataInputStream.readInt();
            int i11 = dataInputStream.readInt();
            int i12 = dataInputStream.readInt();
            if (i12 < 0) {
                throw new IllegalStateException("secret length less than zero");
            }
            if (i12 <= dataInputStream.available()) {
                byte[] bArr2 = new byte[i12];
                dataInputStream.readFully(bArr2);
                return new C1142k(c1145nM4331e, c1136eM4291f, i10, bArr, i11, bArr2);
            }
            throw new IOException("secret length exceeded " + dataInputStream.available());
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return m4314i(AbstractC9315a.m39856c((InputStream) obj));
            }
            throw new IllegalArgumentException("cannot parse " + obj);
        }
        DataInputStream dataInputStream2 = null;
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                C1142k c1142kM4314i = m4314i(dataInputStream3);
                dataInputStream3.close();
                return c1142kM4314i;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream3;
                if (dataInputStream2 == null) {
                    throw th;
                }
                dataInputStream2.close();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: c */
    byte[] m4315c(int i10) {
        if (i10 >= this.f3727n) {
            return m4312b(i10);
        }
        a[] aVarArr = f3720s;
        return m4313d(i10 < aVarArr.length ? aVarArr[i10] : new a(i10));
    }

    /* JADX INFO: renamed from: e */
    public C1140i m4316e() {
        int iM4333c = m4324n().m4333c();
        int iM4318g = m4318g();
        C1137f c1137fM4321k = m4321k();
        int i10 = (1 << iM4333c) + iM4318g;
        byte[][] bArr = new byte[iM4333c][];
        for (int i11 = 0; i11 < iM4333c; i11++) {
            bArr[i11] = m4315c((i10 / (1 << i11)) ^ 1);
        }
        return c1137fM4321k.m4302e(m4324n(), bArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1142k c1142k = (C1142k) obj;
        if (this.f3729p != c1142k.f3729p || this.f3724e != c1142k.f3724e || !AbstractC9170a.m39369c(this.f3721b, c1142k.f3721b)) {
            return false;
        }
        C1145n c1145n = this.f3722c;
        if (c1145n == null ? c1142k.f3722c != null : !c1145n.equals(c1142k.f3722c)) {
            return false;
        }
        C1136e c1136e = this.f3723d;
        if (c1136e == null ? c1142k.f3723d == null : c1136e.equals(c1142k.f3723d)) {
            return AbstractC9170a.m39369c(this.f3725f, c1142k.f3725f);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public byte[] m4317f() {
        return AbstractC9170a.m39372f(this.f3721b);
    }

    /* JADX INFO: renamed from: g */
    public synchronized int m4318g() {
        return this.f3729p;
    }

    @Override // p119Ja.AbstractC1141j, p575ub.InterfaceC9172c
    public byte[] getEncoded() {
        return C1132a.m4259f().m4267i(0).m4267i(this.f3722c.m4335f()).m4267i(this.f3723d.m4296g()).m4263d(this.f3721b).m4267i(this.f3729p).m4267i(this.f3724e).m4267i(this.f3725f.length).m4263d(this.f3725f).m4261b();
    }

    /* JADX INFO: renamed from: h */
    public int m4319h() {
        return this.f3724e;
    }

    public int hashCode() {
        int iM39383q = ((this.f3729p * 31) + AbstractC9170a.m39383q(this.f3721b)) * 31;
        C1145n c1145n = this.f3722c;
        int iHashCode = (iM39383q + (c1145n != null ? c1145n.hashCode() : 0)) * 31;
        C1136e c1136e = this.f3723d;
        return ((((iHashCode + (c1136e != null ? c1136e.hashCode() : 0)) * 31) + this.f3724e) * 31) + AbstractC9170a.m39383q(this.f3725f);
    }

    /* JADX INFO: renamed from: j */
    public byte[] m4320j() {
        return AbstractC9170a.m39372f(this.f3725f);
    }

    /* JADX INFO: renamed from: k */
    C1137f m4321k() {
        C1137f c1137f;
        synchronized (this) {
            try {
                int i10 = this.f3729p;
                if (i10 >= this.f3724e) {
                    throw new C0427a("ots private key exhausted");
                }
                c1137f = new C1137f(this.f3723d, this.f3721b, i10, this.f3725f);
                m4325o();
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1137f;
    }

    /* JADX INFO: renamed from: l */
    public C1136e m4322l() {
        return this.f3723d;
    }

    /* JADX INFO: renamed from: m */
    public C1143l m4323m() {
        C1143l c1143l;
        synchronized (this) {
            try {
                if (this.f3730q == null) {
                    this.f3730q = new C1143l(this.f3722c, this.f3723d, m4313d(f3719r), this.f3721b);
                }
                c1143l = this.f3730q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1143l;
    }

    /* JADX INFO: renamed from: n */
    public C1145n m4324n() {
        return this.f3722c;
    }

    /* JADX INFO: renamed from: o */
    synchronized void m4325o() {
        this.f3729p++;
    }
}
