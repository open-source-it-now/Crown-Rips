package p113J4;

import p041D4.AbstractC0442d;
import p041D4.InterfaceC0440b;

/* JADX INFO: renamed from: J4.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1065g implements InterfaceC0440b {

    /* JADX INFO: renamed from: J4.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private static final C1065g f3458a = new C1065g();
    }

    /* JADX INFO: renamed from: a */
    public static C1065g m4104a() {
        return a.f3458a;
    }

    /* JADX INFO: renamed from: b */
    public static String m4105b() {
        return (String) AbstractC0442d.m1706c(AbstractC1064f.m4100a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String get() {
        return m4105b();
    }
}
