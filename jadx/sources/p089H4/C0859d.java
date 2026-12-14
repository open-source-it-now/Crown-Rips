package p089H4;

import java.util.concurrent.Executor;
import javax.inject.Provider;
import p029C4.InterfaceC0303e;
import p041D4.InterfaceC0440b;
import p101I4.InterfaceC0958x;
import p113J4.InterfaceC1062d;
import p125K4.InterfaceC1222b;

/* JADX INFO: renamed from: H4.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0859d implements InterfaceC0440b {

    /* JADX INFO: renamed from: a */
    private final Provider f2758a;

    /* JADX INFO: renamed from: b */
    private final Provider f2759b;

    /* JADX INFO: renamed from: c */
    private final Provider f2760c;

    /* JADX INFO: renamed from: d */
    private final Provider f2761d;

    /* JADX INFO: renamed from: e */
    private final Provider f2762e;

    public C0859d(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.f2758a = provider;
        this.f2759b = provider2;
        this.f2760c = provider3;
        this.f2761d = provider4;
        this.f2762e = provider5;
    }

    /* JADX INFO: renamed from: a */
    public static C0859d m3310a(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new C0859d(provider, provider2, provider3, provider4, provider5);
    }

    /* JADX INFO: renamed from: c */
    public static C0858c m3311c(Executor executor, InterfaceC0303e interfaceC0303e, InterfaceC0958x interfaceC0958x, InterfaceC1062d interfaceC1062d, InterfaceC1222b interfaceC1222b) {
        return new C0858c(executor, interfaceC0303e, interfaceC0958x, interfaceC1062d, interfaceC1222b);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0858c get() {
        return m3311c((Executor) this.f2758a.get(), (InterfaceC0303e) this.f2759b.get(), (InterfaceC0958x) this.f2760c.get(), (InterfaceC1062d) this.f2761d.get(), (InterfaceC1222b) this.f2762e.get());
    }
}
