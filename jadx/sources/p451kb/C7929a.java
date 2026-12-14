package p451kb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.Key;
import java.security.PrivateKey;
import p203Qa.C2103c;
import p287Xa.AbstractC2885a;
import p287Xa.AbstractC2886b;
import p387fa.AbstractC6535C;
import p424ia.C6880b;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: kb.a */
/* JADX INFO: loaded from: classes.dex */
public class C7929a implements PrivateKey, Key {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private transient C2103c f30635a;

    /* JADX INFO: renamed from: b */
    private transient AbstractC6535C f30636b;

    public C7929a(C6880b c6880b) {
        m34226a(c6880b);
    }

    /* JADX INFO: renamed from: a */
    private void m34226a(C6880b c6880b) {
        this.f30636b = c6880b.m30139i();
        this.f30635a = (C2103c) AbstractC2885a.m11244b(c6880b);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        m34226a(C6880b.m30137k((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7929a) {
            return AbstractC9170a.m39369c(this.f30635a.getEncoded(), ((C7929a) obj).f30635a.getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "Picnic";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return AbstractC2886b.m11247a(this.f30635a, this.f30636b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return AbstractC9170a.m39383q(this.f30635a.getEncoded());
    }
}
