package p514pb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import p287Xa.AbstractC2887c;
import p287Xa.AbstractC2888d;
import p299Ya.C3090t;
import p387fa.C6611t;
import p437ja.C7805b;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: pb.b */
/* JADX INFO: loaded from: classes.dex */
public class C8649b implements PublicKey {
    private static final long serialVersionUID = 3230324130542413475L;

    /* JADX INFO: renamed from: a */
    private transient C6611t f32501a;

    /* JADX INFO: renamed from: b */
    private transient C3090t f32502b;

    public C8649b(C7805b c7805b) {
        m37214a(c7805b);
    }

    /* JADX INFO: renamed from: a */
    private void m37214a(C7805b c7805b) {
        C3090t c3090t = (C3090t) AbstractC2887c.m11251a(c7805b);
        this.f32502b = c3090t;
        this.f32501a = AbstractC8652e.m37217a(c3090t.m11999b());
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        m37214a(C7805b.m33935k((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8649b) {
            C8649b c8649b = (C8649b) obj;
            if (this.f32501a.m29013r(c8649b.f32501a) && AbstractC9170a.m39369c(this.f32502b.m12033f(), c8649b.f32502b.m12033f())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSSMT";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return AbstractC2888d.m11259a(this.f32502b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return this.f32501a.hashCode() + (AbstractC9170a.m39383q(this.f32502b.m12033f()) * 37);
    }
}
