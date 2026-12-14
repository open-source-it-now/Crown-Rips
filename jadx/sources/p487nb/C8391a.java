package p487nb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.Key;
import java.security.PrivateKey;
import p275Wa.C2792f;
import p287Xa.AbstractC2885a;
import p287Xa.AbstractC2886b;
import p387fa.AbstractC6535C;
import p424ia.C6880b;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: nb.a */
/* JADX INFO: loaded from: classes.dex */
public class C8391a implements PrivateKey, Key {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private transient C2792f f31790a;

    /* JADX INFO: renamed from: b */
    private transient AbstractC6535C f31791b;

    public C8391a(C6880b c6880b) {
        m36257a(c6880b);
    }

    /* JADX INFO: renamed from: a */
    private void m36257a(C6880b c6880b) {
        this.f31791b = c6880b.m30139i();
        this.f31790a = (C2792f) AbstractC2885a.m11244b(c6880b);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        m36257a(C6880b.m30137k((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8391a) {
            return AbstractC9170a.m39369c(this.f31790a.getEncoded(), ((C8391a) obj).f31790a.getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "SPHINCS+";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return AbstractC2886b.m11247a(this.f31790a, this.f31791b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return AbstractC9170a.m39383q(this.f31790a.getEncoded());
    }
}
