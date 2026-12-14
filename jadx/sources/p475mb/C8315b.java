package p475mb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.Key;
import java.security.PublicKey;
import p023Ba.C0213h;
import p023Ba.InterfaceC0212g;
import p263Va.C2742c;
import p287Xa.AbstractC2887c;
import p287Xa.AbstractC2888d;
import p387fa.C6611t;
import p437ja.C7804a;
import p437ja.C7805b;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: mb.b */
/* JADX INFO: loaded from: classes.dex */
public class C8315b implements PublicKey, Key {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private transient C6611t f31520a;

    /* JADX INFO: renamed from: b */
    private transient C2742c f31521b;

    public C8315b(C7805b c7805b) {
        m35816a(c7805b);
    }

    /* JADX INFO: renamed from: a */
    private void m35816a(C7805b c7805b) {
        this.f31520a = C0213h.m838i(c7805b.m33936i().m33934l()).m839k().m33933i();
        this.f31521b = (C2742c) AbstractC2887c.m11251a(c7805b);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        m35816a(C7805b.m33935k((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8315b) {
            C8315b c8315b = (C8315b) obj;
            if (this.f31520a.m29013r(c8315b.f31520a) && AbstractC9170a.m39369c(this.f31521b.m10662c(), c8315b.f31521b.m10662c())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "SPHINCS-256";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return (this.f31521b.m10660b() != null ? AbstractC2888d.m11259a(this.f31521b) : new C7805b(new C7804a(InterfaceC0212g.f809r, new C0213h(new C7804a(this.f31520a))), this.f31521b.m10662c())).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return this.f31520a.hashCode() + (AbstractC9170a.m39383q(this.f31521b.m10662c()) * 37);
    }
}
