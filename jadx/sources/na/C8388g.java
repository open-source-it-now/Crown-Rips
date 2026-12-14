package na;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import la.AbstractC8229g;
import la.EnumC8226d;
import la.InterfaceC8225c;
import p575ub.AbstractC9176g;

/* JADX INFO: renamed from: na.g */
/* JADX INFO: loaded from: classes3.dex */
public class C8388g extends AbstractC8384c {
    public C8388g() {
        this(EnumC8226d.ANY);
    }

    @Override // la.InterfaceC8232j
    /* JADX INFO: renamed from: a */
    public int mo4273a(byte[] bArr, int i10) {
        m36238m();
        AbstractC9176g.m39401h(this.f31762f, bArr, i10);
        AbstractC9176g.m39401h(this.f31763g, bArr, i10 + 8);
        AbstractC9176g.m39401h(this.f31764h, bArr, i10 + 16);
        AbstractC9176g.m39401h(this.f31765i, bArr, i10 + 24);
        AbstractC9176g.m39401h(this.f31766j, bArr, i10 + 32);
        AbstractC9176g.m39401h(this.f31767k, bArr, i10 + 40);
        AbstractC9176g.m39401h(this.f31768l, bArr, i10 + 48);
        AbstractC9176g.m39401h(this.f31769m, bArr, i10 + 56);
        mo36242q();
        return 64;
    }

    @Override // la.InterfaceC8232j
    /* JADX INFO: renamed from: d */
    public String mo4275d() {
        return "SHA-512";
    }

    @Override // la.InterfaceC8232j
    /* JADX INFO: renamed from: e */
    public int mo4276e() {
        return 64;
    }

    @Override // na.AbstractC8384c
    /* JADX INFO: renamed from: q */
    public void mo36242q() {
        super.mo36242q();
        this.f31762f = 7640891576956012808L;
        this.f31763g = -4942790177534073029L;
        this.f31764h = 4354685564936845355L;
        this.f31765i = -6534734903238641935L;
        this.f31766j = 5840696475078001361L;
        this.f31767k = -7276294671716946913L;
        this.f31768l = 2270897969802886507L;
        this.f31769m = 6620516959819538809L;
    }

    /* JADX INFO: renamed from: r */
    protected InterfaceC8225c m36252r() {
        return AbstractC8390i.m36255a(this, UserVerificationMethods.USER_VERIFY_HANDPRINT, this.f31757a);
    }

    public C8388g(EnumC8226d enumC8226d) {
        super(enumC8226d);
        AbstractC8229g.m35275a(m36252r());
        mo36242q();
    }
}
