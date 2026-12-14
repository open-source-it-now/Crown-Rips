package p381f4;

import android.view.MotionEvent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.C4832Y;
import com.facebook.react.uimanager.C4878z;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p144M.C1454e;
import p353d3.AbstractC6007a;
import p462l8.AbstractC8202g;
import p462l8.EnumC8205j;

/* JADX INFO: renamed from: f4.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6472t extends AbstractC6457e {

    /* JADX INFO: renamed from: p */
    public static final a f24940p = new a(null);

    /* JADX INFO: renamed from: q */
    private static final String f24941q;

    /* JADX INFO: renamed from: r */
    private static final C1454e f24942r;

    /* JADX INFO: renamed from: i */
    private MotionEvent f24943i;

    /* JADX INFO: renamed from: j */
    private String f24944j;

    /* JADX INFO: renamed from: k */
    private short f24945k;

    /* JADX INFO: renamed from: l */
    private List f24946l;

    /* JADX INFO: renamed from: m */
    private b f24947m;

    /* JADX INFO: renamed from: n */
    private List f24948n;

    /* JADX INFO: renamed from: o */
    private final Lazy f24949o;

    /* JADX INFO: renamed from: f4.t$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C6472t m27530a(String eventName, int i10, b eventState, MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(eventState, "eventState");
            return m27531b(eventName, i10, eventState, motionEvent, null);
        }

        /* JADX INFO: renamed from: b */
        public final C6472t m27531b(String eventName, int i10, b eventState, MotionEvent motionEvent, List list) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(eventState, "eventState");
            C6472t c6472t = (C6472t) C6472t.f24942r.mo4847b();
            if (c6472t == null) {
                c6472t = new C6472t(null);
            }
            C6472t c6472t2 = c6472t;
            Object objM25537c = AbstractC6007a.m25537c(motionEvent);
            Intrinsics.checkNotNullExpressionValue(objM25537c, "assertNotNull(...)");
            c6472t2.m27520F(eventName, i10, eventState, (MotionEvent) objM25537c, (short) 0, list);
            return c6472t2;
        }

        /* JADX INFO: renamed from: c */
        public final C6472t m27532c(String eventName, int i10, b eventState, MotionEvent motionEvent, short s10) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(eventState, "eventState");
            C6472t c6472t = (C6472t) C6472t.f24942r.mo4847b();
            if (c6472t == null) {
                c6472t = new C6472t(null);
            }
            C6472t c6472t2 = c6472t;
            Object objM25537c = AbstractC6007a.m25537c(motionEvent);
            Intrinsics.checkNotNullExpressionValue(objM25537c, "assertNotNull(...)");
            c6472t2.m27520F(eventName, i10, eventState, (MotionEvent) objM25537c, s10, null);
            return c6472t2;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: f4.t$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final int f24950a;

        /* JADX INFO: renamed from: b */
        private final int f24951b;

        /* JADX INFO: renamed from: c */
        private final int f24952c;

        /* JADX INFO: renamed from: d */
        private final int f24953d;

        /* JADX INFO: renamed from: e */
        private final Map f24954e;

        /* JADX INFO: renamed from: f */
        private final Map f24955f;

        /* JADX INFO: renamed from: g */
        private final Map f24956g;

        /* JADX INFO: renamed from: h */
        private final Map f24957h;

        /* JADX INFO: renamed from: i */
        private final Set f24958i;

        public b(int i10, int i11, int i12, int i13, Map offsetByPointerId, Map hitPathByPointerId, Map eventCoordinatesByPointerId, Map screenCoordinatesByPointerId, Set hoveringPointerIds) {
            Intrinsics.checkNotNullParameter(offsetByPointerId, "offsetByPointerId");
            Intrinsics.checkNotNullParameter(hitPathByPointerId, "hitPathByPointerId");
            Intrinsics.checkNotNullParameter(eventCoordinatesByPointerId, "eventCoordinatesByPointerId");
            Intrinsics.checkNotNullParameter(screenCoordinatesByPointerId, "screenCoordinatesByPointerId");
            Intrinsics.checkNotNullParameter(hoveringPointerIds, "hoveringPointerIds");
            this.f24950a = i10;
            this.f24951b = i11;
            this.f24952c = i12;
            this.f24953d = i13;
            this.f24954e = offsetByPointerId;
            this.f24955f = hitPathByPointerId;
            this.f24956g = eventCoordinatesByPointerId;
            this.f24957h = screenCoordinatesByPointerId;
            this.f24958i = new HashSet(hoveringPointerIds);
        }

        /* JADX INFO: renamed from: a */
        public final int m27533a() {
            return this.f24951b;
        }

        /* JADX INFO: renamed from: b */
        public final Map m27534b() {
            return this.f24956g;
        }

        /* JADX INFO: renamed from: c */
        public final Map m27535c() {
            return this.f24955f;
        }

        /* JADX INFO: renamed from: d */
        public final List m27536d() {
            Object obj = this.f24955f.get(Integer.valueOf(this.f24951b));
            if (obj != null) {
                return (List) obj;
            }
            throw new IllegalStateException("Required value was null.");
        }

        /* JADX INFO: renamed from: e */
        public final List m27537e() {
            Object obj = this.f24955f.get(Integer.valueOf(this.f24951b));
            if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((C4832Y.b) it.next()).m21075b()));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: f */
        public final Set m27538f() {
            return this.f24958i;
        }

        /* JADX INFO: renamed from: g */
        public final int m27539g() {
            return this.f24952c;
        }

        /* JADX INFO: renamed from: h */
        public final Map m27540h() {
            return this.f24954e;
        }

        /* JADX INFO: renamed from: i */
        public final int m27541i() {
            return this.f24950a;
        }

        /* JADX INFO: renamed from: j */
        public final Map m27542j() {
            return this.f24957h;
        }

        /* JADX INFO: renamed from: k */
        public final int m27543k() {
            return this.f24953d;
        }

        /* JADX INFO: renamed from: l */
        public final boolean m27544l(int i10) {
            return this.f24958i.contains(Integer.valueOf(i10));
        }
    }

    static {
        String simpleName = C6472t.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        f24941q = simpleName;
        f24942r = new C1454e(6);
    }

    public /* synthetic */ C6472t(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
    
        if (r1.equals("topPointerOut") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        if (r1.equals("topPointerCancel") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        if (r1.equals("topClick") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
    
        if (r1.equals("topPointerUp") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0045, code lost:
    
        if (r1.equals("topPointerOver") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004e, code lost:
    
        if (r1.equals("topPointerMove") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0055, code lost:
    
        return m27517C();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
    
        if (r1.equals("topPointerDown") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0065, code lost:
    
        if (r1.equals("topPointerLeave") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006e, code lost:
    
        if (r1.equals("topPointerEnter") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0079, code lost:
    
        return kotlin.collections.CollectionsKt.m34519e(m27516B(r0));
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final List m27515A() {
        MotionEvent motionEvent = this.f24943i;
        if (motionEvent == null) {
            throw new IllegalStateException("Required value was null.");
        }
        int actionIndex = motionEvent.getActionIndex();
        String str = this.f24944j;
        if (str == null) {
            Intrinsics.m34635t("_eventName");
            str = null;
        }
        switch (str.hashCode()) {
            case -1786514288:
                break;
            case -1780335505:
                break;
            case -1304584214:
                break;
            case -1304316135:
                break;
            case -1304250340:
                break;
            case -1065042973:
                break;
            case -992108237:
                break;
            case 383186882:
                break;
            case 1343400710:
                break;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: B */
    private final WritableMap m27516B(int i10) {
        double dM27548d;
        WritableMap writableMapCreateMap = Arguments.createMap();
        MotionEvent motionEvent = this.f24943i;
        if (motionEvent == null) {
            throw new IllegalStateException("Required value was null.");
        }
        int pointerId = motionEvent.getPointerId(i10);
        b bVar = this.f24947m;
        if (bVar == null) {
            throw new IllegalStateException("Required value was null.");
        }
        writableMapCreateMap.putDouble("pointerId", pointerId);
        String strM27549e = C6473u.m27549e(motionEvent.getToolType(i10));
        writableMapCreateMap.putString("pointerType", strM27549e);
        writableMapCreateMap.putBoolean("isPrimary", !m27521G() && (bVar.m27544l(pointerId) || pointerId == bVar.m27541i()));
        Object obj = bVar.m27534b().get(Integer.valueOf(pointerId));
        if (obj == null) {
            throw new IllegalStateException("Required value was null.");
        }
        float[] fArr = (float[]) obj;
        double dM21279g = C4878z.m21279g(fArr[0]);
        double dM21279g2 = C4878z.m21279g(fArr[1]);
        writableMapCreateMap.putDouble("clientX", dM21279g);
        writableMapCreateMap.putDouble("clientY", dM21279g2);
        Object obj2 = bVar.m27542j().get(Integer.valueOf(pointerId));
        if (obj2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        float[] fArr2 = (float[]) obj2;
        double dM21279g3 = C4878z.m21279g(fArr2[0]);
        double dM21279g4 = C4878z.m21279g(fArr2[1]);
        writableMapCreateMap.putDouble("screenX", dM21279g3);
        writableMapCreateMap.putDouble("screenY", dM21279g4);
        writableMapCreateMap.putDouble("x", dM21279g);
        writableMapCreateMap.putDouble("y", dM21279g2);
        writableMapCreateMap.putDouble("pageX", dM21279g);
        writableMapCreateMap.putDouble("pageY", dM21279g2);
        Object obj3 = bVar.m27540h().get(Integer.valueOf(pointerId));
        if (obj3 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        float[] fArr3 = (float[]) obj3;
        writableMapCreateMap.putDouble("offsetX", C4878z.m21279g(fArr3[0]));
        writableMapCreateMap.putDouble("offsetY", C4878z.m21279g(fArr3[1]));
        writableMapCreateMap.putInt("target", m27472m());
        writableMapCreateMap.putDouble("timestamp", m27471l());
        writableMapCreateMap.putInt("detail", 0);
        writableMapCreateMap.putDouble("tiltX", 0.0d);
        writableMapCreateMap.putDouble("tiltY", 0.0d);
        writableMapCreateMap.putInt("twist", 0);
        if (Intrinsics.m34617b(strM27549e, "mouse") || m27521G()) {
            writableMapCreateMap.putDouble("width", 1.0d);
            writableMapCreateMap.putDouble("height", 1.0d);
        } else {
            double dM21279g5 = C4878z.m21279g(motionEvent.getTouchMajor(i10));
            writableMapCreateMap.putDouble("width", dM21279g5);
            writableMapCreateMap.putDouble("height", dM21279g5);
        }
        int buttonState = motionEvent.getButtonState();
        writableMapCreateMap.putInt("button", C6473u.m27545a(strM27549e, bVar.m27539g(), buttonState));
        String str = this.f24944j;
        String str2 = null;
        if (str == null) {
            Intrinsics.m34635t("_eventName");
            str = null;
        }
        writableMapCreateMap.putInt("buttons", C6473u.m27546b(str, strM27549e, buttonState));
        if (m27521G()) {
            dM27548d = 0.0d;
        } else {
            int i11 = writableMapCreateMap.getInt("buttons");
            String str3 = this.f24944j;
            if (str3 == null) {
                Intrinsics.m34635t("_eventName");
            } else {
                str2 = str3;
            }
            dM27548d = C6473u.m27548d(i11, str2);
        }
        writableMapCreateMap.putDouble("pressure", dM27548d);
        writableMapCreateMap.putDouble("tangentialPressure", 0.0d);
        List list = this.f24948n;
        if (list != null) {
            writableMapCreateMap.putArray("hitPathForEventListener", Arguments.makeNativeArray((List<?>) list));
        }
        m27529z(writableMapCreateMap, motionEvent.getMetaState());
        return writableMapCreateMap;
    }

    /* JADX INFO: renamed from: C */
    private final List m27517C() {
        ArrayList arrayList = new ArrayList();
        MotionEvent motionEvent = this.f24943i;
        if (motionEvent == null) {
            throw new IllegalStateException("Required value was null.");
        }
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            arrayList.add(m27516B(i10));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static final AbstractC6457e.b m27518D(final C6472t c6472t) {
        return new AbstractC6457e.b() { // from class: f4.s
            @Override // p381f4.AbstractC6457e.b
            /* JADX INFO: renamed from: a */
            public final boolean mo27480a(int i10, String str) {
                return C6472t.m27519E(this.f24939a, i10, str);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static final boolean m27519E(C6472t c6472t, int i10, String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        String str = c6472t.f24944j;
        if (str == null) {
            Intrinsics.m34635t("_eventName");
            str = null;
        }
        if (!Intrinsics.m34617b(eventName, str)) {
            return false;
        }
        if (!C6473u.m27550f(eventName)) {
            return c6472t.m27472m() == i10;
        }
        b bVar = c6472t.f24947m;
        if (bVar == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Iterator it = bVar.m27536d().iterator();
        while (it.hasNext()) {
            if (((C4832Y.b) it.next()).m21075b() == i10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public final void m27520F(String str, int i10, b bVar, MotionEvent motionEvent, short s10, List list) {
        super.m27475p(bVar.m27543k(), i10, motionEvent.getEventTime());
        this.f24944j = str;
        this.f24943i = MotionEvent.obtain(motionEvent);
        this.f24945k = s10;
        this.f24947m = bVar;
        this.f24948n = list;
    }

    /* JADX INFO: renamed from: G */
    private final boolean m27521G() {
        String str = this.f24944j;
        if (str == null) {
            Intrinsics.m34635t("_eventName");
            str = null;
        }
        return Intrinsics.m34617b(str, "topClick");
    }

    /* JADX INFO: renamed from: H */
    public static final C6472t m27522H(String str, int i10, b bVar, MotionEvent motionEvent) {
        return f24940p.m27530a(str, i10, bVar, motionEvent);
    }

    /* JADX INFO: renamed from: I */
    public static final C6472t m27523I(String str, int i10, b bVar, MotionEvent motionEvent, List list) {
        return f24940p.m27531b(str, i10, bVar, motionEvent, list);
    }

    /* JADX INFO: renamed from: J */
    public static final C6472t m27524J(String str, int i10, b bVar, MotionEvent motionEvent, short s10) {
        return f24940p.m27532c(str, i10, bVar, motionEvent, s10);
    }

    /* JADX INFO: renamed from: z */
    private final void m27529z(WritableMap writableMap, int i10) {
        writableMap.putBoolean("ctrlKey", (i10 & 4096) != 0);
        writableMap.putBoolean("shiftKey", (i10 & 1) != 0);
        writableMap.putBoolean("altKey", (i10 & 2) != 0);
        writableMap.putBoolean("metaKey", (65536 & i10) != 0);
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: b */
    public void mo27464b(RCTEventEmitter rctEventEmitter) {
        Intrinsics.checkNotNullParameter(rctEventEmitter, "rctEventEmitter");
        if (this.f24943i == null) {
            ReactSoftExceptionLogger.logSoftException(f24941q, new IllegalStateException("Cannot dispatch a Pointer that has no MotionEvent; the PointerEvent has been recycled"));
            return;
        }
        if (this.f24946l == null) {
            this.f24946l = m27515A();
        }
        List<WritableMap> list = this.f24946l;
        if (list == null) {
            return;
        }
        boolean z10 = list.size() > 1;
        for (WritableMap writableMapCopy : list) {
            if (z10) {
                writableMapCopy = writableMapCopy.copy();
            }
            int iM27472m = m27472m();
            String str = this.f24944j;
            if (str == null) {
                Intrinsics.m34635t("_eventName");
                str = null;
            }
            rctEventEmitter.receiveEvent(iM27472m, str, writableMapCopy);
        }
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: c */
    public void mo27465c(RCTModernEventEmitter rctEventEmitter) {
        Intrinsics.checkNotNullParameter(rctEventEmitter, "rctEventEmitter");
        if (this.f24943i == null) {
            ReactSoftExceptionLogger.logSoftException(f24941q, new IllegalStateException("Cannot dispatch a Pointer that has no MotionEvent; the PointerEvent has been recycled"));
            return;
        }
        if (this.f24946l == null) {
            this.f24946l = m27515A();
        }
        List<WritableMap> list = this.f24946l;
        if (list == null) {
            return;
        }
        if (list == null) {
            throw new IllegalStateException("Required value was null.");
        }
        boolean z10 = list.size() > 1;
        for (WritableMap writableMapCopy : list) {
            if (z10) {
                writableMapCopy = writableMapCopy.copy();
            }
            WritableMap writableMap = writableMapCopy;
            int iM27470k = m27470k();
            int iM27472m = m27472m();
            String str = this.f24944j;
            String str2 = null;
            if (str == null) {
                Intrinsics.m34635t("_eventName");
                str = null;
            }
            short s10 = this.f24945k;
            boolean z11 = s10 != -1;
            String str3 = this.f24944j;
            if (str3 == null) {
                Intrinsics.m34635t("_eventName");
            } else {
                str2 = str3;
            }
            rctEventEmitter.receiveEvent(iM27470k, iM27472m, str, z11, s10, writableMap, C6473u.m27547c(str2), m27471l());
        }
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: f */
    public short mo18477f() {
        return this.f24945k;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: g */
    public AbstractC6457e.b mo27468g() {
        return (AbstractC6457e.b) this.f24949o.getValue();
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: j */
    public String mo4910j() {
        String str = this.f24944j;
        if (str != null) {
            return str;
        }
        Intrinsics.m34635t("_eventName");
        return null;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: u */
    public void mo21610u() {
        this.f24947m = null;
        this.f24946l = null;
        MotionEvent motionEvent = this.f24943i;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        this.f24943i = null;
        try {
            f24942r.mo4846a(this);
        } catch (IllegalStateException e10) {
            ReactSoftExceptionLogger.logSoftException(f24941q, e10);
        }
    }

    private C6472t() {
        this.f24945k = (short) -1;
        this.f24949o = AbstractC8202g.m35229b(EnumC8205j.NONE, new Function0() { // from class: f4.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C6472t.m27518D(this.f24938a);
            }
        });
    }
}
