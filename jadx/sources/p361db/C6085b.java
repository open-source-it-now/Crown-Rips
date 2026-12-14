package p361db;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.Key;
import java.security.PublicKey;
import p083Ga.C0847d;
import p287Xa.AbstractC2887c;
import p437ja.C7805b;
import p500ob.AbstractC8516b;
import p575ub.AbstractC9170a;
import p575ub.AbstractC9178i;

/* JADX INFO: renamed from: db.b */
/* JADX INFO: loaded from: classes.dex */
public class C6085b implements PublicKey, Key {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private transient C0847d f23030a;

    /* JADX INFO: renamed from: b */
    private transient String f23031b;

    /* JADX INFO: renamed from: c */
    private transient byte[] f23032c;

    public C6085b(C7805b c7805b) {
        m25814b(c7805b);
    }

    /* JADX INFO: renamed from: a */
    private void m25813a(C0847d c0847d) {
        this.f23030a = c0847d;
        this.f23031b = AbstractC9178i.m39415g(c0847d.m3283b().m3285b());
    }

    /* JADX INFO: renamed from: b */
    private void m25814b(C7805b c7805b) {
        m25813a((C0847d) AbstractC2887c.m11251a(c7805b));
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        m25814b(C7805b.m33935k((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C6085b) {
            return AbstractC9170a.m39369c(getEncoded(), ((C6085b) obj).getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f23031b;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        if (this.f23032c == null) {
            this.f23032c = AbstractC8516b.m36846d(this.f23030a);
        }
        return AbstractC9170a.m39372f(this.f23032c);
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return AbstractC9170a.m39383q(getEncoded());
    }
}
