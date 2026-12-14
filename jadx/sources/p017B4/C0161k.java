package p017B4;

import java.util.concurrent.Executor;
import p041D4.AbstractC0442d;
import p041D4.InterfaceC0440b;

/* JADX INFO: renamed from: B4.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0161k implements InterfaceC0440b {

    /* JADX INFO: renamed from: B4.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private static final C0161k f607a = new C0161k();
    }

    /* JADX INFO: renamed from: a */
    public static C0161k m676a() {
        return a.f607a;
    }

    /* JADX INFO: renamed from: b */
    public static Executor m677b() {
        return (Executor) AbstractC0442d.m1706c(AbstractC0160j.m675a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Executor get() {
        return m677b();
    }
}
