package p101I4;

import java.util.concurrent.Executor;
import javax.inject.Provider;
import p041D4.InterfaceC0440b;
import p113J4.InterfaceC1062d;
import p125K4.InterfaceC1222b;

/* JADX INFO: renamed from: I4.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0957w implements InterfaceC0440b {

    /* JADX INFO: renamed from: a */
    private final Provider f3014a;

    /* JADX INFO: renamed from: b */
    private final Provider f3015b;

    /* JADX INFO: renamed from: c */
    private final Provider f3016c;

    /* JADX INFO: renamed from: d */
    private final Provider f3017d;

    public C0957w(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.f3014a = provider;
        this.f3015b = provider2;
        this.f3016c = provider3;
        this.f3017d = provider4;
    }

    /* JADX INFO: renamed from: a */
    public static C0957w m3581a(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new C0957w(provider, provider2, provider3, provider4);
    }

    /* JADX INFO: renamed from: c */
    public static C0956v m3582c(Executor executor, InterfaceC1062d interfaceC1062d, InterfaceC0958x interfaceC0958x, InterfaceC1222b interfaceC1222b) {
        return new C0956v(executor, interfaceC1062d, interfaceC0958x, interfaceC1222b);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0956v get() {
        return m3582c((Executor) this.f3014a.get(), (InterfaceC1062d) this.f3015b.get(), (InterfaceC0958x) this.f3016c.get(), (InterfaceC1222b) this.f3017d.get());
    }
}
