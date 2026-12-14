package p113J4;

import p041D4.AbstractC0442d;
import p041D4.InterfaceC0440b;

/* JADX INFO: renamed from: J4.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1068j implements InterfaceC0440b {

    /* JADX INFO: renamed from: J4.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private static final C1068j f3461a = new C1068j();
    }

    /* JADX INFO: renamed from: a */
    public static C1068j m4115a() {
        return a.f3461a;
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC1063e m4116c() {
        return (AbstractC1063e) AbstractC0442d.m1706c(AbstractC1064f.m4103d(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC1063e get() {
        return m4116c();
    }
}
