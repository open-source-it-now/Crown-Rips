package p415i1;

import kotlin.jvm.internal.Intrinsics;
import p430j3.C7754a;
import p566u1.C9105h;

/* JADX INFO: renamed from: i1.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6820o {

    /* JADX INFO: renamed from: a */
    public static final C6820o f27060a = new C6820o();

    /* JADX INFO: renamed from: b */
    private static final String f27061b = C6820o.class.getName();

    private C6820o() {
    }

    /* JADX INFO: renamed from: a */
    public static final synchronized void m29819a(C6806a accessTokenAppIdPair, C6802V appEvents) {
        if (C7754a.m33777c(C6820o.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppIdPair, "accessTokenAppIdPair");
            Intrinsics.checkNotNullParameter(appEvents, "appEvents");
            C9105h.m39157b();
            C6801U c6801uM29796a = C6812g.m29796a();
            c6801uM29796a.m29745a(accessTokenAppIdPair, appEvents.m29751d());
            C6812g.m29797b(c6801uM29796a);
        } catch (Throwable th) {
            C7754a.m33776b(th, C6820o.class);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final synchronized void m29820b(C6811f eventsToPersist) {
        if (C7754a.m33777c(C6820o.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(eventsToPersist, "eventsToPersist");
            C9105h.m39157b();
            C6801U c6801uM29796a = C6812g.m29796a();
            for (C6806a c6806a : eventsToPersist.m29795f()) {
                C6802V c6802vM29793c = eventsToPersist.m29793c(c6806a);
                if (c6802vM29793c == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                c6801uM29796a.m29745a(c6806a, c6802vM29793c.m29751d());
            }
            C6812g.m29797b(c6801uM29796a);
        } catch (Throwable th) {
            C7754a.m33776b(th, C6820o.class);
        }
    }
}
