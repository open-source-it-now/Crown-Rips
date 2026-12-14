package p539rb;

import p575ub.AbstractC9170a;
import qa.AbstractC8834a;

/* JADX INFO: renamed from: rb.b */
/* JADX INFO: loaded from: classes.dex */
public final class C8898b extends AbstractC8834a {

    /* JADX INFO: renamed from: b */
    private int f33280b;

    /* JADX INFO: renamed from: c */
    private byte[] f33281c;

    public C8898b(int i10, byte[] bArr) {
        super(false);
        if (bArr.length != AbstractC8899c.m38035b(i10)) {
            throw new IllegalArgumentException("invalid key size for security category");
        }
        this.f33280b = i10;
        this.f33281c = AbstractC9170a.m39372f(bArr);
    }

    /* JADX INFO: renamed from: b */
    public byte[] m38032b() {
        return AbstractC9170a.m39372f(this.f33281c);
    }

    /* JADX INFO: renamed from: c */
    public int m38033c() {
        return this.f33280b;
    }
}
