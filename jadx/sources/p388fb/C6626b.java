package p388fb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.Key;
import java.security.PublicKey;
import p155Ma.C1577g;
import p287Xa.AbstractC2887c;
import p437ja.C7805b;
import p500ob.AbstractC8516b;
import p575ub.AbstractC9170a;
import p575ub.AbstractC9178i;

/* JADX INFO: renamed from: fb.b */
/* JADX INFO: loaded from: classes.dex */
public class C6626b implements PublicKey, Key {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private transient C1577g f25877a;

    /* JADX INFO: renamed from: b */
    private transient String f25878b;

    /* JADX INFO: renamed from: c */
    private transient byte[] f25879c;

    public C6626b(C7805b c7805b) {
        m29021b(c7805b);
    }

    /* JADX INFO: renamed from: a */
    private void m29020a(C1577g c1577g) {
        this.f25877a = c1577g;
        this.f25878b = AbstractC9178i.m39415g(c1577g.m5925b().m5927b());
    }

    /* JADX INFO: renamed from: b */
    private void m29021b(C7805b c7805b) {
        m29020a((C1577g) AbstractC2887c.m11251a(c7805b));
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        m29021b(C7805b.m33935k((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C6626b) {
            return AbstractC9170a.m39369c(getEncoded(), ((C6626b) obj).getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f25878b;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        if (this.f25879c == null) {
            this.f25879c = AbstractC8516b.m36846d(this.f25877a);
        }
        return AbstractC9170a.m39372f(this.f25879c);
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return AbstractC9170a.m39383q(getEncoded());
    }
}
