package gb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.Key;
import java.security.PublicKey;
import p119Ja.AbstractC1141j;
import p287Xa.AbstractC2887c;
import p287Xa.AbstractC2888d;
import p437ja.C7805b;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: gb.b */
/* JADX INFO: loaded from: classes.dex */
public class C6695b implements PublicKey, Key {
    private static final long serialVersionUID = -5617456225328969766L;

    /* JADX INFO: renamed from: a */
    private transient AbstractC1141j f26522a;

    public C6695b(C7805b c7805b) {
        m29447a(c7805b);
    }

    /* JADX INFO: renamed from: a */
    private void m29447a(C7805b c7805b) {
        this.f26522a = (AbstractC1141j) AbstractC2887c.m11251a(c7805b);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        m29447a(C7805b.m33935k((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C6695b) {
            try {
                return AbstractC9170a.m39369c(this.f26522a.getEncoded(), ((C6695b) obj).f26522a.getEncoded());
            } catch (IOException unused) {
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "LMS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return AbstractC2888d.m11259a(this.f26522a).getEncoded();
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
            return AbstractC9170a.m39383q(this.f26522a.getEncoded());
        } catch (IOException unused) {
            return -1;
        }
    }
}
