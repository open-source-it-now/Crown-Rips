package p029C4;

import android.content.Context;
import javax.inject.Provider;
import p041D4.InterfaceC0440b;
import p137L4.InterfaceC1310a;

/* JADX INFO: renamed from: C4.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0308j implements InterfaceC0440b {

    /* JADX INFO: renamed from: a */
    private final Provider f1193a;

    /* JADX INFO: renamed from: b */
    private final Provider f1194b;

    /* JADX INFO: renamed from: c */
    private final Provider f1195c;

    public C0308j(Provider provider, Provider provider2, Provider provider3) {
        this.f1193a = provider;
        this.f1194b = provider2;
        this.f1195c = provider3;
    }

    /* JADX INFO: renamed from: a */
    public static C0308j m1156a(Provider provider, Provider provider2, Provider provider3) {
        return new C0308j(provider, provider2, provider3);
    }

    /* JADX INFO: renamed from: c */
    public static C0307i m1157c(Context context, InterfaceC1310a interfaceC1310a, InterfaceC1310a interfaceC1310a2) {
        return new C0307i(context, interfaceC1310a, interfaceC1310a2);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0307i get() {
        return m1157c((Context) this.f1193a.get(), (InterfaceC1310a) this.f1194b.get(), (InterfaceC1310a) this.f1195c.get());
    }
}
