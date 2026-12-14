package lb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.Key;
import java.security.PublicKey;
import p251Ua.C2614c;
import p287Xa.AbstractC2887c;
import p287Xa.AbstractC2888d;
import p437ja.C7805b;
import p575ub.AbstractC9170a;
import p575ub.AbstractC9178i;

/* JADX INFO: renamed from: lb.b */
/* JADX INFO: loaded from: classes.dex */
public class C8241b implements PublicKey, Key {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private transient C2614c f31194a;

    public C8241b(C7805b c7805b) {
        m35285a(c7805b);
    }

    /* JADX INFO: renamed from: a */
    private void m35285a(C7805b c7805b) {
        this.f31194a = (C2614c) AbstractC2887c.m11251a(c7805b);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        m35285a(C7805b.m33935k((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8241b) {
            return AbstractC9170a.m39369c(this.f31194a.getEncoded(), ((C8241b) obj).f31194a.getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return AbstractC9178i.m39415g(this.f31194a.m10144b().m10142a());
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return AbstractC2888d.m11259a(this.f31194a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return AbstractC9170a.m39383q(this.f31194a.getEncoded());
    }
}
