package expo.modules.kotlin.views;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import p259V6.C2676d;
import p320a7.C3227b;
import p370e7.AbstractC6175g;
import p370e7.C6170b;
import p370e7.EnumC6181m;
import p523q7.InterfaceC8764W;
import p535r7.C8884d;
import p597w8.AbstractC9303a;

/* JADX INFO: renamed from: expo.modules.kotlin.views.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6319r {

    /* JADX INFO: renamed from: a */
    private final InterfaceC8064d f23984a;

    /* JADX INFO: renamed from: b */
    private final C8884d f23985b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC8764W f23986c;

    /* JADX INFO: renamed from: d */
    private String f23987d;

    /* JADX INFO: renamed from: e */
    private Map f23988e;

    /* JADX INFO: renamed from: f */
    private Function1 f23989f;

    /* JADX INFO: renamed from: g */
    private Function1 f23990g;

    /* JADX INFO: renamed from: h */
    private C6303b f23991h;

    /* JADX INFO: renamed from: i */
    private Map f23992i;

    /* JADX INFO: renamed from: j */
    private Map f23993j;

    public C6319r(InterfaceC8064d viewClass, C8884d viewType, InterfaceC8764W interfaceC8764W) {
        Intrinsics.checkNotNullParameter(viewClass, "viewClass");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        this.f23984a = viewClass;
        this.f23985b = viewType;
        this.f23986c = interfaceC8764W;
        String strMo2722l = viewClass.mo2722l();
        if (strMo2722l == null) {
            strMo2722l = AbstractC9303a.m39842b(viewClass).getSimpleName();
            Intrinsics.checkNotNullExpressionValue(strMo2722l, "getSimpleName(...)");
        }
        this.f23987d = strMo2722l;
        this.f23988e = new LinkedHashMap();
        this.f23992i = new LinkedHashMap();
        this.f23993j = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: d */
    private final Function2 m26995d() {
        return new Function2() { // from class: expo.modules.kotlin.views.q
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C6319r.m26996e(this.f23983a, (Context) obj, (C2676d) obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final View m26996e(C6319r c6319r, Context context, C2676d appContext) {
        Constructor constructor;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Constructor constructor2 = null;
        try {
            constructor = AbstractC9303a.m39842b(c6319r.f23984a).getConstructor(Context.class, C2676d.class);
        } catch (NoSuchMethodException unused) {
            constructor = null;
        }
        if (constructor != null) {
            try {
                Object objNewInstance = constructor.newInstance(context, appContext);
                Intrinsics.m34619d(objNewInstance);
                return (View) objNewInstance;
            } catch (Throwable th) {
                return c6319r.m26997i(context, appContext, th);
            }
        }
        try {
            constructor2 = AbstractC9303a.m39842b(c6319r.f23984a).getConstructor(Context.class);
        } catch (NoSuchMethodException unused2) {
        }
        if (constructor2 != null) {
            try {
                Object objNewInstance2 = constructor2.newInstance(context);
                Intrinsics.m34619d(objNewInstance2);
                return (View) objNewInstance2;
            } catch (Throwable th2) {
                return c6319r.m26997i(context, appContext, th2);
            }
        }
        throw new IllegalStateException("Didn't find a correct constructor for " + c6319r.f23984a);
    }

    /* JADX INFO: renamed from: i */
    private final View m26997i(Context context, C2676d c2676d, Throwable th) {
        Log.e("ExpoModulesCore", "Couldn't create view of type " + this.f23984a, th);
        C3227b c3227bM10370r = c2676d.m10370r();
        if (c3227bM10370r != null) {
            CodedException unexpectedException = th instanceof CodedException ? (CodedException) th : null;
            if (unexpectedException == null) {
                unexpectedException = new UnexpectedException(th);
            }
            c3227bM10370r.m12542q(unexpectedException);
        }
        return ViewGroup.class.isAssignableFrom(AbstractC9303a.m39842b(this.f23984a)) ? new C6305d(context) : new C6306e(context);
    }

    /* JADX INFO: renamed from: b */
    public final void m26998b(String... callbacks) {
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        this.f23991h = new C6303b(callbacks);
    }

    /* JADX INFO: renamed from: c */
    public final C6321t m26999c() {
        Map map = this.f23992i;
        Map map2 = this.f23993j;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC7944L.m34329e(map2.size()));
        for (Map.Entry entry : map2.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((C6170b) entry.getValue()).m26474a());
        }
        Map mapO = AbstractC7944L.m34339o(map, linkedHashMap);
        Iterator it = mapO.entrySet().iterator();
        while (it.hasNext()) {
            AbstractC6175g abstractC6175g = (AbstractC6175g) ((Map.Entry) it.next()).getValue();
            abstractC6175g.m26485n(EnumC6181m.MAIN);
            abstractC6175g.m26473l(this.f23985b);
            abstractC6175g.m26472k(true);
        }
        return new C6321t(m26995d(), AbstractC9303a.m39842b(this.f23984a), this.f23988e, this.f23987d, this.f23989f, this.f23991h, null, this.f23990g, CollectionsKt.m34262T0(mapO.values()));
    }

    /* JADX INFO: renamed from: f */
    public final Map m27000f() {
        return this.f23992i;
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC8764W m27001g() {
        return this.f23986c;
    }

    /* JADX INFO: renamed from: h */
    public final Map m27002h() {
        return this.f23988e;
    }

    /* JADX INFO: renamed from: j */
    public final void m27003j(Function1 function1) {
        this.f23989f = function1;
    }

    /* JADX INFO: renamed from: k */
    public final void m27004k(Function1 function1) {
        this.f23990g = function1;
    }
}
