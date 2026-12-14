package p113J4;

import android.content.Context;
import javax.inject.Provider;
import p041D4.InterfaceC0440b;

/* JADX INFO: renamed from: J4.V */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1058V implements InterfaceC0440b {

    /* JADX INFO: renamed from: a */
    private final Provider f3441a;

    /* JADX INFO: renamed from: b */
    private final Provider f3442b;

    /* JADX INFO: renamed from: c */
    private final Provider f3443c;

    public C1058V(Provider provider, Provider provider2, Provider provider3) {
        this.f3441a = provider;
        this.f3442b = provider2;
        this.f3443c = provider3;
    }

    /* JADX INFO: renamed from: a */
    public static C1058V m4082a(Provider provider, Provider provider2, Provider provider3) {
        return new C1058V(provider, provider2, provider3);
    }

    /* JADX INFO: renamed from: c */
    public static C1057U m4083c(Context context, String str, int i10) {
        return new C1057U(context, str, i10);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1057U get() {
        return m4083c((Context) this.f3441a.get(), (String) this.f3442b.get(), ((Integer) this.f3443c.get()).intValue());
    }
}
