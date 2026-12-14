package p514pb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import p287Xa.AbstractC2887c;
import p287Xa.AbstractC2888d;
import p299Ya.C3096z;
import p387fa.C6611t;
import p437ja.C7805b;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: pb.d */
/* JADX INFO: loaded from: classes.dex */
public class C8651d implements PublicKey {
    private static final long serialVersionUID = -5617456225328969766L;

    /* JADX INFO: renamed from: a */
    private transient C3096z f32506a;

    /* JADX INFO: renamed from: b */
    private transient C6611t f32507b;

    public C8651d(C7805b c7805b) {
        m37216a(c7805b);
    }

    /* JADX INFO: renamed from: a */
    private void m37216a(C7805b c7805b) {
        C3096z c3096z = (C3096z) AbstractC2887c.m11251a(c7805b);
        this.f32506a = c3096z;
        this.f32507b = AbstractC8652e.m37217a(c3096z.m11998b());
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        m37216a(C7805b.m33935k((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8651d) {
            C8651d c8651d = (C8651d) obj;
            try {
                if (this.f32507b.m29013r(c8651d.f32507b) && AbstractC9170a.m39369c(this.f32506a.getEncoded(), c8651d.f32506a.getEncoded())) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return AbstractC2888d.m11259a(this.f32506a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        try {
            return this.f32507b.hashCode() + (AbstractC9170a.m39383q(this.f32506a.getEncoded()) * 37);
        } catch (IOException unused) {
            return this.f32507b.hashCode();
        }
    }
}
