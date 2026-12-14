package com.facebook.react.modules.core;

import android.util.SparseArray;
import android.view.Choreographer;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.modules.core.JavaTimerManager;
import java.util.Comparator;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p016B3.InterfaceC0145f;
import p148M3.C1521e;
import p148M3.InterfaceC1522f;
import p208R3.InterfaceC2149c;
import p555t3.C9043i;
import p636z8.AbstractC9503a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class JavaTimerManager implements LifecycleEventListener, InterfaceC1522f {

    /* JADX INFO: renamed from: w */
    private static final C4706a f18838w = new C4706a(null);

    /* JADX INFO: renamed from: a */
    private final ReactApplicationContext f18839a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2149c f18840b;

    /* JADX INFO: renamed from: c */
    private final C4713b f18841c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0145f f18842d;

    /* JADX INFO: renamed from: e */
    private final Object f18843e;

    /* JADX INFO: renamed from: f */
    private final Object f18844f;

    /* JADX INFO: renamed from: i */
    private final SparseArray f18845i;

    /* JADX INFO: renamed from: n */
    private final AtomicBoolean f18846n;

    /* JADX INFO: renamed from: o */
    private final AtomicBoolean f18847o;

    /* JADX INFO: renamed from: p */
    private final ChoreographerFrameCallbackC4710e f18848p;

    /* JADX INFO: renamed from: q */
    private final ChoreographerFrameCallbackC4708c f18849q;

    /* JADX INFO: renamed from: r */
    private RunnableC4707b f18850r;

    /* JADX INFO: renamed from: s */
    private boolean f18851s;

    /* JADX INFO: renamed from: t */
    private boolean f18852t;

    /* JADX INFO: renamed from: u */
    private boolean f18853u;

    /* JADX INFO: renamed from: v */
    private final PriorityQueue f18854v;

    /* JADX INFO: renamed from: com.facebook.react.modules.core.JavaTimerManager$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class C4706a {
        public /* synthetic */ C4706a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final boolean m20615b(C4709d c4709d, long j10) {
            return !c4709d.m20618b() && ((long) c4709d.m20617a()) < j10;
        }

        private C4706a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.modules.core.JavaTimerManager$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class RunnableC4707b implements Runnable {

        /* JADX INFO: renamed from: a */
        private final long f18855a;

        /* JADX INFO: renamed from: b */
        private volatile boolean f18856b;

        public RunnableC4707b(long j10) {
            this.f18855a = j10;
        }

        /* JADX INFO: renamed from: a */
        public final void m20616a() {
            this.f18856b = true;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            if (this.f18856b) {
                return;
            }
            long jM38762c = C9043i.m38762c() - (this.f18855a / ((long) 1000000));
            long jM38760a = C9043i.m38760a() - jM38762c;
            if (16.666666f - jM38762c < 1.0f) {
                return;
            }
            Object obj = JavaTimerManager.this.f18844f;
            JavaTimerManager javaTimerManager = JavaTimerManager.this;
            synchronized (obj) {
                z10 = javaTimerManager.f18853u;
                Unit unit = Unit.f30640a;
            }
            if (z10) {
                JavaTimerManager.this.f18840b.callIdleCallbacks(jM38760a);
            }
            JavaTimerManager.this.f18850r = null;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.modules.core.JavaTimerManager$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class ChoreographerFrameCallbackC4708c implements Choreographer.FrameCallback {
        public ChoreographerFrameCallbackC4708c() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            if (!JavaTimerManager.this.f18846n.get() || JavaTimerManager.this.f18847o.get()) {
                RunnableC4707b runnableC4707b = JavaTimerManager.this.f18850r;
                if (runnableC4707b != null) {
                    runnableC4707b.m20616a();
                }
                RunnableC4707b runnableC4707b2 = JavaTimerManager.this.new RunnableC4707b(j10);
                JavaTimerManager.this.f18850r = runnableC4707b2;
                JavaTimerManager.this.f18839a.runOnJSQueueThread(runnableC4707b2);
                JavaTimerManager.this.f18841c.m20634k(C4713b.a.IDLE_EVENT, this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.facebook.react.modules.core.JavaTimerManager$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C4709d {

        /* JADX INFO: renamed from: a */
        private final int f18859a;

        /* JADX INFO: renamed from: b */
        private long f18860b;

        /* JADX INFO: renamed from: c */
        private final int f18861c;

        /* JADX INFO: renamed from: d */
        private final boolean f18862d;

        public C4709d(int i10, long j10, int i11, boolean z10) {
            this.f18859a = i10;
            this.f18860b = j10;
            this.f18861c = i11;
            this.f18862d = z10;
        }

        /* JADX INFO: renamed from: a */
        public final int m20617a() {
            return this.f18861c;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m20618b() {
            return this.f18862d;
        }

        /* JADX INFO: renamed from: c */
        public final long m20619c() {
            return this.f18860b;
        }

        /* JADX INFO: renamed from: d */
        public final int m20620d() {
            return this.f18859a;
        }

        /* JADX INFO: renamed from: e */
        public final void m20621e(long j10) {
            this.f18860b = j10;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.modules.core.JavaTimerManager$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class ChoreographerFrameCallbackC4710e implements Choreographer.FrameCallback {

        /* JADX INFO: renamed from: a */
        private WritableArray f18863a;

        public ChoreographerFrameCallbackC4710e() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            C4709d c4709d;
            if (!JavaTimerManager.this.f18846n.get() || JavaTimerManager.this.f18847o.get()) {
                long j11 = j10 / ((long) 1000000);
                Object obj = JavaTimerManager.this.f18843e;
                JavaTimerManager javaTimerManager = JavaTimerManager.this;
                synchronized (obj) {
                    while (!javaTimerManager.f18854v.isEmpty()) {
                        try {
                            Object objPeek = javaTimerManager.f18854v.peek();
                            Intrinsics.m34619d(objPeek);
                            if (((C4709d) objPeek).m20619c() >= j11 || (c4709d = (C4709d) javaTimerManager.f18854v.poll()) == null) {
                                break;
                                break;
                            }
                            if (this.f18863a == null) {
                                this.f18863a = Arguments.createArray();
                            }
                            WritableArray writableArray = this.f18863a;
                            if (writableArray != null) {
                                writableArray.pushInt(c4709d.m20620d());
                            }
                            if (c4709d.m20618b()) {
                                c4709d.m20621e(((long) c4709d.m20617a()) + j11);
                                javaTimerManager.f18854v.add(c4709d);
                            } else {
                                javaTimerManager.f18845i.remove(c4709d.m20620d());
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    Unit unit = Unit.f30640a;
                }
                WritableArray writableArray2 = this.f18863a;
                if (writableArray2 != null) {
                    JavaTimerManager.this.f18840b.callTimers(writableArray2);
                    this.f18863a = null;
                }
                JavaTimerManager.this.f18841c.m20634k(C4713b.a.TIMERS_EVENTS, this);
            }
        }
    }

    public JavaTimerManager(ReactApplicationContext reactApplicationContext, InterfaceC2149c javaScriptTimerExecutor, C4713b reactChoreographer, InterfaceC0145f devSupportManager) {
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactApplicationContext");
        Intrinsics.checkNotNullParameter(javaScriptTimerExecutor, "javaScriptTimerExecutor");
        Intrinsics.checkNotNullParameter(reactChoreographer, "reactChoreographer");
        Intrinsics.checkNotNullParameter(devSupportManager, "devSupportManager");
        this.f18839a = reactApplicationContext;
        this.f18840b = javaScriptTimerExecutor;
        this.f18841c = reactChoreographer;
        this.f18842d = devSupportManager;
        this.f18843e = new Object();
        this.f18844f = new Object();
        this.f18845i = new SparseArray();
        this.f18846n = new AtomicBoolean(true);
        this.f18847o = new AtomicBoolean(false);
        this.f18848p = new ChoreographerFrameCallbackC4710e();
        this.f18849q = new ChoreographerFrameCallbackC4708c();
        final Function2 function2 = new Function2() { // from class: com.facebook.react.modules.core.a
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(JavaTimerManager.m20588B((JavaTimerManager.C4709d) obj, (JavaTimerManager.C4709d) obj2));
            }
        };
        this.f18854v = new PriorityQueue(11, new Comparator() { // from class: R3.d
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return JavaTimerManager.m20589C(function2, obj, obj2);
            }
        });
        reactApplicationContext.addLifecycleEventListener(this);
        C1521e.f5062g.m5778a(reactApplicationContext).m5771e(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final void m20587A(JavaTimerManager javaTimerManager, boolean z10) {
        synchronized (javaTimerManager.f18844f) {
            try {
                if (z10) {
                    javaTimerManager.m20610z();
                } else {
                    javaTimerManager.m20605r();
                }
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static final int m20588B(C4709d c4709d, C4709d c4709d2) {
        return AbstractC9503a.m40369a(c4709d.m20619c() - c4709d2.m20619c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static final int m20589C(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: renamed from: r */
    private final void m20605r() {
        if (this.f18852t) {
            this.f18841c.m20635n(C4713b.a.IDLE_EVENT, this.f18849q);
            this.f18852t = false;
        }
    }

    /* JADX INFO: renamed from: s */
    private final void m20606s() {
        C1521e c1521eM5778a = C1521e.f5062g.m5778a(this.f18839a);
        if (this.f18851s && this.f18846n.get() && !c1521eM5778a.m5773h()) {
            this.f18841c.m20635n(C4713b.a.TIMERS_EVENTS, this.f18848p);
            this.f18851s = false;
        }
    }

    /* JADX INFO: renamed from: v */
    private final void m20607v() {
        if (!this.f18846n.get() || this.f18847o.get()) {
            return;
        }
        m20606s();
    }

    /* JADX INFO: renamed from: w */
    private final void m20608w() {
        synchronized (this.f18844f) {
            try {
                if (this.f18853u) {
                    m20610z();
                }
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: y */
    private final void m20609y() {
        if (this.f18851s) {
            return;
        }
        this.f18841c.m20634k(C4713b.a.TIMERS_EVENTS, this.f18848p);
        this.f18851s = true;
    }

    /* JADX INFO: renamed from: z */
    private final void m20610z() {
        if (this.f18852t) {
            return;
        }
        this.f18841c.m20634k(C4713b.a.IDLE_EVENT, this.f18849q);
        this.f18852t = true;
    }

    @Override // p148M3.InterfaceC1522f
    /* JADX INFO: renamed from: a */
    public void mo5779a(int i10) {
        if (C1521e.f5062g.m5778a(this.f18839a).m5773h()) {
            return;
        }
        this.f18847o.set(false);
        m20606s();
        m20607v();
    }

    @Override // p148M3.InterfaceC1522f
    /* JADX INFO: renamed from: b */
    public void mo5780b(int i10) {
        if (this.f18847o.getAndSet(true)) {
            return;
        }
        m20609y();
        m20608w();
    }

    public void createTimer(int i10, long j10, boolean z10) {
        C4709d c4709d = new C4709d(i10, (C9043i.m38761b() / ((long) 1000000)) + j10, (int) j10, z10);
        synchronized (this.f18843e) {
            this.f18854v.add(c4709d);
            this.f18845i.put(i10, c4709d);
            Unit unit = Unit.f30640a;
        }
    }

    public void deleteTimer(int i10) {
        synchronized (this.f18843e) {
            C4709d c4709d = (C4709d) this.f18845i.get(i10);
            if (c4709d == null) {
                return;
            }
            this.f18845i.remove(i10);
            this.f18854v.remove(c4709d);
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        m20606s();
        m20607v();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        this.f18846n.set(true);
        m20606s();
        m20607v();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        this.f18846n.set(false);
        m20609y();
        m20608w();
    }

    public void setSendIdleEvents(final boolean z10) {
        synchronized (this.f18844f) {
            this.f18853u = z10;
            Unit unit = Unit.f30640a;
        }
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: R3.e
            @Override // java.lang.Runnable
            public final void run() {
                JavaTimerManager.m20587A(this.f7315a, z10);
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public void m20611t(int i10, int i11, double d10, boolean z10) {
        long jM38760a = C9043i.m38760a();
        long j10 = (long) d10;
        if (this.f18842d.mo599n() && Math.abs(j10 - jM38760a) > 60000) {
            this.f18840b.emitTimeDriftWarning("Debugger and device times have drifted by more than 60s. Please correct this by running adb shell \"date `date +%m%d%H%M%Y.%S`\" on your debugger machine.");
        }
        long jMax = Math.max(0L, (j10 - jM38760a) + ((long) i11));
        if (i11 != 0 || z10) {
            createTimer(i10, jMax, z10);
            return;
        }
        WritableArray writableArrayCreateArray = Arguments.createArray();
        writableArrayCreateArray.pushInt(i10);
        this.f18840b.callTimers(writableArrayCreateArray);
    }

    /* JADX INFO: renamed from: u */
    public final boolean m20612u(long j10) {
        synchronized (this.f18843e) {
            C4709d c4709d = (C4709d) this.f18854v.peek();
            if (c4709d == null) {
                return false;
            }
            if (f18838w.m20615b(c4709d, j10)) {
                return true;
            }
            Iterator it = this.f18854v.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C4709d c4709d2 = (C4709d) it.next();
                C4706a c4706a = f18838w;
                Intrinsics.m34619d(c4709d2);
                if (c4706a.m20615b(c4709d2, j10)) {
                    return true;
                }
            }
            Unit unit = Unit.f30640a;
            return false;
        }
    }

    /* JADX INFO: renamed from: x */
    public void m20613x() {
        C1521e.f5062g.m5778a(this.f18839a).m5775j(this);
        this.f18839a.removeLifecycleEventListener(this);
        m20606s();
        m20605r();
    }
}
