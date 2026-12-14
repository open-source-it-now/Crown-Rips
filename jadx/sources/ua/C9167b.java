package ua;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import p155Ma.C1577g;
import p287Xa.AbstractC2887c;
import p287Xa.AbstractC2888d;
import p437ja.C7805b;
import p562ta.InterfaceC9064a;
import p575ub.AbstractC9170a;
import p575ub.AbstractC9178i;
import p575ub.C9173d;
import p587vb.AbstractC9280c;
import p625ya.C9466a;

/* JADX INFO: renamed from: ua.b */
/* JADX INFO: loaded from: classes3.dex */
public class C9167b implements InterfaceC9064a {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private transient C1577g f34408a;

    /* JADX INFO: renamed from: b */
    private transient String f34409b;

    public C9167b(C1577g c1577g) {
        m39363b(c1577g);
    }

    /* JADX INFO: renamed from: b */
    private void m39363b(C1577g c1577g) {
        this.f34408a = c1577g;
        this.f34409b = AbstractC9178i.m39415g(C9466a.m40236a(c1577g.m5925b().m5927b()).m40237b());
    }

    /* JADX INFO: renamed from: c */
    private void m39364c(C7805b c7805b) {
        C1577g c1577g = (C1577g) AbstractC2887c.m11251a(c7805b);
        this.f34408a = c1577g;
        this.f34409b = AbstractC9178i.m39415g(C9466a.m40236a(c1577g.m5925b().m5927b()).m40237b());
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        m39364c(C7805b.m33935k((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    /* JADX INFO: renamed from: a */
    public C9466a m39365a() {
        return C9466a.m40236a(this.f34408a.m5925b().m5927b());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C9167b) {
            return AbstractC9170a.m39369c(getEncoded(), ((C9167b) obj).getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f34409b;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return AbstractC2888d.m11259a(this.f34408a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return AbstractC9170a.m39383q(getEncoded());
    }

    @Override // p562ta.InterfaceC9064a
    /* JADX INFO: renamed from: q */
    public byte[] mo38830q() {
        return this.f34408a.getEncoded();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        String strM39412d = AbstractC9178i.m39412d();
        byte[] encoded = this.f34408a.getEncoded();
        sb2.append(getAlgorithm());
        sb2.append(" ");
        sb2.append("Public Key");
        sb2.append(" [");
        sb2.append(new C9173d(encoded).toString());
        sb2.append("]");
        sb2.append(strM39412d);
        sb2.append("    public data: ");
        sb2.append(AbstractC9280c.m39766d(encoded));
        sb2.append(strM39412d);
        return sb2.toString();
    }

    public C9167b(C7805b c7805b) {
        m39364c(c7805b);
    }
}
