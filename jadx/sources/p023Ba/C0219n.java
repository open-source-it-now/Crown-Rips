package p023Ba;

import p387fa.AbstractC6607r;
import p387fa.AbstractC6621y;
import p387fa.C6583f;
import p387fa.C6600n0;
import p387fa.C6601o;
import p387fa.C6608r0;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: Ba.n */
/* JADX INFO: loaded from: classes.dex */
public class C0219n extends AbstractC6607r {

    /* JADX INFO: renamed from: a */
    private final byte[] f841a;

    /* JADX INFO: renamed from: b */
    private final byte[] f842b;

    public C0219n(byte[] bArr, byte[] bArr2) {
        this.f841a = AbstractC9170a.m39372f(bArr);
        this.f842b = AbstractC9170a.m39372f(bArr2);
    }

    @Override // p387fa.AbstractC6607r, p387fa.InterfaceC6581e
    /* JADX INFO: renamed from: b */
    public AbstractC6621y mo811b() {
        C6583f c6583f = new C6583f();
        c6583f.m28921a(new C6601o(0L));
        c6583f.m28921a(new C6600n0(this.f841a));
        c6583f.m28921a(new C6600n0(this.f842b));
        return new C6608r0(c6583f);
    }
}
