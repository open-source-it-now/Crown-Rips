package p137L4;

import p041D4.AbstractC0442d;
import p041D4.InterfaceC0440b;

/* JADX INFO: renamed from: L4.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1313d implements InterfaceC0440b {

    /* JADX INFO: renamed from: L4.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private static final C1313d f4340a = new C1313d();
    }

    /* JADX INFO: renamed from: a */
    public static C1313d m4918a() {
        return a.f4340a;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC1310a m4919c() {
        return (InterfaceC1310a) AbstractC0442d.m1706c(AbstractC1311b.m4913b(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC1310a get() {
        return m4919c();
    }
}
