package p475mb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.Key;
import java.security.PrivateKey;
import p023Ba.C0213h;
import p023Ba.InterfaceC0212g;
import p263Va.C2741b;
import p287Xa.AbstractC2885a;
import p287Xa.AbstractC2886b;
import p387fa.AbstractC6535C;
import p387fa.C6600n0;
import p387fa.C6611t;
import p424ia.C6880b;
import p437ja.C7804a;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: mb.a */
/* JADX INFO: loaded from: classes.dex */
public class C8314a implements PrivateKey, Key {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private transient C6611t f31517a;

    /* JADX INFO: renamed from: b */
    private transient C2741b f31518b;

    /* JADX INFO: renamed from: c */
    private transient AbstractC6535C f31519c;

    public C8314a(C6880b c6880b) {
        m35815a(c6880b);
    }

    /* JADX INFO: renamed from: a */
    private void m35815a(C6880b c6880b) {
        this.f31519c = c6880b.m30139i();
        this.f31517a = C0213h.m838i(c6880b.m30141m().m33934l()).m839k().m33933i();
        this.f31518b = (C2741b) AbstractC2885a.m11244b(c6880b);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        m35815a(C6880b.m30137k((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8314a) {
            C8314a c8314a = (C8314a) obj;
            if (this.f31517a.m29013r(c8314a.f31517a) && AbstractC9170a.m39369c(this.f31518b.m10661c(), c8314a.f31518b.m10661c())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "SPHINCS-256";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return (this.f31518b.m10660b() != null ? AbstractC2886b.m11247a(this.f31518b, this.f31519c) : new C6880b(new C7804a(InterfaceC0212g.f809r, new C0213h(new C7804a(this.f31517a))), new C6600n0(this.f31518b.m10661c()), this.f31519c)).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return this.f31517a.hashCode() + (AbstractC9170a.m39383q(this.f31518b.m10661c()) * 37);
    }
}
