package p119Ja;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.Arrays;
import p575ub.InterfaceC9172c;
import p600wb.AbstractC9315a;

/* JADX INFO: renamed from: Ja.m */
/* JADX INFO: loaded from: classes.dex */
class C1144m implements InterfaceC9172c {

    /* JADX INFO: renamed from: a */
    private final int f3736a;

    /* JADX INFO: renamed from: b */
    private final C1138g f3737b;

    /* JADX INFO: renamed from: c */
    private final C1145n f3738c;

    /* JADX INFO: renamed from: d */
    private final byte[][] f3739d;

    public C1144m(int i10, C1138g c1138g, C1145n c1145n, byte[][] bArr) {
        this.f3736a = i10;
        this.f3737b = c1138g;
        this.f3738c = c1145n;
        this.f3739d = bArr;
    }

    /* JADX INFO: renamed from: a */
    public static C1144m m4329a(Object obj) throws Throwable {
        if (obj instanceof C1144m) {
            return (C1144m) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            int i10 = dataInputStream.readInt();
            C1138g c1138gM4303a = C1138g.m4303a(obj);
            C1145n c1145nM4331e = C1145n.m4331e(dataInputStream.readInt());
            int iM4333c = c1145nM4331e.m4333c();
            byte[][] bArr = new byte[iM4333c][];
            for (int i11 = 0; i11 < iM4333c; i11++) {
                byte[] bArr2 = new byte[c1145nM4331e.m4334d()];
                bArr[i11] = bArr2;
                dataInputStream.readFully(bArr2);
            }
            return new C1144m(i10, c1138gM4303a, c1145nM4331e, bArr);
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return m4329a(AbstractC9315a.m39856c((InputStream) obj));
            }
            throw new IllegalArgumentException("cannot parse " + obj);
        }
        DataInputStream dataInputStream2 = null;
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                C1144m c1144mM4329a = m4329a(dataInputStream3);
                dataInputStream3.close();
                return c1144mM4329a;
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

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1144m c1144m = (C1144m) obj;
        if (this.f3736a != c1144m.f3736a) {
            return false;
        }
        C1138g c1138g = this.f3737b;
        if (c1138g == null ? c1144m.f3737b != null : !c1138g.equals(c1144m.f3737b)) {
            return false;
        }
        C1145n c1145n = this.f3738c;
        if (c1145n == null ? c1144m.f3738c == null : c1145n.equals(c1144m.f3738c)) {
            return Arrays.deepEquals(this.f3739d, c1144m.f3739d);
        }
        return false;
    }

    @Override // p575ub.InterfaceC9172c
    public byte[] getEncoded() {
        return C1132a.m4259f().m4267i(this.f3736a).m4263d(this.f3737b.getEncoded()).m4267i(this.f3738c.m4335f()).m4264e(this.f3739d).m4261b();
    }

    public int hashCode() {
        int i10 = this.f3736a * 31;
        C1138g c1138g = this.f3737b;
        int iHashCode = (i10 + (c1138g != null ? c1138g.hashCode() : 0)) * 31;
        C1145n c1145n = this.f3738c;
        return ((iHashCode + (c1145n != null ? c1145n.hashCode() : 0)) * 31) + Arrays.deepHashCode(this.f3739d);
    }
}
