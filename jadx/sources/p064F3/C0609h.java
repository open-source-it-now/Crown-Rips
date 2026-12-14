package p064F3;

import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.facebook.react.uimanager.C4831X;
import com.facebook.react.uimanager.ComponentCallbacks2C4861n0;
import com.facebook.react.uimanager.RootViewManager;
import com.facebook.yoga.EnumC5097n;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;
import p331b4.C3985a;

/* JADX INFO: renamed from: F3.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0609h {

    /* JADX INFO: renamed from: i */
    public static final a f2057i = new a(null);

    /* JADX INFO: renamed from: j */
    private static final String f2058j;

    /* JADX INFO: renamed from: a */
    private final ComponentCallbacks2C4861n0 f2059a;

    /* JADX INFO: renamed from: b */
    private final b f2060b;

    /* JADX INFO: renamed from: c */
    private final ConcurrentHashMap f2061c;

    /* JADX INFO: renamed from: d */
    private final CopyOnWriteArrayList f2062d;

    /* JADX INFO: renamed from: e */
    private C0614m f2063e;

    /* JADX INFO: renamed from: f */
    private C0614m f2064f;

    /* JADX INFO: renamed from: g */
    private final C3985a f2065g;

    /* JADX INFO: renamed from: h */
    private final RootViewManager f2066h;

    /* JADX INFO: renamed from: F3.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: F3.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo2446a(Queue queue);
    }

    static {
        String simpleName = C0609h.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        f2058j = simpleName;
    }

    public C0609h(ComponentCallbacks2C4861n0 viewManagerRegistry, b mountItemExecutor) {
        Intrinsics.checkNotNullParameter(viewManagerRegistry, "viewManagerRegistry");
        Intrinsics.checkNotNullParameter(mountItemExecutor, "mountItemExecutor");
        this.f2059a = viewManagerRegistry;
        this.f2060b = mountItemExecutor;
        this.f2061c = new ConcurrentHashMap();
        this.f2062d = new CopyOnWriteArrayList();
        this.f2065g = new C3985a();
        this.f2066h = new RootViewManager();
    }

    /* JADX INFO: renamed from: i */
    private final C0614m m2426i(int i10, int i11) {
        return i10 == -1 ? m2433g(i11) : m2431e(i10);
    }

    /* JADX INFO: renamed from: a */
    public final void m2427a(int i10, View rootView, C4831X themedReactContext) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(themedReactContext, "themedReactContext");
        m2432f(i10, "attachView").m2490k(rootView, themedReactContext);
    }

    /* JADX INFO: renamed from: b */
    public final void m2428b() {
        this.f2065g.m18197b();
    }

    /* JADX INFO: renamed from: c */
    public final void m2429c(int i10, int i11, String eventName, boolean z10, WritableMap writableMap, int i12, long j10) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C0614m c0614mM2426i = m2426i(i10, i11);
        if (c0614mM2426i == null) {
            AbstractC1026a.m3953d(f2058j, "Cannot queue event without valid surface mounting manager for tag: %d, surfaceId: %d", Integer.valueOf(i11), Integer.valueOf(i10));
        } else {
            c0614mM2426i.m2493o(i11, eventName, z10, writableMap, i12, j10);
        }
    }

    /* JADX INFO: renamed from: d */
    public final EventEmitterWrapper m2430d(int i10, int i11) {
        C0614m c0614mM2426i = m2426i(i10, i11);
        if (c0614mM2426i != null) {
            return c0614mM2426i.m2496t(i11);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final C0614m m2431e(int i10) {
        C0614m c0614m = this.f2064f;
        if (c0614m != null && c0614m.m2497v() == i10) {
            return this.f2064f;
        }
        C0614m c0614m2 = this.f2063e;
        if (c0614m2 != null && c0614m2.m2497v() == i10) {
            return this.f2063e;
        }
        C0614m c0614m3 = (C0614m) this.f2061c.get(Integer.valueOf(i10));
        this.f2064f = c0614m3;
        return c0614m3;
    }

    /* JADX INFO: renamed from: f */
    public final C0614m m2432f(int i10, String context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C0614m c0614mM2431e = m2431e(i10);
        if (c0614mM2431e != null) {
            return c0614mM2431e;
        }
        throw new RetryableMountingLayerException("Unable to find SurfaceMountingManager for surfaceId: [" + i10 + "]. Context: " + context);
    }

    /* JADX INFO: renamed from: g */
    public final C0614m m2433g(int i10) {
        C0614m c0614m = this.f2063e;
        if (c0614m != null && c0614m.m2499x(i10)) {
            return this.f2063e;
        }
        Iterator it = this.f2061c.entrySet().iterator();
        while (it.hasNext()) {
            C0614m c0614m2 = (C0614m) ((Map.Entry) it.next()).getValue();
            if (c0614m2 != this.f2063e && c0614m2.m2499x(i10)) {
                if (this.f2063e == null) {
                    this.f2063e = c0614m2;
                }
                return c0614m2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final C0614m m2434h(int i10) {
        C0614m c0614mM2433g = m2433g(i10);
        if (c0614mM2433g != null) {
            return c0614mM2433g;
        }
        throw new RetryableMountingLayerException("Unable to find SurfaceMountingManager for tag: [" + i10 + "]");
    }

    /* JADX INFO: renamed from: j */
    public final boolean m2435j(int i10) {
        return m2433g(i10) != null;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m2436k(int i10) {
        C0614m c0614mM2431e = m2431e(i10);
        if (c0614mM2431e == null || c0614mM2431e.m2468A()) {
            return false;
        }
        return !c0614mM2431e.m2500z();
    }

    /* JADX INFO: renamed from: l */
    public final long m2437l(ReactContext reactContext, String str, ReadableMap readableMap, ReadableMap readableMap2, ReadableMap readableMap3, float f10, EnumC5097n enumC5097n, float f11, EnumC5097n enumC5097n2, float[] fArr) {
        ComponentCallbacks2C4861n0 componentCallbacks2C4861n0 = this.f2059a;
        if (str != null) {
            return componentCallbacks2C4861n0.m21192g(str).measure(reactContext, readableMap, readableMap2, readableMap3, f10, enumC5097n, f11, enumC5097n2, fArr);
        }
        throw new IllegalStateException("Required value was null.");
    }

    /* JADX INFO: renamed from: m */
    public final void m2438m(int i10, int i11, int i12, ReadableArray commandArgs) {
        Intrinsics.checkNotNullParameter(commandArgs, "commandArgs");
        UiThreadUtil.assertOnUiThread();
        m2432f(i10, "receiveCommand:int").m2472F(i11, i12, commandArgs);
    }

    /* JADX INFO: renamed from: n */
    public final void m2439n(int i10, int i11, String str, ReadableArray commandArgs) {
        Intrinsics.checkNotNullParameter(commandArgs, "commandArgs");
        UiThreadUtil.assertOnUiThread();
        C0614m c0614mM2432f = m2432f(i10, "receiveCommand:string");
        if (str == null) {
            throw new IllegalStateException("Required value was null.");
        }
        c0614mM2432f.m2473G(i11, str, commandArgs);
    }

    /* JADX INFO: renamed from: o */
    public final void m2440o(int i10, int i11, int i12) {
        UiThreadUtil.assertOnUiThread();
        if (i10 == -1) {
            m2434h(i11).m2476O(i11, i12);
        } else {
            m2432f(i10, "sendAccessibilityEvent").m2476O(i11, i12);
        }
    }

    /* JADX INFO: renamed from: p */
    public final C0614m m2441p(int i10, C4831X c4831x, View view) {
        C3985a c3985a = this.f2065g;
        ComponentCallbacks2C4861n0 componentCallbacks2C4861n0 = this.f2059a;
        RootViewManager rootViewManager = this.f2066h;
        b bVar = this.f2060b;
        if (c4831x == null) {
            throw new IllegalStateException("Required value was null.");
        }
        C0614m c0614m = new C0614m(i10, c3985a, componentCallbacks2C4861n0, rootViewManager, bVar, c4831x);
        this.f2061c.putIfAbsent(Integer.valueOf(i10), c0614m);
        if (this.f2061c.get(Integer.valueOf(i10)) != c0614m) {
            ReactSoftExceptionLogger.logSoftException(f2058j, new IllegalStateException("Called startSurface more than once for the SurfaceId [" + i10 + "]"));
        }
        this.f2063e = (C0614m) this.f2061c.get(Integer.valueOf(i10));
        if (view != null) {
            c0614m.m2490k(view, c4831x);
        }
        return c0614m;
    }

    /* JADX INFO: renamed from: q */
    public final void m2442q(int i10) {
        C0614m c0614m = (C0614m) this.f2061c.get(Integer.valueOf(i10));
        if (c0614m == null) {
            ReactSoftExceptionLogger.logSoftException(f2058j, new IllegalStateException("Cannot call stopSurface on non-existent surface: [" + i10 + "]"));
            return;
        }
        while (this.f2062d.size() >= 15) {
            Integer num = (Integer) this.f2062d.get(0);
            if (num == null) {
                throw new IllegalStateException("Required value was null.");
            }
            this.f2061c.remove(num);
            this.f2062d.remove(num);
            AbstractC1026a.m3952c(f2058j, "Removing stale SurfaceMountingManager: [%d]", num);
        }
        this.f2062d.add(Integer.valueOf(i10));
        c0614m.m2478Q();
        if (this.f2063e == c0614m) {
            this.f2063e = null;
        }
        if (this.f2064f == c0614m) {
            this.f2064f = null;
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m2443r(int i10, ReadableMap readableMap) {
        UiThreadUtil.assertOnUiThread();
        if (readableMap == null) {
            return;
        }
        m2434h(i10).m2479S(i10, readableMap);
    }

    /* JADX INFO: renamed from: s */
    public final boolean m2444s(int i10) {
        if (this.f2062d.contains(Integer.valueOf(i10))) {
            return true;
        }
        C0614m c0614mM2431e = m2431e(i10);
        return c0614mM2431e != null && c0614mM2431e.m2468A();
    }

    /* JADX INFO: renamed from: t */
    public final void m2445t(int i10, ReadableMap readableMap) {
        UiThreadUtil.assertOnUiThread();
        if (readableMap == null) {
            return;
        }
        m2434h(i10).m2486a0(i10, readableMap);
    }
}
