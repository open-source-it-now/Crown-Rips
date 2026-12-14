package p425ib;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.Key;
import java.security.PublicKey;
import p167Na.C1750b;
import p287Xa.AbstractC2887c;
import p287Xa.AbstractC2888d;
import p437ja.C7805b;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: ib.b */
/* JADX INFO: loaded from: classes.dex */
public class C6882b implements Key, PublicKey {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private transient C1750b f27447a;

    public C6882b(C7805b c7805b) {
        m30145a(c7805b);
    }

    /* JADX INFO: renamed from: a */
    private void m30145a(C7805b c7805b) {
        this.f27447a = (C1750b) AbstractC2887c.m11251a(c7805b);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        m30145a(C7805b.m33935k((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C6882b)) {
            return false;
        }
        return AbstractC9170a.m39369c(this.f27447a.m6832b(), ((C6882b) obj).f27447a.m6832b());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "NH";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return AbstractC2888d.m11259a(this.f27447a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return AbstractC9170a.m39383q(this.f27447a.m6832b());
    }
}
