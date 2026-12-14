package p089H4;

import android.content.Context;
import javax.inject.Provider;
import p041D4.AbstractC0442d;
import p041D4.InterfaceC0440b;
import p101I4.AbstractC0940f;
import p101I4.InterfaceC0958x;
import p113J4.InterfaceC1062d;
import p137L4.InterfaceC1310a;

/* JADX INFO: renamed from: H4.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0864i implements InterfaceC0440b {

    /* JADX INFO: renamed from: a */
    private final Provider f2764a;

    /* JADX INFO: renamed from: b */
    private final Provider f2765b;

    /* JADX INFO: renamed from: c */
    private final Provider f2766c;

    /* JADX INFO: renamed from: d */
    private final Provider f2767d;

    public C0864i(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.f2764a = provider;
        this.f2765b = provider2;
        this.f2766c = provider3;
        this.f2767d = provider4;
    }

    /* JADX INFO: renamed from: a */
    public static C0864i m3318a(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new C0864i(provider, provider2, provider3, provider4);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC0958x m3319c(Context context, InterfaceC1062d interfaceC1062d, AbstractC0940f abstractC0940f, InterfaceC1310a interfaceC1310a) {
        return (InterfaceC0958x) AbstractC0442d.m1706c(AbstractC0863h.m3317a(context, interfaceC1062d, abstractC0940f, interfaceC1310a), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC0958x get() {
        return m3319c((Context) this.f2764a.get(), (InterfaceC1062d) this.f2765b.get(), (AbstractC0940f) this.f2766c.get(), (InterfaceC1310a) this.f2767d.get());
    }
}
