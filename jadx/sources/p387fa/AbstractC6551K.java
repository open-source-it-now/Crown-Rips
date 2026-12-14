package p387fa;

import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: fa.K */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6551K extends AbstractC6621y {

    /* JADX INFO: renamed from: b */
    static final AbstractC6553L f25767b = new a(AbstractC6551K.class, 28);

    /* JADX INFO: renamed from: c */
    private static final char[] f25768c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a */
    final byte[] f25769a;

    /* JADX INFO: renamed from: fa.K$a */
    static class a extends AbstractC6553L {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p387fa.AbstractC6553L
        /* JADX INFO: renamed from: d */
        AbstractC6621y mo28809d(C6600n0 c6600n0) {
            return AbstractC6551K.m28869w(c6600n0.m28992z());
        }
    }

    AbstractC6551K(byte[] bArr, boolean z10) {
        this.f25769a = z10 ? AbstractC9170a.m39372f(bArr) : bArr;
    }

    /* JADX INFO: renamed from: w */
    static AbstractC6551K m28869w(byte[] bArr) {
        return new C6618w0(bArr, false);
    }

    /* JADX INFO: renamed from: x */
    private static void m28870x(StringBuffer stringBuffer, int i10) {
        char[] cArr = f25768c;
        stringBuffer.append(cArr[(i10 >>> 4) & 15]);
        stringBuffer.append(cArr[i10 & 15]);
    }

    /* JADX INFO: renamed from: y */
    private static void m28871y(StringBuffer stringBuffer, int i10) {
        int i11;
        if (i10 < 128) {
            m28870x(stringBuffer, i10);
            return;
        }
        byte[] bArr = new byte[5];
        int i12 = 5;
        while (true) {
            i11 = i12 - 1;
            bArr[i11] = (byte) i10;
            i10 >>>= 8;
            if (i10 == 0) {
                break;
            } else {
                i12 = i11;
            }
        }
        int i13 = i12 - 2;
        bArr[i13] = (byte) ((5 - i11) | 128);
        while (true) {
            int i14 = i13 + 1;
            m28870x(stringBuffer, bArr[i13]);
            if (i14 >= 5) {
                return;
            } else {
                i13 = i14;
            }
        }
    }

    @Override // p387fa.AbstractC6621y, p387fa.AbstractC6607r
    public final int hashCode() {
        return AbstractC9170a.m39383q(this.f25769a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: i */
    final boolean mo28804i(AbstractC6621y abstractC6621y) {
        if (abstractC6621y instanceof AbstractC6551K) {
            return AbstractC9170a.m39369c(this.f25769a, ((AbstractC6551K) abstractC6621y).f25769a);
        }
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    final void mo28805k(C6617w c6617w, boolean z10) {
        c6617w.m29004o(z10, 28, this.f25769a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: l */
    final boolean mo28806l() {
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    final int mo28807q(boolean z10) {
        return C6617w.m28996g(z10, this.f25769a.length);
    }

    public String toString() {
        return m28872z();
    }

    /* JADX INFO: renamed from: z */
    public final String m28872z() {
        int length = this.f25769a.length;
        StringBuffer stringBuffer = new StringBuffer(((C6617w.m28995f(length) + length) * 2) + 3);
        stringBuffer.append("#1C");
        m28871y(stringBuffer, length);
        for (int i10 = 0; i10 < length; i10++) {
            m28870x(stringBuffer, this.f25769a[i10]);
        }
        return stringBuffer.toString();
    }
}
