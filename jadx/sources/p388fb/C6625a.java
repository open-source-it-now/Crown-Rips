package p388fb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.Key;
import java.security.PrivateKey;
import p155Ma.C1576f;
import p287Xa.AbstractC2885a;
import p287Xa.AbstractC2886b;
import p387fa.AbstractC6535C;
import p424ia.C6880b;
import p575ub.AbstractC9170a;
import p575ub.AbstractC9178i;

/* JADX INFO: renamed from: fb.a */
/* JADX INFO: loaded from: classes.dex */
public class C6625a implements PrivateKey, Key {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private transient C1576f f25874a;

    /* JADX INFO: renamed from: b */
    private transient String f25875b;

    /* JADX INFO: renamed from: c */
    private transient AbstractC6535C f25876c;

    public C6625a(C6880b c6880b) {
        m29019a(c6880b);
    }

    /* JADX INFO: renamed from: a */
    private void m29019a(C6880b c6880b) {
        this.f25876c = c6880b.m30139i();
        C1576f c1576f = (C1576f) AbstractC2885a.m11244b(c6880b);
        this.f25874a = c1576f;
        this.f25875b = AbstractC9178i.m39415g(c1576f.m5925b().m5927b());
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        m29019a(C6880b.m30137k((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C6625a) {
            return AbstractC9170a.m39369c(getEncoded(), ((C6625a) obj).getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f25875b;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return AbstractC2886b.m11247a(this.f25874a, this.f25876c).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return AbstractC9170a.m39383q(getEncoded());
    }
}
