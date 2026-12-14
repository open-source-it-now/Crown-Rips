package p374eb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.Key;
import java.security.PrivateKey;
import p107Ia.C1008e;
import p287Xa.AbstractC2885a;
import p287Xa.AbstractC2886b;
import p387fa.AbstractC6535C;
import p424ia.C6880b;
import p575ub.AbstractC9170a;
import p575ub.AbstractC9178i;

/* JADX INFO: renamed from: eb.a */
/* JADX INFO: loaded from: classes.dex */
public class C6204a implements PrivateKey, Key {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private transient C1008e f23652a;

    /* JADX INFO: renamed from: b */
    private transient AbstractC6535C f23653b;

    public C6204a(C6880b c6880b) {
        m26609a(c6880b);
    }

    /* JADX INFO: renamed from: a */
    private void m26609a(C6880b c6880b) {
        this.f23653b = c6880b.m30139i();
        this.f23652a = (C1008e) AbstractC2885a.m11244b(c6880b);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        m26609a(C6880b.m30137k((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C6204a) {
            return AbstractC9170a.m39369c(this.f23652a.getEncoded(), ((C6204a) obj).f23652a.getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return AbstractC9178i.m39415g(this.f23652a.m3862b().m3863a());
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return AbstractC2886b.m11247a(this.f23652a, this.f23653b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return AbstractC9170a.m39383q(this.f23652a.getEncoded());
    }
}
