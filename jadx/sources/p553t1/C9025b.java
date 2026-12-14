package p553t1;

import com.facebook.C4322M;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import p366e3.C6105A;
import p366e3.C6124U;
import p366e3.C6153w;
import p430j3.C7754a;

/* JADX INFO: renamed from: t1.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9025b {

    /* JADX INFO: renamed from: b */
    private static boolean f33850b;

    /* JADX INFO: renamed from: a */
    public static final C9025b f33849a = new C9025b();

    /* JADX INFO: renamed from: c */
    private static Set f33851c = new HashSet();

    private C9025b() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m38674a() {
        if (C7754a.m33777c(C9025b.class)) {
            return;
        }
        try {
            f33849a.m38676c();
            Set set = f33851c;
            if (set != null && !set.isEmpty()) {
                f33850b = true;
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C9025b.class);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m38675b(String eventName) {
        if (C7754a.m33777c(C9025b.class)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            if (f33850b) {
                return f33851c.contains(eventName);
            }
            return false;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9025b.class);
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m38676c() {
        HashSet hashSetM26106m;
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            C6153w c6153wM25914v = C6105A.m25914v(C4322M.m19015n(), false);
            if (c6153wM25914v == null || (hashSetM26106m = C6124U.m26106m(c6153wM25914v.m26339c())) == null) {
                return;
            }
            f33851c = hashSetM26106m;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }
}
