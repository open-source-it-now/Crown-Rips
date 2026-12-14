package p251Ua;

import p575ub.AbstractC9170a;
import qa.AbstractC8834a;

/* JADX INFO: renamed from: Ua.b */
/* JADX INFO: loaded from: classes.dex */
public class C2613b extends AbstractC8834a {

    /* JADX INFO: renamed from: b */
    private final byte[] f9257b;

    /* JADX INFO: renamed from: c */
    private final C2612a f9258c;

    public C2613b(C2612a c2612a, byte[] bArr) {
        super(true);
        this.f9257b = AbstractC9170a.m39372f(bArr);
        this.f9258c = c2612a;
    }

    /* JADX INFO: renamed from: b */
    public C2612a m10143b() {
        return this.f9258c;
    }

    public byte[] getEncoded() {
        return AbstractC9170a.m39372f(this.f9257b);
    }
}
