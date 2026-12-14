package p119Ja;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import p600wb.AbstractC9315a;

/* JADX INFO: renamed from: Ja.d */
/* JADX INFO: loaded from: classes.dex */
public class C1135d extends AbstractC1141j {

    /* JADX INFO: renamed from: b */
    private final int f3680b;

    /* JADX INFO: renamed from: c */
    private final C1143l f3681c;

    public C1135d(int i10, C1143l c1143l) {
        super(false);
        if (c1143l == null) {
            throw new NullPointerException("lmsPublicKey");
        }
        this.f3680b = i10;
        this.f3681c = c1143l;
    }

    /* JADX INFO: renamed from: b */
    public static C1135d m4287b(Object obj) throws Throwable {
        if (obj instanceof C1135d) {
            return (C1135d) obj;
        }
        if (obj instanceof DataInputStream) {
            return new C1135d(((DataInputStream) obj).readInt(), C1143l.m4327b(obj));
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return m4287b(AbstractC9315a.m39856c((InputStream) obj));
            }
            throw new IllegalArgumentException("cannot parse " + obj);
        }
        DataInputStream dataInputStream = null;
        try {
            DataInputStream dataInputStream2 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                C1135d c1135dM4287b = m4287b(dataInputStream2);
                dataInputStream2.close();
                return c1135dM4287b;
            } catch (Throwable th) {
                th = th;
                dataInputStream = dataInputStream2;
                if (dataInputStream != null) {
                    dataInputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public int m4288c() {
        return this.f3680b;
    }

    /* JADX INFO: renamed from: d */
    public C1143l m4289d() {
        return this.f3681c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1135d c1135d = (C1135d) obj;
        if (this.f3680b != c1135d.f3680b) {
            return false;
        }
        return this.f3681c.equals(c1135d.f3681c);
    }

    @Override // p119Ja.AbstractC1141j, p575ub.InterfaceC9172c
    public byte[] getEncoded() {
        return C1132a.m4259f().m4267i(this.f3680b).m4263d(this.f3681c.getEncoded()).m4261b();
    }

    public int hashCode() {
        return (this.f3680b * 31) + this.f3681c.hashCode();
    }
}
