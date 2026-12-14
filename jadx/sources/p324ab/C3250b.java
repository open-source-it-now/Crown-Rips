package p324ab;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.Key;
import java.security.PublicKey;
import p047Da.C0497e;
import p287Xa.AbstractC2887c;
import p287Xa.AbstractC2888d;
import p437ja.C7805b;
import p575ub.AbstractC9170a;
import p575ub.AbstractC9178i;

/* JADX INFO: renamed from: ab.b */
/* JADX INFO: loaded from: classes.dex */
public class C3250b implements PublicKey, Key {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private transient C0497e f11521a;

    public C3250b(C7805b c7805b) {
        m12587a(c7805b);
    }

    /* JADX INFO: renamed from: a */
    private void m12587a(C7805b c7805b) {
        this.f11521a = (C0497e) AbstractC2887c.m11251a(c7805b);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        m12587a(C7805b.m33935k((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C3250b) {
            return AbstractC9170a.m39369c(this.f11521a.getEncoded(), ((C3250b) obj).f11521a.getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return AbstractC9178i.m39415g(this.f11521a.m2000b().m2001a());
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return AbstractC2888d.m11259a(this.f11521a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return AbstractC9170a.m39383q(this.f11521a.getEncoded());
    }
}
