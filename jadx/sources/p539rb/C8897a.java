package p539rb;

import p575ub.AbstractC9170a;
import qa.AbstractC8834a;

/* JADX INFO: renamed from: rb.a */
/* JADX INFO: loaded from: classes.dex */
public final class C8897a extends AbstractC8834a {

    /* JADX INFO: renamed from: b */
    private int f33278b;

    /* JADX INFO: renamed from: c */
    private byte[] f33279c;

    public C8897a(int i10, byte[] bArr) {
        super(true);
        if (bArr.length != AbstractC8899c.m38034a(i10)) {
            throw new IllegalArgumentException("invalid key size for security category");
        }
        this.f33278b = i10;
        this.f33279c = AbstractC9170a.m39372f(bArr);
    }

    /* JADX INFO: renamed from: b */
    public byte[] m38030b() {
        return AbstractC9170a.m39372f(this.f33279c);
    }

    /* JADX INFO: renamed from: c */
    public int m38031c() {
        return this.f33278b;
    }
}
