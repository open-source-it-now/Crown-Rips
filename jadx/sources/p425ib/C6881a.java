package p425ib;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.Key;
import java.security.PrivateKey;
import p167Na.C1749a;
import p287Xa.AbstractC2885a;
import p287Xa.AbstractC2886b;
import p387fa.AbstractC6535C;
import p424ia.C6880b;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: ib.a */
/* JADX INFO: loaded from: classes.dex */
public class C6881a implements Key, PrivateKey {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private transient C1749a f27445a;

    /* JADX INFO: renamed from: b */
    private transient AbstractC6535C f27446b;

    public C6881a(C6880b c6880b) {
        m30144a(c6880b);
    }

    /* JADX INFO: renamed from: a */
    private void m30144a(C6880b c6880b) {
        this.f27446b = c6880b.m30139i();
        this.f27445a = (C1749a) AbstractC2885a.m11244b(c6880b);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        m30144a(C6880b.m30137k((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj instanceof C6881a) {
            return AbstractC9170a.m39371e(this.f27445a.m6831b(), ((C6881a) obj).f27445a.m6831b());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "NH";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return AbstractC2886b.m11247a(this.f27445a, this.f27446b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return AbstractC9170a.m39387u(this.f27445a.m6831b());
    }
}
