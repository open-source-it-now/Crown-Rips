package p067F6;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.AbstractC8136b;
import p178O9.EnumC1888b;

/* JADX INFO: renamed from: F6.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0621d {

    /* JADX INFO: renamed from: a */
    private final List f2130a;

    /* JADX INFO: renamed from: b */
    private final int f2131b;

    /* JADX INFO: renamed from: F6.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC0622e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ long f2132a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C0621d f2133b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Function1 f2134c;

        a(long j10, C0621d c0621d, Function1 function1) {
            this.f2132a = j10;
            this.f2133b = c0621d;
            this.f2134c = function1;
        }

        @Override // p067F6.InterfaceC0622e
        /* JADX INFO: renamed from: a */
        public long mo2553a() {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f2132a;
            C0621d.m2546f(this.f2133b, EnumC0620c.Timer, (String) this.f2134c.invoke(Long.valueOf(jCurrentTimeMillis)), null, 4, null);
            return AbstractC8136b.m35070k(jCurrentTimeMillis, EnumC1888b.MILLISECONDS);
        }
    }

    public C0621d(List logHandlers) {
        Intrinsics.checkNotNullParameter(logHandlers, "logHandlers");
        this.f2130a = logHandlers;
        this.f2131b = 4;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m2544c(C0621d c0621d, String str, Throwable th, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th = null;
        }
        c0621d.m2549b(str, th);
    }

    /* JADX INFO: renamed from: e */
    private final void m2545e(EnumC0620c enumC0620c, String str, Throwable th) {
        if (EnumC0620c.f2117b.m2543a(enumC0620c) >= this.f2131b) {
            Iterator it = this.f2130a.iterator();
            while (it.hasNext()) {
                ((AbstractC0618a) it.next()).mo2538a(enumC0620c, str, th);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    static /* synthetic */ void m2546f(C0621d c0621d, EnumC0620c enumC0620c, String str, Throwable th, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            th = null;
        }
        c0621d.m2545e(enumC0620c, str, th);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m2547i(C0621d c0621d, String str, Throwable th, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th = null;
        }
        c0621d.m2552h(str, th);
    }

    /* JADX INFO: renamed from: a */
    public final void m2548a(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        m2546f(this, EnumC0620c.Debug, message, null, 4, null);
    }

    /* JADX INFO: renamed from: b */
    public final void m2549b(String message, Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        m2545e(EnumC0620c.Error, message, th);
    }

    /* JADX INFO: renamed from: d */
    public final void m2550d(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        m2546f(this, EnumC0620c.Info, message, null, 4, null);
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC0622e m2551g(Function1 logFormatter) {
        Intrinsics.checkNotNullParameter(logFormatter, "logFormatter");
        return new a(System.currentTimeMillis(), this, logFormatter);
    }

    /* JADX INFO: renamed from: h */
    public final void m2552h(String message, Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        m2545e(EnumC0620c.Warn, message, th);
    }
}
