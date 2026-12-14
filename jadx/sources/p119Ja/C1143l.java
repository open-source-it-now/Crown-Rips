package p119Ja;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import p575ub.AbstractC9170a;
import p600wb.AbstractC9315a;

/* JADX INFO: renamed from: Ja.l */
/* JADX INFO: loaded from: classes.dex */
public class C1143l extends AbstractC1141j {

    /* JADX INFO: renamed from: b */
    private final C1145n f3732b;

    /* JADX INFO: renamed from: c */
    private final C1136e f3733c;

    /* JADX INFO: renamed from: d */
    private final byte[] f3734d;

    /* JADX INFO: renamed from: e */
    private final byte[] f3735e;

    public C1143l(C1145n c1145n, C1136e c1136e, byte[] bArr, byte[] bArr2) {
        super(false);
        this.f3732b = c1145n;
        this.f3733c = c1136e;
        this.f3734d = AbstractC9170a.m39372f(bArr2);
        this.f3735e = AbstractC9170a.m39372f(bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C1143l m4327b(Object obj) throws Throwable {
        if (obj instanceof C1143l) {
            return (C1143l) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            C1145n c1145nM4331e = C1145n.m4331e(dataInputStream.readInt());
            C1136e c1136eM4291f = C1136e.m4291f(dataInputStream.readInt());
            byte[] bArr = new byte[16];
            dataInputStream.readFully(bArr);
            byte[] bArr2 = new byte[c1145nM4331e.m4334d()];
            dataInputStream.readFully(bArr2);
            return new C1143l(c1145nM4331e, c1136eM4291f, bArr2, bArr);
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return m4327b(AbstractC9315a.m39856c((InputStream) obj));
            }
            throw new IllegalArgumentException("cannot parse " + obj);
        }
        DataInputStream dataInputStream2 = null;
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                C1143l c1143lM4327b = m4327b(dataInputStream3);
                dataInputStream3.close();
                return c1143lM4327b;
            } catch (Throwable th) {
                th = th;
                dataInputStream2 = dataInputStream3;
                if (dataInputStream2 != null) {
                    dataInputStream2.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: c */
    byte[] m4328c() {
        return C1132a.m4259f().m4267i(this.f3732b.m4335f()).m4267i(this.f3733c.m4296g()).m4263d(this.f3734d).m4263d(this.f3735e).m4261b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1143l c1143l = (C1143l) obj;
        if (this.f3732b.equals(c1143l.f3732b) && this.f3733c.equals(c1143l.f3733c) && AbstractC9170a.m39369c(this.f3734d, c1143l.f3734d)) {
            return AbstractC9170a.m39369c(this.f3735e, c1143l.f3735e);
        }
        return false;
    }

    @Override // p119Ja.AbstractC1141j, p575ub.InterfaceC9172c
    public byte[] getEncoded() {
        return m4328c();
    }

    public int hashCode() {
        return (((((this.f3732b.hashCode() * 31) + this.f3733c.hashCode()) * 31) + AbstractC9170a.m39383q(this.f3734d)) * 31) + AbstractC9170a.m39383q(this.f3735e);
    }
}
