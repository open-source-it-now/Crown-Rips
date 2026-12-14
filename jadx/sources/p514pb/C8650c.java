package p514pb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import p023Ba.C0216k;
import p287Xa.AbstractC2885a;
import p287Xa.AbstractC2886b;
import p299Ya.C3095y;
import p387fa.AbstractC6535C;
import p387fa.C6611t;
import p424ia.C6880b;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: pb.c */
/* JADX INFO: loaded from: classes.dex */
public class C8650c implements PrivateKey {
    private static final long serialVersionUID = 8568701712864512338L;

    /* JADX INFO: renamed from: a */
    private transient C3095y f32503a;

    /* JADX INFO: renamed from: b */
    private transient C6611t f32504b;

    /* JADX INFO: renamed from: c */
    private transient AbstractC6535C f32505c;

    public C8650c(C6880b c6880b) {
        m37215a(c6880b);
    }

    /* JADX INFO: renamed from: a */
    private void m37215a(C6880b c6880b) {
        this.f32505c = c6880b.m30139i();
        this.f32504b = C0216k.m847k(c6880b.m30141m().m33934l()).m849l().m33933i();
        this.f32503a = (C3095y) AbstractC2885a.m11244b(c6880b);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        m37215a(C6880b.m30137k((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8650c) {
            C8650c c8650c = (C8650c) obj;
            if (this.f32504b.m29013r(c8650c.f32504b) && AbstractC9170a.m39369c(this.f32503a.m12058d(), c8650c.f32503a.m12058d())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "XMSS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return AbstractC2886b.m11247a(this.f32503a, this.f32505c).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return this.f32504b.hashCode() + (AbstractC9170a.m39383q(this.f32503a.m12058d()) * 37);
    }
}
