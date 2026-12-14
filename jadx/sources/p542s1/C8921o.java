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
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.json.JSONObject;
import p430j3.C7754a;

/* JADX INFO: renamed from: s1.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8921o implements InterfaceC8915i {

    /* JADX INFO: renamed from: Q */
    private static C8921o f33381Q;

    /* JADX INFO: renamed from: A */
    private final Method f33385A;

    /* JADX INFO: renamed from: B */
    private final Method f33386B;

    /* JADX INFO: renamed from: C */
    private final Method f33387C;

    /* JADX INFO: renamed from: D */
    private final Method f33388D;

    /* JADX INFO: renamed from: E */
    private final Method f33389E;

    /* JADX INFO: renamed from: F */
    private final Method f33390F;

    /* JADX INFO: renamed from: G */
    private final Method f33391G;

    /* JADX INFO: renamed from: H */
    private final Method f33392H;

    /* JADX INFO: renamed from: I */
    private final Method f33393I;

    /* JADX INFO: renamed from: J */
    private final Method f33394J;

    /* JADX INFO: renamed from: K */
    private final Method f33395K;

    /* JADX INFO: renamed from: L */
    private final Method f33396L;

    /* JADX INFO: renamed from: M */
    private final Method f33397M;

    /* JADX INFO: renamed from: a */
    private final Object f33398a;

    /* JADX INFO: renamed from: b */
    private final Class f33399b;

    /* JADX INFO: renamed from: c */
    private final Class f33400c;

    /* JADX INFO: renamed from: d */
    private final Class f33401d;

    /* JADX INFO: renamed from: e */
    private final Class f33402e;

    /* JADX INFO: renamed from: f */
    private final Class f33403f;

    /* JADX INFO: renamed from: g */
    private final Class f33404g;

    /* JADX INFO: renamed from: h */
    private final Class f33405h;

    /* JADX INFO: renamed from: i */
    private final Class f33406i;

    /* JADX INFO: renamed from: j */
    private final Class f33407j;

    /* JADX INFO: renamed from: k */
    private final Class f33408k;

    /* JADX INFO: renamed from: l */
    private final Class f33409l;

    /* JADX INFO: renamed from: m */
    private final Class f33410m;

    /* JADX INFO: renamed from: n */
    private final Class f33411n;

    /* JADX INFO: renamed from: o */
    private final Class f33412o;

    /* JADX INFO: renamed from: p */
    private final Class f33413p;

    /* JADX INFO: renamed from: q */
    private final Class f33414q;

    /* JADX INFO: renamed from: r */
    private final Class f33415r;

    /* JADX INFO: renamed from: s */
    private final Method f33416s;

    /* JADX INFO: renamed from: t */
    private final Method f33417t;

    /* JADX INFO: renamed from: u */
    private final Method f33418u;

    /* JADX INFO: renamed from: v */
    private final Method f33419v;

    /* JADX INFO: renamed from: w */
    private final Method f33420w;

    /* JADX INFO: renamed from: x */
    private final Method f33421x;

    /* JADX INFO: renamed from: y */
    private final Method f33422y;

    /* JADX INFO: renamed from: z */
    private final Method f33423z;

    /* JADX INFO: renamed from: N */
    public static final a f33378N = new a(null);

    /* JADX INFO: renamed from: O */
    private static final String f33379O = C8921o.class.getCanonicalName();

    /* JADX INFO: renamed from: P */
    private static final AtomicBoolean f33380P = new AtomicBoolean(false);

    /* JADX INFO: renamed from: R */
    private static final Map f33382R = new ConcurrentHashMap();

    /* JADX INFO: renamed from: S */
    private static final Map f33383S = new ConcurrentHashMap();

    /* JADX INFO: renamed from: T */
    private static final Map f33384T = new ConcurrentHashMap();

    /* JADX INFO: renamed from: s1.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InvocationHandler {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private final Object m38141a(Context context, Class cls, Class cls2, Class cls3) {
            Object objM38199e;
            Method methodM38198d = C8927u.m38198d(cls, "newBuilder", Context.class);
            Method methodM38198d2 = C8927u.m38198d(cls2, "setListener", cls3);
            Method methodM38198d3 = C8927u.m38198d(cls2, "enablePendingPurchases", new Class[0]);
            Method methodM38198d4 = C8927u.m38198d(cls2, "build", new Class[0]);
            if (methodM38198d4 == null || methodM38198d2 == null || methodM38198d == null || methodM38198d3 == null || (objM38199e = C8927u.m38199e(cls2, methodM38198d2, C8927u.m38199e(cls, methodM38198d, null, context), Proxy.newProxyInstance(cls3.getClassLoader(), new Class[]{cls3}, this))) == null) {
                return null;
            }
            return C8927u.m38199e(cls2, methodM38198d4, C8927u.m38199e(cls2, methodM38198d3, objM38199e, new Object[0]), new Object[0]);
        }

        /* JADX INFO: renamed from: b */
        private final C8921o m38142b(Context context) {
            Class clsM38195a = C8927u.m38195a("com.android.billingclient.api.BillingClient");
            Class clsM38195a2 = C8927u.m38195a("com.android.billingclient.api.Purchase");
            Class clsM38195a3 = C8927u.m38195a("com.android.billingclient.api.ProductDetails");
            Class clsM38195a4 = C8927u.m38195a("com.android.billingclient.api.PurchaseHistoryRecord");
            Class clsM38195a5 = C8927u.m38195a("com.android.billingclient.api.QueryProductDetailsParams$Product");
            Class clsM38195a6 = C8927u.m38195a("com.android.billingclient.api.BillingResult");
            Class clsM38195a7 = C8927u.m38195a("com.android.billingclient.api.QueryProductDetailsParams");
            Class clsM38195a8 = C8927u.m38195a("com.android.billingclient.api.QueryPurchaseHistoryParams");
            Class clsM38195a9 = C8927u.m38195a("com.android.billingclient.api.QueryPurchasesParams");
            Class clsM38195a10 = C8927u.m38195a("com.android.billingclient.api.QueryProductDetailsParams$Builder");
            Class clsM38195a11 = C8927u.m38195a("com.android.billingclient.api.QueryPurchaseHistoryParams$Builder");
            Class clsM38195a12 = C8927u.m38195a("com.android.billingclient.api.QueryPurchasesParams$Builder");
            Class clsM38195a13 = C8927u.m38195a("com.android.billingclient.api.QueryProductDetailsParams$Product$Builder");
            Class clsM38195a14 = C8927u.m38195a("com.android.billingclient.api.BillingClient$Builder");
            Class clsM38195a15 = C8927u.m38195a("com.android.billingclient.api.PurchasesUpdatedListener");
            Class clsM38195a16 = C8927u.m38195a("com.android.billingclient.api.BillingClientStateListener");
            Class clsM38195a17 = C8927u.m38195a("com.android.billingclient.api.ProductDetailsResponseListener");
            Class clsM38195a18 = C8927u.m38195a("com.android.billingclient.api.PurchasesResponseListener");
            Class clsM38195a19 = C8927u.m38195a("com.android.billingclient.api.PurchaseHistoryResponseListener");
            if (clsM38195a == null || clsM38195a2 == null || clsM38195a3 == null || clsM38195a4 == null || clsM38195a5 == null || clsM38195a6 == null || clsM38195a7 == null || clsM38195a8 == null || clsM38195a9 == null || clsM38195a10 == null || clsM38195a11 == null || clsM38195a12 == null || clsM38195a13 == null || clsM38195a14 == null || clsM38195a15 == null || clsM38195a16 == null || clsM38195a17 == null || clsM38195a18 == null || clsM38195a19 == null) {
                Log.w(C8921o.m38122h(), "Failed to create Google Play billing library wrapper for in-app purchase auto-logging");
                return null;
            }
            Method methodM38198d = C8927u.m38198d(clsM38195a, "queryPurchasesAsync", clsM38195a9, clsM38195a18);
            Method methodM38198d2 = C8927u.m38198d(clsM38195a9, "newBuilder", new Class[0]);
            Method methodM38198d3 = C8927u.m38198d(clsM38195a12, "build", new Class[0]);
            Method methodM38198d4 = C8927u.m38198d(clsM38195a12, "setProductType", String.class);
            Method methodM38198d5 = C8927u.m38198d(clsM38195a2, "getOriginalJson", new Class[0]);
            Method methodM38198d6 = C8927u.m38198d(clsM38195a, "queryPurchaseHistoryAsync", clsM38195a8, clsM38195a19);
            Method methodM38198d7 = C8927u.m38198d(clsM38195a8, "newBuilder", new Class[0]);
            Method methodM38198d8 = C8927u.m38198d(clsM38195a11, "build", new Class[0]);
            Method methodM38198d9 = C8927u.m38198d(clsM38195a11, "setProductType", String.class);
            Method methodM38198d10 = C8927u.m38198d(clsM38195a4, "getOriginalJson", new Class[0]);
            Method methodM38198d11 = C8927u.m38198d(clsM38195a, "queryProductDetailsAsync", clsM38195a7, clsM38195a17);
            Method methodM38198d12 = C8927u.m38198d(clsM38195a7, "newBuilder", new Class[0]);
            Method methodM38198d13 = C8927u.m38198d(clsM38195a10, "build", new Class[0]);
            Method methodM38198d14 = C8927u.m38198d(clsM38195a10, "setProductList", List.class);
            Method methodM38198d15 = C8927u.m38198d(clsM38195a5, "newBuilder", new Class[0]);
            Method methodM38198d16 = C8927u.m38198d(clsM38195a13, "build", new Class[0]);
            Method methodM38198d17 = C8927u.m38198d(clsM38195a13, "setProductId", String.class);
            Method methodM38198d18 = C8927u.m38198d(clsM38195a13, "setProductType", String.class);
            Method methodM38198d19 = C8927u.m38198d(clsM38195a3, "toString", new Class[0]);
            Method methodM38198d20 = C8927u.m38198d(clsM38195a, "startConnection", clsM38195a16);
            Method methodM38198d21 = C8927u.m38198d(clsM38195a6, "getResponseCode", new Class[0]);
            if (methodM38198d == null || methodM38198d2 == null || methodM38198d3 == null || methodM38198d4 == null || methodM38198d5 == null || methodM38198d6 == null || methodM38198d7 == null || methodM38198d8 == null || methodM38198d9 == null || methodM38198d10 == null || methodM38198d11 == null || methodM38198d12 == null || methodM38198d13 == null || methodM38198d14 == null || methodM38198d15 == null || methodM38198d16 == null || methodM38198d17 == null || methodM38198d18 == null || methodM38198d19 == null || methodM38198d20 == null || methodM38198d21 == null) {
                Log.w(C8921o.m38122h(), "Failed to create Google Play billing library wrapper for in-app purchase auto-logging");
                return null;
            }
            Object objM38141a = m38141a(context, clsM38195a, clsM38195a14, clsM38195a15);
            if (objM38141a == null) {
                Log.w(C8921o.m38122h(), "Failed to build a Google Play billing library wrapper for in-app purchase auto-logging");
                return null;
            }
            C8921o.m38128n(new C8921o(objM38141a, clsM38195a, clsM38195a2, clsM38195a3, clsM38195a4, clsM38195a5, clsM38195a6, clsM38195a7, clsM38195a8, clsM38195a9, clsM38195a10, clsM38195a11, clsM38195a12, clsM38195a13, clsM38195a16, clsM38195a17, clsM38195a18, clsM38195a19, methodM38198d, methodM38198d2, methodM38198d3, methodM38198d4, methodM38198d5, methodM38198d6, methodM38198d7, methodM38198d8, methodM38198d9, methodM38198d10, methodM38198d11, methodM38198d12, methodM38198d13, methodM38198d14, methodM38198d15, methodM38198d16, methodM38198d17, methodM38198d18, methodM38198d19, methodM38198d20, methodM38198d21, null));
            return C8921o.m38119e();
        }

        /* JADX INFO: renamed from: c */
        public final Map m38143c() {
            return C8921o.m38118d();
        }

        /* JADX INFO: renamed from: d */
        public final synchronized C8921o m38144d(Context context) {
            C8921o c8921oM38119e;
            Intrinsics.checkNotNullParameter(context, "context");
            c8921oM38119e = C8921o.m38119e();
            if (c8921oM38119e == null) {
                c8921oM38119e = m38142b(context);
            }
            return c8921oM38119e;
        }

        /* JADX INFO: renamed from: e */
        public final Map m38145e() {
            return C8921o.m38120f();
        }

        /* JADX INFO: renamed from: f */
        public final Map m38146f() {
            return C8921o.m38121g();
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method m10, Object[] objArr) {
            Intrinsics.checkNotNullParameter(proxy, "proxy");
            Intrinsics.checkNotNullParameter(m10, "m");
            return null;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: s1.o$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public final class b implements InvocationHandler {

        /* JADX INFO: renamed from: a */
        private Object[] f33424a;

        public b(Object[] objArr) {
            this.f33424a = objArr;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method m10, Object[] objArr) {
            Intrinsics.checkNotNullParameter(proxy, "proxy");
            Intrinsics.checkNotNullParameter(m10, "m");
            String name = m10.getName();
            if (name == null) {
                return null;
            }
            switch (name.hashCode()) {
                case -1642587947:
                    if (name.equals("onPurchaseHistoryResponse")) {
                        C8921o.m38126l(C8921o.this, this.f33424a, objArr);
                        break;
                    }
                    break;
                case -1599362358:
                    if (name.equals("onQueryPurchasesResponse")) {
                        C8921o.m38127m(C8921o.this, this.f33424a, objArr);
                        break;
                    }
                    break;
                case -79406125:
                    if (name.equals("onBillingSetupFinished")) {
                        C8921o.m38124j(C8921o.this, this.f33424a, objArr);
                        break;
                    }
                    break;
                case 1227540564:
                    if (name.equals("onBillingServiceDisconnected")) {
                        C8921o.m38123i(C8921o.this, this.f33424a, objArr);
                        break;
                    }
                    break;
                case 1940131955:
                    if (name.equals("onProductDetailsResponse")) {
                        C8921o.m38125k(C8921o.this, this.f33424a, objArr);
                        break;
                    }
                    break;
            }
            return null;
        }
    }

    public /* synthetic */ C8921o(Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Class cls8, Class cls9, Class cls10, Class cls11, Class cls12, Class cls13, Class cls14, Class cls15, Class cls16, Class cls17, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, Method method8, Method method9, Method method10, Method method11, Method method12, Method method13, Method method14, Method method15, Method method16, Method method17, Method method18, Method method19, Method method20, Method method21, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, cls, cls2, cls3, cls4, cls5, cls6, cls7, cls8, cls9, cls10, cls11, cls12, cls13, cls14, cls15, cls16, cls17, method, method2, method3, method4, method5, method6, method7, method8, method9, method10, method11, method12, method13, method14, method15, method16, method17, method18, method19, method20, method21);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final void m38114A(C8921o this$0, C8927u.b productType, Runnable completionHandler) {
        if (C7754a.m33777c(C8921o.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(productType, "$productType");
            Intrinsics.checkNotNullParameter(completionHandler, "$completionHandler");
            C8927u.m38199e(this$0.f33399b, this$0.f33421x, this$0.m38139p(), this$0.m38131s(productType), Proxy.newProxyInstance(this$0.f33415r.getClassLoader(), new Class[]{this$0.f33415r}, this$0.new b(new Object[]{productType, completionHandler})));
        } catch (Throwable th) {
            C7754a.m33776b(th, C8921o.class);
        }
    }

    /* JADX INFO: renamed from: B */
    private final void m38115B(Runnable runnable) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            C8927u.m38199e(this.f33399b, this.f33396L, m38139p(), Proxy.newProxyInstance(this.f33412o.getClassLoader(), new Class[]{this.f33412o}, new b(new Object[]{runnable})));
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ Map m38118d() {
        if (C7754a.m33777c(C8921o.class)) {
            return null;
        }
        try {
            return f33382R;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8921o.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ C8921o m38119e() {
        if (C7754a.m33777c(C8921o.class)) {
            return null;
        }
        try {
            return f33381Q;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8921o.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ Map m38120f() {
        if (C7754a.m33777c(C8921o.class)) {
            return null;
        }
        try {
            return f33384T;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8921o.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ Map m38121g() {
        if (C7754a.m33777c(C8921o.class)) {
            return null;
        }
        try {
            return f33383S;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8921o.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ String m38122h() {
        if (C7754a.m33777c(C8921o.class)) {
            return null;
        }
        try {
            return f33379O;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8921o.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ void m38123i(C8921o c8921o, Object[] objArr, Object[] objArr2) {
        if (C7754a.m33777c(C8921o.class)) {
            return;
        }
        try {
            c8921o.m38132t(objArr, objArr2);
        } catch (Throwable th) {
            C7754a.m33776b(th, C8921o.class);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ void m38124j(C8921o c8921o, Object[] objArr, Object[] objArr2) {
        if (C7754a.m33777c(C8921o.class)) {
            return;
        }
        try {
            c8921o.m38133u(objArr, objArr2);
        } catch (Throwable th) {
            C7754a.m33776b(th, C8921o.class);
        }
    }

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ void m38125k(C8921o c8921o, Object[] objArr, Object[] objArr2) {
        if (C7754a.m33777c(C8921o.class)) {
            return;
        }
        try {
            c8921o.m38134v(objArr, objArr2);
        } catch (Throwable th) {
            C7754a.m33776b(th, C8921o.class);
        }
    }

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ void m38126l(C8921o c8921o, Object[] objArr, Object[] objArr2) {
        if (C7754a.m33777c(C8921o.class)) {
            return;
        }
        try {
            c8921o.m38135w(objArr, objArr2);
        } catch (Throwable th) {
            C7754a.m33776b(th, C8921o.class);
        }
    }

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ void m38127m(C8921o c8921o, Object[] objArr, Object[] objArr2) {
        if (C7754a.m33777c(C8921o.class)) {
            return;
        }
        try {
            c8921o.m38136x(objArr, objArr2);
        } catch (Throwable th) {
            C7754a.m33776b(th, C8921o.class);
        }
    }

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ void m38128n(C8921o c8921o) {
        if (C7754a.m33777c(C8921o.class)) {
            return;
        }
        try {
            f33381Q = c8921o;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8921o.class);
        }
    }

    /* JADX INFO: renamed from: o */
    private final void m38129o(Runnable runnable) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            if (f33380P.get()) {
                runnable.run();
            } else {
                m38115B(runnable);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: r */
    private final Object m38130r(C8927u.b bVar, List list) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            if (list.isEmpty()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Object objM38199e = C8927u.m38199e(this.f33411n, this.f33392H, C8927u.m38199e(this.f33411n, this.f33394J, C8927u.m38199e(this.f33411n, this.f33393I, C8927u.m38199e(this.f33403f, this.f33391G, null, new Object[0]), str), bVar.m38203b()), new Object[0]);
                if (objM38199e != null) {
                    arrayList.add(objM38199e);
                }
            }
            return C8927u.m38199e(this.f33408k, this.f33389E, C8927u.m38199e(this.f33408k, this.f33390F, C8927u.m38199e(this.f33405h, this.f33388D, null, new Object[0]), arrayList), new Object[0]);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: s */
    private final Object m38131s(C8927u.b bVar) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            return C8927u.m38199e(this.f33409l, this.f33423z, C8927u.m38199e(this.f33409l, this.f33385A, C8927u.m38199e(this.f33406i, this.f33422y, null, new Object[0]), bVar.m38203b()), new Object[0]);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    private final void m38132t(Object[] objArr, Object[] objArr2) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            f33380P.set(false);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: u */
    private final void m38133u(Object[] objArr, Object[] objArr2) {
        Runnable runnable;
        if (C7754a.m33777c(this) || objArr2 == null) {
            return;
        }
        try {
            if (objArr2.length == 0) {
                return;
            }
            if (Intrinsics.m34617b(C8927u.m38199e(this.f33404g, this.f33397M, objArr2[0], new Object[0]), 0)) {
                f33380P.set(true);
                if (objArr != null && objArr.length != 0) {
                    Object obj = objArr[0];
                    if (!(obj instanceof Runnable) || (runnable = (Runnable) obj) == null) {
                        return;
                    }
                    runnable.run();
                }
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: v */
    private final void m38134v(Object[] objArr, Object[] objArr2) {
        Object objO;
        String strM38140q;
        if (C7754a.m33777c(this)) {
            return;
        }
        if (objArr != null) {
            try {
                objO = AbstractC7967j.m34460O(objArr, 0);
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
                return;
            }
        } else {
            objO = null;
        }
        Object objO2 = objArr2 != null ? AbstractC7967j.m34460O(objArr2, 1) : null;
        if (objO2 != null && (objO2 instanceof List)) {
            Iterator it = ((List) objO2).iterator();
            while (it.hasNext()) {
                try {
                    Object objM38199e = C8927u.m38199e(this.f33401d, this.f33395K, it.next(), new Object[0]);
                    String str = objM38199e instanceof String ? (String) objM38199e : null;
                    if (str != null && (strM38140q = m38140q(str)) != null) {
                        JSONObject jSONObject = new JSONObject(strM38140q);
                        if (jSONObject.has("productId")) {
                            String productId = jSONObject.getString("productId");
                            Map map = f33384T;
                            Intrinsics.checkNotNullExpressionValue(productId, "productId");
                            map.put(productId, jSONObject);
                        }
                    }
                } catch (Exception unused) {
                }
            }
            if (objO == null || !(objO instanceof Runnable)) {
                return;
            }
            ((Runnable) objO).run();
        }
    }

    /* JADX INFO: renamed from: w */
    private final void m38135w(Object[] objArr, Object[] objArr2) {
        Object objO;
        if (C7754a.m33777c(this)) {
            return;
        }
        if (objArr != null) {
            try {
                objO = AbstractC7967j.m34460O(objArr, 0);
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
                return;
            }
        } else {
            objO = null;
        }
        if (objO != null && (objO instanceof C8927u.b)) {
            Object objO2 = AbstractC7967j.m34460O(objArr, 1);
            if (objO2 instanceof Runnable) {
                Object objO3 = objArr2 != null ? AbstractC7967j.m34460O(objArr2, 1) : null;
                if (objO3 != null && (objO3 instanceof List)) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = ((List) objO3).iterator();
                    while (it.hasNext()) {
                        try {
                            Object objM38199e = C8927u.m38199e(this.f33402e, this.f33386B, it.next(), new Object[0]);
                            String str = objM38199e instanceof String ? (String) objM38199e : null;
                            if (str != null) {
                                JSONObject jSONObject = new JSONObject(str);
                                if (jSONObject.has("productId")) {
                                    String productId = jSONObject.getString("productId");
                                    if (!f33384T.containsKey(productId)) {
                                        Intrinsics.checkNotNullExpressionValue(productId, "productId");
                                        arrayList.add(productId);
                                    }
                                    if (objO == C8927u.b.INAPP) {
                                        Map map = f33382R;
                                        Intrinsics.checkNotNullExpressionValue(productId, "productId");
                                        map.put(productId, jSONObject);
                                    } else {
                                        Map map2 = f33383S;
                                        Intrinsics.checkNotNullExpressionValue(productId, "productId");
                                        map2.put(productId, jSONObject);
                                    }
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                    if (arrayList.isEmpty()) {
                        ((Runnable) objO2).run();
                    } else {
                        m38137y((C8927u.b) objO, arrayList, (Runnable) objO2);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: x */
    private final void m38136x(Object[] objArr, Object[] objArr2) {
        Object objO;
        if (C7754a.m33777c(this)) {
            return;
        }
        if (objArr != null) {
            try {
                objO = AbstractC7967j.m34460O(objArr, 0);
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
                return;
            }
        } else {
            objO = null;
        }
        if (objO != null && (objO instanceof C8927u.b)) {
            Object objO2 = AbstractC7967j.m34460O(objArr, 1);
            if (objO2 instanceof Runnable) {
                Object objO3 = objArr2 != null ? AbstractC7967j.m34460O(objArr2, 1) : null;
                if (objO3 != null && (objO3 instanceof List)) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = ((List) objO3).iterator();
                    while (it.hasNext()) {
                        Object objM38199e = C8927u.m38199e(this.f33400c, this.f33420w, it.next(), new Object[0]);
                        String str = objM38199e instanceof String ? (String) objM38199e : null;
                        if (str != null) {
                            JSONObject jSONObject = new JSONObject(str);
                            if (jSONObject.has("productId")) {
                                String productId = jSONObject.getString("productId");
                                if (!f33384T.containsKey(productId)) {
                                    Intrinsics.checkNotNullExpressionValue(productId, "productId");
                                    arrayList.add(productId);
                                }
                                if (objO == C8927u.b.INAPP) {
                                    Map map = f33382R;
                                    Intrinsics.checkNotNullExpressionValue(productId, "productId");
                                    map.put(productId, jSONObject);
                                } else {
                                    Map map2 = f33383S;
                                    Intrinsics.checkNotNullExpressionValue(productId, "productId");
                                    map2.put(productId, jSONObject);
                                }
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        ((Runnable) objO2).run();
                    } else {
                        m38137y((C8927u.b) objO, arrayList, (Runnable) objO2);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: y */
    private final void m38137y(final C8927u.b bVar, final List list, final Runnable runnable) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            m38129o(new Runnable() { // from class: s1.n
                @Override // java.lang.Runnable
                public final void run() {
                    C8921o.m38138z(this.f33374a, runnable, bVar, list);
                }
            });
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final void m38138z(C8921o this$0, Runnable completionHandler, C8927u.b productType, List productIds) {
        if (C7754a.m33777c(C8921o.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(completionHandler, "$completionHandler");
            Intrinsics.checkNotNullParameter(productType, "$productType");
            Intrinsics.checkNotNullParameter(productIds, "$productIds");
            Object objNewProxyInstance = Proxy.newProxyInstance(this$0.f33413p.getClassLoader(), new Class[]{this$0.f33413p}, this$0.new b(new Object[]{completionHandler}));
            Object objM38130r = this$0.m38130r(productType, productIds);
            if (objM38130r != null) {
                C8927u.m38199e(this$0.f33399b, this$0.f33387C, this$0.m38139p(), objM38130r, objNewProxyInstance);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C8921o.class);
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
            m38129o(new Runnable() { // from class: s1.m
                @Override // java.lang.Runnable
                public final void run() {
                    C8921o.m38114A(this.f33371a, productType, completionHandler);
                }
            });
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: p */
    public Object m38139p() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            return this.f33398a;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: q */
    public final String m38140q(String productDetailsString) {
        List listMo34826b;
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(productDetailsString, "productDetailsString");
            MatchResult matchResultM34831b = Regex.m34831b(new Regex("jsonString='(.*?)'"), productDetailsString, 0, 2, null);
            if (matchResultM34831b == null || (listMo34826b = matchResultM34831b.mo34826b()) == null) {
                return null;
            }
            return (String) CollectionsKt.m34290l0(listMo34826b, 1);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    private C8921o(Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Class cls8, Class cls9, Class cls10, Class cls11, Class cls12, Class cls13, Class cls14, Class cls15, Class cls16, Class cls17, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, Method method8, Method method9, Method method10, Method method11, Method method12, Method method13, Method method14, Method method15, Method method16, Method method17, Method method18, Method method19, Method method20, Method method21) {
        this.f33398a = obj;
        this.f33399b = cls;
        this.f33400c = cls2;
        this.f33401d = cls3;
        this.f33402e = cls4;
        this.f33403f = cls5;
        this.f33404g = cls6;
        this.f33405h = cls7;
        this.f33406i = cls8;
        this.f33407j = cls9;
        this.f33408k = cls10;
        this.f33409l = cls11;
        this.f33410m = cls12;
        this.f33411n = cls13;
        this.f33412o = cls14;
        this.f33413p = cls15;
        this.f33414q = cls16;
        this.f33415r = cls17;
        this.f33416s = method;
        this.f33417t = method2;
        this.f33418u = method3;
        this.f33419v = method4;
        this.f33420w = method5;
        this.f33421x = method6;
        this.f33422y = method7;
        this.f33423z = method8;
        this.f33385A = method9;
        this.f33386B = method10;
        this.f33387C = method11;
        this.f33388D = method12;
        this.f33389E = method13;
        this.f33390F = method14;
        this.f33391G = method15;
        this.f33392H = method16;
        this.f33393I = method17;
        this.f33394J = method18;
        this.f33395K = method19;
        this.f33396L = method20;
        this.f33397M = method21;
    }
}
