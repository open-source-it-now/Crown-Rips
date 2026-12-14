package p542s1;

import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p430j3.C7754a;

/* JADX INFO: renamed from: s1.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8926t {

    /* JADX INFO: renamed from: g */
    public static final a f33444g = new a(null);

    /* JADX INFO: renamed from: h */
    private static C8926t f33445h;

    /* JADX INFO: renamed from: a */
    private final Class f33446a;

    /* JADX INFO: renamed from: b */
    private final Class f33447b;

    /* JADX INFO: renamed from: c */
    private final Method f33448c;

    /* JADX INFO: renamed from: d */
    private final Method f33449d;

    /* JADX INFO: renamed from: e */
    private final Method f33450e;

    /* JADX INFO: renamed from: f */
    private final Method f33451f;

    /* JADX INFO: renamed from: s1.t$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private final C8926t m38193a() {
            Class clsM38195a = C8927u.m38195a("com.android.billingclient.api.SkuDetailsParams");
            Class clsM38195a2 = C8927u.m38195a("com.android.billingclient.api.SkuDetailsParams$Builder");
            if (clsM38195a == null || clsM38195a2 == null) {
                return null;
            }
            Method methodM38198d = C8927u.m38198d(clsM38195a, "newBuilder", new Class[0]);
            Method methodM38198d2 = C8927u.m38198d(clsM38195a2, "setType", String.class);
            Method methodM38198d3 = C8927u.m38198d(clsM38195a2, "setSkusList", List.class);
            Method methodM38198d4 = C8927u.m38198d(clsM38195a2, "build", new Class[0]);
            if (methodM38198d == null || methodM38198d2 == null || methodM38198d3 == null || methodM38198d4 == null) {
                return null;
            }
            C8926t.m38190b(new C8926t(clsM38195a, clsM38195a2, methodM38198d, methodM38198d2, methodM38198d3, methodM38198d4));
            return C8926t.m38189a();
        }

        /* JADX INFO: renamed from: b */
        public final synchronized C8926t m38194b() {
            C8926t c8926tM38189a;
            c8926tM38189a = C8926t.m38189a();
            if (c8926tM38189a == null) {
                c8926tM38189a = m38193a();
            }
            return c8926tM38189a;
        }

        private a() {
        }
    }

    public C8926t(Class skuDetailsParamsClazz, Class builderClazz, Method newBuilderMethod, Method setTypeMethod, Method setSkusListMethod, Method buildMethod) {
        Intrinsics.checkNotNullParameter(skuDetailsParamsClazz, "skuDetailsParamsClazz");
        Intrinsics.checkNotNullParameter(builderClazz, "builderClazz");
        Intrinsics.checkNotNullParameter(newBuilderMethod, "newBuilderMethod");
        Intrinsics.checkNotNullParameter(setTypeMethod, "setTypeMethod");
        Intrinsics.checkNotNullParameter(setSkusListMethod, "setSkusListMethod");
        Intrinsics.checkNotNullParameter(buildMethod, "buildMethod");
        this.f33446a = skuDetailsParamsClazz;
        this.f33447b = builderClazz;
        this.f33448c = newBuilderMethod;
        this.f33449d = setTypeMethod;
        this.f33450e = setSkusListMethod;
        this.f33451f = buildMethod;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C8926t m38189a() {
        if (C7754a.m33777c(C8926t.class)) {
            return null;
        }
        try {
            return f33445h;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8926t.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ void m38190b(C8926t c8926t) {
        if (C7754a.m33777c(C8926t.class)) {
            return;
        }
        try {
            f33445h = c8926t;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8926t.class);
        }
    }

    /* JADX INFO: renamed from: c */
    public final Object m38191c(C8927u.b productType, List list) {
        Object objM38199e;
        Object objM38199e2;
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(productType, "productType");
            Object objM38199e3 = C8927u.m38199e(this.f33446a, this.f33448c, null, new Object[0]);
            if (objM38199e3 == null || (objM38199e = C8927u.m38199e(this.f33447b, this.f33449d, objM38199e3, productType.m38203b())) == null || (objM38199e2 = C8927u.m38199e(this.f33447b, this.f33450e, objM38199e, list)) == null) {
                return null;
            }
            return C8927u.m38199e(this.f33447b, this.f33451f, objM38199e2, new Object[0]);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final Class m38192d() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            return this.f33446a;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }
}
