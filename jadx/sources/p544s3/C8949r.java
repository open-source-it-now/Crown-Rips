package p544s3;

import android.util.SparseArray;
import com.facebook.react.animated.EventAnimationDriver;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.C4837b0;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p110J1.AbstractC1026a;
import p381f4.AbstractC6457e;
import p381f4.InterfaceC6458f;

/* JADX INFO: renamed from: s3.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8949r implements InterfaceC6458f {

    /* JADX INFO: renamed from: j */
    private static final a f33548j = new a(null);

    /* JADX INFO: renamed from: a */
    private final ReactApplicationContext f33549a;

    /* JADX INFO: renamed from: f */
    private int f33554f;

    /* JADX INFO: renamed from: h */
    private boolean f33556h;

    /* JADX INFO: renamed from: i */
    private boolean f33557i;

    /* JADX INFO: renamed from: b */
    private final SparseArray f33550b = new SparseArray();

    /* JADX INFO: renamed from: c */
    private final SparseArray f33551c = new SparseArray();

    /* JADX INFO: renamed from: d */
    private final SparseArray f33552d = new SparseArray();

    /* JADX INFO: renamed from: e */
    private final List f33553e = new ArrayList();

    /* JADX INFO: renamed from: g */
    private final List f33555g = new LinkedList();

    /* JADX INFO: renamed from: s3.r$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C8949r(ReactApplicationContext reactApplicationContext) {
        this.f33549a = reactApplicationContext;
    }

    /* JADX INFO: renamed from: B */
    private final void m38240B(AbstractC8933b abstractC8933b) {
        ReactApplicationContext reactApplicationContext;
        WritableArray writableArrayCreateArray = null;
        int i10 = 0;
        while (i10 < this.f33551c.size()) {
            AbstractC8936e abstractC8936e = (AbstractC8936e) this.f33551c.valueAt(i10);
            if (Intrinsics.m34617b(abstractC8933b, abstractC8936e.f33486b)) {
                C8957z c8957z = abstractC8936e.f33486b;
                if (c8957z == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (abstractC8936e.f33487c != null) {
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
                    readableMapBuilder.put("finished", false);
                    readableMapBuilder.put("value", c8957z.f33603f);
                    readableMapBuilder.put("offset", c8957z.f33604g);
                    Callback callback = abstractC8936e.f33487c;
                    if (callback != null) {
                        callback.invoke(writableMapCreateMap);
                    }
                } else if (this.f33549a != null) {
                    WritableMap writableMapCreateMap2 = Arguments.createMap();
                    ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(writableMapCreateMap2);
                    readableMapBuilder2.put("animationId", abstractC8936e.f33488d);
                    readableMapBuilder2.put("finished", false);
                    readableMapBuilder2.put("value", c8957z.f33603f);
                    readableMapBuilder2.put("offset", c8957z.f33604g);
                    if (writableArrayCreateArray == null) {
                        writableArrayCreateArray = Arguments.createArray();
                    }
                    writableArrayCreateArray.pushMap(writableMapCreateMap2);
                }
                this.f33551c.removeAt(i10);
                i10--;
            }
            i10++;
        }
        if (writableArrayCreateArray == null || (reactApplicationContext = this.f33549a) == null) {
            return;
        }
        reactApplicationContext.emitDeviceEvent("onNativeAnimatedModuleAnimationFinished", writableArrayCreateArray);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00b1 A[Catch: JSApplicationCausedNativeException -> 0x00ab, TRY_LEAVE, TryCatch #0 {JSApplicationCausedNativeException -> 0x00ab, blocks: (B:39:0x00a7, B:42:0x00ad, B:44:0x00b1), top: B:76:0x00a7 }] */
    /* JADX INFO: renamed from: E */
    private final void m38241E(List list) {
        List<AbstractC8933b> list2;
        List<AbstractC8933b> list3;
        int i10 = this.f33554f;
        int i11 = i10 + 1;
        this.f33554f = i11;
        if (i11 == 0) {
            this.f33554f = i10 + 2;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        Iterator it = list.iterator();
        int i12 = 0;
        while (it.hasNext()) {
            AbstractC8933b abstractC8933b = (AbstractC8933b) it.next();
            int i13 = abstractC8933b.f33483c;
            int i14 = this.f33554f;
            if (i13 != i14) {
                abstractC8933b.f33483c = i14;
                i12++;
                arrayDeque.add(abstractC8933b);
            }
        }
        while (!arrayDeque.isEmpty()) {
            AbstractC8933b abstractC8933b2 = (AbstractC8933b) arrayDeque.poll();
            if (abstractC8933b2 != null && (list3 = abstractC8933b2.f33481a) != null) {
                for (AbstractC8933b abstractC8933b3 : list3) {
                    abstractC8933b3.f33482b++;
                    int i15 = abstractC8933b3.f33483c;
                    int i16 = this.f33554f;
                    if (i15 != i16) {
                        abstractC8933b3.f33483c = i16;
                        i12++;
                        arrayDeque.add(abstractC8933b3);
                    }
                }
            }
        }
        int i17 = this.f33554f;
        int i18 = i17 + 1;
        this.f33554f = i18;
        if (i18 == 0) {
            this.f33554f = i17 + 2;
        }
        Iterator it2 = list.iterator();
        int i19 = 0;
        while (it2.hasNext()) {
            AbstractC8933b abstractC8933b4 = (AbstractC8933b) it2.next();
            if (abstractC8933b4.f33482b == 0) {
                int i20 = abstractC8933b4.f33483c;
                int i21 = this.f33554f;
                if (i20 != i21) {
                    abstractC8933b4.f33483c = i21;
                    i19++;
                    arrayDeque.add(abstractC8933b4);
                }
            }
        }
        int i22 = 0;
        while (!arrayDeque.isEmpty()) {
            AbstractC8933b abstractC8933b5 = (AbstractC8933b) arrayDeque.poll();
            if (abstractC8933b5 != null) {
                try {
                    abstractC8933b5.mo38210h();
                    if (abstractC8933b5 instanceof C8951t) {
                        ((C8951t) abstractC8933b5).m38277m();
                    }
                } catch (JSApplicationCausedNativeException e10) {
                    AbstractC1026a.m3960k("NativeAnimatedNodesManager", "Native animation workaround, frame lost as result of race condition", e10);
                }
            } else if (abstractC8933b5 instanceof C8951t) {
                ((C8951t) abstractC8933b5).m38277m();
            }
            if (abstractC8933b5 instanceof C8957z) {
                ((C8957z) abstractC8933b5).m38297m();
            }
            if (abstractC8933b5 != null && (list2 = abstractC8933b5.f33481a) != null) {
                for (AbstractC8933b abstractC8933b6 : list2) {
                    int i23 = abstractC8933b6.f33482b - 1;
                    abstractC8933b6.f33482b = i23;
                    int i24 = abstractC8933b6.f33483c;
                    int i25 = this.f33554f;
                    if (i24 != i25 && i23 == 0) {
                        abstractC8933b6.f33483c = i25;
                        i19++;
                        arrayDeque.add(abstractC8933b6);
                    } else if (i24 == i25) {
                        i22++;
                    }
                }
            }
        }
        if (i12 == i19) {
            this.f33557i = false;
            return;
        }
        if (this.f33557i) {
            return;
        }
        this.f33557i = true;
        AbstractC1026a.m3959j("NativeAnimatedNodesManager", "Detected animation cycle or disconnected graph. ");
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            AbstractC1026a.m3959j("NativeAnimatedNodesManager", ((AbstractC8933b) it3.next()).m38214f());
        }
        ReactSoftExceptionLogger.logSoftException("NativeAnimatedNodesManager", new ReactNoCrashSoftException(new IllegalStateException("Looks like animated nodes graph has " + (i22 > 0 ? "cycles (" + i22 + ")" : "disconnected regions") + ", there are " + i12 + " but toposort visited only " + i19)));
    }

    /* JADX INFO: renamed from: o */
    private final void m38243o(AbstractC6457e abstractC6457e) {
        if (this.f33553e.isEmpty()) {
            return;
        }
        AbstractC6457e.b bVarMo27468g = abstractC6457e.mo27468g();
        boolean z10 = false;
        for (EventAnimationDriver eventAnimationDriver : this.f33553e) {
            if (bVarMo27468g != null && bVarMo27468g.mo27480a(eventAnimationDriver.viewTag, eventAnimationDriver.eventName)) {
                m38240B(eventAnimationDriver.valueNode);
                abstractC6457e.mo27465c(eventAnimationDriver);
                this.f33555g.add(eventAnimationDriver.valueNode);
                z10 = true;
            }
        }
        if (z10) {
            m38241E(this.f33555g);
            this.f33555g.clear();
        }
    }

    /* JADX INFO: renamed from: r */
    private final String m38244r(String str) {
        if (!StringsKt.m35015K(str, "on", false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return "top" + strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final void m38245s(C8949r c8949r, AbstractC6457e abstractC6457e) {
        c8949r.m38243o(abstractC6457e);
    }

    /* JADX INFO: renamed from: A */
    public final void m38246A(int i10) {
        WritableArray writableArrayCreateArray;
        ReactApplicationContext reactApplicationContext;
        int size = this.f33551c.size();
        int i11 = 0;
        while (true) {
            writableArrayCreateArray = null;
            if (i11 >= size) {
                break;
            }
            AbstractC8936e abstractC8936e = (AbstractC8936e) this.f33551c.valueAt(i11);
            if (abstractC8936e.f33488d == i10) {
                if (abstractC8936e.f33487c != null) {
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
                    readableMapBuilder.put("finished", false);
                    C8957z c8957z = abstractC8936e.f33486b;
                    if (c8957z == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    readableMapBuilder.put("value", c8957z.f33603f);
                    C8957z c8957z2 = abstractC8936e.f33486b;
                    if (c8957z2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    readableMapBuilder.put("offset", c8957z2.f33604g);
                    Callback callback = abstractC8936e.f33487c;
                    if (callback == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    callback.invoke(writableMapCreateMap);
                } else if (this.f33549a != null) {
                    WritableMap writableMapCreateMap2 = Arguments.createMap();
                    ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(writableMapCreateMap2);
                    readableMapBuilder2.put("animationId", abstractC8936e.f33488d);
                    readableMapBuilder2.put("finished", false);
                    C8957z c8957z3 = abstractC8936e.f33486b;
                    if (c8957z3 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    readableMapBuilder2.put("value", c8957z3.f33603f);
                    C8957z c8957z4 = abstractC8936e.f33486b;
                    if (c8957z4 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    readableMapBuilder2.put("offset", c8957z4.f33604g);
                    writableArrayCreateArray = Arguments.createArray();
                    writableArrayCreateArray.pushMap(writableMapCreateMap2);
                }
                this.f33551c.removeAt(i11);
                break;
            }
            i11++;
        }
        if (writableArrayCreateArray == null || (reactApplicationContext = this.f33549a) == null) {
            return;
        }
        reactApplicationContext.emitDeviceEvent("onNativeAnimatedModuleAnimationFinished", writableArrayCreateArray);
    }

    /* JADX INFO: renamed from: C */
    public final void m38247C(int i10) {
        AbstractC8933b abstractC8933b = (AbstractC8933b) this.f33550b.get(i10);
        if (abstractC8933b != null && (abstractC8933b instanceof C8957z)) {
            ((C8957z) abstractC8933b).m38298n(null);
            return;
        }
        throw new JSApplicationIllegalArgumentException("startListeningToAnimatedNodeValue: Animated node [" + i10 + "] does not exist, or is not a 'value' node");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: D */
    public final void m38248D(int i10, ReadableMap readableMap) {
        AbstractC8933b abstractC8933b = (AbstractC8933b) this.f33550b.get(i10);
        if (abstractC8933b == 0) {
            throw new JSApplicationIllegalArgumentException("updateAnimatedNode: Animated node [" + i10 + "] does not exist");
        }
        if (abstractC8933b instanceof InterfaceC8935d) {
            m38240B(abstractC8933b);
            ((InterfaceC8935d) abstractC8933b).mo38217a(readableMap);
            this.f33552d.put(i10, abstractC8933b);
        }
    }

    @Override // p381f4.InterfaceC6458f
    /* JADX INFO: renamed from: a */
    public void mo27481a(final AbstractC6457e event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (UiThreadUtil.isOnUiThread()) {
            m38243o(event);
        } else {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: s3.q
                @Override // java.lang.Runnable
                public final void run() {
                    C8949r.m38245s(this.f33546a, event);
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m38249c(int i10, String eventHandlerName, ReadableMap eventMapping) {
        Intrinsics.checkNotNullParameter(eventHandlerName, "eventHandlerName");
        Intrinsics.checkNotNullParameter(eventMapping, "eventMapping");
        int i11 = eventMapping.getInt("animatedValueTag");
        AbstractC8933b abstractC8933b = (AbstractC8933b) this.f33550b.get(i11);
        if (abstractC8933b == null) {
            throw new JSApplicationIllegalArgumentException("addAnimatedEventToView: Animated node with tag [" + i11 + "] does not exist");
        }
        if (!(abstractC8933b instanceof C8957z)) {
            throw new JSApplicationIllegalArgumentException("addAnimatedEventToView: Animated node on view [" + i10 + "] connected to event handler (" + eventHandlerName + ") should be of type ValueAnimatedNode");
        }
        ReadableArray array = eventMapping.getArray("nativeEventPath");
        if (array == null) {
            throw new IllegalStateException("Required value was null.");
        }
        ArrayList arrayList = new ArrayList(array.size());
        int size = array.size();
        for (int i12 = 0; i12 < size; i12++) {
            String string = array.getString(i12);
            if (string == null) {
                throw new IllegalStateException("Required value was null.");
            }
            arrayList.add(string);
        }
        String strM38244r = m38244r(eventHandlerName);
        this.f33553e.add(new EventAnimationDriver(strM38244r, i10, arrayList, (C8957z) abstractC8933b));
        if (Intrinsics.m34617b(strM38244r, "topScroll")) {
            m38249c(i10, "topScrollEnded", eventMapping);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m38250d(int i10, int i11) {
        AbstractC8933b abstractC8933b = (AbstractC8933b) this.f33550b.get(i10);
        if (abstractC8933b == null) {
            throw new JSApplicationIllegalArgumentException("connectAnimatedNodeToView: Animated node with tag [" + i10 + "] does not exist");
        }
        if (!(abstractC8933b instanceof C8951t)) {
            throw new JSApplicationIllegalArgumentException("connectAnimatedNodeToView: Animated node connected to view [" + i11 + "] should be of type PropsAnimatedNode");
        }
        ReactApplicationContext reactApplicationContext = this.f33549a;
        if (reactApplicationContext == null) {
            throw new IllegalStateException(("connectAnimatedNodeToView: Animated node could not be connected, no ReactApplicationContext: " + i11).toString());
        }
        UIManager uIManagerM21115h = C4837b0.m21115h(reactApplicationContext, i11);
        if (uIManagerM21115h != null) {
            ((C8951t) abstractC8933b).m38273i(i11, uIManagerM21115h);
            this.f33552d.put(i10, abstractC8933b);
        } else {
            ReactSoftExceptionLogger.logSoftException("NativeAnimatedNodesManager", new ReactNoCrashSoftException("connectAnimatedNodeToView: Animated node could not be connected to UIManager - uiManager disappeared for tag: " + i11));
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m38251e(int i10, int i11) {
        AbstractC8933b abstractC8933b = (AbstractC8933b) this.f33550b.get(i10);
        if (abstractC8933b == null) {
            throw new JSApplicationIllegalArgumentException("connectAnimatedNodes: Animated node with tag (parent) [" + i10 + "] does not exist");
        }
        AbstractC8933b abstractC8933b2 = (AbstractC8933b) this.f33550b.get(i11);
        if (abstractC8933b2 != null) {
            abstractC8933b.m38211b(abstractC8933b2);
            this.f33552d.put(i11, abstractC8933b2);
        } else {
            throw new JSApplicationIllegalArgumentException("connectAnimatedNodes: Animated node with tag (child) [" + i11 + "] does not exist");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: f */
    public final void m38252f(int i10, ReadableMap config) {
        AbstractC8933b c8954w;
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.f33550b.get(i10) != null) {
            throw new JSApplicationIllegalArgumentException("createAnimatedNode: Animated node [" + i10 + "] already exists");
        }
        String string = config.getString("type");
        if (string != null) {
            switch (string.hashCode()) {
                case -1774341004:
                    if (string.equals("subtraction")) {
                        c8954w = new C8954w(config, this);
                        c8954w.f33484d = i10;
                        this.f33550b.put(i10, c8954w);
                        this.f33552d.put(i10, c8954w);
                        return;
                    }
                    break;
                case -1226589444:
                    if (string.equals("addition")) {
                        c8954w = new C8932a(config, this);
                        c8954w.f33484d = i10;
                        this.f33550b.put(i10, c8954w);
                        this.f33552d.put(i10, c8954w);
                        return;
                    }
                    break;
                case -1023368385:
                    if (string.equals("object")) {
                        c8954w = new C8950s(config, this);
                        c8954w.f33484d = i10;
                        this.f33550b.put(i10, c8954w);
                        this.f33552d.put(i10, c8954w);
                        return;
                    }
                    break;
                case 94842723:
                    if (string.equals("color")) {
                        ReactApplicationContext reactApplicationContext = this.f33549a;
                        if (reactApplicationContext == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        c8954w = new C8937f(config, this, reactApplicationContext);
                        c8954w.f33484d = i10;
                        this.f33550b.put(i10, c8954w);
                        this.f33552d.put(i10, c8954w);
                        return;
                    }
                    break;
                case 106940784:
                    if (string.equals("props")) {
                        c8954w = new C8951t(config, this);
                        c8954w.f33484d = i10;
                        this.f33550b.put(i10, c8954w);
                        this.f33552d.put(i10, c8954w);
                        return;
                    }
                    break;
                case 109780401:
                    if (string.equals("style")) {
                        c8954w = new C8953v(config, this);
                        c8954w.f33484d = i10;
                        this.f33550b.put(i10, c8954w);
                        this.f33552d.put(i10, c8954w);
                        return;
                    }
                    break;
                case 111972721:
                    if (string.equals("value")) {
                        c8954w = new C8957z(config);
                        c8954w.f33484d = i10;
                        this.f33550b.put(i10, c8954w);
                        this.f33552d.put(i10, c8954w);
                        return;
                    }
                    break;
                case 364720301:
                    if (string.equals("division")) {
                        c8954w = new C8940i(config, this);
                        c8954w.f33484d = i10;
                        this.f33550b.put(i10, c8954w);
                        this.f33552d.put(i10, c8954w);
                        return;
                    }
                    break;
                case 559331748:
                    if (string.equals("interpolation")) {
                        c8954w = new C8942k(config);
                        c8954w.f33484d = i10;
                        this.f33550b.put(i10, c8954w);
                        this.f33552d.put(i10, c8954w);
                        return;
                    }
                    break;
                case 668845958:
                    if (string.equals("multiplication")) {
                        c8954w = new C8944m(config, this);
                        c8954w.f33484d = i10;
                        this.f33550b.put(i10, c8954w);
                        this.f33552d.put(i10, c8954w);
                        return;
                    }
                    break;
                case 1052666732:
                    if (string.equals("transform")) {
                        c8954w = new C8956y(config, this);
                        c8954w.f33484d = i10;
                        this.f33550b.put(i10, c8954w);
                        this.f33552d.put(i10, c8954w);
                        return;
                    }
                    break;
                case 1227434359:
                    if (string.equals("modulus")) {
                        c8954w = new C8943l(config, this);
                        c8954w.f33484d = i10;
                        this.f33550b.put(i10, c8954w);
                        this.f33552d.put(i10, c8954w);
                        return;
                    }
                    break;
                case 1270488759:
                    if (string.equals("tracking")) {
                        c8954w = new C8955x(config, this);
                        c8954w.f33484d = i10;
                        this.f33550b.put(i10, c8954w);
                        this.f33552d.put(i10, c8954w);
                        return;
                    }
                    break;
                case 1300649942:
                    if (string.equals("diffclamp")) {
                        c8954w = new C8939h(config, this);
                        c8954w.f33484d = i10;
                        this.f33550b.put(i10, c8954w);
                        this.f33552d.put(i10, c8954w);
                        return;
                    }
                    break;
            }
        }
        throw new JSApplicationIllegalArgumentException("Unsupported node type: " + string);
    }

    /* JADX INFO: renamed from: g */
    public final void m38253g(int i10, int i11) {
        AbstractC8933b abstractC8933b = (AbstractC8933b) this.f33550b.get(i10);
        if (abstractC8933b == null) {
            throw new JSApplicationIllegalArgumentException("disconnectAnimatedNodeFromView: Animated node with tag [" + i10 + "] does not exist");
        }
        if (abstractC8933b instanceof C8951t) {
            ((C8951t) abstractC8933b).m38274j(i11);
            return;
        }
        throw new JSApplicationIllegalArgumentException("disconnectAnimatedNodeFromView: Animated node connected to view [" + i11 + "] should be of type PropsAnimatedNode");
    }

    /* JADX INFO: renamed from: h */
    public final void m38254h(int i10, int i11) {
        AbstractC8933b abstractC8933b = (AbstractC8933b) this.f33550b.get(i10);
        if (abstractC8933b == null) {
            throw new JSApplicationIllegalArgumentException("disconnectAnimatedNodes: Animated node with tag (parent) [" + i10 + "] does not exist");
        }
        AbstractC8933b abstractC8933b2 = (AbstractC8933b) this.f33550b.get(i11);
        if (abstractC8933b2 != null) {
            abstractC8933b.m38215g(abstractC8933b2);
            this.f33552d.put(i11, abstractC8933b2);
        } else {
            throw new JSApplicationIllegalArgumentException("disconnectAnimatedNodes: Animated node with tag (child) [" + i11 + "] does not exist");
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m38255i(int i10) {
        this.f33550b.remove(i10);
        this.f33552d.remove(i10);
    }

    /* JADX INFO: renamed from: j */
    public final void m38256j(int i10) {
        AbstractC8933b abstractC8933b = (AbstractC8933b) this.f33550b.get(i10);
        if (abstractC8933b != null && (abstractC8933b instanceof C8957z)) {
            ((C8957z) abstractC8933b).m38294i();
            return;
        }
        throw new JSApplicationIllegalArgumentException("extractAnimatedNodeOffset: Animated node [" + i10 + "] does not exist, or is not a 'value' node");
    }

    /* JADX INFO: renamed from: k */
    public final void m38257k(int i10) {
        AbstractC8933b abstractC8933b = (AbstractC8933b) this.f33550b.get(i10);
        if (abstractC8933b != null && (abstractC8933b instanceof C8957z)) {
            ((C8957z) abstractC8933b).m38295j();
            return;
        }
        throw new JSApplicationIllegalArgumentException("flattenAnimatedNodeOffset: Animated node [" + i10 + "] does not exist, or is not a 'value' node");
    }

    /* JADX INFO: renamed from: l */
    public final AbstractC8933b m38258l(int i10) {
        return (AbstractC8933b) this.f33550b.get(i10);
    }

    /* JADX INFO: renamed from: m */
    public final Set m38259m(int i10, String eventName) {
        int i11;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        HashSet hashSet = new HashSet();
        for (EventAnimationDriver eventAnimationDriver : this.f33553e) {
            if (Intrinsics.m34617b(eventName, eventAnimationDriver.eventName) && i10 == (i11 = eventAnimationDriver.viewTag)) {
                hashSet.add(Integer.valueOf(i11));
                List list = eventAnimationDriver.valueNode.f33481a;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        hashSet.add(Integer.valueOf(((AbstractC8933b) it.next()).f33484d));
                    }
                }
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: n */
    public final void m38260n(int i10, Callback callback) {
        AbstractC8933b abstractC8933b = (AbstractC8933b) this.f33550b.get(i10);
        if (abstractC8933b == null || !(abstractC8933b instanceof C8957z)) {
            throw new JSApplicationIllegalArgumentException("getValue: Animated node with tag [" + i10 + "] does not exist or is not a 'value' node");
        }
        double dM38296l = ((C8957z) abstractC8933b).m38296l();
        if (callback != null) {
            callback.invoke(Double.valueOf(dM38296l));
            return;
        }
        if (this.f33549a == null) {
            return;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        readableMapBuilder.put("tag", i10);
        readableMapBuilder.put("value", dM38296l);
        this.f33549a.emitDeviceEvent("onNativeAnimatedModuleGetValue", writableMapCreateMap);
    }

    /* JADX INFO: renamed from: p */
    public final boolean m38261p() {
        return this.f33551c.size() > 0 || this.f33552d.size() > 0;
    }

    /* JADX INFO: renamed from: q */
    public final void m38262q(int i10) {
        if (this.f33556h) {
            return;
        }
        ReactApplicationContext reactApplicationContext = this.f33549a;
        if (reactApplicationContext == null) {
            throw new IllegalStateException("Required value was null.");
        }
        UIManager uIManagerM21114g = C4837b0.m21114g(reactApplicationContext, i10);
        if (uIManagerM21114g != null) {
            uIManagerM21114g.getEventDispatcher().mo21135a(this);
            this.f33556h = true;
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m38263t(int i10, String eventHandlerName, int i11) {
        Object next;
        Intrinsics.checkNotNullParameter(eventHandlerName, "eventHandlerName");
        String strM38244r = m38244r(eventHandlerName);
        Iterator it = this.f33553e.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            EventAnimationDriver eventAnimationDriver = (EventAnimationDriver) next;
            if (Intrinsics.m34617b(strM38244r, eventAnimationDriver.eventName) && i10 == eventAnimationDriver.viewTag && i11 == eventAnimationDriver.valueNode.f33484d) {
                break;
            }
        }
        EventAnimationDriver eventAnimationDriver2 = (EventAnimationDriver) next;
        if (eventAnimationDriver2 != null) {
            this.f33553e.remove(eventAnimationDriver2);
        }
        if (Intrinsics.m34617b(strM38244r, "topScroll")) {
            m38263t(i10, "topScrollEnded", i11);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m38264u(int i10) {
        AbstractC8933b abstractC8933b = (AbstractC8933b) this.f33550b.get(i10);
        if (abstractC8933b == null) {
            return;
        }
        if (!(abstractC8933b instanceof C8951t)) {
            throw new JSApplicationIllegalArgumentException("Animated node connected to view [?] should be of type PropsAnimatedNode");
        }
        ((C8951t) abstractC8933b).m38276l();
    }

    /* JADX INFO: renamed from: v */
    public final void m38265v(long j10) {
        ReactApplicationContext reactApplicationContext;
        UiThreadUtil.assertOnUiThread();
        int size = this.f33552d.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC8933b abstractC8933b = (AbstractC8933b) this.f33552d.valueAt(i10);
            List list = this.f33555g;
            Intrinsics.m34619d(abstractC8933b);
            list.add(abstractC8933b);
        }
        this.f33552d.clear();
        int size2 = this.f33551c.size();
        boolean z10 = false;
        for (int i11 = 0; i11 < size2; i11++) {
            AbstractC8936e abstractC8936e = (AbstractC8936e) this.f33551c.valueAt(i11);
            abstractC8936e.mo38219b(j10);
            C8957z c8957z = abstractC8936e.f33486b;
            if (c8957z != null) {
                this.f33555g.add(c8957z);
            }
            if (abstractC8936e.f33485a) {
                z10 = true;
            }
        }
        m38241E(this.f33555g);
        this.f33555g.clear();
        if (z10) {
            WritableArray writableArrayCreateArray = null;
            for (int size3 = this.f33551c.size() - 1; -1 < size3; size3--) {
                AbstractC8936e abstractC8936e2 = (AbstractC8936e) this.f33551c.valueAt(size3);
                if (abstractC8936e2.f33485a) {
                    C8957z c8957z2 = abstractC8936e2.f33486b;
                    if (c8957z2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    if (abstractC8936e2.f33487c != null) {
                        WritableMap writableMapCreateMap = Arguments.createMap();
                        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
                        readableMapBuilder.put("finished", true);
                        readableMapBuilder.put("value", c8957z2.f33603f);
                        readableMapBuilder.put("offset", c8957z2.f33604g);
                        Callback callback = abstractC8936e2.f33487c;
                        if (callback != null) {
                            callback.invoke(writableMapCreateMap);
                        }
                    } else if (this.f33549a != null) {
                        WritableMap writableMapCreateMap2 = Arguments.createMap();
                        ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(writableMapCreateMap2);
                        readableMapBuilder2.put("animationId", abstractC8936e2.f33488d);
                        readableMapBuilder2.put("finished", true);
                        readableMapBuilder2.put("value", c8957z2.f33603f);
                        readableMapBuilder2.put("offset", c8957z2.f33604g);
                        if (writableArrayCreateArray == null) {
                            writableArrayCreateArray = Arguments.createArray();
                        }
                        writableArrayCreateArray.pushMap(writableMapCreateMap2);
                    }
                    this.f33551c.removeAt(size3);
                }
            }
            if (writableArrayCreateArray == null || (reactApplicationContext = this.f33549a) == null) {
                return;
            }
            reactApplicationContext.emitDeviceEvent("onNativeAnimatedModuleAnimationFinished", writableArrayCreateArray);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m38266w(int i10, double d10) {
        AbstractC8933b abstractC8933b = (AbstractC8933b) this.f33550b.get(i10);
        if (abstractC8933b != null && (abstractC8933b instanceof C8957z)) {
            ((C8957z) abstractC8933b).f33604g = d10;
            this.f33552d.put(i10, abstractC8933b);
        } else {
            throw new JSApplicationIllegalArgumentException("setAnimatedNodeOffset: Animated node [" + i10 + "] does not exist, or is not a 'value' node");
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m38267x(int i10, double d10) {
        AbstractC8933b abstractC8933b = (AbstractC8933b) this.f33550b.get(i10);
        if (abstractC8933b != null && (abstractC8933b instanceof C8957z)) {
            m38240B(abstractC8933b);
            ((C8957z) abstractC8933b).f33603f = d10;
            this.f33552d.put(i10, abstractC8933b);
        } else {
            throw new JSApplicationIllegalArgumentException("setAnimatedNodeValue: Animated node [" + i10 + "] does not exist, or is not a 'value' node");
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m38268y(int i10, int i11, ReadableMap animationConfig, Callback callback) {
        AbstractC8936e c8941j;
        Intrinsics.checkNotNullParameter(animationConfig, "animationConfig");
        AbstractC8933b abstractC8933b = (AbstractC8933b) this.f33550b.get(i11);
        if (abstractC8933b == null) {
            throw new JSApplicationIllegalArgumentException("startAnimatingNode: Animated node [" + i11 + "] does not exist");
        }
        if (!(abstractC8933b instanceof C8957z)) {
            throw new JSApplicationIllegalArgumentException("startAnimatingNode: Animated node [" + i11 + "] should be of type ValueAnimatedNode");
        }
        AbstractC8936e abstractC8936e = (AbstractC8936e) this.f33551c.get(i10);
        if (abstractC8936e != null) {
            abstractC8936e.mo38218a(animationConfig);
            return;
        }
        String string = animationConfig.getString("type");
        if (string != null) {
            int iHashCode = string.hashCode();
            if (iHashCode != -1266514778) {
                if (iHashCode != -895679987) {
                    if (iHashCode == 95459258 && string.equals("decay")) {
                        c8941j = new C8938g(animationConfig);
                        c8941j.f33488d = i10;
                        c8941j.f33487c = callback;
                        c8941j.f33486b = (C8957z) abstractC8933b;
                        this.f33551c.put(i10, c8941j);
                        return;
                    }
                } else if (string.equals("spring")) {
                    c8941j = new C8952u(animationConfig);
                    c8941j.f33488d = i10;
                    c8941j.f33487c = callback;
                    c8941j.f33486b = (C8957z) abstractC8933b;
                    this.f33551c.put(i10, c8941j);
                    return;
                }
            } else if (string.equals("frames")) {
                c8941j = new C8941j(animationConfig);
                c8941j.f33488d = i10;
                c8941j.f33487c = callback;
                c8941j.f33486b = (C8957z) abstractC8933b;
                this.f33551c.put(i10, c8941j);
                return;
            }
        }
        throw new JSApplicationIllegalArgumentException("startAnimatingNode: Unsupported animation type [" + i11 + "]: " + string);
    }

    /* JADX INFO: renamed from: z */
    public final void m38269z(int i10, InterfaceC8934c interfaceC8934c) {
        AbstractC8933b abstractC8933b = (AbstractC8933b) this.f33550b.get(i10);
        if (abstractC8933b != null && (abstractC8933b instanceof C8957z)) {
            ((C8957z) abstractC8933b).m38298n(interfaceC8934c);
            return;
        }
        throw new JSApplicationIllegalArgumentException("startListeningToAnimatedNodeValue: Animated node [" + i10 + "] does not exist, or is not a 'value' node");
    }
}
