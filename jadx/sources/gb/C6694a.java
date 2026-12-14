package gb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.Key;
import java.security.PrivateKey;
import p119Ja.AbstractC1141j;
import p287Xa.AbstractC2885a;
import p287Xa.AbstractC2886b;
import p387fa.AbstractC6535C;
import p424ia.C6880b;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: gb.a */
/* JADX INFO: loaded from: classes.dex */
public class C6694a implements PrivateKey, Key {
    private static final long serialVersionUID = 8568701712864512338L;

    /* JADX INFO: renamed from: a */
    private transient AbstractC1141j f26520a;

    /* JADX INFO: renamed from: b */
    private transient AbstractC6535C f26521b;

    public C6694a(C6880b c6880b) {
        m29446a(c6880b);
    }

    /* JADX INFO: renamed from: a */
    private void m29446a(C6880b c6880b) {
        this.f26521b = c6880b.m30139i();
        this.f26520a = (AbstractC1141j) AbstractC2885a.m11244b(c6880b);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        m29446a(C6880b.m30137k((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6694a)) {
            return false;
        }
        try {
            return AbstractC9170a.m39369c(this.f26520a.getEncoded(), ((C6694a) obj).f26520a.getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("unable to perform equals");
        }
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "LMS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return AbstractC2886b.m11247a(this.f26520a, this.f26521b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        try {
            return AbstractC9170a.m39383q(this.f26520a.getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("unable to calculate hashCode");
        }
    }
}
