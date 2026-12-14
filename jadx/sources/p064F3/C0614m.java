package p064F3;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.collection.C3498l;
import androidx.collection.C3504r;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.bridge.SoftAssertions;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.common.mapbuffer.InterfaceC4545a;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import com.facebook.react.uimanager.C4815N;
import com.facebook.react.uimanager.C4831X;
import com.facebook.react.uimanager.C4866q;
import com.facebook.react.uimanager.ComponentCallbacks2C4861n0;
import com.facebook.react.uimanager.InterfaceC4809H;
import com.facebook.react.uimanager.InterfaceC4811J;
import com.facebook.react.uimanager.InterfaceC4821T;
import com.facebook.react.uimanager.InterfaceC4830W;
import com.facebook.react.uimanager.InterfaceC4862o;
import com.facebook.react.uimanager.RootViewManager;
import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.internal.C8007C;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;
import p124K3.C1212b;
import p331b4.C3985a;
import p593w4.C9295a;
import p605x3.C9327a;

/* JADX INFO: renamed from: F3.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0614m {

    /* JADX INFO: renamed from: r */
    private static final a f2078r = new a(null);

    /* JADX INFO: renamed from: s */
    private static final String f2079s;

    /* JADX INFO: renamed from: t */
    private static final boolean f2080t;

    /* JADX INFO: renamed from: a */
    private final int f2081a;

    /* JADX INFO: renamed from: b */
    private volatile boolean f2082b;

    /* JADX INFO: renamed from: c */
    private volatile boolean f2083c;

    /* JADX INFO: renamed from: d */
    private C4831X f2084d;

    /* JADX INFO: renamed from: e */
    private final ConcurrentHashMap f2085e;

    /* JADX INFO: renamed from: f */
    private final C3498l f2086f;

    /* JADX INFO: renamed from: g */
    private final ReentrantReadWriteLock f2087g;

    /* JADX INFO: renamed from: h */
    private final Queue f2088h;

    /* JADX INFO: renamed from: i */
    private C3985a f2089i;

    /* JADX INFO: renamed from: j */
    private final ComponentCallbacks2C4861n0 f2090j;

    /* JADX INFO: renamed from: k */
    private ViewManager f2091k;

    /* JADX INFO: renamed from: l */
    private C0609h.b f2092l;

    /* JADX INFO: renamed from: m */
    private final Set f2093m;

    /* JADX INFO: renamed from: n */
    private final Set f2094n;

    /* JADX INFO: renamed from: o */
    private final Set f2095o;

    /* JADX INFO: renamed from: p */
    private C3504r f2096p;

    /* JADX INFO: renamed from: q */
    private final C3504r f2097q;

    /* JADX INFO: renamed from: F3.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public final void m2506f(ReadableMap readableMap, Map map) {
            if (readableMap.hasKey("transform") && readableMap.getType("transform") == ReadableType.Null) {
                map.remove("transform");
            }
            if (readableMap.hasKey("opacity") && readableMap.getType("opacity") == ReadableType.Null) {
                map.remove("opacity");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public final Map m2507g(ReadableMap readableMap) {
            ReadableArray array;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (readableMap.hasKey("transform") && readableMap.getType("transform") == ReadableType.Array && (array = readableMap.getArray("transform")) != null) {
                ArrayList arrayList = new ArrayList(array.size());
                int size = array.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ReadableMap map = array.getMap(i10);
                    if (map != null) {
                        arrayList.add(map.toHashMap());
                    }
                }
                linkedHashMap.put("transform", arrayList);
            }
            if (readableMap.hasKey("opacity") && readableMap.getType("opacity") == ReadableType.Number) {
                linkedHashMap.put("opacity", Double.valueOf(readableMap.getDouble("opacity")));
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public final InterfaceC4862o m2508h(c cVar) {
            NativeModule nativeModuleM2518g = cVar.m2518g();
            if (nativeModuleM2518g != null) {
                Intrinsics.m34620e(nativeModuleM2518g, "null cannot be cast to non-null type com.facebook.react.uimanager.IViewGroupManager<android.view.View>");
                return (InterfaceC4862o) nativeModuleM2518g;
            }
            throw new IllegalStateException(("Unable to find ViewManager for view: " + cVar).toString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public final void m2509i(ViewGroup viewGroup, boolean z10) {
            int id = viewGroup.getId();
            AbstractC1026a.m3959j(C0614m.f2079s, "  <ViewGroup tag=" + id + " class=" + viewGroup.getClass() + ">");
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                AbstractC1026a.m3959j(C0614m.f2079s, "     <View idx=" + i10 + " tag=" + viewGroup.getChildAt(i10).getId() + " class=" + viewGroup.getChildAt(i10).getClass() + ">");
            }
            AbstractC1026a.m3959j(C0614m.f2079s, "  </ViewGroup tag=" + id + ">");
            if (z10) {
                AbstractC1026a.m3959j(C0614m.f2079s, "Displaying Ancestors:");
                for (ViewParent parent = viewGroup.getParent(); parent != null; parent = parent.getParent()) {
                    ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    int id2 = viewGroup2 != null ? viewGroup2.getId() : -1;
                    AbstractC1026a.m3959j(C0614m.f2079s, "<ViewParent tag=" + id2 + " class=" + parent.getClass() + ">");
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public final void m2510j(Map map, WritableMap writableMap) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (writableMap.hasKey(str)) {
                    if (Intrinsics.m34617b(str, "transform")) {
                        ReadableType type = writableMap.getType(str);
                        if (type == ReadableType.Array || type == ReadableType.Null) {
                            boolean z10 = value instanceof List;
                        }
                        WritableNativeArray writableNativeArray = new WritableNativeArray();
                        Intrinsics.m34620e(value, "null cannot be cast to non-null type kotlin.collections.List<*>");
                        for (Object obj : (List) value) {
                            if (obj instanceof Map) {
                                WritableNativeMap writableNativeMap = new WritableNativeMap();
                                for (Map.Entry entry2 : ((Map) obj).entrySet()) {
                                    String str2 = (String) entry2.getKey();
                                    Object value2 = entry2.getValue();
                                    if (value2 instanceof String) {
                                        writableNativeMap.putString(str2, (String) value2);
                                    } else if (value2 instanceof Number) {
                                        writableNativeMap.putDouble(str2, ((Number) value2).doubleValue());
                                    }
                                }
                                writableNativeArray.pushMap(writableNativeMap);
                            }
                        }
                        writableMap.putArray(str, writableNativeArray);
                    } else if (Intrinsics.m34617b(str, "opacity")) {
                        ReadableType type2 = writableMap.getType(str);
                        if (type2 == ReadableType.Number || type2 == ReadableType.Null) {
                            boolean z11 = value instanceof Number;
                        }
                        Intrinsics.m34620e(value, "null cannot be cast to non-null type kotlin.Number");
                        writableMap.putDouble(str, ((Number) value).doubleValue());
                    }
                }
            }
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F3.m$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b {

        /* JADX INFO: renamed from: a */
        private final String f2098a;

        /* JADX INFO: renamed from: b */
        private final WritableMap f2099b;

        /* JADX INFO: renamed from: c */
        private final int f2100c;

        /* JADX INFO: renamed from: d */
        private final boolean f2101d;

        /* JADX INFO: renamed from: e */
        private final long f2102e;

        public b(String eventName, WritableMap writableMap, int i10, boolean z10, long j10) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            this.f2098a = eventName;
            this.f2099b = writableMap;
            this.f2100c = i10;
            this.f2101d = z10;
            this.f2102e = j10;
        }

        /* JADX INFO: renamed from: a */
        public final void m2511a(EventEmitterWrapper eventEmitter) {
            Intrinsics.checkNotNullParameter(eventEmitter, "eventEmitter");
            if (this.f2101d) {
                eventEmitter.dispatchUnique(this.f2098a, this.f2099b, this.f2102e);
            } else {
                eventEmitter.dispatch(this.f2098a, this.f2099b, this.f2100c, this.f2102e);
            }
        }
    }

    /* JADX INFO: renamed from: F3.m$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d extends GuardedRunnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ View f2112b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(View view, C4831X c4831x) {
            super(c4831x);
            this.f2112b = view;
        }

        @Override // com.facebook.react.bridge.GuardedRunnable
        public void runGuarded() {
            if (C0614m.this.m2468A()) {
                return;
            }
            if (this.f2112b.getId() == C0614m.this.m2497v()) {
                ReactSoftExceptionLogger.logSoftException(C0614m.f2079s, new C4866q("Race condition in addRootView detected. Trying to set an id of [" + C0614m.this.m2497v() + "] on the RootView, but that id has already been set. "));
            } else if (this.f2112b.getId() != -1) {
                AbstractC1026a.m3959j(C0614m.f2079s, "Trying to add RootTag to RootView that already has a tag: existing tag: [" + this.f2112b.getId() + "] new tag: [" + C0614m.this.m2497v() + "]");
                ReactSoftExceptionLogger.logSoftException(C0614m.f2079s, new C4866q("Trying to add a root view with an explicit id already set. React Native uses the id field to track react tags and will overwrite this field. If that is fine, explicitly overwrite the id field to View.NO_ID before calling addRootView."));
            }
            this.f2112b.setId(C0614m.this.m2497v());
            KeyEvent.Callback callback = this.f2112b;
            if (callback instanceof InterfaceC4811J) {
                ((InterfaceC4811J) callback).setRootViewTag(C0614m.this.m2497v());
            }
            C0614m.this.m2465q();
            C0614m.this.f2083c = true;
        }
    }

    static {
        String simpleName = C0614m.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        f2079s = simpleName;
        C9327a c9327a = C9327a.f34961a;
        f2080t = false;
    }

    public C0614m(int i10, C3985a jsResponderHandler, ComponentCallbacks2C4861n0 viewManagerRegistry, RootViewManager rootViewManager, C0609h.b mountItemExecutor, C4831X reactContext) {
        Intrinsics.checkNotNullParameter(jsResponderHandler, "jsResponderHandler");
        Intrinsics.checkNotNullParameter(viewManagerRegistry, "viewManagerRegistry");
        Intrinsics.checkNotNullParameter(rootViewManager, "rootViewManager");
        Intrinsics.checkNotNullParameter(mountItemExecutor, "mountItemExecutor");
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.f2081a = i10;
        this.f2084d = reactContext;
        this.f2087g = new ReentrantReadWriteLock();
        if (C1212b.m4537L()) {
            this.f2085e = null;
            this.f2086f = new C3498l(0, 1, null);
        } else {
            this.f2085e = new ConcurrentHashMap();
            this.f2086f = null;
        }
        this.f2088h = new ArrayDeque();
        this.f2089i = jsResponderHandler;
        this.f2090j = viewManagerRegistry;
        this.f2091k = rootViewManager;
        this.f2092l = mountItemExecutor;
        this.f2093m = new HashSet();
        this.f2094n = new HashSet();
        this.f2095o = new HashSet();
        this.f2097q = new C3504r(0, 1, null);
    }

    /* JADX INFO: renamed from: C */
    private final void m2447C(c cVar) {
        InterfaceC4830W interfaceC4830WM2516e = cVar.m2516e();
        if (interfaceC4830WM2516e != null) {
            interfaceC4830WM2516e.destroyState();
        }
        cVar.m2523l(null);
        EventEmitterWrapper eventEmitterWrapperM2513b = cVar.m2513b();
        if (eventEmitterWrapperM2513b != null) {
            eventEmitterWrapperM2513b.destroy();
        }
        cVar.m2521j(null);
        ViewManager viewManagerM2518g = cVar.m2518g();
        if (cVar.m2519h() || viewManagerM2518g == null) {
            return;
        }
        View viewM2517f = cVar.m2517f();
        if (viewM2517f == null) {
            throw new IllegalStateException("Required value was null.");
        }
        viewManagerM2518g.onDropViewInstance(viewM2517f);
    }

    /* JADX INFO: renamed from: H */
    private final boolean m2448H(int i10) {
        if (this.f2086f == null) {
            ConcurrentHashMap concurrentHashMap = this.f2085e;
            Intrinsics.m34619d(concurrentHashMap);
            return concurrentHashMap.containsKey(Integer.valueOf(i10));
        }
        ReentrantReadWriteLock.ReadLock lock = this.f2087g.readLock();
        lock.lock();
        try {
            return this.f2086f.m14141a(i10);
        } finally {
            lock.unlock();
        }
    }

    /* JADX INFO: renamed from: I */
    private final c m2449I(int i10) {
        if (this.f2086f == null) {
            ConcurrentHashMap concurrentHashMap = this.f2085e;
            Intrinsics.m34619d(concurrentHashMap);
            return (c) concurrentHashMap.get(Integer.valueOf(i10));
        }
        ReentrantReadWriteLock.ReadLock lock = this.f2087g.readLock();
        lock.lock();
        try {
            return (c) this.f2086f.m14142b(i10);
        } finally {
            lock.unlock();
        }
    }

    /* JADX INFO: renamed from: J */
    private final void m2450J(int i10, c cVar) {
        if (this.f2086f == null) {
            Integer numValueOf = Integer.valueOf(i10);
            ConcurrentHashMap concurrentHashMap = this.f2085e;
            Intrinsics.m34619d(concurrentHashMap);
            concurrentHashMap.put(numValueOf, cVar);
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = this.f2087g;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i11 = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i12 = 0; i12 < readHoldCount; i12++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.f2086f.m14175q(i10, cVar);
            Unit unit = Unit.f30640a;
            while (i11 < readHoldCount) {
                lock.lock();
                i11++;
            }
        } finally {
            while (i11 < readHoldCount) {
                lock.lock();
                i11++;
            }
            writeLock.unlock();
        }
    }

    /* JADX INFO: renamed from: K */
    private final void m2451K(int i10) {
        if (this.f2086f == null) {
            ConcurrentHashMap concurrentHashMap = this.f2085e;
            Intrinsics.m34619d(concurrentHashMap);
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = this.f2087g;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i11 = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i12 = 0; i12 < readHoldCount; i12++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            while (i11 < readHoldCount) {
                lock.lock();
                i11++;
            }
        } finally {
            while (i11 < readHoldCount) {
                lock.lock();
                i11++;
            }
            writeLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static final void m2452M(int i10, int i11, C8007C c8007c, View view) {
        AbstractC1026a.m3959j(f2079s, "removeViewAt: [" + i10 + "] -> [" + i11 + "] idx: " + c8007c.f30723a + " AFTER");
        f2078r.m2509i((ViewGroup) view, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ab A[Catch: all -> 0x009a, LOOP:1: B:20:0x005a->B:36:0x00ab, LOOP_END, TryCatch #1 {all -> 0x009a, blocks: (B:28:0x0089, B:32:0x009e, B:40:0x00b8, B:36:0x00ab), top: B:63:0x0089 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b8 A[EDGE_INSN: B:67:0x00b8->B:40:0x00b8 BREAK  A[LOOP:1: B:20:0x005a->B:36:0x00ab], SYNTHETIC] */
    /* JADX INFO: renamed from: R */
    public static final void m2453R(C0614m c0614m) throws Throwable {
        ReentrantReadWriteLock.ReadLock readLock;
        ComponentCallbacks2C4861n0 componentCallbacks2C4861n0;
        if (C1212b.m4564w() && (componentCallbacks2C4861n0 = c0614m.f2090j) != null) {
            componentCallbacks2C4861n0.m21195m(c0614m.f2081a);
        }
        if (c0614m.f2086f != null) {
            ReentrantReadWriteLock reentrantReadWriteLock = c0614m.f2087g;
            ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
            int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
            for (int i10 = 0; i10 < readHoldCount; i10++) {
                lock.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                C3504r c3504r = new C3504r(0, 1, null);
                c0614m.f2096p = c3504r;
                ArrayList arrayList = new ArrayList(c0614m.f2086f.m14144d());
                C3498l c3498l = c0614m.f2086f;
                int[] iArr = c3498l.f13013b;
                Object[] objArr = c3498l.f13014c;
                long[] jArr = c3498l.f13012a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i11 = 0;
                    while (true) {
                        long j10 = jArr[i11];
                        readLock = lock;
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i12 = 8;
                            int i13 = 8 - ((~(i11 - length)) >>> 31);
                            int i14 = 0;
                            while (i14 < i13) {
                                if ((j10 & 255) < 128) {
                                    int i15 = (i11 << 3) + i14;
                                    try {
                                        int i16 = iArr[i15];
                                        c cVar = (c) objArr[i15];
                                        AbstractC0615n.m2527b(c3504r, i16, c0614m);
                                        arrayList.add(cVar);
                                    } catch (Throwable th) {
                                        th = th;
                                        for (int i17 = 0; i17 < readHoldCount; i17++) {
                                            readLock.lock();
                                        }
                                        writeLock.unlock();
                                        throw th;
                                    }
                                }
                                j10 >>= i12;
                                i14++;
                                i12 = i12;
                            }
                            if (i13 != i12) {
                                break;
                            }
                            if (i11 != length) {
                                break;
                            }
                            i11++;
                            lock = readLock;
                        } else if (i11 != length) {
                            break;
                            break;
                        } else {
                            i11++;
                            lock = readLock;
                        }
                    }
                } else {
                    readLock = lock;
                }
                c0614m.f2086f.m14172g();
                Unit unit = Unit.f30640a;
                for (int i18 = 0; i18 < readHoldCount; i18++) {
                    readLock.lock();
                }
                writeLock.unlock();
                Iterator it = arrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    c0614m.m2447C((c) next);
                }
            } catch (Throwable th2) {
                th = th2;
                readLock = lock;
            }
        } else {
            C3504r c3504r2 = new C3504r(0, 1, null);
            c0614m.f2096p = c3504r2;
            ConcurrentHashMap concurrentHashMap = c0614m.f2085e;
            Intrinsics.m34619d(concurrentHashMap);
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                c cVar2 = (c) entry.getValue();
                AbstractC0615n.m2527b(c3504r2, iIntValue, c0614m);
                c0614m.m2447C(cVar2);
            }
            ConcurrentHashMap concurrentHashMap2 = c0614m.f2085e;
            Intrinsics.m34619d(concurrentHashMap2);
            concurrentHashMap2.clear();
        }
        c0614m.f2089i = null;
        c0614m.f2091k = null;
        c0614m.f2092l = null;
        c0614m.f2084d = null;
        c0614m.f2088h.clear();
        c0614m.f2097q.m14202b();
        AbstractC1026a.m3959j(f2079s, "Surface [" + c0614m.f2081a + "] was stopped on SurfaceMountingManager.");
    }

    /* JADX INFO: renamed from: Z */
    private final void m2454Z(int i10, ReadableMap readableMap, boolean z10) {
        if (this.f2082b) {
            return;
        }
        c cVarM2466u = m2466u(i10);
        if (cVarM2466u == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException("Unable to find viewState for tag " + i10 + " for updateProps"));
            return;
        }
        if (C1212b.m4529D() && !z10 && this.f2097q.m14204d(i10)) {
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.merge(readableMap);
            Object objM14205e = this.f2097q.m14205e(i10);
            if (objM14205e == null) {
                throw new IllegalStateException("Required value was null.");
            }
            f2078r.m2510j((Map) objM14205e, writableNativeMap);
            cVarM2466u.m2520i(new C4815N(writableNativeMap));
        } else {
            cVarM2466u.m2520i(new C4815N(readableMap));
        }
        View viewM2517f = cVarM2466u.m2517f();
        if (viewM2517f == null) {
            return;
        }
        ViewManager viewManagerM2518g = cVarM2466u.m2518g();
        if (viewManagerM2518g == null) {
            throw new IllegalStateException("Required value was null.");
        }
        viewManagerM2518g.updateProperties(viewM2517f, cVarM2466u.m2512a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m2462i(int i10, int i11, int i12, ViewGroup viewGroup) {
        AbstractC1026a.m3959j(f2079s, "addViewAt: [" + i10 + "] -> [" + i11 + "] idx: " + i12 + " AFTER");
        f2078r.m2509i(viewGroup, false);
    }

    /* JADX INFO: renamed from: m */
    private final void m2463m(String str, int i10, ReadableMap readableMap, InterfaceC4830W interfaceC4830W, EventEmitterWrapper eventEmitterWrapper, boolean z10) {
        C9295a.m39818b(0L, "SurfaceMountingManager::createViewUnsafe(" + str + ")");
        try {
            C4815N c4815n = new C4815N(readableMap);
            c cVar = new c(i10, null, null, false, 14, null);
            cVar.m2520i(c4815n);
            cVar.m2523l(interfaceC4830W);
            cVar.m2521j(eventEmitterWrapper);
            m2450J(i10, cVar);
            if (z10) {
                ComponentCallbacks2C4861n0 componentCallbacks2C4861n0 = this.f2090j;
                ViewManager viewManagerM21192g = componentCallbacks2C4861n0 != null ? componentCallbacks2C4861n0.m21192g(str) : null;
                Intrinsics.m34620e(viewManagerM21192g, "null cannot be cast to non-null type com.facebook.react.uimanager.ViewManager<android.view.View, *>");
                C4831X c4831x = this.f2084d;
                if (c4831x == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                cVar.m2524m(viewManagerM21192g.createView(i10, c4831x, c4815n, interfaceC4830W, this.f2089i));
                cVar.m2525n(viewManagerM21192g);
            }
            C9295a.m39822f(0L);
        } catch (Throwable th) {
            C9295a.m39822f(0L);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final void m2464p(c cVar, b bVar) {
        EventEmitterWrapper eventEmitterWrapperM2513b = cVar.m2513b();
        if (eventEmitterWrapperM2513b != null) {
            bVar.m2511a(eventEmitterWrapperM2513b);
            return;
        }
        Queue queueM2514c = cVar.m2514c();
        if (queueM2514c == null) {
            queueM2514c = new LinkedList();
            cVar.m2522k(queueM2514c);
        }
        queueM2514c.add(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public final void m2465q() {
        C0609h.b bVar = this.f2092l;
        if (bVar == null) {
            throw new IllegalStateException("Required value was null.");
        }
        bVar.mo2446a(this.f2088h);
    }

    /* JADX INFO: renamed from: u */
    private final c m2466u(int i10) {
        return m2449I(i10);
    }

    /* JADX INFO: renamed from: y */
    private final c m2467y(int i10) {
        c cVarM2449I = m2449I(i10);
        if (cVarM2449I != null) {
            return cVarM2449I;
        }
        throw new RetryableMountingLayerException("Unable to find viewState for tag " + i10 + ". Surface stopped: " + this.f2082b);
    }

    /* JADX INFO: renamed from: A */
    public final boolean m2468A() {
        return this.f2082b;
    }

    /* JADX INFO: renamed from: B */
    public final void m2469B(int i10) {
        this.f2094n.add(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: D */
    public final void m2470D(String componentName, int i10, ReadableMap props, InterfaceC4830W interfaceC4830W, boolean z10) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(props, "props");
        UiThreadUtil.assertOnUiThread();
        if (!this.f2082b && m2466u(i10) == null) {
            m2463m(componentName, i10, props, interfaceC4830W, null, z10);
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m2471E() throws Throwable {
        ReentrantReadWriteLock.ReadLock readLock;
        long[] jArr;
        Object[] objArr;
        AbstractC1026a.m3959j(f2079s, "Views created for surface " + this.f2081a + ":");
        if (this.f2086f == null) {
            ConcurrentHashMap concurrentHashMap = this.f2085e;
            Intrinsics.m34619d(concurrentHashMap);
            Collection<c> collectionValues = concurrentHashMap.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            for (c cVar : collectionValues) {
                ViewManager viewManagerM2518g = cVar.m2518g();
                String name = viewManagerM2518g != null ? viewManagerM2518g.getName() : null;
                View viewM2517f = cVar.m2517f();
                View view = viewM2517f != null ? (View) viewM2517f.getParent() : null;
                Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
                AbstractC1026a.m3959j(f2079s, "<" + name + " id=" + cVar.m2515d() + " parentTag=" + numValueOf + " isRoot=" + cVar.m2519h() + " />");
            }
            return;
        }
        ReentrantReadWriteLock.ReadLock lock = this.f2087g.readLock();
        lock.lock();
        try {
            C3498l c3498l = this.f2086f;
            Object[] objArr2 = c3498l.f13014c;
            long[] jArr2 = c3498l.f13012a;
            int length = jArr2.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr2[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8;
                        int i12 = 8 - ((~(i10 - length)) >>> 31);
                        int i13 = 0;
                        while (i13 < i12) {
                            if ((j10 & 255) < 128) {
                                c cVar2 = (c) objArr2[(i10 << 3) + i13];
                                ViewManager viewManagerM2518g2 = cVar2.m2518g();
                                String name2 = viewManagerM2518g2 != null ? viewManagerM2518g2.getName() : null;
                                View viewM2517f2 = cVar2.m2517f();
                                View view2 = viewM2517f2 != null ? (View) viewM2517f2.getParent() : null;
                                Integer numValueOf2 = view2 != null ? Integer.valueOf(view2.getId()) : null;
                                String str = f2079s;
                                readLock = lock;
                                try {
                                    AbstractC1026a.m3959j(str, "<" + name2 + " id=" + cVar2.m2515d() + " parentTag=" + numValueOf2 + " isRoot=" + cVar2.m2519h() + " />");
                                } catch (Throwable th) {
                                    th = th;
                                    readLock.unlock();
                                    throw th;
                                }
                            } else {
                                readLock = lock;
                                i11 = i11;
                            }
                            j10 >>= i11;
                            i13++;
                            objArr2 = objArr2;
                            i11 = i11;
                            jArr2 = jArr2;
                            lock = readLock;
                        }
                        jArr = jArr2;
                        readLock = lock;
                        objArr = objArr2;
                        if (i12 != i11) {
                            break;
                        }
                    } else {
                        jArr = jArr2;
                        readLock = lock;
                        objArr = objArr2;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                    objArr2 = objArr;
                    jArr2 = jArr;
                    lock = readLock;
                }
            } else {
                readLock = lock;
            }
            Unit unit = Unit.f30640a;
            readLock.unlock();
        } catch (Throwable th2) {
            th = th2;
            readLock = lock;
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m2472F(int i10, int i11, ReadableArray readableArray) {
        if (this.f2082b) {
            return;
        }
        c cVarM2466u = m2466u(i10);
        if (cVarM2466u == null) {
            throw new RetryableMountingLayerException("Unable to find viewState for tag " + i10 + " for commandId " + i11);
        }
        ViewManager viewManagerM2518g = cVarM2466u.m2518g();
        if (viewManagerM2518g == null) {
            throw new RetryableMountingLayerException("Unable to find viewManager for tag " + i10);
        }
        View viewM2517f = cVarM2466u.m2517f();
        if (viewM2517f != null) {
            viewManagerM2518g.receiveCommand(viewM2517f, i11, readableArray);
            return;
        }
        throw new RetryableMountingLayerException("Unable to find viewState view for tag " + i10);
    }

    /* JADX INFO: renamed from: G */
    public final void m2473G(int i10, String commandId, ReadableArray readableArray) {
        Intrinsics.checkNotNullParameter(commandId, "commandId");
        if (this.f2082b) {
            return;
        }
        c cVarM2466u = m2466u(i10);
        if (cVarM2466u == null) {
            throw new RetryableMountingLayerException("Unable to find viewState for tag " + i10 + " for commandId " + commandId);
        }
        ViewManager viewManagerM2518g = cVarM2466u.m2518g();
        if (viewManagerM2518g == null) {
            throw new RetryableMountingLayerException("Unable to find viewState manager for tag " + i10);
        }
        View viewM2517f = cVarM2466u.m2517f();
        if (viewM2517f != null) {
            viewManagerM2518g.receiveCommand(viewM2517f, commandId, readableArray);
            return;
        }
        throw new RetryableMountingLayerException("Unable to find viewState view for tag " + i10);
    }

    /* JADX INFO: renamed from: L */
    public final void m2474L(final int i10, final int i11, int i12) {
        if (this.f2082b) {
            return;
        }
        if (this.f2093m.contains(Integer.valueOf(i10))) {
            ReactSoftExceptionLogger.logSoftException(f2079s, new C4866q("removeViewAt tried to remove a React View that was actually reused. This indicates a bug in the Differ (specifically instruction ordering). [" + i10 + "]"));
            return;
        }
        UiThreadUtil.assertOnUiThread();
        c cVarM2466u = m2466u(i11);
        if (cVarM2466u == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new IllegalStateException("Unable to find viewState for tag: [" + i11 + "] for removeViewAt"));
            return;
        }
        final View viewM2517f = cVarM2466u.m2517f();
        if (!(viewM2517f instanceof ViewGroup)) {
            String str = "Unable to remove a view from a view that is not a ViewGroup. ParentTag: " + i11 + " - Tag: " + i10 + " - Index: " + i12;
            AbstractC1026a.m3959j(f2079s, str);
            throw new IllegalStateException(str);
        }
        int i13 = 0;
        if (f2080t) {
            AbstractC1026a.m3959j(f2079s, "removeViewAt: [" + i10 + "] -> [" + i11 + "] idx: " + i12 + " BEFORE");
            f2078r.m2509i((ViewGroup) viewM2517f, false);
        }
        InterfaceC4862o interfaceC4862oM2508h = f2078r.m2508h(cVarM2466u);
        View childAt = interfaceC4862oM2508h.getChildAt(viewM2517f, i12);
        int id = childAt != null ? childAt.getId() : -1;
        final C8007C c8007c = new C8007C();
        c8007c.f30723a = i12;
        if (id != i10) {
            ViewGroup viewGroup = (ViewGroup) viewM2517f;
            int childCount = viewGroup.getChildCount();
            while (true) {
                if (i13 >= childCount) {
                    i13 = -1;
                    break;
                } else if (viewGroup.getChildAt(i13).getId() == i10) {
                    break;
                } else {
                    i13++;
                }
            }
            if (i13 == -1) {
                AbstractC1026a.m3959j(f2079s, "removeViewAt: [" + i10 + "] -> [" + i11 + "] @" + i12 + ": view already removed from parent! Children in parent: " + childCount);
                return;
            }
            f2078r.m2509i(viewGroup, true);
            ReactSoftExceptionLogger.logSoftException(f2079s, new IllegalStateException("Tried to remove view [" + i10 + "] of parent [" + i11 + "] at index " + i12 + ", but got view tag " + id + " - actual index of view: " + i13));
            c8007c.f30723a = i13;
        }
        try {
            interfaceC4862oM2508h.removeViewAt(viewM2517f, c8007c.f30723a);
            if (f2080t) {
                UiThreadUtil.runOnUiThread(new Runnable() { // from class: F3.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0614m.m2452M(i10, i11, c8007c, viewM2517f);
                    }
                });
            }
        } catch (RuntimeException e10) {
            int childCount2 = interfaceC4862oM2508h.getChildCount(viewM2517f);
            ViewGroup viewGroup2 = (ViewGroup) viewM2517f;
            f2078r.m2509i(viewGroup2, true);
            throw new IllegalStateException("Cannot remove child at index " + c8007c.f30723a + " from parent ViewGroup [" + viewGroup2.getId() + "], only " + childCount2 + " children in parent. Warning: childCount may be incorrect!", e10);
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m2475N(MountItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.f2088h.add(item);
    }

    /* JADX INFO: renamed from: O */
    public final void m2476O(int i10, int i11) {
        if (this.f2082b) {
            return;
        }
        View viewM2517f = m2467y(i10).m2517f();
        if (viewM2517f != null) {
            viewM2517f.sendAccessibilityEvent(i11);
            return;
        }
        throw new RetryableMountingLayerException("Unable to find viewState view for tag " + i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: P */
    public final synchronized void m2477P(int i10, int i11, boolean z10) {
        UiThreadUtil.assertOnUiThread();
        if (this.f2082b) {
            return;
        }
        C3985a c3985a = this.f2089i;
        if (c3985a == null) {
            return;
        }
        if (!z10) {
            c3985a.m18198d(i11, null);
            return;
        }
        c cVarM2467y = m2467y(i10);
        View viewM2517f = cVarM2467y.m2517f();
        if (i11 != i10 && (viewM2517f instanceof ViewParent)) {
            c3985a.m18198d(i11, (ViewParent) viewM2517f);
            return;
        }
        if (viewM2517f == 0) {
            SoftAssertions.assertUnreachable("Cannot find view for tag [" + i10 + "].");
            return;
        }
        if (cVarM2467y.m2519h()) {
            SoftAssertions.assertUnreachable("Cannot block native responder on [" + i10 + "] that is a root view");
        }
        c3985a.m18198d(i11, viewM2517f.getParent());
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0091 A[Catch: all -> 0x0078, LOOP:0: B:11:0x0042->B:29:0x0091, LOOP_END, TryCatch #0 {all -> 0x0078, blocks: (B:8:0x0035, B:11:0x0042, B:13:0x0052, B:15:0x005e, B:17:0x0067, B:19:0x0074, B:22:0x007a, B:24:0x0083, B:25:0x0086, B:26:0x0089, B:29:0x0091, B:30:0x0094), top: B:50:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0094 A[EDGE_INSN: B:53:0x0094->B:30:0x0094 BREAK  A[LOOP:0: B:11:0x0042->B:29:0x0091], SYNTHETIC] */
    /* JADX INFO: renamed from: Q */
    public final void m2478Q() {
        AbstractC1026a.m3959j(f2079s, "Stopping surface [" + this.f2081a + "]");
        if (this.f2082b) {
            return;
        }
        this.f2082b = true;
        if (this.f2086f != null) {
            ReentrantReadWriteLock.ReadLock lock = this.f2087g.readLock();
            lock.lock();
            try {
                C3498l c3498l = this.f2086f;
                Object[] objArr = c3498l.f13014c;
                long[] jArr = c3498l.f13012a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j10 = jArr[i10];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i10 != length) {
                                break;
                                break;
                            }
                            i10++;
                        } else {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            for (int i12 = 0; i12 < i11; i12++) {
                                if ((255 & j10) < 128) {
                                    c cVar = (c) objArr[(i10 << 3) + i12];
                                    InterfaceC4830W interfaceC4830WM2516e = cVar.m2516e();
                                    if (interfaceC4830WM2516e != null) {
                                        interfaceC4830WM2516e.destroyState();
                                    }
                                    cVar.m2523l(null);
                                    EventEmitterWrapper eventEmitterWrapperM2513b = cVar.m2513b();
                                    if (eventEmitterWrapperM2513b != null) {
                                        eventEmitterWrapperM2513b.destroy();
                                    }
                                    cVar.m2521j(null);
                                }
                                j10 >>= 8;
                            }
                            if (i11 != 8) {
                                break;
                            } else if (i10 != length) {
                                break;
                            } else {
                                i10++;
                            }
                        }
                    }
                }
                Unit unit = Unit.f30640a;
                lock.unlock();
            } catch (Throwable th) {
                lock.unlock();
                throw th;
            }
        } else {
            ConcurrentHashMap concurrentHashMap = this.f2085e;
            Intrinsics.m34619d(concurrentHashMap);
            Collection<c> collectionValues = concurrentHashMap.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            for (c cVar2 : collectionValues) {
                InterfaceC4830W interfaceC4830WM2516e2 = cVar2.m2516e();
                if (interfaceC4830WM2516e2 != null) {
                    interfaceC4830WM2516e2.destroyState();
                }
                cVar2.m2523l(null);
                EventEmitterWrapper eventEmitterWrapperM2513b2 = cVar2.m2513b();
                if (eventEmitterWrapperM2513b2 != null) {
                    eventEmitterWrapperM2513b2.destroy();
                }
                cVar2.m2521j(null);
            }
        }
        Runnable runnable = new Runnable() { // from class: F3.j
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                C0614m.m2453R(this.f2071a);
            }
        };
        if (UiThreadUtil.isOnUiThread()) {
            runnable.run();
        } else {
            UiThreadUtil.runOnUiThread(runnable);
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m2479S(int i10, ReadableMap props) {
        Intrinsics.checkNotNullParameter(props, "props");
        if (C1212b.m4529D()) {
            a aVar = f2078r;
            Map mapM2507g = aVar.m2507g(props);
            Map linkedHashMap = (Map) this.f2097q.m14205e(i10);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
            }
            aVar.m2506f(props, linkedHashMap);
            linkedHashMap.putAll(mapM2507g);
            if (linkedHashMap.isEmpty()) {
                this.f2097q.m14210l(i10);
            } else {
                AbstractC0615n.m2527b(this.f2097q, i10, linkedHashMap);
            }
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m2480T(int i10) {
        this.f2094n.remove(Integer.valueOf(i10));
        if (this.f2095o.contains(Integer.valueOf(i10))) {
            this.f2095o.remove(Integer.valueOf(i10));
            m2492n(i10);
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m2481U(int i10, EventEmitterWrapper eventEmitter) {
        c cVar;
        Intrinsics.checkNotNullParameter(eventEmitter, "eventEmitter");
        UiThreadUtil.assertOnUiThread();
        if (this.f2082b) {
            return;
        }
        if (this.f2086f != null) {
            ReentrantReadWriteLock reentrantReadWriteLock = this.f2087g;
            ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
            int i11 = 0;
            int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
            for (int i12 = 0; i12 < readHoldCount; i12++) {
                lock.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                C3498l c3498l = this.f2086f;
                Object objM14142b = c3498l.m14142b(i10);
                if (objM14142b == null) {
                    c cVar2 = new c(i10, null, null, false, 14, null);
                    c3498l.m14175q(i10, cVar2);
                    objM14142b = cVar2;
                }
                cVar = (c) objM14142b;
                while (i11 < readHoldCount) {
                    lock.lock();
                    i11++;
                }
                writeLock.unlock();
            } catch (Throwable th) {
                while (i11 < readHoldCount) {
                    lock.lock();
                    i11++;
                }
                writeLock.unlock();
                throw th;
            }
        } else {
            ConcurrentHashMap concurrentHashMap = this.f2085e;
            Intrinsics.m34619d(concurrentHashMap);
            c cVar3 = (c) concurrentHashMap.get(Integer.valueOf(i10));
            if (cVar3 == null) {
                cVar3 = new c(i10, null, null, false, 14, null);
                Integer numValueOf = Integer.valueOf(i10);
                ConcurrentHashMap concurrentHashMap2 = this.f2085e;
                Intrinsics.m34619d(concurrentHashMap2);
                concurrentHashMap2.put(numValueOf, cVar3);
            }
            cVar = cVar3;
        }
        EventEmitterWrapper eventEmitterWrapperM2513b = cVar.m2513b();
        cVar.m2521j(eventEmitter);
        if (!Intrinsics.m34617b(eventEmitterWrapperM2513b, eventEmitter) && eventEmitterWrapperM2513b != null) {
            eventEmitterWrapperM2513b.destroy();
        }
        Queue queueM2514c = cVar.m2514c();
        if (queueM2514c != null) {
            Iterator it = queueM2514c.iterator();
            while (it.hasNext()) {
                ((b) it.next()).m2511a(eventEmitter);
            }
            cVar.m2522k(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009e  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: V */
    public final void m2482V(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        View viewM2517f;
        InterfaceC4862o interfaceC4862o;
        int i18;
        if (this.f2082b) {
            return;
        }
        c cVarM2466u = m2466u(i10);
        if (cVarM2466u == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException("Unable to find viewState for tag " + i10 + " for updateLayout"));
            return;
        }
        if (cVarM2466u.m2519h() || (viewM2517f = cVarM2466u.m2517f()) == null) {
            return;
        }
        int i19 = 1;
        if (i17 == 1) {
            i19 = 0;
        } else if (i17 != 2) {
            i19 = 2;
        }
        viewM2517f.setLayoutDirection(i19);
        viewM2517f.measure(View.MeasureSpec.makeMeasureSpec(i14, 1073741824), View.MeasureSpec.makeMeasureSpec(i15, 1073741824));
        ViewParent parent = viewM2517f.getParent();
        if (parent instanceof InterfaceC4821T) {
            parent.requestLayout();
        }
        c cVarM2466u2 = m2466u(i11);
        if (cVarM2466u2 != null) {
            if (cVarM2466u2.m2518g() != null) {
                NativeModule nativeModuleM2518g = cVarM2466u2.m2518g();
                Intrinsics.m34620e(nativeModuleM2518g, "null cannot be cast to non-null type com.facebook.react.uimanager.IViewGroupManager<*>");
                interfaceC4862o = (InterfaceC4862o) nativeModuleM2518g;
            }
            if (interfaceC4862o != null || !interfaceC4862o.needsCustomLayoutForChildren()) {
                viewM2517f.layout(i12, i13, i14 + i12, i15 + i13);
            }
            i18 = i16 == 0 ? 4 : 0;
            if (viewM2517f.getVisibility() != i18) {
                viewM2517f.setVisibility(i18);
            }
        }
        ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException("Unable to find viewState for tag " + i11 + " for updateLayout"));
        interfaceC4862o = null;
        if (interfaceC4862o != null) {
            viewM2517f.layout(i12, i13, i14 + i12, i15 + i13);
        } else {
            viewM2517f.layout(i12, i13, i14 + i12, i15 + i13);
        }
        if (i16 == 0) {
        }
        if (viewM2517f.getVisibility() != i18) {
            viewM2517f.setVisibility(i18);
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m2483W(int i10, int i11, int i12, int i13, int i14) {
        if (this.f2082b) {
            return;
        }
        c cVarM2466u = m2466u(i10);
        if (cVarM2466u == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException("Unable to find viewState for tag " + i10 + " for updateOverflowInset"));
            return;
        }
        if (cVarM2466u.m2519h()) {
            return;
        }
        KeyEvent.Callback callbackM2517f = cVarM2466u.m2517f();
        if (callbackM2517f != null) {
            if (callbackM2517f instanceof InterfaceC4809H) {
                ((InterfaceC4809H) callbackM2517f).mo20994f(i11, i12, i13, i14);
            }
        } else {
            throw new IllegalStateException(("Unable to find View for tag: " + i10).toString());
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m2484X(int i10, int i11, int i12, int i13, int i14) {
        UiThreadUtil.assertOnUiThread();
        if (this.f2082b) {
            return;
        }
        c cVarM2467y = m2467y(i10);
        if (cVarM2467y.m2519h()) {
            return;
        }
        View viewM2517f = cVarM2467y.m2517f();
        if (viewM2517f == null) {
            throw new IllegalStateException(("Unable to find View for tag: " + i10).toString());
        }
        ViewManager viewManagerM2518g = cVarM2467y.m2518g();
        if (viewManagerM2518g != null) {
            viewManagerM2518g.setPadding(viewM2517f, i11, i12, i13, i14);
            return;
        }
        throw new IllegalStateException(("Unable to find ViewManager for view: " + cVarM2467y).toString());
    }

    /* JADX INFO: renamed from: Y */
    public final void m2485Y(int i10, ReadableMap props) {
        Intrinsics.checkNotNullParameter(props, "props");
        m2454Z(i10, props, false);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m2486a0(int i10, ReadableMap props) {
        Intrinsics.checkNotNullParameter(props, "props");
        m2454Z(i10, props, true);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m2487b0(int i10, InterfaceC4830W interfaceC4830W) {
        UiThreadUtil.assertOnUiThread();
        if (this.f2082b) {
            return;
        }
        c cVarM2467y = m2467y(i10);
        InterfaceC4830W interfaceC4830WM2516e = cVarM2467y.m2516e();
        cVarM2467y.m2523l(interfaceC4830W);
        ViewManager viewManagerM2518g = cVarM2467y.m2518g();
        if (viewManagerM2518g == null) {
            throw new IllegalStateException(("Unable to find ViewManager for tag: " + i10).toString());
        }
        View viewM2517f = cVarM2467y.m2517f();
        if (viewM2517f == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Object objUpdateState = viewManagerM2518g.updateState(viewM2517f, cVarM2467y.m2512a(), interfaceC4830W);
        if (objUpdateState != null) {
            viewManagerM2518g.updateExtraData(viewM2517f, objUpdateState);
        }
        if (interfaceC4830WM2516e != null) {
            interfaceC4830WM2516e.destroyState();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m2488h(final int i10, final int i11, final int i12) {
        UiThreadUtil.assertOnUiThread();
        if (this.f2082b) {
            return;
        }
        c cVarM2466u = m2466u(i10);
        if (cVarM2466u == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException("Unable to find viewState for tag: [" + i10 + "] for addViewAt"));
            return;
        }
        if (!(cVarM2466u.m2517f() instanceof ViewGroup)) {
            String str = "Unable to add a view into a view that is not a ViewGroup. ParentTag: " + i10 + " - Tag: " + i11 + " - Index: " + i12;
            AbstractC1026a.m3959j(f2079s, str);
            throw new IllegalStateException(str);
        }
        View viewM2517f = cVarM2466u.m2517f();
        Intrinsics.m34620e(viewM2517f, "null cannot be cast to non-null type android.view.ViewGroup");
        final ViewGroup viewGroup = (ViewGroup) viewM2517f;
        c cVarM2466u2 = m2466u(i11);
        if (cVarM2466u2 == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException("Unable to find viewState for tag: [" + i11 + "] for addViewAt"));
            return;
        }
        View viewM2517f2 = cVarM2466u2.m2517f();
        if (viewM2517f2 == null) {
            throw new IllegalStateException(("Unable to find view for viewState " + cVarM2466u2 + " and tag " + i11).toString());
        }
        boolean z10 = f2080t;
        if (z10) {
            AbstractC1026a.m3959j(f2079s, "addViewAt: [" + i11 + "] -> [" + i10 + "] idx: " + i12 + " BEFORE");
            f2078r.m2509i(viewGroup, false);
        }
        ViewParent parent = viewM2517f2.getParent();
        if (parent != null) {
            boolean z11 = parent instanceof ViewGroup;
            int id = z11 ? ((ViewGroup) parent).getId() : -1;
            ReactSoftExceptionLogger.logSoftException(f2079s, new IllegalStateException("addViewAt: cannot insert view [" + i11 + "] into parent [" + i10 + "]: View already has a parent: [" + id + "]  Parent: " + parent.getClass().getSimpleName() + " View: " + viewM2517f2.getClass().getSimpleName()));
            if (z11) {
                ((ViewGroup) parent).removeView(viewM2517f2);
            }
            this.f2093m.add(Integer.valueOf(i11));
        }
        try {
            f2078r.m2508h(cVarM2466u).addView(viewGroup, viewM2517f2, i12);
            if (z10) {
                UiThreadUtil.runOnUiThread(new Runnable() { // from class: F3.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0614m.m2462i(i11, i10, i12, viewGroup);
                    }
                });
            }
        } catch (IllegalStateException e10) {
            throw new IllegalStateException("addViewAt: failed to insert view [" + i11 + "] into parent [" + i10 + "] at index " + i12, e10);
        } catch (IndexOutOfBoundsException e11) {
            throw new IllegalStateException("addViewAt: failed to insert view [" + i11 + "] into parent [" + i10 + "] at index " + i12, e11);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m2489j(int i10, Bitmap bitmap) {
        View viewM2517f;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        c cVarM2466u = m2466u(i10);
        if (cVarM2466u == null || (viewM2517f = cVarM2466u.m2517f()) == null) {
            return;
        }
        Resources resources = viewM2517f.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        viewM2517f.setBackground(new BitmapDrawable(resources, bitmap));
    }

    /* JADX INFO: renamed from: k */
    public final void m2490k(View rootView, C4831X themedReactContext) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(themedReactContext, "themedReactContext");
        this.f2084d = themedReactContext;
        if (this.f2082b) {
            ReactSoftExceptionLogger.logSoftException(f2079s, new IllegalStateException("Trying to attach root view to a stopped surface"));
            return;
        }
        int i10 = this.f2081a;
        m2450J(i10, new c(i10, rootView, this.f2091k, true));
        C4831X c4831x = this.f2084d;
        if (c4831x == null) {
            throw new IllegalStateException("Required value was null.");
        }
        d dVar = new d(rootView, c4831x);
        if (UiThreadUtil.isOnUiThread()) {
            dVar.run();
        } else {
            UiThreadUtil.runOnUiThread(dVar);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m2491l(String componentName, int i10, ReadableMap props, InterfaceC4830W interfaceC4830W, EventEmitterWrapper eventEmitterWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(props, "props");
        if (this.f2082b) {
            return;
        }
        c cVarM2466u = m2466u(i10);
        if ((cVarM2466u != null ? cVarM2466u.m2517f() : null) != null) {
            return;
        }
        m2463m(componentName, i10, props, interfaceC4830W, eventEmitterWrapper, z10);
    }

    /* JADX INFO: renamed from: n */
    public final void m2492n(int i10) {
        UiThreadUtil.assertOnUiThread();
        if (this.f2082b) {
            return;
        }
        if (C1212b.m4529D() && this.f2097q.m14204d(i10)) {
            this.f2097q.m14210l(i10);
        }
        c cVarM2466u = m2466u(i10);
        if (cVarM2466u == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException("Unable to find viewState for tag " + i10 + " for deleteView"));
            return;
        }
        if (this.f2094n.contains(Integer.valueOf(i10))) {
            this.f2095o.add(Integer.valueOf(i10));
        } else {
            m2451K(i10);
            m2447C(cVarM2466u);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m2493o(int i10, String eventName, boolean z10, WritableMap writableMap, int i11, long j10) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        final c cVarM2449I = m2449I(i10);
        if (cVarM2449I == null) {
            return;
        }
        final b bVar = new b(eventName, writableMap, i11, z10, j10);
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: F3.l
            @Override // java.lang.Runnable
            public final void run() {
                C0614m.m2464p(cVarM2449I, bVar);
            }
        });
    }

    /* JADX INFO: renamed from: r */
    public final void m2494r(int i10, String componentName, InterfaceC4545a interfaceC4545a) {
        ComponentCallbacks2C4861n0 componentCallbacks2C4861n0;
        ViewManager viewManagerM21192g;
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        if (this.f2082b || (componentCallbacks2C4861n0 = this.f2090j) == null || (viewManagerM21192g = componentCallbacks2C4861n0.m21192g(componentName)) == null) {
            return;
        }
        C4831X c4831x = this.f2084d;
        if (c4831x == null) {
            throw new IllegalStateException("Required value was null.");
        }
        viewManagerM21192g.experimental_prefetchResources(i10, c4831x, interfaceC4545a);
    }

    /* JADX INFO: renamed from: s */
    public final C4831X m2495s() {
        return this.f2084d;
    }

    /* JADX INFO: renamed from: t */
    public final EventEmitterWrapper m2496t(int i10) {
        c cVarM2466u = m2466u(i10);
        if (cVarM2466u != null) {
            return cVarM2466u.m2513b();
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public final int m2497v() {
        return this.f2081a;
    }

    /* JADX INFO: renamed from: w */
    public final View m2498w(int i10) {
        View viewM2517f;
        c cVarM2466u = m2466u(i10);
        if (cVarM2466u != null && (viewM2517f = cVarM2466u.m2517f()) != null) {
            return viewM2517f;
        }
        throw new C4866q("Unable to find view for tag " + i10 + ". Surface " + this.f2081a + " stopped: " + this.f2082b + ", rootViewAttached: " + this.f2083c);
    }

    /* JADX INFO: renamed from: x */
    public final boolean m2499x(int i10) {
        C3504r c3504r = this.f2096p;
        if (c3504r == null || !c3504r.m14204d(i10)) {
            return m2448H(i10);
        }
        return true;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m2500z() {
        return this.f2083c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F3.m$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c {

        /* JADX INFO: renamed from: a */
        private final int f2103a;

        /* JADX INFO: renamed from: b */
        private View f2104b;

        /* JADX INFO: renamed from: c */
        private ViewManager f2105c;

        /* JADX INFO: renamed from: d */
        private final boolean f2106d;

        /* JADX INFO: renamed from: e */
        private C4815N f2107e;

        /* JADX INFO: renamed from: f */
        private InterfaceC4830W f2108f;

        /* JADX INFO: renamed from: g */
        private EventEmitterWrapper f2109g;

        /* JADX INFO: renamed from: h */
        private Queue f2110h;

        public c(int i10, View view, ViewManager viewManager, boolean z10) {
            this.f2103a = i10;
            this.f2104b = view;
            this.f2105c = viewManager;
            this.f2106d = z10;
        }

        /* JADX INFO: renamed from: a */
        public final C4815N m2512a() {
            return this.f2107e;
        }

        /* JADX INFO: renamed from: b */
        public final EventEmitterWrapper m2513b() {
            return this.f2109g;
        }

        /* JADX INFO: renamed from: c */
        public final Queue m2514c() {
            return this.f2110h;
        }

        /* JADX INFO: renamed from: d */
        public final int m2515d() {
            return this.f2103a;
        }

        /* JADX INFO: renamed from: e */
        public final InterfaceC4830W m2516e() {
            return this.f2108f;
        }

        /* JADX INFO: renamed from: f */
        public final View m2517f() {
            return this.f2104b;
        }

        /* JADX INFO: renamed from: g */
        public final ViewManager m2518g() {
            return this.f2105c;
        }

        /* JADX INFO: renamed from: h */
        public final boolean m2519h() {
            return this.f2106d;
        }

        /* JADX INFO: renamed from: i */
        public final void m2520i(C4815N c4815n) {
            this.f2107e = c4815n;
        }

        /* JADX INFO: renamed from: j */
        public final void m2521j(EventEmitterWrapper eventEmitterWrapper) {
            this.f2109g = eventEmitterWrapper;
        }

        /* JADX INFO: renamed from: k */
        public final void m2522k(Queue queue) {
            this.f2110h = queue;
        }

        /* JADX INFO: renamed from: l */
        public final void m2523l(InterfaceC4830W interfaceC4830W) {
            this.f2108f = interfaceC4830W;
        }

        /* JADX INFO: renamed from: m */
        public final void m2524m(View view) {
            this.f2104b = view;
        }

        /* JADX INFO: renamed from: n */
        public final void m2525n(ViewManager viewManager) {
            this.f2105c = viewManager;
        }

        public String toString() {
            ViewManager viewManager = this.f2105c;
            boolean z10 = viewManager == null;
            return "ViewState [" + this.f2103a + "] - isRoot: " + this.f2106d + " - props: " + this.f2107e + " - viewManager: " + viewManager + " - isLayoutOnly: " + z10;
        }

        public /* synthetic */ c(int i10, View view, ViewManager viewManager, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, (i11 & 2) != 0 ? null : view, (i11 & 4) != 0 ? null : viewManager, (i11 & 8) != 0 ? false : z10);
        }
    }
}
