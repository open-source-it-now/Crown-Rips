package p498o9;

import com.appsflyer.attribution.RequestError;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Queue;
import java.util.ServiceLoader;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p034C9.AbstractC0357L;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0371W;
import p034C9.C0387g;
import p034C9.C0416u0;
import p034C9.InterfaceC0418v0;
import p046D9.AbstractC0472f;
import p046D9.AbstractC0473g;
import p046D9.InterfaceC0471e;
import p141L8.AbstractC1423t;
import p141L8.AbstractC1425u;
import p141L8.EnumC1364E;
import p141L8.InterfaceC1363D;
import p141L8.InterfaceC1383Y;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1385a;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1410m0;
import p141L8.InterfaceC1417q;
import p141L8.InterfaceC1424t0;
import p141L8.InterfaceC1434z;
import p154M9.C1569k;
import p177O8.AbstractC1846J;
import p177O8.AbstractC1879s;
import p177O8.C1847K;
import p449k9.C7922f;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: o9.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C8504o {

    /* JADX INFO: renamed from: e */
    private static final List f32203e = CollectionsKt.m34262T0(ServiceLoader.load(InterfaceC8499j.class, InterfaceC8499j.class.getClassLoader()));

    /* JADX INFO: renamed from: f */
    public static final C8504o f32204f;

    /* JADX INFO: renamed from: g */
    private static final InterfaceC0471e.a f32205g;

    /* JADX INFO: renamed from: a */
    private final AbstractC0473g f32206a;

    /* JADX INFO: renamed from: b */
    private final AbstractC0472f f32207b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0471e.a f32208c;

    /* JADX INFO: renamed from: d */
    private final Function2 f32209d;

    /* JADX INFO: renamed from: o9.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a implements InterfaceC0471e.a {
        a() {
        }

        /* JADX INFO: renamed from: b */
        private static /* synthetic */ void m36807b(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "a";
            } else {
                objArr[0] = "b";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
            objArr[2] = "equals";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p046D9.InterfaceC0471e.a
        /* JADX INFO: renamed from: a */
        public boolean mo1864a(InterfaceC0418v0 interfaceC0418v0, InterfaceC0418v0 interfaceC0418v1) {
            if (interfaceC0418v0 == null) {
                m36807b(0);
            }
            if (interfaceC0418v1 == null) {
                m36807b(1);
            }
            return interfaceC0418v0.equals(interfaceC0418v1);
        }
    }

    /* JADX INFO: renamed from: o9.o$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b implements Function2 {
        b() {
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Pair invoke(InterfaceC1385a interfaceC1385a, InterfaceC1385a interfaceC1385a2) {
            return new Pair(interfaceC1385a, interfaceC1385a2);
        }
    }

    /* JADX INFO: renamed from: o9.o$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class c implements Function1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC1409m f32210a;

        c(InterfaceC1409m interfaceC1409m) {
            this.f32210a = interfaceC1409m;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(InterfaceC1387b interfaceC1387b) {
            return Boolean.valueOf(interfaceC1387b.mo230b() == this.f32210a);
        }
    }

    /* JADX INFO: renamed from: o9.o$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class e implements Function1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC1393e f32211a;

        e(InterfaceC1393e interfaceC1393e) {
            this.f32211a = interfaceC1393e;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(InterfaceC1387b interfaceC1387b) {
            boolean z10 = false;
            if (!AbstractC1423t.m5260g(interfaceC1387b.getVisibility()) && AbstractC1423t.m5261h(interfaceC1387b, this.f32211a, false)) {
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: renamed from: o9.o$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class g implements Function1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC8503n f32212a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC1387b f32213b;

        g(AbstractC8503n abstractC8503n, InterfaceC1387b interfaceC1387b) {
            this.f32212a = abstractC8503n;
            this.f32213b = interfaceC1387b;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit invoke(InterfaceC1387b interfaceC1387b) {
            this.f32212a.mo36767b(this.f32213b, interfaceC1387b);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: o9.o$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class h {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f32214a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f32215b;

        /* JADX INFO: renamed from: c */
        static final /* synthetic */ int[] f32216c;

        static {
            int[] iArr = new int[EnumC1364E.values().length];
            f32216c = iArr;
            try {
                iArr[EnumC1364E.FINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32216c[EnumC1364E.SEALED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32216c[EnumC1364E.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32216c[EnumC1364E.ABSTRACT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[i.a.values().length];
            f32215b = iArr2;
            try {
                iArr2[i.a.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f32215b[i.a.CONFLICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f32215b[i.a.INCOMPATIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[InterfaceC8499j.b.values().length];
            f32214a = iArr3;
            try {
                iArr3[InterfaceC8499j.b.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f32214a[InterfaceC8499j.b.INCOMPATIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f32214a[InterfaceC8499j.b.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: renamed from: o9.o$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class i {

        /* JADX INFO: renamed from: c */
        private static final i f32217c = new i(a.OVERRIDABLE, "SUCCESS");

        /* JADX INFO: renamed from: a */
        private final a f32218a;

        /* JADX INFO: renamed from: b */
        private final String f32219b;

        /* JADX INFO: renamed from: o9.o$i$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public enum a {
            OVERRIDABLE,
            INCOMPATIBLE,
            CONFLICT
        }

        public i(a aVar, String str) {
            if (aVar == null) {
                m36814a(3);
            }
            if (str == null) {
                m36814a(4);
            }
            this.f32218a = aVar;
            this.f32219b = str;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0031  */
        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m36814a(int i10) {
            String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? 3 : 2];
            if (i10 == 1 || i10 == 2) {
                objArr[0] = "debugMessage";
            } else if (i10 == 3) {
                objArr[0] = FirebaseAnalytics.Param.SUCCESS;
            } else if (i10 != 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
            } else {
                objArr[0] = "debugMessage";
            }
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
                    break;
                case 5:
                    objArr[1] = "getResult";
                    break;
                case 6:
                    objArr[1] = "getDebugMessage";
                    break;
                default:
                    objArr[1] = FirebaseAnalytics.Param.SUCCESS;
                    break;
            }
            if (i10 == 1) {
                objArr[2] = "incompatible";
            } else if (i10 == 2) {
                objArr[2] = "conflict";
            } else if (i10 == 3 || i10 == 4) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4) {
                throw new IllegalStateException(str2);
            }
            throw new IllegalArgumentException(str2);
        }

        /* JADX INFO: renamed from: b */
        public static i m36815b(String str) {
            if (str == null) {
                m36814a(2);
            }
            return new i(a.CONFLICT, str);
        }

        /* JADX INFO: renamed from: d */
        public static i m36816d(String str) {
            if (str == null) {
                m36814a(1);
            }
            return new i(a.INCOMPATIBLE, str);
        }

        /* JADX INFO: renamed from: e */
        public static i m36817e() {
            i iVar = f32217c;
            if (iVar == null) {
                m36814a(0);
            }
            return iVar;
        }

        /* JADX INFO: renamed from: c */
        public a m36818c() {
            a aVar = this.f32218a;
            if (aVar == null) {
                m36814a(5);
            }
            return aVar;
        }

        public String toString() {
            return this.f32218a + ": " + this.f32219b;
        }
    }

    static {
        a aVar = new a();
        f32205g = aVar;
        f32204f = new C8504o(aVar, AbstractC0473g.a.f1560a, AbstractC0472f.a.f1559a, null);
    }

    private C8504o(InterfaceC0471e.a aVar, AbstractC0473g abstractC0473g, AbstractC0472f abstractC0472f, Function2 function2) {
        if (aVar == null) {
            m36778a(5);
        }
        if (abstractC0473g == null) {
            m36778a(6);
        }
        if (abstractC0472f == null) {
            m36778a(7);
        }
        this.f32208c = aVar;
        this.f32206a = abstractC0473g;
        this.f32207b = abstractC0472f;
        this.f32209d = function2;
    }

    /* JADX INFO: renamed from: A */
    private static boolean m36769A(InterfaceC1383Y interfaceC1383Y, InterfaceC1383Y interfaceC1383Y2) {
        if (interfaceC1383Y == null || interfaceC1383Y2 == null) {
            return true;
        }
        return m36773H(interfaceC1383Y, interfaceC1383Y2);
    }

    /* JADX INFO: renamed from: B */
    public static boolean m36770B(InterfaceC1385a interfaceC1385a, InterfaceC1385a interfaceC1385a2) {
        if (interfaceC1385a == null) {
            m36778a(65);
        }
        if (interfaceC1385a2 == null) {
            m36778a(66);
        }
        AbstractC0367S returnType = interfaceC1385a.getReturnType();
        AbstractC0367S returnType2 = interfaceC1385a2.getReturnType();
        if (!m36773H(interfaceC1385a, interfaceC1385a2)) {
            return false;
        }
        C0416u0 c0416u0M36789l = f32204f.m36789l(interfaceC1385a.getTypeParameters(), interfaceC1385a2.getTypeParameters());
        if (interfaceC1385a instanceof InterfaceC1434z) {
            return m36772G(interfaceC1385a, returnType, interfaceC1385a2, returnType2, c0416u0M36789l);
        }
        if (!(interfaceC1385a instanceof InterfaceC1384Z)) {
            throw new IllegalArgumentException("Unexpected callable: " + interfaceC1385a.getClass());
        }
        InterfaceC1384Z interfaceC1384Z = (InterfaceC1384Z) interfaceC1385a;
        InterfaceC1384Z interfaceC1384Z2 = (InterfaceC1384Z) interfaceC1385a2;
        if (!m36769A(interfaceC1384Z.mo2277g(), interfaceC1384Z2.mo2277g())) {
            return false;
        }
        if (interfaceC1384Z.mo2276f0() && interfaceC1384Z2.mo2276f0()) {
            return C0387g.f1390a.m1468m(c0416u0M36789l, returnType.mo1379O0(), returnType2.mo1379O0());
        }
        return (interfaceC1384Z.mo2276f0() || !interfaceC1384Z2.mo2276f0()) && m36772G(interfaceC1385a, returnType, interfaceC1385a2, returnType2, c0416u0M36789l);
    }

    /* JADX INFO: renamed from: C */
    private static boolean m36771C(InterfaceC1385a interfaceC1385a, Collection collection) {
        if (interfaceC1385a == null) {
            m36778a(69);
        }
        if (collection == null) {
            m36778a(70);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!m36770B(interfaceC1385a, (InterfaceC1385a) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: G */
    private static boolean m36772G(InterfaceC1385a interfaceC1385a, AbstractC0367S abstractC0367S, InterfaceC1385a interfaceC1385a2, AbstractC0367S abstractC0367S2, C0416u0 c0416u0) {
        if (interfaceC1385a == null) {
            m36778a(71);
        }
        if (abstractC0367S == null) {
            m36778a(72);
        }
        if (interfaceC1385a2 == null) {
            m36778a(73);
        }
        if (abstractC0367S2 == null) {
            m36778a(74);
        }
        if (c0416u0 == null) {
            m36778a(75);
        }
        return C0387g.f1390a.m1471t(c0416u0, abstractC0367S.mo1379O0(), abstractC0367S2.mo1379O0());
    }

    /* JADX INFO: renamed from: H */
    private static boolean m36773H(InterfaceC1417q interfaceC1417q, InterfaceC1417q interfaceC1417q2) {
        if (interfaceC1417q == null) {
            m36778a(67);
        }
        if (interfaceC1417q2 == null) {
            m36778a(68);
        }
        Integer numM5257d = AbstractC1423t.m5257d(interfaceC1417q.getVisibility(), interfaceC1417q2.getVisibility());
        return numM5257d == null || numM5257d.intValue() >= 0;
    }

    /* JADX INFO: renamed from: I */
    public static boolean m36774I(InterfaceC1363D interfaceC1363D, InterfaceC1363D interfaceC1363D2, boolean z10) {
        if (interfaceC1363D == null) {
            m36778a(55);
        }
        if (interfaceC1363D2 == null) {
            m36778a(56);
        }
        return !AbstractC1423t.m5260g(interfaceC1363D2.getVisibility()) && AbstractC1423t.m5261h(interfaceC1363D2, interfaceC1363D, z10);
    }

    /* JADX INFO: renamed from: J */
    public static boolean m36775J(InterfaceC1385a interfaceC1385a, InterfaceC1385a interfaceC1385a2, boolean z10, boolean z11) {
        if (interfaceC1385a == null) {
            m36778a(13);
        }
        if (interfaceC1385a2 == null) {
            m36778a(14);
        }
        if (!interfaceC1385a.equals(interfaceC1385a2) && C8496g.f32190a.m36693k(interfaceC1385a.mo2263a(), interfaceC1385a2.mo2263a(), z10, z11)) {
            return true;
        }
        InterfaceC1385a interfaceC1385aMo2263a = interfaceC1385a2.mo2263a();
        Iterator it = AbstractC8498i.m36730d(interfaceC1385a).iterator();
        while (it.hasNext()) {
            if (C8496g.f32190a.m36693k(interfaceC1385aMo2263a, (InterfaceC1385a) it.next(), z10, z11)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: K */
    public static void m36776K(InterfaceC1387b interfaceC1387b, Function1 function1) {
        AbstractC1425u abstractC1425u;
        if (interfaceC1387b == null) {
            m36778a(105);
        }
        for (InterfaceC1387b interfaceC1387b2 : interfaceC1387b.mo2275e()) {
            if (interfaceC1387b2.getVisibility() == AbstractC1423t.f4625g) {
                m36776K(interfaceC1387b2, function1);
            }
        }
        if (interfaceC1387b.getVisibility() != AbstractC1423t.f4625g) {
            return;
        }
        AbstractC1425u abstractC1425uM36785h = m36785h(interfaceC1387b);
        if (abstractC1425uM36785h == null) {
            if (function1 != null) {
                function1.invoke(interfaceC1387b);
            }
            abstractC1425u = AbstractC1423t.f4623e;
        } else {
            abstractC1425u = abstractC1425uM36785h;
        }
        if (interfaceC1387b instanceof C1847K) {
            ((C1847K) interfaceC1387b).m7143a1(abstractC1425u);
            Iterator it = ((InterfaceC1384Z) interfaceC1387b).mo2285v().iterator();
            while (it.hasNext()) {
                m36776K((InterfaceC1383Y) it.next(), abstractC1425uM36785h == null ? null : function1);
            }
            return;
        }
        if (interfaceC1387b instanceof AbstractC1879s) {
            ((AbstractC1879s) interfaceC1387b).m7301h1(abstractC1425u);
            return;
        }
        AbstractC1846J abstractC1846J = (AbstractC1846J) interfaceC1387b;
        abstractC1846J.m7124L0(abstractC1425u);
        if (abstractC1425u != abstractC1846J.mo5200z0().getVisibility()) {
            abstractC1846J.m7122J0(false);
        }
    }

    /* JADX INFO: renamed from: L */
    public static Object m36777L(Collection collection, Function1 function1) {
        Object next;
        if (collection == null) {
            m36778a(76);
        }
        if (function1 == null) {
            m36778a(77);
        }
        if (collection.size() == 1) {
            Object objI0 = CollectionsKt.m34287i0(collection);
            if (objI0 == null) {
                m36778a(78);
            }
            return objI0;
        }
        ArrayList arrayList = new ArrayList(2);
        List listX0 = CollectionsKt.m34302x0(collection, function1);
        Object objI1 = CollectionsKt.m34287i0(collection);
        InterfaceC1385a interfaceC1385a = (InterfaceC1385a) function1.invoke(objI1);
        for (Object obj : collection) {
            InterfaceC1385a interfaceC1385a2 = (InterfaceC1385a) function1.invoke(obj);
            if (m36771C(interfaceC1385a2, listX0)) {
                arrayList.add(obj);
            }
            if (m36770B(interfaceC1385a2, interfaceC1385a) && !m36770B(interfaceC1385a, interfaceC1385a2)) {
                objI1 = obj;
            }
        }
        if (arrayList.isEmpty()) {
            if (objI1 == null) {
                m36778a(79);
            }
            return objI1;
        }
        if (arrayList.size() == 1) {
            Object objI2 = CollectionsKt.m34287i0(arrayList);
            if (objI2 == null) {
                m36778a(80);
            }
            return objI2;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (AbstractC0357L.m1370b(((InterfaceC1385a) function1.invoke(next)).getReturnType()));
        if (next != null) {
            return next;
        }
        Object objI3 = CollectionsKt.m34287i0(arrayList);
        if (objI3 == null) {
            m36778a(82);
        }
        return objI3;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[FALL_THROUGH] */
    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m36778a(int i10) {
        String str;
        int i11;
        if (i10 != 11 && i10 != 12 && i10 != 16 && i10 != 21 && i10 != 93 && i10 != 96 && i10 != 101 && i10 != 42 && i10 != 43) {
            switch (i10) {
                default:
                    switch (i10) {
                        default:
                            switch (i10) {
                                default:
                                    switch (i10) {
                                        case 88:
                                        case 89:
                                        case 90:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                case 25:
                case 26:
                case 27:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 11 && i10 != 12 && i10 != 16 && i10 != 21 && i10 != 93 && i10 != 96 && i10 != 101 && i10 != 42 && i10 != 43) {
            switch (i10) {
                case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                case 25:
                case 26:
                case 27:
                    i11 = 2;
                    break;
                default:
                    switch (i10) {
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            i11 = 2;
                            break;
                        default:
                            switch (i10) {
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    i11 = 2;
                                    break;
                                default:
                                    switch (i10) {
                                        case 88:
                                        case 89:
                                        case 90:
                                            i11 = 2;
                                            break;
                                        default:
                                            i11 = 3;
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 7:
                objArr[0] = "kotlinTypePreparator";
                break;
            case 2:
                objArr[0] = "customSubtype";
                break;
            case 3:
            case 6:
            default:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 4:
                objArr[0] = "equalityAxioms";
                break;
            case 5:
                objArr[0] = "axioms";
                break;
            case 8:
            case 9:
                objArr[0] = "candidateSet";
                break;
            case 10:
                objArr[0] = "transformFirst";
                break;
            case 11:
            case 12:
            case 16:
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
            case 25:
            case 26:
            case 27:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 42:
            case 43:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 88:
            case 89:
            case 90:
            case 93:
            case 96:
            case 101:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                break;
            case 13:
                objArr[0] = "f";
                break;
            case 14:
                objArr[0] = "g";
                break;
            case 15:
            case 17:
                objArr[0] = "descriptor";
                break;
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                objArr[0] = "result";
                break;
            case 19:
            case 22:
            case 28:
            case 38:
                objArr[0] = "superDescriptor";
                break;
            case 20:
            case ConnectionResult.API_DISABLED /* 23 */:
            case 29:
            case 39:
                objArr[0] = "subDescriptor";
                break;
            case RequestError.NETWORK_FAILURE /* 40 */:
                objArr[0] = "firstParameters";
                break;
            case RequestError.NO_DEV_KEY /* 41 */:
                objArr[0] = "secondParameters";
                break;
            case 44:
                objArr[0] = "typeInSuper";
                break;
            case 45:
                objArr[0] = "typeInSub";
                break;
            case 46:
            case 49:
            case 75:
                objArr[0] = "typeCheckerState";
                break;
            case 47:
                objArr[0] = "superTypeParameter";
                break;
            case 48:
                objArr[0] = "subTypeParameter";
                break;
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 51:
                objArr[0] = "membersFromSupertypes";
                break;
            case 52:
                objArr[0] = "membersFromCurrent";
                break;
            case 53:
            case 59:
            case 62:
            case 84:
            case 87:
            case 94:
                objArr[0] = "current";
                break;
            case 54:
            case 60:
            case 64:
            case 85:
            case 104:
                objArr[0] = "strategy";
                break;
            case 55:
                objArr[0] = "overriding";
                break;
            case 56:
                objArr[0] = "fromSuper";
                break;
            case 57:
                objArr[0] = "fromCurrent";
                break;
            case 58:
                objArr[0] = "descriptorsFromSuper";
                break;
            case 61:
            case 63:
                objArr[0] = "notOverridden";
                break;
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 67:
            case 71:
                objArr[0] = "a";
                break;
            case 66:
            case 68:
            case 73:
                objArr[0] = "b";
                break;
            case 69:
                objArr[0] = "candidate";
                break;
            case 70:
            case 86:
            case 91:
            case 107:
                objArr[0] = "descriptors";
                break;
            case 72:
                objArr[0] = "aReturnType";
                break;
            case 74:
                objArr[0] = "bReturnType";
                break;
            case 76:
            case 83:
                objArr[0] = "overridables";
                break;
            case 77:
            case 99:
                objArr[0] = "descriptorByHandle";
                break;
            case 92:
                objArr[0] = "classModality";
                break;
            case 95:
                objArr[0] = "toFilter";
                break;
            case 97:
            case 102:
                objArr[0] = "overrider";
                break;
            case 98:
            case 103:
                objArr[0] = "extractFrom";
                break;
            case 100:
                objArr[0] = "onConflict";
                break;
            case 105:
            case 106:
                objArr[0] = "memberDescriptor";
                break;
        }
        if (i10 == 11 || i10 == 12) {
            objArr[1] = "filterOverrides";
        } else if (i10 == 16) {
            objArr[1] = "getOverriddenDeclarations";
        } else if (i10 == 21) {
            objArr[1] = "isOverridableBy";
        } else if (i10 == 93) {
            objArr[1] = "getMinimalModality";
        } else if (i10 == 96) {
            objArr[1] = "filterVisibleFakeOverrides";
        } else if (i10 == 101) {
            objArr[1] = "extractMembersOverridableInBothWays";
        } else if (i10 != 42 && i10 != 43) {
            switch (i10) {
                case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                case 25:
                case 26:
                case 27:
                    objArr[1] = "isOverridableBy";
                    break;
                default:
                    switch (i10) {
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            objArr[1] = "isOverridableByWithoutExternalConditions";
                            break;
                        default:
                            switch (i10) {
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    objArr[1] = "selectMostSpecificMember";
                                    break;
                                default:
                                    switch (i10) {
                                        case 88:
                                        case 89:
                                        case 90:
                                            objArr[1] = "determineModalityForFakeOverride";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "createTypeCheckerState";
        }
        switch (i10) {
            case 1:
            case 2:
                objArr[2] = "createWithTypePreparatorAndCustomSubtype";
                break;
            case 3:
            case 4:
                objArr[2] = "create";
                break;
            case 5:
            case 6:
            case 7:
                objArr[2] = "<init>";
                break;
            case 8:
                objArr[2] = "filterOutOverridden";
                break;
            case 9:
            case 10:
                objArr[2] = "filterOverrides";
                break;
            case 11:
            case 12:
            case 16:
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
            case 25:
            case 26:
            case 27:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 42:
            case 43:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 88:
            case 89:
            case 90:
            case 93:
            case 96:
            case 101:
                break;
            case 13:
            case 14:
                objArr[2] = "overrides";
                break;
            case 15:
                objArr[2] = "getOverriddenDeclarations";
                break;
            case 17:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                objArr[2] = "collectOverriddenDeclarations";
                break;
            case 19:
            case 20:
            case 22:
            case ConnectionResult.API_DISABLED /* 23 */:
                objArr[2] = "isOverridableBy";
                break;
            case 28:
            case 29:
                objArr[2] = "isOverridableByWithoutExternalConditions";
                break;
            case 38:
            case 39:
                objArr[2] = "getBasicOverridabilityProblem";
                break;
            case RequestError.NETWORK_FAILURE /* 40 */:
            case RequestError.NO_DEV_KEY /* 41 */:
                objArr[2] = "createTypeCheckerState";
                break;
            case 44:
            case 45:
            case 46:
                objArr[2] = "areTypesEquivalent";
                break;
            case 47:
            case 48:
            case 49:
                objArr[2] = "areTypeParametersEquivalent";
                break;
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
            case 51:
            case 52:
            case 53:
            case 54:
                objArr[2] = "generateOverridesInFunctionGroup";
                break;
            case 55:
            case 56:
                objArr[2] = "isVisibleForOverride";
                break;
            case 57:
            case 58:
            case 59:
            case 60:
                objArr[2] = "extractAndBindOverridesForMember";
                break;
            case 61:
                objArr[2] = "allHasSameContainingDeclaration";
                break;
            case 62:
            case 63:
            case 64:
                objArr[2] = "createAndBindFakeOverrides";
                break;
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 66:
                objArr[2] = "isMoreSpecific";
                break;
            case 67:
            case 68:
                objArr[2] = "isVisibilityMoreSpecific";
                break;
            case 69:
            case 70:
                objArr[2] = "isMoreSpecificThenAllOf";
                break;
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
                objArr[2] = "isReturnTypeMoreSpecific";
                break;
            case 76:
            case 77:
                objArr[2] = "selectMostSpecificMember";
                break;
            case 83:
            case 84:
            case 85:
                objArr[2] = "createAndBindFakeOverride";
                break;
            case 86:
            case 87:
                objArr[2] = "determineModalityForFakeOverride";
                break;
            case 91:
            case 92:
                objArr[2] = "getMinimalModality";
                break;
            case 94:
            case 95:
                objArr[2] = "filterVisibleFakeOverrides";
                break;
            case 97:
            case 98:
            case 99:
            case 100:
            case 102:
            case 103:
            case 104:
                objArr[2] = "extractMembersOverridableInBothWays";
                break;
            case 105:
                objArr[2] = "resolveUnknownVisibilityForMember";
                break;
            case 106:
                objArr[2] = "computeVisibilityToInherit";
                break;
            case 107:
                objArr[2] = "findMaxVisibility";
                break;
            default:
                objArr[2] = "createWithTypeRefiner";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 11 && i10 != 12 && i10 != 16 && i10 != 21 && i10 != 93 && i10 != 96 && i10 != 101 && i10 != 42 && i10 != 43) {
            switch (i10) {
                case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                case 25:
                case 26:
                case 27:
                    break;
                default:
                    switch (i10) {
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            break;
                        default:
                            switch (i10) {
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    break;
                                default:
                                    switch (i10) {
                                        case 88:
                                        case 89:
                                        case 90:
                                            break;
                                        default:
                                            throw new IllegalArgumentException(str2);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    private static boolean m36779b(Collection collection) {
        if (collection == null) {
            m36778a(61);
        }
        if (collection.size() < 2) {
            return true;
        }
        return CollectionsKt.m34267W(collection, new c(((InterfaceC1387b) collection.iterator().next()).mo230b()));
    }

    /* JADX INFO: renamed from: c */
    private static boolean m36780c(InterfaceC1410m0 interfaceC1410m0, InterfaceC1410m0 interfaceC1410m1, C0416u0 c0416u0) {
        if (interfaceC1410m0 == null) {
            m36778a(47);
        }
        if (interfaceC1410m1 == null) {
            m36778a(48);
        }
        if (c0416u0 == null) {
            m36778a(49);
        }
        List<AbstractC0367S> upperBounds = interfaceC1410m0.getUpperBounds();
        ArrayList arrayList = new ArrayList(interfaceC1410m1.getUpperBounds());
        if (upperBounds.size() != arrayList.size()) {
            return false;
        }
        for (AbstractC0367S abstractC0367S : upperBounds) {
            ListIterator listIterator = arrayList.listIterator();
            while (listIterator.hasNext()) {
                if (m36781d(abstractC0367S, (AbstractC0367S) listIterator.next(), c0416u0)) {
                    listIterator.remove();
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m36781d(AbstractC0367S abstractC0367S, AbstractC0367S abstractC0367S2, C0416u0 c0416u0) {
        if (abstractC0367S == null) {
            m36778a(44);
        }
        if (abstractC0367S2 == null) {
            m36778a(45);
        }
        if (c0416u0 == null) {
            m36778a(46);
        }
        if (AbstractC0371W.m1420a(abstractC0367S) && AbstractC0371W.m1420a(abstractC0367S2)) {
            return true;
        }
        return C0387g.f1390a.m1468m(c0416u0, abstractC0367S.mo1379O0(), abstractC0367S2.mo1379O0());
    }

    /* JADX INFO: renamed from: e */
    private static i m36782e(InterfaceC1385a interfaceC1385a, InterfaceC1385a interfaceC1385a2) {
        if ((interfaceC1385a.mo2279h0() == null) != (interfaceC1385a2.mo2279h0() == null)) {
            return i.m36816d("Receiver presence mismatch");
        }
        if (interfaceC1385a.mo2278h().size() != interfaceC1385a2.mo2278h().size()) {
            return i.m36816d("Value parameter number mismatch");
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    private static void m36783f(InterfaceC1387b interfaceC1387b, Set set) {
        if (interfaceC1387b == null) {
            m36778a(17);
        }
        if (set == null) {
            m36778a(18);
        }
        if (interfaceC1387b.mo2280i().m5201a()) {
            set.add(interfaceC1387b);
            return;
        }
        if (interfaceC1387b.mo2275e().isEmpty()) {
            throw new IllegalStateException("No overridden descriptors found for (fake override) " + interfaceC1387b);
        }
        Iterator it = interfaceC1387b.mo2275e().iterator();
        while (it.hasNext()) {
            m36783f((InterfaceC1387b) it.next(), set);
        }
    }

    /* JADX INFO: renamed from: g */
    private static List m36784g(InterfaceC1385a interfaceC1385a) {
        InterfaceC1390c0 interfaceC1390c0Mo2279h0 = interfaceC1385a.mo2279h0();
        ArrayList arrayList = new ArrayList();
        if (interfaceC1390c0Mo2279h0 != null) {
            arrayList.add(interfaceC1390c0Mo2279h0.getType());
        }
        Iterator it = interfaceC1385a.mo2278h().iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1424t0) it.next()).getType());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    private static AbstractC1425u m36785h(InterfaceC1387b interfaceC1387b) {
        if (interfaceC1387b == null) {
            m36778a(106);
        }
        Collection<InterfaceC1387b> collectionMo2275e = interfaceC1387b.mo2275e();
        AbstractC1425u abstractC1425uM36798u = m36798u(collectionMo2275e);
        if (abstractC1425uM36798u == null) {
            return null;
        }
        if (interfaceC1387b.mo2280i() != InterfaceC1387b.a.FAKE_OVERRIDE) {
            return abstractC1425uM36798u.mo5248f();
        }
        for (InterfaceC1387b interfaceC1387b2 : collectionMo2275e) {
            if (interfaceC1387b2.mo241l() != EnumC1364E.ABSTRACT && !interfaceC1387b2.getVisibility().equals(abstractC1425uM36798u)) {
                return null;
            }
        }
        return abstractC1425uM36798u;
    }

    /* JADX INFO: renamed from: i */
    public static C8504o m36786i(AbstractC0473g abstractC0473g, InterfaceC0471e.a aVar) {
        if (abstractC0473g == null) {
            m36778a(3);
        }
        if (aVar == null) {
            m36778a(4);
        }
        return new C8504o(aVar, abstractC0473g, AbstractC0472f.a.f1559a, null);
    }

    /* JADX INFO: renamed from: j */
    private static void m36787j(Collection collection, InterfaceC1393e interfaceC1393e, AbstractC8503n abstractC8503n) {
        if (collection == null) {
            m36778a(83);
        }
        if (interfaceC1393e == null) {
            m36778a(84);
        }
        if (abstractC8503n == null) {
            m36778a(85);
        }
        Collection collectionM36797t = m36797t(interfaceC1393e, collection);
        boolean zIsEmpty = collectionM36797t.isEmpty();
        if (!zIsEmpty) {
            collection = collectionM36797t;
        }
        InterfaceC1387b interfaceC1387bMo2234C0 = ((InterfaceC1387b) m36777L(collection, new d())).mo2234C0(interfaceC1393e, m36791n(collection, interfaceC1393e), zIsEmpty ? AbstractC1423t.f4626h : AbstractC1423t.f4625g, InterfaceC1387b.a.FAKE_OVERRIDE, false);
        abstractC8503n.mo10609d(interfaceC1387bMo2234C0, collection);
        abstractC8503n.mo260a(interfaceC1387bMo2234C0);
    }

    /* JADX INFO: renamed from: k */
    private static void m36788k(InterfaceC1393e interfaceC1393e, Collection collection, AbstractC8503n abstractC8503n) {
        if (interfaceC1393e == null) {
            m36778a(62);
        }
        if (collection == null) {
            m36778a(63);
        }
        if (abstractC8503n == null) {
            m36778a(64);
        }
        if (m36779b(collection)) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                m36787j(Collections.singleton((InterfaceC1387b) it.next()), interfaceC1393e, abstractC8503n);
            }
        } else {
            LinkedList linkedList = new LinkedList(collection);
            while (!linkedList.isEmpty()) {
                m36787j(m36793p(AbstractC8512w.m36827a(linkedList), linkedList, abstractC8503n), interfaceC1393e, abstractC8503n);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private C0416u0 m36789l(List list, List list2) {
        if (list == null) {
            m36778a(40);
        }
        if (list2 == null) {
            m36778a(41);
        }
        if (list.isEmpty()) {
            C0416u0 c0416u0Mo1908A0 = new C8505p(null, this.f32208c, this.f32206a, this.f32207b, this.f32209d).mo1908A0(true, true, false);
            if (c0416u0Mo1908A0 == null) {
                m36778a(42);
            }
            return c0416u0Mo1908A0;
        }
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < list.size(); i10++) {
            map.put(((InterfaceC1410m0) list.get(i10)).mo240k(), ((InterfaceC1410m0) list2.get(i10)).mo240k());
        }
        C0416u0 c0416u0Mo1908A1 = new C8505p(map, this.f32208c, this.f32206a, this.f32207b, this.f32209d).mo1908A0(true, true, false);
        if (c0416u0Mo1908A1 == null) {
            m36778a(43);
        }
        return c0416u0Mo1908A1;
    }

    /* JADX INFO: renamed from: m */
    public static C8504o m36790m(AbstractC0473g abstractC0473g) {
        if (abstractC0473g == null) {
            m36778a(0);
        }
        return new C8504o(f32205g, abstractC0473g, AbstractC0472f.a.f1559a, null);
    }

    /* JADX INFO: renamed from: n */
    private static EnumC1364E m36791n(Collection collection, InterfaceC1393e interfaceC1393e) {
        if (collection == null) {
            m36778a(86);
        }
        if (interfaceC1393e == null) {
            m36778a(87);
        }
        Iterator it = collection.iterator();
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        while (it.hasNext()) {
            InterfaceC1387b interfaceC1387b = (InterfaceC1387b) it.next();
            int i10 = h.f32216c[interfaceC1387b.mo241l().ordinal()];
            if (i10 == 1) {
                EnumC1364E enumC1364E = EnumC1364E.FINAL;
                if (enumC1364E == null) {
                    m36778a(88);
                }
                return enumC1364E;
            }
            if (i10 == 2) {
                throw new IllegalStateException("Member cannot have SEALED modality: " + interfaceC1387b);
            }
            if (i10 == 3) {
                z11 = true;
            } else if (i10 == 4) {
                z12 = true;
            }
        }
        if (interfaceC1393e.mo225K() && interfaceC1393e.mo241l() != EnumC1364E.ABSTRACT && interfaceC1393e.mo241l() != EnumC1364E.SEALED) {
            z10 = true;
        }
        if (z11 && !z12) {
            EnumC1364E enumC1364E2 = EnumC1364E.OPEN;
            if (enumC1364E2 == null) {
                m36778a(89);
            }
            return enumC1364E2;
        }
        if (!z11 && z12) {
            EnumC1364E enumC1364EMo241l = z10 ? interfaceC1393e.mo241l() : EnumC1364E.ABSTRACT;
            if (enumC1364EMo241l == null) {
                m36778a(90);
            }
            return enumC1364EMo241l;
        }
        HashSet hashSet = new HashSet();
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            hashSet.addAll(m36802z((InterfaceC1387b) it2.next()));
        }
        return m36801y(m36795r(hashSet), z10, interfaceC1393e.mo241l());
    }

    /* JADX INFO: renamed from: o */
    private Collection m36792o(InterfaceC1387b interfaceC1387b, Collection collection, InterfaceC1393e interfaceC1393e, AbstractC8503n abstractC8503n) {
        if (interfaceC1387b == null) {
            m36778a(57);
        }
        if (collection == null) {
            m36778a(58);
        }
        if (interfaceC1393e == null) {
            m36778a(59);
        }
        if (abstractC8503n == null) {
            m36778a(60);
        }
        ArrayList arrayList = new ArrayList(collection.size());
        C1569k c1569kM5890d = C1569k.m5890d();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            InterfaceC1387b interfaceC1387b2 = (InterfaceC1387b) it.next();
            i.a aVarM36818c = m36803D(interfaceC1387b2, interfaceC1387b, interfaceC1393e).m36818c();
            boolean zM36774I = m36774I(interfaceC1387b, interfaceC1387b2, false);
            int i10 = h.f32215b[aVarM36818c.ordinal()];
            if (i10 == 1) {
                if (zM36774I) {
                    c1569kM5890d.add(interfaceC1387b2);
                }
                arrayList.add(interfaceC1387b2);
            } else if (i10 == 2) {
                if (zM36774I) {
                    abstractC8503n.mo36768c(interfaceC1387b2, interfaceC1387b);
                }
                arrayList.add(interfaceC1387b2);
            }
        }
        abstractC8503n.mo10609d(interfaceC1387b, c1569kM5890d);
        return arrayList;
    }

    /* JADX INFO: renamed from: p */
    private static Collection m36793p(InterfaceC1387b interfaceC1387b, Queue queue, AbstractC8503n abstractC8503n) {
        if (interfaceC1387b == null) {
            m36778a(102);
        }
        if (queue == null) {
            m36778a(103);
        }
        if (abstractC8503n == null) {
            m36778a(104);
        }
        return m36794q(interfaceC1387b, queue, new f(), new g(abstractC8503n, interfaceC1387b));
    }

    /* JADX INFO: renamed from: q */
    public static Collection m36794q(Object obj, Collection collection, Function1 function1, Function1 function2) {
        if (obj == null) {
            m36778a(97);
        }
        if (collection == null) {
            m36778a(98);
        }
        if (function1 == null) {
            m36778a(99);
        }
        if (function2 == null) {
            m36778a(100);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj);
        InterfaceC1385a interfaceC1385a = (InterfaceC1385a) function1.invoke(obj);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            InterfaceC1385a interfaceC1385a2 = (InterfaceC1385a) function1.invoke(next);
            if (obj == next) {
                it.remove();
            } else {
                i.a aVarM36800x = m36800x(interfaceC1385a, interfaceC1385a2);
                if (aVarM36800x == i.a.OVERRIDABLE) {
                    arrayList.add(next);
                    it.remove();
                } else if (aVarM36800x == i.a.CONFLICT) {
                    function2.invoke(next);
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: r */
    public static Set m36795r(Set set) {
        if (set == null) {
            m36778a(8);
        }
        return m36796s(set, !set.isEmpty() && AbstractC9005e.m38607y(AbstractC9005e.m38601s((InterfaceC1409m) set.iterator().next())), null, new b());
    }

    /* JADX INFO: renamed from: s */
    public static Set m36796s(Set set, boolean z10, Function0 function0, Function2 function2) {
        if (set == null) {
            m36778a(9);
        }
        if (function2 == null) {
            m36778a(10);
        }
        if (set.size() <= 1) {
            return set;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : set) {
            if (function0 != null) {
                function0.invoke();
            }
            Iterator it = linkedHashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    linkedHashSet.add(obj);
                    break;
                }
                Pair pair = (Pair) function2.invoke(obj, it.next());
                InterfaceC1385a interfaceC1385a = (InterfaceC1385a) pair.getFirst();
                InterfaceC1385a interfaceC1385a2 = (InterfaceC1385a) pair.getSecond();
                if (!m36775J(interfaceC1385a, interfaceC1385a2, z10, true)) {
                    if (m36775J(interfaceC1385a2, interfaceC1385a, z10, true)) {
                        break;
                    }
                } else {
                    it.remove();
                }
            }
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: t */
    public static Collection m36797t(InterfaceC1393e interfaceC1393e, Collection collection) {
        if (interfaceC1393e == null) {
            m36778a(94);
        }
        if (collection == null) {
            m36778a(95);
        }
        List listF0 = CollectionsKt.m34284f0(collection, new e(interfaceC1393e));
        if (listF0 == null) {
            m36778a(96);
        }
        return listF0;
    }

    /* JADX INFO: renamed from: u */
    public static AbstractC1425u m36798u(Collection collection) {
        AbstractC1425u abstractC1425u;
        if (collection == null) {
            m36778a(107);
        }
        if (collection.isEmpty()) {
            return AbstractC1423t.f4630l;
        }
        Iterator it = collection.iterator();
        loop0: while (true) {
            abstractC1425u = null;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                AbstractC1425u visibility = ((InterfaceC1387b) it.next()).getVisibility();
                if (abstractC1425u != null) {
                    Integer numM5257d = AbstractC1423t.m5257d(visibility, abstractC1425u);
                    if (numM5257d == null) {
                        break;
                    }
                    if (numM5257d.intValue() > 0) {
                    }
                }
                abstractC1425u = visibility;
            }
        }
        if (abstractC1425u == null) {
            return null;
        }
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            Integer numM5257d2 = AbstractC1423t.m5257d(abstractC1425u, ((InterfaceC1387b) it2.next()).getVisibility());
            if (numM5257d2 == null || numM5257d2.intValue() < 0) {
                return null;
            }
        }
        return abstractC1425u;
    }

    /* JADX INFO: renamed from: w */
    public static i m36799w(InterfaceC1385a interfaceC1385a, InterfaceC1385a interfaceC1385a2) {
        boolean z10;
        if (interfaceC1385a == null) {
            m36778a(38);
        }
        if (interfaceC1385a2 == null) {
            m36778a(39);
        }
        boolean z11 = interfaceC1385a instanceof InterfaceC1434z;
        if ((z11 && !(interfaceC1385a2 instanceof InterfaceC1434z)) || (((z10 = interfaceC1385a instanceof InterfaceC1384Z)) && !(interfaceC1385a2 instanceof InterfaceC1384Z))) {
            return i.m36816d("Member kind mismatch");
        }
        if (!z11 && !z10) {
            throw new IllegalArgumentException("This type of CallableDescriptor cannot be checked for overridability: " + interfaceC1385a);
        }
        if (!interfaceC1385a.getName().equals(interfaceC1385a2.getName())) {
            return i.m36816d("Name mismatch");
        }
        i iVarM36782e = m36782e(interfaceC1385a, interfaceC1385a2);
        if (iVarM36782e != null) {
            return iVarM36782e;
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    public static i.a m36800x(InterfaceC1385a interfaceC1385a, InterfaceC1385a interfaceC1385a2) {
        C8504o c8504o = f32204f;
        i.a aVarM36818c = c8504o.m36803D(interfaceC1385a2, interfaceC1385a, null).m36818c();
        i.a aVarM36818c2 = c8504o.m36803D(interfaceC1385a, interfaceC1385a2, null).m36818c();
        i.a aVar = i.a.OVERRIDABLE;
        if (aVarM36818c == aVar && aVarM36818c2 == aVar) {
            return aVar;
        }
        i.a aVar2 = i.a.CONFLICT;
        return (aVarM36818c == aVar2 || aVarM36818c2 == aVar2) ? aVar2 : i.a.INCOMPATIBLE;
    }

    /* JADX INFO: renamed from: y */
    private static EnumC1364E m36801y(Collection collection, boolean z10, EnumC1364E enumC1364E) {
        if (collection == null) {
            m36778a(91);
        }
        if (enumC1364E == null) {
            m36778a(92);
        }
        EnumC1364E enumC1364E2 = EnumC1364E.ABSTRACT;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            InterfaceC1387b interfaceC1387b = (InterfaceC1387b) it.next();
            EnumC1364E enumC1364EMo241l = (z10 && interfaceC1387b.mo241l() == EnumC1364E.ABSTRACT) ? enumC1364E : interfaceC1387b.mo241l();
            if (enumC1364EMo241l.compareTo(enumC1364E2) < 0) {
                enumC1364E2 = enumC1364EMo241l;
            }
        }
        if (enumC1364E2 == null) {
            m36778a(93);
        }
        return enumC1364E2;
    }

    /* JADX INFO: renamed from: z */
    public static Set m36802z(InterfaceC1387b interfaceC1387b) {
        if (interfaceC1387b == null) {
            m36778a(15);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m36783f(interfaceC1387b, linkedHashSet);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: D */
    public i m36803D(InterfaceC1385a interfaceC1385a, InterfaceC1385a interfaceC1385a2, InterfaceC1393e interfaceC1393e) {
        if (interfaceC1385a == null) {
            m36778a(19);
        }
        if (interfaceC1385a2 == null) {
            m36778a(20);
        }
        i iVarM36804E = m36804E(interfaceC1385a, interfaceC1385a2, interfaceC1393e, false);
        if (iVarM36804E == null) {
            m36778a(21);
        }
        return iVarM36804E;
    }

    /* JADX INFO: renamed from: E */
    public i m36804E(InterfaceC1385a interfaceC1385a, InterfaceC1385a interfaceC1385a2, InterfaceC1393e interfaceC1393e, boolean z10) {
        if (interfaceC1385a == null) {
            m36778a(22);
        }
        if (interfaceC1385a2 == null) {
            m36778a(23);
        }
        i iVarM36805F = m36805F(interfaceC1385a, interfaceC1385a2, z10);
        boolean z11 = iVarM36805F.m36818c() == i.a.OVERRIDABLE;
        for (InterfaceC8499j interfaceC8499j : f32203e) {
            if (interfaceC8499j.mo9964a() != InterfaceC8499j.a.CONFLICTS_ONLY && (!z11 || interfaceC8499j.mo9964a() != InterfaceC8499j.a.SUCCESS_ONLY)) {
                int i10 = h.f32214a[interfaceC8499j.mo9965b(interfaceC1385a, interfaceC1385a2, interfaceC1393e).ordinal()];
                if (i10 == 1) {
                    z11 = true;
                } else if (i10 == 2) {
                    i iVarM36816d = i.m36816d("External condition");
                    if (iVarM36816d == null) {
                        m36778a(24);
                    }
                    return iVarM36816d;
                }
            }
        }
        if (!z11) {
            return iVarM36805F;
        }
        for (InterfaceC8499j interfaceC8499j2 : f32203e) {
            if (interfaceC8499j2.mo9964a() == InterfaceC8499j.a.CONFLICTS_ONLY) {
                int i11 = h.f32214a[interfaceC8499j2.mo9965b(interfaceC1385a, interfaceC1385a2, interfaceC1393e).ordinal()];
                if (i11 == 1) {
                    throw new IllegalStateException("Contract violation in " + interfaceC8499j2.getClass().getName() + " condition. It's not supposed to end with success");
                }
                if (i11 == 2) {
                    i iVarM36816d2 = i.m36816d("External condition");
                    if (iVarM36816d2 == null) {
                        m36778a(26);
                    }
                    return iVarM36816d2;
                }
            }
        }
        i iVarM36817e = i.m36817e();
        if (iVarM36817e == null) {
            m36778a(27);
        }
        return iVarM36817e;
    }

    /* JADX INFO: renamed from: F */
    public i m36805F(InterfaceC1385a interfaceC1385a, InterfaceC1385a interfaceC1385a2, boolean z10) {
        if (interfaceC1385a == null) {
            m36778a(28);
        }
        if (interfaceC1385a2 == null) {
            m36778a(29);
        }
        i iVarM36799w = m36799w(interfaceC1385a, interfaceC1385a2);
        if (iVarM36799w != null) {
            return iVarM36799w;
        }
        List listM36784g = m36784g(interfaceC1385a);
        List listM36784g2 = m36784g(interfaceC1385a2);
        List typeParameters = interfaceC1385a.getTypeParameters();
        List typeParameters2 = interfaceC1385a2.getTypeParameters();
        int i10 = 0;
        if (typeParameters.size() != typeParameters2.size()) {
            while (i10 < listM36784g.size()) {
                if (!InterfaceC0471e.f1558a.mo1863d((AbstractC0367S) listM36784g.get(i10), (AbstractC0367S) listM36784g2.get(i10))) {
                    i iVarM36816d = i.m36816d("Type parameter number mismatch");
                    if (iVarM36816d == null) {
                        m36778a(31);
                    }
                    return iVarM36816d;
                }
                i10++;
            }
            i iVarM36815b = i.m36815b("Type parameter number mismatch");
            if (iVarM36815b == null) {
                m36778a(32);
            }
            return iVarM36815b;
        }
        C0416u0 c0416u0M36789l = m36789l(typeParameters, typeParameters2);
        for (int i11 = 0; i11 < typeParameters.size(); i11++) {
            if (!m36780c((InterfaceC1410m0) typeParameters.get(i11), (InterfaceC1410m0) typeParameters2.get(i11), c0416u0M36789l)) {
                i iVarM36816d2 = i.m36816d("Type parameter bounds mismatch");
                if (iVarM36816d2 == null) {
                    m36778a(33);
                }
                return iVarM36816d2;
            }
        }
        while (i10 < listM36784g.size()) {
            if (!m36781d((AbstractC0367S) listM36784g.get(i10), (AbstractC0367S) listM36784g2.get(i10), c0416u0M36789l)) {
                i iVarM36816d3 = i.m36816d("Value parameter type mismatch");
                if (iVarM36816d3 == null) {
                    m36778a(34);
                }
                return iVarM36816d3;
            }
            i10++;
        }
        if ((interfaceC1385a instanceof InterfaceC1434z) && (interfaceC1385a2 instanceof InterfaceC1434z) && ((InterfaceC1434z) interfaceC1385a).isSuspend() != ((InterfaceC1434z) interfaceC1385a2).isSuspend()) {
            i iVarM36815b2 = i.m36815b("Incompatible suspendability");
            if (iVarM36815b2 == null) {
                m36778a(35);
            }
            return iVarM36815b2;
        }
        if (z10) {
            AbstractC0367S returnType = interfaceC1385a.getReturnType();
            AbstractC0367S returnType2 = interfaceC1385a2.getReturnType();
            if (returnType != null && returnType2 != null && ((!AbstractC0371W.m1420a(returnType2) || !AbstractC0371W.m1420a(returnType)) && !C0387g.f1390a.m1471t(c0416u0M36789l, returnType2.mo1379O0(), returnType.mo1379O0()))) {
                i iVarM36815b3 = i.m36815b("Return type mismatch");
                if (iVarM36815b3 == null) {
                    m36778a(36);
                }
                return iVarM36815b3;
            }
        }
        i iVarM36817e = i.m36817e();
        if (iVarM36817e == null) {
            m36778a(37);
        }
        return iVarM36817e;
    }

    /* JADX INFO: renamed from: v */
    public void m36806v(C7922f c7922f, Collection collection, Collection collection2, InterfaceC1393e interfaceC1393e, AbstractC8503n abstractC8503n) {
        if (c7922f == null) {
            m36778a(50);
        }
        if (collection == null) {
            m36778a(51);
        }
        if (collection2 == null) {
            m36778a(52);
        }
        if (interfaceC1393e == null) {
            m36778a(53);
        }
        if (abstractC8503n == null) {
            m36778a(54);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            linkedHashSet.removeAll(m36792o((InterfaceC1387b) it.next(), collection, interfaceC1393e, abstractC8503n));
        }
        m36788k(interfaceC1393e, linkedHashSet, abstractC8503n);
    }

    /* JADX INFO: renamed from: o9.o$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class d implements Function1 {
        d() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC1387b invoke(InterfaceC1387b interfaceC1387b) {
            return interfaceC1387b;
        }
    }

    /* JADX INFO: renamed from: o9.o$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class f implements Function1 {
        f() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC1385a invoke(InterfaceC1387b interfaceC1387b) {
            return interfaceC1387b;
        }
    }
}
