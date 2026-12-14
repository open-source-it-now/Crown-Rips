package na;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import la.AbstractC8229g;
import la.EnumC8226d;
import la.InterfaceC8225c;
import p575ub.AbstractC9176g;

/* JADX INFO: renamed from: na.e */
/* JADX INFO: loaded from: classes3.dex */
public class C8386e extends AbstractC8384c {
    public C8386e() {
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
        mo36242q();
        return 48;
    }

    @Override // la.InterfaceC8232j
    /* JADX INFO: renamed from: d */
    public String mo4275d() {
        return "SHA-384";
    }

    @Override // la.InterfaceC8232j
    /* JADX INFO: renamed from: e */
    public int mo4276e() {
        return 48;
    }

    @Override // na.AbstractC8384c
    /* JADX INFO: renamed from: q */
    public void mo36242q() {
        super.mo36242q();
        this.f31762f = -3766243637369397544L;
        this.f31763g = 7105036623409894663L;
        this.f31764h = -7973340178411365097L;
        this.f31765i = 1526699215303891257L;
        this.f31766j = 7436329637833083697L;
        this.f31767k = -8163818279084223215L;
        this.f31768l = -2662702644619276377L;
        this.f31769m = 5167115440072839076L;
    }

    /* JADX INFO: renamed from: r */
    protected InterfaceC8225c m36250r() {
        return AbstractC8390i.m36255a(this, UserVerificationMethods.USER_VERIFY_HANDPRINT, this.f31757a);
    }

    public C8386e(EnumC8226d enumC8226d) {
        super(enumC8226d);
        AbstractC8229g.m35275a(m36250r());
        mo36242q();
    }
}
