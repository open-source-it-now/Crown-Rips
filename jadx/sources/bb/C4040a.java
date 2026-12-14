package bb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.Key;
import java.security.PrivateKey;
import p059Ea.C0572g;
import p287Xa.AbstractC2885a;
import p287Xa.AbstractC2886b;
import p387fa.AbstractC6535C;
import p424ia.C6880b;
import p575ub.AbstractC9170a;
import p575ub.AbstractC9178i;

/* JADX INFO: renamed from: bb.a */
/* JADX INFO: loaded from: classes.dex */
public class C4040a implements PrivateKey, Key {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private transient C0572g f16621a;

    /* JADX INFO: renamed from: b */
    private transient AbstractC6535C f16622b;

    public C4040a(C6880b c6880b) {
        m18268a(c6880b);
    }

    /* JADX INFO: renamed from: a */
    private void m18268a(C6880b c6880b) {
        this.f16622b = c6880b.m30139i();
        this.f16621a = (C0572g) AbstractC2885a.m11244b(c6880b);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        m18268a(C6880b.m30137k((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C4040a) {
            return AbstractC9170a.m39369c(this.f16621a.getEncoded(), ((C4040a) obj).f16621a.getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return AbstractC9178i.m39415g(this.f16621a.m2325b().m2327b());
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return AbstractC2886b.m11247a(this.f16621a, this.f16622b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return AbstractC9170a.m39383q(this.f16621a.getEncoded());
    }
}
