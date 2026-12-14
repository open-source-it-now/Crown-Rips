package p348cb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.Key;
import java.security.PrivateKey;
import p071Fa.C0757d;
import p287Xa.AbstractC2885a;
import p387fa.AbstractC6535C;
import p424ia.C6880b;
import p500ob.AbstractC8516b;
import p575ub.AbstractC9170a;
import p575ub.AbstractC9178i;

/* JADX INFO: renamed from: cb.a */
/* JADX INFO: loaded from: classes.dex */
public class C4161a implements PrivateKey, Key {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private transient C0757d f16922a;

    /* JADX INFO: renamed from: b */
    private transient String f16923b;

    /* JADX INFO: renamed from: c */
    private transient byte[] f16924c;

    /* JADX INFO: renamed from: d */
    private transient AbstractC6535C f16925d;

    public C4161a(C6880b c6880b) {
        m18713b(c6880b);
    }

    /* JADX INFO: renamed from: a */
    private void m18712a(C0757d c0757d, AbstractC6535C abstractC6535C) {
        this.f16925d = abstractC6535C;
        this.f16922a = c0757d;
        this.f16923b = AbstractC9178i.m39415g(c0757d.m2991b().m2993b());
    }

    /* JADX INFO: renamed from: b */
    private void m18713b(C6880b c6880b) {
        m18712a((C0757d) AbstractC2885a.m11244b(c6880b), c6880b.m30139i());
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        m18713b(C6880b.m30137k((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C4161a) {
            return AbstractC9170a.m39369c(getEncoded(), ((C4161a) obj).getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f16923b;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        if (this.f16924c == null) {
            this.f16924c = AbstractC8516b.m36844b(this.f16922a, this.f16925d);
        }
        return AbstractC9170a.m39372f(this.f16924c);
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return AbstractC9170a.m39383q(getEncoded());
    }
}
