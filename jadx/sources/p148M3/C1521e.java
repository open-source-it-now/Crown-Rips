package p148M3;

import android.util.SparseArray;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.modules.appregistry.AppRegistry;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p353d3.AbstractC6007a;

/* JADX INFO: renamed from: M3.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1521e {

    /* JADX INFO: renamed from: g */
    public static final a f5062g = new a(null);

    /* JADX INFO: renamed from: h */
    private static final WeakHashMap f5063h = new WeakHashMap();

    /* JADX INFO: renamed from: a */
    private final WeakReference f5064a;

    /* JADX INFO: renamed from: b */
    private final Set f5065b;

    /* JADX INFO: renamed from: c */
    private final AtomicInteger f5066c;

    /* JADX INFO: renamed from: d */
    private final Set f5067d;

    /* JADX INFO: renamed from: e */
    private final Map f5068e;

    /* JADX INFO: renamed from: f */
    private final SparseArray f5069f;

    /* JADX INFO: renamed from: M3.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C1521e m5778a(ReactContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
            WeakHashMap weakHashMap = C1521e.f5063h;
            Object c1521e = weakHashMap.get(context);
            if (c1521e == null) {
                c1521e = new C1521e(context, null);
                weakHashMap.put(context, c1521e);
            }
            return (C1521e) c1521e;
        }

        private a() {
        }
    }

    public /* synthetic */ C1521e(ReactContext reactContext, DefaultConstructorMarker defaultConstructorMarker) {
        this(reactContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m5765g(C1521e c1521e, int i10) {
        Iterator it = c1521e.f5065b.iterator();
        while (it.hasNext()) {
            ((InterfaceC1522f) it.next()).mo5779a(i10);
        }
    }

    /* JADX INFO: renamed from: k */
    private final void m5766k(int i10) {
        Runnable runnable = (Runnable) this.f5069f.get(i10);
        if (runnable != null) {
            UiThreadUtil.removeOnUiThread(runnable);
            this.f5069f.remove(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m5767m(C1521e c1521e, C1517a c1517a, int i10) {
        c1521e.m5770q(c1517a, i10);
    }

    /* JADX INFO: renamed from: n */
    private final void m5768n(final int i10, long j10) {
        Runnable runnable = new Runnable() { // from class: M3.d
            @Override // java.lang.Runnable
            public final void run() {
                C1521e.m5769o(this.f5060a, i10);
            }
        };
        this.f5069f.append(i10, runnable);
        UiThreadUtil.runOnUiThread(runnable, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final void m5769o(C1521e c1521e, int i10) {
        c1521e.m5772f(i10);
    }

    /* JADX INFO: renamed from: q */
    private final synchronized void m5770q(C1517a c1517a, int i10) {
        try {
            UiThreadUtil.assertOnUiThread();
            ReactContext reactContext = (ReactContext) AbstractC6007a.m25538d(this.f5064a.get(), "Tried to start a task on a react context that has already been destroyed");
            if (reactContext.getLifecycleState() == LifecycleState.RESUMED && !c1517a.m5760e()) {
                throw new IllegalStateException(("Tried to start task " + c1517a.m5758c() + " while in foreground, but this is not allowed.").toString());
            }
            this.f5067d.add(Integer.valueOf(i10));
            this.f5068e.put(Integer.valueOf(i10), new C1517a(c1517a));
            if (reactContext.hasActiveReactInstance()) {
                ((AppRegistry) reactContext.getJSModule(AppRegistry.class)).startHeadlessTask(i10, c1517a.m5758c(), c1517a.m5756a());
            } else {
                ReactSoftExceptionLogger.logSoftException("HeadlessJsTaskContext", new RuntimeException("Cannot start headless task, CatalystInstance not available"));
            }
            if (c1517a.m5759d() > 0) {
                m5768n(i10, c1517a.m5759d());
            }
            Iterator it = this.f5065b.iterator();
            while (it.hasNext()) {
                ((InterfaceC1522f) it.next()).mo5780b(i10);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m5771e(InterfaceC1522f listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f5065b.add(listener);
        Iterator it = this.f5067d.iterator();
        while (it.hasNext()) {
            listener.mo5780b(((Number) it.next()).intValue());
        }
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m5772f(final int i10) {
        boolean zRemove = this.f5067d.remove(Integer.valueOf(i10));
        this.f5068e.remove(Integer.valueOf(i10));
        m5766k(i10);
        if (zRemove) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: M3.c
                @Override // java.lang.Runnable
                public final void run() {
                    C1521e.m5765g(this.f5058a, i10);
                }
            });
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m5773h() {
        return !this.f5067d.isEmpty();
    }

    /* JADX INFO: renamed from: i */
    public final synchronized boolean m5774i(int i10) {
        return this.f5067d.contains(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: j */
    public final void m5775j(InterfaceC1522f listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f5065b.remove(listener);
    }

    /* JADX INFO: renamed from: l */
    public final synchronized boolean m5776l(final int i10) {
        C1517a c1517a = (C1517a) this.f5068e.get(Integer.valueOf(i10));
        if (c1517a == null) {
            throw new IllegalStateException(("Tried to retrieve non-existent task config with id " + i10 + ".").toString());
        }
        InterfaceC1523g interfaceC1523gM5757b = c1517a.m5757b();
        if (interfaceC1523gM5757b != null && interfaceC1523gM5757b.mo5781a()) {
            m5766k(i10);
            final C1517a c1517a2 = new C1517a(c1517a.m5758c(), c1517a.m5756a(), c1517a.m5759d(), c1517a.m5760e(), interfaceC1523gM5757b.mo5783c());
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: M3.b
                @Override // java.lang.Runnable
                public final void run() {
                    C1521e.m5767m(this.f5055a, c1517a2, i10);
                }
            }, interfaceC1523gM5757b.mo5782b());
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final synchronized int m5777p(C1517a taskConfig) {
        int iIncrementAndGet;
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        iIncrementAndGet = this.f5066c.incrementAndGet();
        m5770q(taskConfig, iIncrementAndGet);
        return iIncrementAndGet;
    }

    private C1521e(ReactContext reactContext) {
        this.f5064a = new WeakReference(reactContext);
        this.f5065b = new CopyOnWriteArraySet();
        this.f5066c = new AtomicInteger(0);
        this.f5067d = new CopyOnWriteArraySet();
        this.f5068e = new ConcurrentHashMap();
        this.f5069f = new SparseArray();
    }
}
