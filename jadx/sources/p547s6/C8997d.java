package p547s6;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p013B0.AbstractC0113i;
import p013B0.C0117m;
import p013B0.C0119o;
import p013B0.InterfaceC0116l;
import p013B0.InterfaceC0118n;

/* JADX INFO: renamed from: s6.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8997d {

    /* JADX INFO: renamed from: a */
    public static final C8997d f33761a = new C8997d();

    /* JADX INFO: renamed from: b */
    private static final AtomicBoolean f33762b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    private static final AtomicBoolean f33763c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d */
    private static final Object f33764d = new Object();

    /* JADX INFO: renamed from: e */
    private static a f33765e = new a("not-started", null, null, null, null, null, 62, null);

    /* JADX INFO: renamed from: f */
    private static final List f33766f = new ArrayList();

    /* JADX INFO: renamed from: s6.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements InterfaceC0116l {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ long f33773a;

        b(long j10) {
            this.f33773a = j10;
        }

        @Override // p013B0.InterfaceC0116l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(C0119o error) {
            Intrinsics.checkNotNullParameter(error, "error");
            C8997d c8997d = C8997d.f33761a;
            c8997d.m38563m(new a(Constants.IPC_BUNDLE_KEY_SEND_ERROR, Long.valueOf(C8997d.m38560j(this.f33773a)), null, null, null, c8997d.m38557g(error), 28, null));
            Log.w("WebViewStartUp", "WebView start-up failed", error);
        }

        @Override // p013B0.InterfaceC0116l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onResult(InterfaceC0118n result) {
            Intrinsics.checkNotNullParameter(result, "result");
            C8997d c8997d = C8997d.f33761a;
            Long lValueOf = Long.valueOf(C8997d.m38560j(this.f33773a));
            Long totalTimeInUiThreadMillis = result.getTotalTimeInUiThreadMillis();
            Long maxTimePerTaskInUiThreadMillis = result.getMaxTimePerTaskInUiThreadMillis();
            List listMo497a = result.mo497a();
            c8997d.m38563m(new a("ok", lValueOf, totalTimeInUiThreadMillis, maxTimePerTaskInUiThreadMillis, listMo497a != null ? Integer.valueOf(listMo497a.size()) : null, null, 32, null));
        }
    }

    private C8997d() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public final String m38557g(Throwable th) {
        return th.getClass().getName() + ": " + th.getMessage();
    }

    /* JADX INFO: renamed from: h */
    private final boolean m38558h(a aVar) {
        return Intrinsics.m34617b(aVar.m38569d(), "ok") || Intrinsics.m34617b(aVar.m38569d(), Constants.IPC_BUNDLE_KEY_SEND_ERROR) || Intrinsics.m34617b(aVar.m38569d(), "threw");
    }

    /* JADX INFO: renamed from: i */
    public static final void m38559i(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (f33762b.compareAndSet(false, true)) {
            final long jUptimeMillis = SystemClock.uptimeMillis();
            f33761a.m38563m(new a("pending", null, null, null, null, null, 62, null));
            try {
                AbstractC0113i.m496j(context.getApplicationContext(), new C0117m.a(new Executor() { // from class: s6.b
                    @Override // java.util.concurrent.Executor
                    public final void execute(Runnable runnable) {
                        C8997d.m38561k(jUptimeMillis, runnable);
                    }
                }).m504a(), new b(jUptimeMillis));
            } catch (Throwable th) {
                C8997d c8997d = f33761a;
                c8997d.m38563m(new a("threw", Long.valueOf(m38560j(jUptimeMillis)), null, null, null, c8997d.m38557g(th), 28, null));
                Log.w("WebViewStartUp", "could not request WebView start-up", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final long m38560j(long j10) {
        return SystemClock.uptimeMillis() - j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m38561k(final long j10, final Runnable runnable) {
        new Thread(new Runnable() { // from class: s6.c
            @Override // java.lang.Runnable
            public final void run() {
                C8997d.m38562l(runnable, j10);
            }
        }, "WebViewStartUp").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final void m38562l(Runnable runnable, long j10) {
        try {
            runnable.run();
        } catch (Throwable th) {
            f33761a.m38563m(new a("threw", Long.valueOf(m38560j(j10)), null, null, null, f33761a.m38557g(th), 28, null));
            Log.w("WebViewStartUp", "background WebView start-up task failed", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final void m38563m(a aVar) {
        synchronized (f33764d) {
            C8997d c8997d = f33761a;
            if (c8997d.m38558h(f33765e)) {
                return;
            }
            f33765e = aVar;
            if (c8997d.m38558h(aVar)) {
                List list = f33766f;
                List listT0 = CollectionsKt.m34262T0(list);
                list.clear();
                Iterator it = listT0.iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(aVar);
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m38564f() {
        return f33763c.compareAndSet(false, true);
    }

    /* JADX INFO: renamed from: n */
    public final void m38565n(Function1 callback) {
        a aVar;
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (f33764d) {
            try {
                if (f33761a.m38558h(f33765e)) {
                    aVar = f33765e;
                } else {
                    f33766f.add(callback);
                    aVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            callback.invoke(aVar);
        }
    }

    /* JADX INFO: renamed from: s6.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final String f33767a;

        /* JADX INFO: renamed from: b */
        private final Long f33768b;

        /* JADX INFO: renamed from: c */
        private final Long f33769c;

        /* JADX INFO: renamed from: d */
        private final Long f33770d;

        /* JADX INFO: renamed from: e */
        private final Integer f33771e;

        /* JADX INFO: renamed from: f */
        private final String f33772f;

        public a(String status, Long l10, Long l11, Long l12, Integer num, String str) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.f33767a = status;
            this.f33768b = l10;
            this.f33769c = l11;
            this.f33770d = l12;
            this.f33771e = num;
            this.f33772f = str;
        }

        /* JADX INFO: renamed from: a */
        public final Long m38566a() {
            return this.f33768b;
        }

        /* JADX INFO: renamed from: b */
        public final String m38567b() {
            return this.f33772f;
        }

        /* JADX INFO: renamed from: c */
        public final Long m38568c() {
            return this.f33770d;
        }

        /* JADX INFO: renamed from: d */
        public final String m38569d() {
            return this.f33767a;
        }

        /* JADX INFO: renamed from: e */
        public final Integer m38570e() {
            return this.f33771e;
        }

        /* JADX INFO: renamed from: f */
        public final Long m38571f() {
            return this.f33769c;
        }

        public /* synthetic */ a(String str, Long l10, Long l11, Long l12, Integer num, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? null : l10, (i10 & 4) != 0 ? null : l11, (i10 & 8) != 0 ? null : l12, (i10 & 16) != 0 ? null : num, (i10 & 32) != 0 ? null : str2);
        }
    }
}
