package p113J4;

import javax.inject.Provider;
import p041D4.InterfaceC0440b;
import p137L4.InterfaceC1310a;

/* JADX INFO: renamed from: J4.N */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1051N implements InterfaceC0440b {

    /* JADX INFO: renamed from: a */
    private final Provider f3426a;

    /* JADX INFO: renamed from: b */
    private final Provider f3427b;

    /* JADX INFO: renamed from: c */
    private final Provider f3428c;

    /* JADX INFO: renamed from: d */
    private final Provider f3429d;

    /* JADX INFO: renamed from: e */
    private final Provider f3430e;

    public C1051N(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.f3426a = provider;
        this.f3427b = provider2;
        this.f3428c = provider3;
        this.f3429d = provider4;
        this.f3430e = provider5;
    }

    /* JADX INFO: renamed from: a */
    public static C1051N m4070a(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new C1051N(provider, provider2, provider3, provider4, provider5);
    }

    /* JADX INFO: renamed from: c */
    public static C1050M m4071c(InterfaceC1310a interfaceC1310a, InterfaceC1310a interfaceC1310a2, Object obj, Object obj2, Provider provider) {
        return new C1050M(interfaceC1310a, interfaceC1310a2, (AbstractC1063e) obj, (C1057U) obj2, provider);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1050M get() {
        return m4071c((InterfaceC1310a) this.f3426a.get(), (InterfaceC1310a) this.f3427b.get(), this.f3428c.get(), this.f3429d.get(), this.f3430e);
    }
}
