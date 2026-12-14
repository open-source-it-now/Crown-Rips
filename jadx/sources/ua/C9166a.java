package ua;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.Key;
import java.security.PrivateKey;
import p155Ma.C1576f;
import p287Xa.AbstractC2885a;
import p287Xa.AbstractC2886b;
import p387fa.AbstractC6535C;
import p424ia.C6880b;
import p562ta.InterfaceC9064a;
import p575ub.AbstractC9170a;
import p575ub.AbstractC9178i;
import p575ub.C9173d;
import p587vb.AbstractC9280c;
import p625ya.C9466a;

/* JADX INFO: renamed from: ua.a */
/* JADX INFO: loaded from: classes3.dex */
public class C9166a implements PrivateKey, Key {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private transient C1576f f34404a;

    /* JADX INFO: renamed from: b */
    private transient String f34405b;

    /* JADX INFO: renamed from: c */
    private transient AbstractC6535C f34406c;

    /* JADX INFO: renamed from: d */
    private transient byte[] f34407d;

    public C9166a(C1576f c1576f) {
        this.f34404a = c1576f;
        this.f34405b = AbstractC9178i.m39415g(c1576f.m5925b().m5927b());
    }

    /* JADX INFO: renamed from: e */
    private void m39358e(C6880b c6880b) {
        this.f34406c = c6880b.m30139i();
        this.f34407d = c6880b.getEncoded();
        C1576f c1576f = (C1576f) AbstractC2885a.m11244b(c6880b);
        this.f34404a = c1576f;
        this.f34405b = AbstractC9178i.m39415g(C9466a.m40236a(c1576f.m5925b().m5927b()).m40237b());
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        m39358e(C6880b.m30137k((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    /* JADX INFO: renamed from: a */
    public C9466a m39359a() {
        return C9466a.m40236a(this.f34404a.m5925b().m5927b());
    }

    /* JADX INFO: renamed from: b */
    public byte[] m39360b() {
        return this.f34404a.getEncoded();
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC9064a m39361c() {
        return new C9167b(this.f34404a.m5930e());
    }

    /* JADX INFO: renamed from: d */
    public byte[] m39362d() {
        return this.f34404a.m5931f();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C9166a) {
            return AbstractC9170a.m39369c(this.f34404a.getEncoded(), ((C9166a) obj).f34404a.getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f34405b;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            byte[] bArr = this.f34407d;
            return bArr != null ? bArr : AbstractC2886b.m11247a(this.f34404a, this.f34406c).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return AbstractC9170a.m39383q(this.f34404a.getEncoded());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        String strM39412d = AbstractC9178i.m39412d();
        byte[] bArrM5929d = this.f34404a.m5929d();
        sb2.append(getAlgorithm());
        sb2.append(" ");
        sb2.append("Private Key");
        sb2.append(" [");
        sb2.append(new C9173d(bArrM5929d).toString());
        sb2.append("]");
        sb2.append(strM39412d);
        sb2.append("    public data: ");
        sb2.append(AbstractC9280c.m39766d(bArrM5929d));
        sb2.append(strM39412d);
        return sb2.toString();
    }

    public C9166a(C6880b c6880b) {
        m39358e(c6880b);
    }
}
