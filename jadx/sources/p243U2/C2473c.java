package p243U2;

import com.facebook.react.devsupport.CxxInspectorPackagerConnection;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U2.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2473c {

    /* JADX INFO: renamed from: a */
    public static final C2473c f8701a;

    /* JADX INFO: renamed from: b */
    public static final int f8702b;

    /* JADX INFO: renamed from: c */
    private static int f8703c;

    /* JADX INFO: renamed from: d */
    private static volatile C2472b f8704d;

    static {
        C2473c c2473c = new C2473c();
        f8701a = c2473c;
        f8702b = c2473c.m9548b();
        f8703c = 384;
    }

    private C2473c() {
    }

    /* JADX INFO: renamed from: a */
    public static final C2472b m9547a() {
        if (f8704d == null) {
            synchronized (C2473c.class) {
                try {
                    if (f8704d == null) {
                        f8704d = new C2472b(f8703c, f8702b);
                    }
                    Unit unit = Unit.f30640a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C2472b c2472b = f8704d;
        Intrinsics.m34619d(c2472b);
        return c2472b;
    }

    /* JADX INFO: renamed from: b */
    private final int m9548b() {
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        return ((long) iMin) > CxxInspectorPackagerConnection.MAX_QUEUE_SIZE ? (iMin / 4) * 3 : iMin / 2;
    }
}
