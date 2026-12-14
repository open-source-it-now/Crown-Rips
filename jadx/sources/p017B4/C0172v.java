package p017B4;

import javax.inject.Provider;
import p041D4.InterfaceC0440b;
import p089H4.InterfaceC0860e;
import p101I4.C0952r;
import p101I4.C0956v;
import p137L4.InterfaceC1310a;

/* JADX INFO: renamed from: B4.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0172v implements InterfaceC0440b {

    /* JADX INFO: renamed from: a */
    private final Provider f624a;

    /* JADX INFO: renamed from: b */
    private final Provider f625b;

    /* JADX INFO: renamed from: c */
    private final Provider f626c;

    /* JADX INFO: renamed from: d */
    private final Provider f627d;

    /* JADX INFO: renamed from: e */
    private final Provider f628e;

    public C0172v(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.f624a = provider;
        this.f625b = provider2;
        this.f626c = provider3;
        this.f627d = provider4;
        this.f628e = provider5;
    }

    /* JADX INFO: renamed from: a */
    public static C0172v m698a(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new C0172v(provider, provider2, provider3, provider4, provider5);
    }

    /* JADX INFO: renamed from: c */
    public static C0170t m699c(InterfaceC1310a interfaceC1310a, InterfaceC1310a interfaceC1310a2, InterfaceC0860e interfaceC0860e, C0952r c0952r, C0956v c0956v) {
        return new C0170t(interfaceC1310a, interfaceC1310a2, interfaceC0860e, c0952r, c0956v);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0170t get() {
        return m699c((InterfaceC1310a) this.f624a.get(), (InterfaceC1310a) this.f625b.get(), (InterfaceC0860e) this.f626c.get(), (C0952r) this.f627d.get(), (C0956v) this.f628e.get());
    }
}
