package p251Ua;

import p575ub.AbstractC9170a;
import qa.AbstractC8834a;

/* JADX INFO: renamed from: Ua.c */
/* JADX INFO: loaded from: classes.dex */
public class C2614c extends AbstractC8834a {

    /* JADX INFO: renamed from: b */
    private final byte[] f9259b;

    /* JADX INFO: renamed from: c */
    private final C2612a f9260c;

    public C2614c(C2612a c2612a, byte[] bArr) {
        super(false);
        this.f9259b = AbstractC9170a.m39372f(bArr);
        this.f9260c = c2612a;
    }

    /* JADX INFO: renamed from: b */
    public C2612a m10144b() {
        return this.f9260c;
    }

    public byte[] getEncoded() {
        return AbstractC9170a.m39372f(this.f9259b);
    }
}
