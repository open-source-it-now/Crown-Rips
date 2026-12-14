package p445k5;

import p459l5.C8169d;
import p459l5.InterfaceC8171f;

/* JADX INFO: renamed from: k5.C */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7872C implements InterfaceC7877e {

    /* JADX INFO: renamed from: a */
    private final C7872C f30398a = this;

    /* JADX INFO: renamed from: b */
    private final InterfaceC8171f f30399b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC8171f f30400c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC8171f f30401d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC8171f f30402e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC8171f f30403f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC8171f f30404g;

    /* synthetic */ C7872C(C7886n c7886n, AbstractC7871B abstractC7871B) {
        C7888p c7888p = new C7888p(c7886n);
        this.f30399b = c7888p;
        InterfaceC8171f interfaceC8171fM35200a = C8169d.m35200a(new C7896x(c7888p));
        this.f30400c = interfaceC8171fM35200a;
        InterfaceC8171f interfaceC8171fM35200a2 = C8169d.m35200a(new C7894v(c7888p, interfaceC8171fM35200a));
        this.f30401d = interfaceC8171fM35200a2;
        InterfaceC8171f interfaceC8171fM35200a3 = C8169d.m35200a(new C7882j(c7888p));
        this.f30402e = interfaceC8171fM35200a3;
        InterfaceC8171f interfaceC8171fM35200a4 = C8169d.m35200a(new C7885m(interfaceC8171fM35200a2, interfaceC8171fM35200a3, c7888p));
        this.f30403f = interfaceC8171fM35200a4;
        this.f30404g = C8169d.m35200a(new C7887o(interfaceC8171fM35200a4));
    }

    @Override // p445k5.InterfaceC7877e
    public final InterfaceC7874b zza() {
        return (InterfaceC7874b) this.f30404g.zza();
    }
}
