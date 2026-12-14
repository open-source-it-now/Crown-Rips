package p451kb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.Key;
import java.security.PublicKey;
import p203Qa.C2104d;
import p287Xa.AbstractC2887c;
import p287Xa.AbstractC2888d;
import p437ja.C7805b;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: kb.b */
/* JADX INFO: loaded from: classes.dex */
public class C7930b implements PublicKey, Key {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private transient C2104d f30637a;

    public C7930b(C7805b c7805b) {
        m34227a(c7805b);
    }

    /* JADX INFO: renamed from: a */
    private void m34227a(C7805b c7805b) {
        this.f30637a = (C2104d) AbstractC2887c.m11251a(c7805b);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        m34227a(C7805b.m33935k((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7930b) {
            return AbstractC9170a.m39369c(this.f30637a.getEncoded(), ((C7930b) obj).f30637a.getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "Picnic";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return AbstractC2888d.m11259a(this.f30637a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return AbstractC9170a.m39383q(this.f30637a.getEncoded());
    }
}
