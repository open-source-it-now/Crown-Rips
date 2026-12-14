package p101I4;

import android.content.Context;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import p029C4.InterfaceC0303e;
import p041D4.InterfaceC0440b;
import p113J4.InterfaceC1061c;
import p113J4.InterfaceC1062d;
import p125K4.InterfaceC1222b;
import p137L4.InterfaceC1310a;

/* JADX INFO: renamed from: I4.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0953s implements InterfaceC0440b {

    /* JADX INFO: renamed from: a */
    private final Provider f2999a;

    /* JADX INFO: renamed from: b */
    private final Provider f3000b;

    /* JADX INFO: renamed from: c */
    private final Provider f3001c;

    /* JADX INFO: renamed from: d */
    private final Provider f3002d;

    /* JADX INFO: renamed from: e */
    private final Provider f3003e;

    /* JADX INFO: renamed from: f */
    private final Provider f3004f;

    /* JADX INFO: renamed from: g */
    private final Provider f3005g;

    /* JADX INFO: renamed from: h */
    private final Provider f3006h;

    /* JADX INFO: renamed from: i */
    private final Provider f3007i;

    public C0953s(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        this.f2999a = provider;
        this.f3000b = provider2;
        this.f3001c = provider3;
        this.f3002d = provider4;
        this.f3003e = provider5;
        this.f3004f = provider6;
        this.f3005g = provider7;
        this.f3006h = provider8;
        this.f3007i = provider9;
    }

    /* JADX INFO: renamed from: a */
    public static C0953s m3575a(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        return new C0953s(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    /* JADX INFO: renamed from: c */
    public static C0952r m3576c(Context context, InterfaceC0303e interfaceC0303e, InterfaceC1062d interfaceC1062d, InterfaceC0958x interfaceC0958x, Executor executor, InterfaceC1222b interfaceC1222b, InterfaceC1310a interfaceC1310a, InterfaceC1310a interfaceC1310a2, InterfaceC1061c interfaceC1061c) {
        return new C0952r(context, interfaceC0303e, interfaceC1062d, interfaceC0958x, executor, interfaceC1222b, interfaceC1310a, interfaceC1310a2, interfaceC1061c);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0952r get() {
        return m3576c((Context) this.f2999a.get(), (InterfaceC0303e) this.f3000b.get(), (InterfaceC1062d) this.f3001c.get(), (InterfaceC0958x) this.f3002d.get(), (Executor) this.f3003e.get(), (InterfaceC1222b) this.f3004f.get(), (InterfaceC1310a) this.f3005g.get(), (InterfaceC1310a) this.f3006h.get(), (InterfaceC1061c) this.f3007i.get());
    }
}
