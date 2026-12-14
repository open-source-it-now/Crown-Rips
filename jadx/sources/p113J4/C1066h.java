package p113J4;

import android.content.Context;
import javax.inject.Provider;
import p041D4.AbstractC0442d;
import p041D4.InterfaceC0440b;

/* JADX INFO: renamed from: J4.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1066h implements InterfaceC0440b {

    /* JADX INFO: renamed from: a */
    private final Provider f3459a;

    public C1066h(Provider provider) {
        this.f3459a = provider;
    }

    /* JADX INFO: renamed from: a */
    public static C1066h m4108a(Provider provider) {
        return new C1066h(provider);
    }

    /* JADX INFO: renamed from: c */
    public static String m4109c(Context context) {
        return (String) AbstractC0442d.m1706c(AbstractC1064f.m4101b(context), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return m4109c((Context) this.f3459a.get());
    }
}
