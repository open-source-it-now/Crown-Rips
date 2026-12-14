package p348cb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.Key;
import java.security.PublicKey;
import p071Fa.C0758e;
import p287Xa.AbstractC2887c;
import p437ja.C7805b;
import p500ob.AbstractC8516b;
import p575ub.AbstractC9170a;
import p575ub.AbstractC9178i;

/* JADX INFO: renamed from: cb.b */
/* JADX INFO: loaded from: classes.dex */
public class C4162b implements PublicKey, Key {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private transient C0758e f16926a;

    /* JADX INFO: renamed from: b */
    private transient String f16927b;

    /* JADX INFO: renamed from: c */
    private transient byte[] f16928c;

    public C4162b(C7805b c7805b) {
        m18715b(c7805b);
    }

    /* JADX INFO: renamed from: a */
    private void m18714a(C0758e c0758e) {
        this.f16926a = c0758e;
        this.f16927b = AbstractC9178i.m39415g(c0758e.m2991b().m2993b());
    }

    /* JADX INFO: renamed from: b */
    private void m18715b(C7805b c7805b) {
        m18714a((C0758e) AbstractC2887c.m11251a(c7805b));
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        m18715b(C7805b.m33935k((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C4162b) {
            return AbstractC9170a.m39369c(getEncoded(), ((C4162b) obj).getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f16927b;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        if (this.f16928c == null) {
            this.f16928c = AbstractC8516b.m36846d(this.f16926a);
        }
        return AbstractC9170a.m39372f(this.f16928c);
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return AbstractC9170a.m39383q(getEncoded());
    }
}
