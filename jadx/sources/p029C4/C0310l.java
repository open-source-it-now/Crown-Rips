package p029C4;

import android.content.Context;
import javax.inject.Provider;
import p041D4.InterfaceC0440b;

/* JADX INFO: renamed from: C4.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0310l implements InterfaceC0440b {

    /* JADX INFO: renamed from: a */
    private final Provider f1201a;

    /* JADX INFO: renamed from: b */
    private final Provider f1202b;

    public C0310l(Provider provider, Provider provider2) {
        this.f1201a = provider;
        this.f1202b = provider2;
    }

    /* JADX INFO: renamed from: a */
    public static C0310l m1163a(Provider provider, Provider provider2) {
        return new C0310l(provider, provider2);
    }

    /* JADX INFO: renamed from: c */
    public static C0309k m1164c(Context context, Object obj) {
        return new C0309k(context, (C0307i) obj);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0309k get() {
        return m1164c((Context) this.f1201a.get(), this.f1202b.get());
    }
}
