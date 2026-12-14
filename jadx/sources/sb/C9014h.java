package sb;

import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: sb.h */
/* JADX INFO: loaded from: classes.dex */
public class C9014h {

    /* JADX INFO: renamed from: a */
    private int[] f33812a;

    public C9014h(byte[] bArr) {
        if (bArr.length <= 4) {
            throw new IllegalArgumentException("invalid encoding");
        }
        int iM38631e = AbstractC9012f.m38631e(bArr, 0);
        int iM38626a = AbstractC9011e.m38626a(iM38631e - 1);
        if (bArr.length != (iM38631e * iM38626a) + 4) {
            throw new IllegalArgumentException("invalid encoding");
        }
        this.f33812a = new int[iM38631e];
        for (int i10 = 0; i10 < iM38631e; i10++) {
            this.f33812a[i10] = AbstractC9012f.m38632f(bArr, (i10 * iM38626a) + 4, iM38626a);
        }
        if (!m38635b(this.f33812a)) {
            throw new IllegalArgumentException("invalid encoding");
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m38635b(int[] iArr) {
        int length = iArr.length;
        boolean[] zArr = new boolean[length];
        for (int i10 : iArr) {
            if (i10 < 0 || i10 >= length || zArr[i10]) {
                return false;
            }
            zArr[i10] = true;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m38636a() {
        int length = this.f33812a.length;
        int iM38626a = AbstractC9011e.m38626a(length - 1);
        byte[] bArr = new byte[(length * iM38626a) + 4];
        AbstractC9012f.m38627a(length, bArr, 0);
        for (int i10 = 0; i10 < length; i10++) {
            AbstractC9012f.m38628b(this.f33812a[i10], bArr, (i10 * iM38626a) + 4, iM38626a);
        }
        return bArr;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C9014h) {
            return AbstractC9010d.m38625b(this.f33812a, ((C9014h) obj).f33812a);
        }
        return false;
    }

    public int hashCode() {
        return AbstractC9170a.m39386t(this.f33812a);
    }

    public String toString() {
        String str = "[" + this.f33812a[0];
        for (int i10 = 1; i10 < this.f33812a.length; i10++) {
            str = str + ", " + this.f33812a[i10];
        }
        return str + "]";
    }
}
