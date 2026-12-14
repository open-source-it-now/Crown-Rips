package p487nb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.Key;
import java.security.PublicKey;
import p275Wa.C2793g;
import p287Xa.AbstractC2887c;
import p287Xa.AbstractC2888d;
import p437ja.C7805b;
import p575ub.AbstractC9170a;
import p575ub.AbstractC9178i;

/* JADX INFO: renamed from: nb.b */
/* JADX INFO: loaded from: classes.dex */
public class C8392b implements PublicKey, Key {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private transient C2793g f31792a;

    public C8392b(C7805b c7805b) {
        m36258a(c7805b);
    }

    /* JADX INFO: renamed from: a */
    private void m36258a(C7805b c7805b) {
        this.f31792a = (C2793g) AbstractC2887c.m11251a(c7805b);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        m36258a(C7805b.m33935k((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8392b) {
            return AbstractC9170a.m39369c(this.f31792a.getEncoded(), ((C8392b) obj).f31792a.getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "SPHINCS+-" + AbstractC9178i.m39415g(this.f31792a.m10825b().m10828c());
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return AbstractC2888d.m11259a(this.f31792a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return AbstractC9170a.m39383q(this.f31792a.getEncoded());
    }
}
