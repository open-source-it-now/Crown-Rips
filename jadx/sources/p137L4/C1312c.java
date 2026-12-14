package p137L4;

import p041D4.AbstractC0442d;
import p041D4.InterfaceC0440b;

/* JADX INFO: renamed from: L4.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1312c implements InterfaceC0440b {

    /* JADX INFO: renamed from: L4.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private static final C1312c f4339a = new C1312c();
    }

    /* JADX INFO: renamed from: a */
    public static C1312c m4914a() {
        return a.f4339a;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC1310a m4915b() {
        return (InterfaceC1310a) AbstractC0442d.m1706c(AbstractC1311b.m4912a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC1310a get() {
        return m4915b();
    }
}
