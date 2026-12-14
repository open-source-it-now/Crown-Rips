package p315a2;

import p182P1.InterfaceC1897b;
import p231T2.AbstractC2357a;
import p279X2.C2807b;
import p579v2.C9222j;

/* JADX INFO: renamed from: a2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3200a extends AbstractC2357a {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1897b f11463a;

    /* JADX INFO: renamed from: b */
    private final C9222j f11464b;

    public C3200a(InterfaceC1897b interfaceC1897b, C9222j c9222j) {
        this.f11463a = interfaceC1897b;
        this.f11464b = c9222j;
    }

    @Override // p231T2.InterfaceC2361e
    /* JADX INFO: renamed from: a */
    public void mo9231a(C2807b c2807b, String str, boolean z10) {
        this.f11464b.m39617J(this.f11463a.now());
        this.f11464b.m39616I(c2807b);
        this.f11464b.m39623P(str);
        this.f11464b.m39622O(z10);
    }

    @Override // p231T2.InterfaceC2361e
    /* JADX INFO: renamed from: e */
    public void mo9232e(C2807b c2807b, Object obj, String str, boolean z10) {
        this.f11464b.m39618K(this.f11463a.now());
        this.f11464b.m39616I(c2807b);
        this.f11464b.m39629y(obj);
        this.f11464b.m39623P(str);
        this.f11464b.m39622O(z10);
    }

    @Override // p231T2.InterfaceC2361e
    /* JADX INFO: renamed from: g */
    public void mo9233g(C2807b c2807b, String str, Throwable th, boolean z10) {
        this.f11464b.m39617J(this.f11463a.now());
        this.f11464b.m39616I(c2807b);
        this.f11464b.m39623P(str);
        this.f11464b.m39622O(z10);
    }

    @Override // p231T2.InterfaceC2361e
    /* JADX INFO: renamed from: k */
    public void mo9234k(String str) {
        this.f11464b.m39617J(this.f11463a.now());
        this.f11464b.m39623P(str);
    }
}
