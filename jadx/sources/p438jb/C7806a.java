package p438jb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.Key;
import java.security.PrivateKey;
import p179Oa.C1891c;
import p287Xa.AbstractC2885a;
import p287Xa.AbstractC2886b;
import p387fa.AbstractC6535C;
import p424ia.C6880b;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: jb.a */
/* JADX INFO: loaded from: classes.dex */
public class C7806a implements PrivateKey, Key {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private transient C1891c f30174a;

    /* JADX INFO: renamed from: b */
    private transient AbstractC6535C f30175b;

    public C7806a(C6880b c6880b) {
        m33939a(c6880b);
    }

    /* JADX INFO: renamed from: a */
    private void m33939a(C6880b c6880b) {
        this.f30175b = c6880b.m30139i();
        this.f30174a = (C1891c) AbstractC2885a.m11244b(c6880b);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        m33939a(C6880b.m30137k((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7806a) {
            return AbstractC9170a.m39369c(this.f30174a.getEncoded(), ((C7806a) obj).f30174a.getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "NTRU";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return AbstractC2886b.m11247a(this.f30174a, this.f30175b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return AbstractC9170a.m39383q(this.f30174a.getEncoded());
    }
}
