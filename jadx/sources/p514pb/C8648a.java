package p514pb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import p023Ba.C0217l;
import p287Xa.AbstractC2885a;
import p287Xa.AbstractC2886b;
import p299Ya.C3089s;
import p387fa.AbstractC6535C;
import p387fa.C6611t;
import p424ia.C6880b;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: pb.a */
/* JADX INFO: loaded from: classes.dex */
public class C8648a implements PrivateKey {
    private static final long serialVersionUID = 7682140473044521395L;

    /* JADX INFO: renamed from: a */
    private transient C6611t f32498a;

    /* JADX INFO: renamed from: b */
    private transient C3089s f32499b;

    /* JADX INFO: renamed from: c */
    private transient AbstractC6535C f32500c;

    public C8648a(C6880b c6880b) {
        m37213a(c6880b);
    }

    /* JADX INFO: renamed from: a */
    private void m37213a(C6880b c6880b) {
        this.f32500c = c6880b.m30139i();
        this.f32498a = C0217l.m850k(c6880b.m30141m().m33934l()).m853m().m33933i();
        this.f32499b = (C3089s) AbstractC2885a.m11244b(c6880b);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        m37213a(C6880b.m30137k((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8648a) {
            C8648a c8648a = (C8648a) obj;
            if (this.f32498a.m29013r(c8648a.f32498a) && AbstractC9170a.m39369c(this.f32499b.m12011d(), c8648a.f32499b.m12011d())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "XMSSMT";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return AbstractC2886b.m11247a(this.f32499b, this.f32500c).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return this.f32498a.hashCode() + (AbstractC9170a.m39383q(this.f32499b.m12011d()) * 37);
    }
}
