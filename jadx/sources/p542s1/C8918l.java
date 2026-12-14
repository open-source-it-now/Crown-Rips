package p542s1;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import p430j3.C7754a;

/* JADX INFO: renamed from: s1.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8918l implements InterfaceC8915i {

    /* JADX INFO: renamed from: s */
    private static C8918l f33344s;

    /* JADX INFO: renamed from: a */
    private final Object f33349a;

    /* JADX INFO: renamed from: b */
    private final Class f33350b;

    /* JADX INFO: renamed from: c */
    private final Class f33351c;

    /* JADX INFO: renamed from: d */
    private final Class f33352d;

    /* JADX INFO: renamed from: e */
    private final Class f33353e;

    /* JADX INFO: renamed from: f */
    private final Class f33354f;

    /* JADX INFO: renamed from: g */
    private final Class f33355g;

    /* JADX INFO: renamed from: h */
    private final Class f33356h;

    /* JADX INFO: renamed from: i */
    private final Method f33357i;

    /* JADX INFO: renamed from: j */
    private final Method f33358j;

    /* JADX INFO: renamed from: k */
    private final Method f33359k;

    /* JADX INFO: renamed from: l */
    private final Method f33360l;

    /* JADX INFO: renamed from: m */
    private final Method f33361m;

    /* JADX INFO: renamed from: n */
    private final Method f33362n;

    /* JADX INFO: renamed from: o */
    private final Method f33363o;

    /* JADX INFO: renamed from: p */
    private final C8926t f33364p;

    /* JADX INFO: renamed from: q */
    public static final b f33342q = new b(null);

    /* JADX INFO: renamed from: r */
    private static final String f33343r = C8918l.class.getCanonicalName();

    /* JADX INFO: renamed from: t */
    private static final AtomicBoolean f33345t = new AtomicBoolean(false);

    /* JADX INFO: renamed from: u */
    private static final Map f33346u = new ConcurrentHashMap();

    /* JADX INFO: renamed from: v */
    private static final Map f33347v = new ConcurrentHashMap();

    /* JADX INFO: renamed from: w */
    private static final Map f33348w = new ConcurrentHashMap();

    /* JADX INFO: renamed from: s1.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InvocationHandler {

        /* JADX INFO: renamed from: a */
        private final Runnable f33365a;

        public a(Runnable runnable) {
            this.f33365a = runnable;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method m10, Object[] objArr) {
            Method methodM38198d;
            if (C7754a.m33777c(this)) {
                return null;
            }
            try {
                Intrinsics.checkNotNullParameter(proxy, "proxy");
                Intrinsics.checkNotNullParameter(m10, "m");
                if (Intrinsics.m34617b(m10.getName(), "onBillingSetupFinished")) {
                    Object objO = objArr != null ? AbstractC7967j.m34460O(objArr, 0) : null;
                    Class clsM38195a = C8927u.m38195a("com.android.billingclient.api.BillingResult");
                    if (clsM38195a != null && (methodM38198d = C8927u.m38198d(clsM38195a, "getResponseCode", new Class[0])) != null && Intrinsics.m34617b(C8927u.m38199e(clsM38195a, methodM38198d, objO, new Object[0]), 0)) {
                        C8918l.f33342q.m38111g().set(true);
                        Runnable runnable = this.f33365a;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                } else {
                    String name = m10.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "m.name");
                    if (StringsKt.m35021v(name, "onBillingServiceDisconnected", false, 2, null)) {
                        C8918l.f33342q.m38111g().set(false);
                    }
                }
                return null;
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: s1.l$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private final Object m38105a(Context context, Class cls) {
            Object objM38199e;
            Object objM38199e2;
            Object objM38199e3;
            Class clsM38195a = C8927u.m38195a("com.android.billingclient.api.BillingClient$Builder");
            Class clsM38195a2 = C8927u.m38195a("com.android.billingclient.api.PurchasesUpdatedListener");
            if (clsM38195a != null && clsM38195a2 != null) {
                Method methodM38198d = C8927u.m38198d(cls, "newBuilder", Context.class);
                Method methodM38198d2 = C8927u.m38198d(clsM38195a, "enablePendingPurchases", new Class[0]);
                Method methodM38198d3 = C8927u.m38198d(clsM38195a, "setListener", clsM38195a2);
                Method methodM38198d4 = C8927u.m38198d(clsM38195a, "build", new Class[0]);
                if (methodM38198d == null || methodM38198d2 == null || methodM38198d3 == null || methodM38198d4 == null || (objM38199e = C8927u.m38199e(cls, methodM38198d, null, context)) == null || (objM38199e2 = C8927u.m38199e(clsM38195a, methodM38198d3, objM38199e, Proxy.newProxyInstance(clsM38195a2.getClassLoader(), new Class[]{clsM38195a2}, new d()))) == null || (objM38199e3 = C8927u.m38199e(clsM38195a, methodM38198d2, objM38199e2, new Object[0])) == null) {
                    return null;
                }
                return C8927u.m38199e(clsM38195a, methodM38198d4, objM38199e3, new Object[0]);
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        private final C8918l m38106b(Context context) {
            C8926t c8926tM38194b = C8926t.f33444g.m38194b();
            if (c8926tM38194b == null) {
                return null;
            }
            Class clsM38195a = C8927u.m38195a("com.android.billingclient.api.BillingClient");
            Class clsM38195a2 = C8927u.m38195a("com.android.billingclient.api.Purchase");
            Class clsM38195a3 = C8927u.m38195a("com.android.billingclient.api.Purchase$PurchasesResult");
            Class clsM38195a4 = C8927u.m38195a("com.android.billingclient.api.SkuDetails");
            Class clsM38195a5 = C8927u.m38195a("com.android.billingclient.api.PurchaseHistoryRecord");
            Class clsM38195a6 = C8927u.m38195a("com.android.billingclient.api.SkuDetailsResponseListener");
            Class clsM38195a7 = C8927u.m38195a("com.android.billingclient.api.PurchaseHistoryResponseListener");
            if (clsM38195a == null || clsM38195a3 == null || clsM38195a2 == null || clsM38195a4 == null || clsM38195a6 == null || clsM38195a5 == null || clsM38195a7 == null) {
                Log.w(C8918l.m38095l(), "Failed to create Google Play billing library wrapper for in-app purchase auto-logging");
                return null;
            }
            Method methodM38198d = C8927u.m38198d(clsM38195a, "queryPurchases", String.class);
            Method methodM38198d2 = C8927u.m38198d(clsM38195a3, "getPurchasesList", new Class[0]);
            Method methodM38198d3 = C8927u.m38198d(clsM38195a2, "getOriginalJson", new Class[0]);
            Method methodM38198d4 = C8927u.m38198d(clsM38195a4, "getOriginalJson", new Class[0]);
            Method methodM38198d5 = C8927u.m38198d(clsM38195a5, "getOriginalJson", new Class[0]);
            Method methodM38198d6 = C8927u.m38198d(clsM38195a, "querySkuDetailsAsync", c8926tM38194b.m38192d(), clsM38195a6);
            Method methodM38198d7 = C8927u.m38198d(clsM38195a, "queryPurchaseHistoryAsync", String.class, clsM38195a7);
            if (methodM38198d == null || methodM38198d2 == null || methodM38198d3 == null || methodM38198d4 == null || methodM38198d5 == null || methodM38198d6 == null || methodM38198d7 == null) {
                Log.w(C8918l.m38095l(), "Failed to create Google Play billing library wrapper for in-app purchase auto-logging");
                return null;
            }
            Object objM38105a = m38105a(context, clsM38195a);
            if (objM38105a == null) {
                Log.w(C8918l.m38095l(), "Failed to build a Google Play billing library wrapper for in-app purchase auto-logging");
                return null;
            }
            C8918l.m38098o(new C8918l(objM38105a, clsM38195a, clsM38195a3, clsM38195a2, clsM38195a4, clsM38195a5, clsM38195a6, clsM38195a7, methodM38198d, methodM38198d2, methodM38198d3, methodM38198d4, methodM38198d5, methodM38198d6, methodM38198d7, c8926tM38194b, null));
            return C8918l.m38090g();
        }

        /* JADX INFO: renamed from: c */
        public final Map m38107c() {
            return C8918l.m38089f();
        }

        /* JADX INFO: renamed from: d */
        public final synchronized C8918l m38108d(Context context) {
            C8918l c8918lM38090g;
            Intrinsics.checkNotNullParameter(context, "context");
            c8918lM38090g = C8918l.m38090g();
            if (c8918lM38090g == null) {
                c8918lM38090g = m38106b(context);
            }
            return c8918lM38090g;
        }

        /* JADX INFO: renamed from: e */
        public final Map m38109e() {
            return C8918l.m38093j();
        }

        /* JADX INFO: renamed from: f */
        public final Map m38110f() {
            return C8918l.m38094k();
        }

        /* JADX INFO: renamed from: g */
        public final AtomicBoolean m38111g() {
            return C8918l.m38096m();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: s1.l$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public final class c implements InvocationHandler {

        /* JADX INFO: renamed from: a */
        private C8927u.b f33366a;

        /* JADX INFO: renamed from: b */
        private Runnable f33367b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C8918l f33368c;

        public c(C8918l c8918l, C8927u.b skuType, Runnable completionHandler) {
            Intrinsics.checkNotNullParameter(skuType, "skuType");
            Intrinsics.checkNotNullParameter(completionHandler, "completionHandler");
            this.f33368c = c8918l;
            this.f33366a = skuType;
            this.f33367b = completionHandler;
        }

        /* JADX INFO: renamed from: a */
        public void m38112a(Object proxy, Method method, Object[] objArr) {
            if (C7754a.m33777c(this)) {
                return;
            }
            try {
                Intrinsics.checkNotNullParameter(proxy, "proxy");
                Intrinsics.checkNotNullParameter(method, "method");
                if (Intrinsics.m34617b(method.getName(), "onPurchaseHistoryResponse")) {
                    Object objO = objArr != null ? AbstractC7967j.m34460O(objArr, 1) : null;
                    if (objO != null && (objO instanceof List)) {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = ((List) objO).iterator();
                        while (it.hasNext()) {
                            try {
                                Object objM38199e = C8927u.m38199e(C8918l.m38091h(this.f33368c), C8918l.m38087d(this.f33368c), it.next(), new Object[0]);
                                String str = objM38199e instanceof String ? (String) objM38199e : null;
                                if (str != null) {
                                    JSONObject jSONObject = new JSONObject(str);
                                    if (jSONObject.has("productId")) {
                                        String skuID = jSONObject.getString("productId");
                                        Intrinsics.checkNotNullExpressionValue(skuID, "skuID");
                                        arrayList.add(skuID);
                                        if (this.f33366a == C8927u.b.INAPP) {
                                            C8918l.f33342q.m38107c().put(skuID, jSONObject);
                                        } else {
                                            C8918l.f33342q.m38110f().put(skuID, jSONObject);
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        if (arrayList.isEmpty()) {
                            this.f33367b.run();
                        } else {
                            C8918l.m38097n(this.f33368c, this.f33366a, arrayList, this.f33367b);
                        }
                    }
                }
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Method method, Object[] objArr) {
            if (C7754a.m33777c(this)) {
                return null;
            }
            try {
                m38112a(obj, method, objArr);
                return Unit.f30640a;
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: s1.l$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements InvocationHandler {
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method m10, Object[] objArr) {
            if (C7754a.m33777c(this)) {
                return null;
            }
            try {
                Intrinsics.checkNotNullParameter(proxy, "proxy");
                Intrinsics.checkNotNullParameter(m10, "m");
                return null;
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: s1.l$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public final class e implements InvocationHandler {

        /* JADX INFO: renamed from: a */
        private Runnable f33369a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C8918l f33370b;

        public e(C8918l c8918l, Runnable completionHandler) {
            Intrinsics.checkNotNullParameter(completionHandler, "completionHandler");
            this.f33370b = c8918l;
            this.f33369a = completionHandler;
        }

        /* JADX INFO: renamed from: a */
        public void m38113a(Object proxy, Method m10, Object[] objArr) {
            if (C7754a.m33777c(this)) {
                return;
            }
            try {
                Intrinsics.checkNotNullParameter(proxy, "proxy");
                Intrinsics.checkNotNullParameter(m10, "m");
                if (Intrinsics.m34617b(m10.getName(), "onSkuDetailsResponse")) {
                    Object objO = objArr != null ? AbstractC7967j.m34460O(objArr, 1) : null;
                    if (objO != null && (objO instanceof List)) {
                        Iterator it = ((List) objO).iterator();
                        while (it.hasNext()) {
                            try {
                                Object objM38199e = C8927u.m38199e(C8918l.m38092i(this.f33370b), C8918l.m38088e(this.f33370b), it.next(), new Object[0]);
                                String str = objM38199e instanceof String ? (String) objM38199e : null;
                                if (str != null) {
                                    JSONObject jSONObject = new JSONObject(str);
                                    if (jSONObject.has("productId")) {
                                        String skuID = jSONObject.getString("productId");
                                        Map mapM38109e = C8918l.f33342q.m38109e();
                                        Intrinsics.checkNotNullExpressionValue(skuID, "skuID");
                                        mapM38109e.put(skuID, jSONObject);
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        this.f33369a.run();
                    }
                }
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Method method, Object[] objArr) {
            if (C7754a.m33777c(this)) {
                return null;
            }
            try {
                m38113a(obj, method, objArr);
                return Unit.f30640a;
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
                return null;
            }
        }
    }

    public /* synthetic */ C8918l(Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, C8926t c8926t, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, cls, cls2, cls3, cls4, cls5, cls6, cls7, method, method2, method3, method4, method5, method6, method7, c8926t);
    }

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ Method m38087d(C8918l c8918l) {
        if (C7754a.m33777c(C8918l.class)) {
            return null;
        }
        try {
            return c8918l.f33361m;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8918l.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ Method m38088e(C8918l c8918l) {
        if (C7754a.m33777c(C8918l.class)) {
            return null;
        }
        try {
            return c8918l.f33360l;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8918l.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ Map m38089f() {
        if (C7754a.m33777c(C8918l.class)) {
            return null;
        }
        try {
            return f33346u;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8918l.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ C8918l m38090g() {
        if (C7754a.m33777c(C8918l.class)) {
            return null;
        }
        try {
            return f33344s;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8918l.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ Class m38091h(C8918l c8918l) {
        if (C7754a.m33777c(C8918l.class)) {
            return null;
        }
        try {
            return c8918l.f33354f;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8918l.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ Class m38092i(C8918l c8918l) {
        if (C7754a.m33777c(C8918l.class)) {
            return null;
        }
        try {
            return c8918l.f33353e;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8918l.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ Map m38093j() {
        if (C7754a.m33777c(C8918l.class)) {
            return null;
        }
        try {
            return f33348w;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8918l.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ Map m38094k() {
        if (C7754a.m33777c(C8918l.class)) {
            return null;
        }
        try {
            return f33347v;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8918l.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ String m38095l() {
        if (C7754a.m33777c(C8918l.class)) {
            return null;
        }
        try {
            return f33343r;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8918l.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ AtomicBoolean m38096m() {
        if (C7754a.m33777c(C8918l.class)) {
            return null;
        }
        try {
            return f33345t;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8918l.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ void m38097n(C8918l c8918l, C8927u.b bVar, List list, Runnable runnable) {
        if (C7754a.m33777c(C8918l.class)) {
            return;
        }
        try {
            c8918l.m38101s(bVar, list, runnable);
        } catch (Throwable th) {
            C7754a.m33776b(th, C8918l.class);
        }
    }

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ void m38098o(C8918l c8918l) {
        if (C7754a.m33777c(C8918l.class)) {
            return;
        }
        try {
            f33344s = c8918l;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8918l.class);
        }
    }

    /* JADX INFO: renamed from: p */
    private final void m38099p(Runnable runnable) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            if (f33345t.get()) {
                runnable.run();
            } else {
                m38103u(runnable);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final void m38100r(C8918l this$0, C8927u.b productType, Runnable completionHandler) {
        if (C7754a.m33777c(C8918l.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(productType, "$productType");
            Intrinsics.checkNotNullParameter(completionHandler, "$completionHandler");
            C8927u.m38199e(this$0.f33350b, this$0.f33363o, this$0.m38104q(), productType.m38203b(), Proxy.newProxyInstance(this$0.f33356h.getClassLoader(), new Class[]{this$0.f33356h}, new c(this$0, productType, completionHandler)));
        } catch (Throwable th) {
            C7754a.m33776b(th, C8918l.class);
        }
    }

    /* JADX INFO: renamed from: s */
    private final void m38101s(final C8927u.b bVar, final List list, final Runnable runnable) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            m38099p(new Runnable() { // from class: s1.k
                @Override // java.lang.Runnable
                public final void run() {
                    C8918l.m38102t(this.f33338a, runnable, bVar, list);
                }
            });
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final void m38102t(C8918l this$0, Runnable completionHandler, C8927u.b skuType, List skuIDs) {
        if (C7754a.m33777c(C8918l.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(completionHandler, "$completionHandler");
            Intrinsics.checkNotNullParameter(skuType, "$skuType");
            Intrinsics.checkNotNullParameter(skuIDs, "$skuIDs");
            Object objNewProxyInstance = Proxy.newProxyInstance(this$0.f33355g.getClassLoader(), new Class[]{this$0.f33355g}, new e(this$0, completionHandler));
            C8927u.m38199e(this$0.f33350b, this$0.f33362n, this$0.m38104q(), this$0.f33364p.m38191c(skuType, skuIDs), objNewProxyInstance);
        } catch (Throwable th) {
            C7754a.m33776b(th, C8918l.class);
        }
    }

    /* JADX INFO: renamed from: u */
    private final void m38103u(Runnable runnable) {
        Method methodM38198d;
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Class clsM38195a = C8927u.m38195a("com.android.billingclient.api.BillingClientStateListener");
            if (clsM38195a == null || (methodM38198d = C8927u.m38198d(this.f33350b, "startConnection", clsM38195a)) == null) {
                return;
            }
            C8927u.m38199e(this.f33350b, methodM38198d, m38104q(), Proxy.newProxyInstance(clsM38195a.getClassLoader(), new Class[]{clsM38195a}, new a(runnable)));
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    @Override // p542s1.InterfaceC8915i
    /* JADX INFO: renamed from: a */
    public void mo38084a(final C8927u.b productType, final Runnable completionHandler) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(productType, "productType");
            Intrinsics.checkNotNullParameter(completionHandler, "completionHandler");
            m38099p(new Runnable() { // from class: s1.j
                @Override // java.lang.Runnable
                public final void run() {
                    C8918l.m38100r(this.f33335a, productType, completionHandler);
                }
            });
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: q */
    public Object m38104q() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            return this.f33349a;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    private C8918l(Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, C8926t c8926t) {
        this.f33349a = obj;
        this.f33350b = cls;
        this.f33351c = cls2;
        this.f33352d = cls3;
        this.f33353e = cls4;
        this.f33354f = cls5;
        this.f33355g = cls6;
        this.f33356h = cls7;
        this.f33357i = method;
        this.f33358j = method2;
        this.f33359k = method3;
        this.f33360l = method4;
        this.f33361m = method5;
        this.f33362n = method6;
        this.f33363o = method7;
        this.f33364p = c8926t;
    }
}
