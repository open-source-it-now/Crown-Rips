package na;

import la.EnumC8226d;
import la.InterfaceC8225c;
import la.InterfaceC8239q;

/* JADX INFO: renamed from: na.h */
/* JADX INFO: loaded from: classes3.dex */
public class C8389h extends AbstractC8383b implements InterfaceC8239q {
    public C8389h(int i10) {
        super(m36253r(i10), EnumC8226d.ANY);
    }

    /* JADX INFO: renamed from: r */
    private static int m36253r(int i10) {
        if (i10 == 128 || i10 == 256) {
            return i10;
        }
        throw new IllegalArgumentException("'bitStrength' " + i10 + " not supported for SHAKE");
    }

    @Override // na.AbstractC8383b, la.InterfaceC8232j
    /* JADX INFO: renamed from: a */
    public int mo4273a(byte[] bArr, int i10) {
        return mo35283c(bArr, i10, mo4276e());
    }

    @Override // la.InterfaceC8239q
    /* JADX INFO: renamed from: c */
    public int mo35283c(byte[] bArr, int i10, int i11) {
        int iM36254s = m36254s(bArr, i10, i11);
        m36229p();
        return iM36254s;
    }

    @Override // la.InterfaceC8232j
    /* JADX INFO: renamed from: d */
    public String mo4275d() {
        return "SHAKE" + this.f31754f;
    }

    @Override // na.AbstractC8383b, la.InterfaceC8232j
    /* JADX INFO: renamed from: e */
    public int mo4276e() {
        return this.f31754f / 4;
    }

    @Override // na.AbstractC8383b
    /* JADX INFO: renamed from: l */
    protected InterfaceC8225c mo36228l() {
        return AbstractC8390i.m36256b(this, this.f31749a);
    }

    /* JADX INFO: renamed from: s */
    public int m36254s(byte[] bArr, int i10, int i11) {
        if (!this.f31755g) {
            m36227k(15, 4);
        }
        m36230q(bArr, i10, ((long) i11) * 8);
        return i11;
    }
}
