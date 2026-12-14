package p506p2;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import p462l8.AbstractC8202g;
import p462l8.C8206k;

/* JADX INFO: renamed from: p2.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8581e {

    /* JADX INFO: renamed from: a */
    public static final C8581e f32378a;

    /* JADX INFO: renamed from: b */
    private static final AtomicInteger f32379b;

    /* JADX INFO: renamed from: c */
    private static final AtomicInteger f32380c;

    /* JADX INFO: renamed from: d */
    private static final AtomicInteger f32381d;

    /* JADX INFO: renamed from: e */
    private static final ConcurrentHashMap f32382e;

    /* JADX INFO: renamed from: f */
    private static final Lazy f32383f;

    /* JADX INFO: renamed from: g */
    private static final Runnable f32384g;

    /* JADX INFO: renamed from: h */
    private static final Runnable f32385h;

    /* JADX INFO: renamed from: p2.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f32386a;

        static {
            int[] iArr = new int[C8588l.a.values().length];
            try {
                iArr[C8588l.a.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C8588l.a.NEAREST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C8588l.a.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f32386a = iArr;
        }
    }

    static {
        C8581e c8581e = new C8581e();
        f32378a = c8581e;
        f32379b = new AtomicInteger(0);
        f32380c = new AtomicInteger(0);
        f32381d = new AtomicInteger(0);
        f32382e = new ConcurrentHashMap();
        f32383f = AbstractC8202g.m35228a(new Function0() { // from class: p2.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8581e.m37095g();
            }
        });
        Runnable runnable = new Runnable() { // from class: p2.c
            @Override // java.lang.Runnable
            public final void run() {
                C8581e.m37092d();
            }
        };
        f32384g = runnable;
        Runnable runnable2 = new Runnable() { // from class: p2.d
            @Override // java.lang.Runnable
            public final void run() {
                C8581e.m37093e();
            }
        };
        f32385h = runnable2;
        c8581e.m37094f().post(runnable);
        c8581e.m37094f().post(runnable2);
    }

    private C8581e() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m37092d() {
        float andSet = f32379b.getAndSet(0);
        float andSet2 = f32380c.getAndSet(0);
        float andSet3 = f32381d.getAndSet(0);
        float f10 = andSet + andSet2 + andSet3;
        if (f10 > 0.0f) {
            float f11 = andSet / f10;
            float f12 = andSet3 / f10;
            if (andSet2 / f10 > 0.25f || f12 > 0.1f) {
                for (Map.Entry entry : f32382e.entrySet()) {
                    f32378a.m37098k((InterfaceC8585i) entry.getKey(), -((Number) entry.getValue()).intValue());
                }
            } else if (f11 > 0.98f) {
                for (Map.Entry entry2 : f32382e.entrySet()) {
                    f32378a.m37098k((InterfaceC8585i) entry2.getKey(), ((Number) entry2.getValue()).intValue());
                }
            }
            f32382e.clear();
        }
        f32378a.m37097j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m37093e() {
        C8587k.f32407d.m37126a(new Date(System.currentTimeMillis() - 10000));
        f32378a.m37096i();
    }

    /* JADX INFO: renamed from: f */
    private final Handler m37094f() {
        return (Handler) f32383f.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Handler m37095g() {
        HandlerThread handlerThread = new HandlerThread("FrescoAnimationWorker");
        handlerThread.start();
        return new Handler(handlerThread.getLooper());
    }

    /* JADX INFO: renamed from: i */
    private final boolean m37096i() {
        return m37094f().postDelayed(f32385h, 10000L);
    }

    /* JADX INFO: renamed from: j */
    private final boolean m37097j() {
        return m37094f().postDelayed(f32384g, 2000L);
    }

    /* JADX INFO: renamed from: k */
    private final void m37098k(InterfaceC8585i interfaceC8585i, int i10) {
        int iK = AbstractC8056f.m34716k(interfaceC8585i.mo35858b() + i10, (int) AbstractC8056f.m34707b(interfaceC8585i.mo35857a() * 0.5f, 1.0f), interfaceC8585i.mo35857a());
        if (iK != interfaceC8585i.mo35858b()) {
            interfaceC8585i.mo35859c(iK);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m37099h(InterfaceC8585i animation, C8588l frameResult) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Intrinsics.checkNotNullParameter(frameResult, "frameResult");
        ConcurrentHashMap concurrentHashMap = f32382e;
        if (!concurrentHashMap.contains(animation)) {
            concurrentHashMap.put(animation, Integer.valueOf((int) (animation.mo35857a() * 0.2f)));
        }
        int i10 = a.f32386a[frameResult.m37129b().ordinal()];
        if (i10 == 1) {
            f32379b.incrementAndGet();
        } else if (i10 == 2) {
            f32380c.incrementAndGet();
        } else {
            if (i10 != 3) {
                throw new C8206k();
            }
            f32381d.incrementAndGet();
        }
    }
}
