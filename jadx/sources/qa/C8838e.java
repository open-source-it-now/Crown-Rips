package qa;

import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: qa.e */
/* JADX INFO: loaded from: classes3.dex */
public class C8838e {

    /* JADX INFO: renamed from: a */
    private int f33024a;

    /* JADX INFO: renamed from: b */
    private byte[] f33025b;

    /* JADX INFO: renamed from: c */
    private int f33026c;

    public C8838e(byte[] bArr, int i10) {
        this(bArr, i10, -1);
    }

    /* JADX INFO: renamed from: a */
    public int m37754a() {
        return this.f33026c;
    }

    /* JADX INFO: renamed from: b */
    public byte[] m37755b() {
        return AbstractC9170a.m39372f(this.f33025b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C8838e)) {
            return false;
        }
        C8838e c8838e = (C8838e) obj;
        if (c8838e.f33026c != this.f33026c) {
            return false;
        }
        return AbstractC9170a.m39369c(this.f33025b, c8838e.f33025b);
    }

    public int hashCode() {
        return AbstractC9170a.m39383q(this.f33025b) ^ this.f33026c;
    }

    public C8838e(byte[] bArr, int i10, int i11) {
        this.f33025b = AbstractC9170a.m39372f(bArr);
        this.f33026c = i10;
        this.f33024a = i11;
    }
}
