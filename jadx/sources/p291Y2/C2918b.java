package p291Y2;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Y2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2918b {

    /* JADX INFO: renamed from: a */
    public static final C2918b f10471a = new C2918b();

    /* JADX INFO: renamed from: b */
    public static final a f10472b = new b();

    /* JADX INFO: renamed from: c */
    private static c f10473c;

    /* JADX INFO: renamed from: Y2.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
    }

    /* JADX INFO: renamed from: Y2.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b implements a {
    }

    /* JADX INFO: renamed from: Y2.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo11437a(String str);

        /* JADX INFO: renamed from: b */
        void mo11438b();

        boolean isTracing();
    }

    private C2918b() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m11439a(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        f10471a.m11441c().mo11437a(name);
    }

    /* JADX INFO: renamed from: b */
    public static final void m11440b() {
        f10471a.m11441c().mo11438b();
    }

    /* JADX INFO: renamed from: c */
    private final c m11441c() {
        C2917a c2917a;
        c cVar = f10473c;
        if (cVar != null) {
            return cVar;
        }
        synchronized (C2918b.class) {
            c2917a = new C2917a();
            f10473c = c2917a;
        }
        return c2917a;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m11442d() {
        return f10471a.m11441c().isTracing();
    }
}
