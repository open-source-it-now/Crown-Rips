package p089H4;

import javax.inject.Provider;
import p041D4.AbstractC0442d;
import p041D4.InterfaceC0440b;
import p101I4.AbstractC0940f;
import p137L4.InterfaceC1310a;

/* JADX INFO: renamed from: H4.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0862g implements InterfaceC0440b {

    /* JADX INFO: renamed from: a */
    private final Provider f2763a;

    public C0862g(Provider provider) {
        this.f2763a = provider;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC0940f m3314a(InterfaceC1310a interfaceC1310a) {
        return (AbstractC0940f) AbstractC0442d.m1706c(AbstractC0861f.m3313a(interfaceC1310a), "Cannot return null from a non-@Nullable @Provides method");
    }

    /* JADX INFO: renamed from: b */
    public static C0862g m3315b(Provider provider) {
        return new C0862g(provider);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC0940f get() {
        return m3314a((InterfaceC1310a) this.f2763a.get());
    }
}
