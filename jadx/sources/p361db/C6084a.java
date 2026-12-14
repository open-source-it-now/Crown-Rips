package p361db;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.Key;
import java.security.PrivateKey;
import p083Ga.C0846c;
import p287Xa.AbstractC2885a;
import p387fa.AbstractC6535C;
import p424ia.C6880b;
import p500ob.AbstractC8516b;
import p575ub.AbstractC9170a;
import p575ub.AbstractC9178i;

/* JADX INFO: renamed from: db.a */
/* JADX INFO: loaded from: classes.dex */
public class C6084a implements PrivateKey, Key {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private transient C0846c f23026a;

    /* JADX INFO: renamed from: b */
    private transient String f23027b;

    /* JADX INFO: renamed from: c */
    private transient byte[] f23028c;

    /* JADX INFO: renamed from: d */
    private transient AbstractC6535C f23029d;

    public C6084a(C6880b c6880b) {
        m25812b(c6880b);
    }

    /* JADX INFO: renamed from: a */
    private void m25811a(C0846c c0846c, AbstractC6535C abstractC6535C) {
        this.f23029d = abstractC6535C;
        this.f23026a = c0846c;
        this.f23027b = AbstractC9178i.m39415g(c0846c.m3283b().m3285b());
    }

    /* JADX INFO: renamed from: b */
    private void m25812b(C6880b c6880b) {
        m25811a((C0846c) AbstractC2885a.m11244b(c6880b), c6880b.m30139i());
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        m25812b(C6880b.m30137k((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C6084a) {
            return AbstractC9170a.m39369c(getEncoded(), ((C6084a) obj).getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f23027b;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        if (this.f23028c == null) {
            this.f23028c = AbstractC8516b.m36844b(this.f23026a, this.f23029d);
        }
        return AbstractC9170a.m39372f(this.f23028c);
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return AbstractC9170a.m39383q(getEncoded());
    }
}
