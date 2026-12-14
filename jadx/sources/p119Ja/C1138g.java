package p119Ja;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.Arrays;
import p575ub.InterfaceC9172c;
import p600wb.AbstractC9315a;

/* JADX INFO: renamed from: Ja.g */
/* JADX INFO: loaded from: classes.dex */
class C1138g implements InterfaceC9172c {

    /* JADX INFO: renamed from: a */
    private final C1136e f3710a;

    /* JADX INFO: renamed from: b */
    private final byte[] f3711b;

    /* JADX INFO: renamed from: c */
    private final byte[] f3712c;

    public C1138g(C1136e c1136e, byte[] bArr, byte[] bArr2) {
        this.f3710a = c1136e;
        this.f3711b = bArr;
        this.f3712c = bArr2;
    }

    /* JADX INFO: renamed from: a */
    public static C1138g m4303a(Object obj) throws Throwable {
        if (obj instanceof C1138g) {
            return (C1138g) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            C1136e c1136eM4291f = C1136e.m4291f(dataInputStream.readInt());
            byte[] bArr = new byte[c1136eM4291f.m4294d()];
            dataInputStream.readFully(bArr);
            byte[] bArr2 = new byte[c1136eM4291f.m4295e() * c1136eM4291f.m4294d()];
            dataInputStream.readFully(bArr2);
            return new C1138g(c1136eM4291f, bArr, bArr2);
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return m4303a(AbstractC9315a.m39856c((InputStream) obj));
            }
            throw new IllegalArgumentException("cannot parse " + obj);
        }
        DataInputStream dataInputStream2 = null;
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                C1138g c1138gM4303a = m4303a(dataInputStream3);
                dataInputStream3.close();
                return c1138gM4303a;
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
        C1138g c1138g = (C1138g) obj;
        C1136e c1136e = this.f3710a;
        if (c1136e == null ? c1138g.f3710a != null : !c1136e.equals(c1138g.f3710a)) {
            return false;
        }
        if (Arrays.equals(this.f3711b, c1138g.f3711b)) {
            return Arrays.equals(this.f3712c, c1138g.f3712c);
        }
        return false;
    }

    @Override // p575ub.InterfaceC9172c
    public byte[] getEncoded() {
        return C1132a.m4259f().m4267i(this.f3710a.m4296g()).m4263d(this.f3711b).m4263d(this.f3712c).m4261b();
    }

    public int hashCode() {
        C1136e c1136e = this.f3710a;
        return ((((c1136e != null ? c1136e.hashCode() : 0) * 31) + Arrays.hashCode(this.f3711b)) * 31) + Arrays.hashCode(this.f3712c);
    }
}
