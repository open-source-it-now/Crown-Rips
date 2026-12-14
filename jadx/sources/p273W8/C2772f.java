package p273W8;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import p034C9.AbstractC0367S;
import p105I8.AbstractC0989i;
import p141L8.AbstractC1425u;
import p141L8.C1403j;
import p141L8.EnumC1364E;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1385a;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1388b0;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1424t0;
import p153M8.InterfaceC1548h;
import p177O8.C1847K;
import p177O8.C1848L;
import p177O8.C1849M;
import p347c9.AbstractC4151s0;
import p449k9.C7922f;
import p498o9.AbstractC8497h;

/* JADX INFO: renamed from: W8.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C2772f extends C1847K implements InterfaceC2767a {

    /* JADX INFO: renamed from: I */
    private final boolean f9851I;

    /* JADX INFO: renamed from: J */
    private final Pair f9852J;

    /* JADX INFO: renamed from: K */
    private AbstractC0367S f9853K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected C2772f(InterfaceC1409m interfaceC1409m, InterfaceC1548h interfaceC1548h, EnumC1364E enumC1364E, AbstractC1425u abstractC1425u, boolean z10, C7922f c7922f, InterfaceC1400h0 interfaceC1400h0, InterfaceC1384Z interfaceC1384Z, InterfaceC1387b.a aVar, boolean z11, Pair pair) {
        super(interfaceC1409m, interfaceC1384Z, interfaceC1548h, enumC1364E, abstractC1425u, z10, c7922f, aVar, interfaceC1400h0, false, false, false, false, false, false);
        if (interfaceC1409m == null) {
            m10753x(0);
        }
        if (interfaceC1548h == null) {
            m10753x(1);
        }
        if (enumC1364E == null) {
            m10753x(2);
        }
        if (abstractC1425u == null) {
            m10753x(3);
        }
        if (c7922f == null) {
            m10753x(4);
        }
        if (interfaceC1400h0 == null) {
            m10753x(5);
        }
        if (aVar == null) {
            m10753x(6);
        }
        this.f9853K = null;
        this.f9851I = z11;
        this.f9852J = pair;
    }

    /* JADX INFO: renamed from: d1 */
    public static C2772f m10752d1(InterfaceC1409m interfaceC1409m, InterfaceC1548h interfaceC1548h, EnumC1364E enumC1364E, AbstractC1425u abstractC1425u, boolean z10, C7922f c7922f, InterfaceC1400h0 interfaceC1400h0, boolean z11) {
        if (interfaceC1409m == null) {
            m10753x(7);
        }
        if (interfaceC1548h == null) {
            m10753x(8);
        }
        if (enumC1364E == null) {
            m10753x(9);
        }
        if (abstractC1425u == null) {
            m10753x(10);
        }
        if (c7922f == null) {
            m10753x(11);
        }
        if (interfaceC1400h0 == null) {
            m10753x(12);
        }
        return new C2772f(interfaceC1409m, interfaceC1548h, enumC1364E, abstractC1425u, z10, c7922f, interfaceC1400h0, null, InterfaceC1387b.a.DECLARATION, z11, null);
    }

    /* JADX INFO: renamed from: x */
    private static /* synthetic */ void m10753x(int i10) {
        String str = i10 != 21 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 21 ? 3 : 2];
        switch (i10) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 5:
            case 12:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                objArr[0] = "source";
                break;
            case 6:
            case 16:
                objArr[0] = "kind";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 13:
                objArr[0] = "newOwner";
                break;
            case 14:
                objArr[0] = "newModality";
                break;
            case 15:
                objArr[0] = "newVisibility";
                break;
            case 17:
                objArr[0] = "newName";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            case 22:
                objArr[0] = "inType";
                break;
        }
        if (i10 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "create";
                break;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                break;
            case 22:
                objArr[2] = "setInType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 == 21) {
            throw new IllegalStateException(str2);
        }
    }

    @Override // p177O8.AbstractC1859X, p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: F */
    public boolean mo2271F() {
        return false;
    }

    @Override // p177O8.C1847K, p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: G */
    public Object mo2235G(InterfaceC1385a.a aVar) {
        Pair pair = this.f9852J;
        if (pair == null || !((InterfaceC1385a.a) pair.m34239c()).equals(aVar)) {
            return null;
        }
        return this.f9852J.m34240d();
    }

    @Override // p177O8.C1847K
    /* JADX INFO: renamed from: N0 */
    protected C1847K mo162N0(InterfaceC1409m interfaceC1409m, EnumC1364E enumC1364E, AbstractC1425u abstractC1425u, InterfaceC1384Z interfaceC1384Z, InterfaceC1387b.a aVar, C7922f c7922f, InterfaceC1400h0 interfaceC1400h0) {
        if (interfaceC1409m == null) {
            m10753x(13);
        }
        if (enumC1364E == null) {
            m10753x(14);
        }
        if (abstractC1425u == null) {
            m10753x(15);
        }
        if (aVar == null) {
            m10753x(16);
        }
        if (c7922f == null) {
            m10753x(17);
        }
        if (interfaceC1400h0 == null) {
            m10753x(18);
        }
        return new C2772f(interfaceC1409m, getAnnotations(), enumC1364E, abstractC1425u, mo2276f0(), c7922f, interfaceC1400h0, interfaceC1384Z, aVar, this.f9851I, this.f9852J);
    }

    @Override // p177O8.C1847K
    /* JADX INFO: renamed from: X0 */
    public void mo7140X0(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m10753x(22);
        }
        this.f9853K = abstractC0367S;
    }

    @Override // p177O8.C1847K, p141L8.InterfaceC1426u0
    public boolean isConst() {
        AbstractC0367S type = getType();
        if (this.f9851I && C1403j.m5221a(type)) {
            return !AbstractC4151s0.m18702i(type) || AbstractC0989i.m3751w0(type);
        }
        return false;
    }

    @Override // p273W8.InterfaceC2767a
    /* JADX INFO: renamed from: y */
    public InterfaceC2767a mo10739y(AbstractC0367S abstractC0367S, List list, AbstractC0367S abstractC0367S2, Pair pair) {
        C1848L c1848l;
        C1849M c1849m;
        if (list == null) {
            m10753x(19);
        }
        if (abstractC0367S2 == null) {
            m10753x(20);
        }
        InterfaceC1384Z interfaceC1384ZMo2263a = mo2263a() == this ? null : mo2263a();
        C2772f c2772f = new C2772f(mo230b(), getAnnotations(), mo241l(), getVisibility(), mo2276f0(), getName(), mo239j(), interfaceC1384ZMo2263a, mo2280i(), this.f9851I, pair);
        C1848L getter = getGetter();
        if (getter != null) {
            C1848L c1848l2 = new C1848L(c2772f, getter.getAnnotations(), getter.mo241l(), getter.getVisibility(), getter.mo5199S(), getter.isExternal(), getter.isInline(), mo2280i(), interfaceC1384ZMo2263a == null ? null : interfaceC1384ZMo2263a.getGetter(), getter.mo239j());
            c1848l2.m7123K0(getter.mo5296a0());
            c1848l2.m7170N0(abstractC0367S2);
            c1848l = c1848l2;
        } else {
            c1848l = null;
        }
        InterfaceC1388b0 interfaceC1388b0Mo2277g = mo2277g();
        if (interfaceC1388b0Mo2277g != null) {
            c1849m = new C1849M(c2772f, interfaceC1388b0Mo2277g.getAnnotations(), interfaceC1388b0Mo2277g.mo241l(), interfaceC1388b0Mo2277g.getVisibility(), interfaceC1388b0Mo2277g.mo5199S(), interfaceC1388b0Mo2277g.isExternal(), interfaceC1388b0Mo2277g.isInline(), mo2280i(), interfaceC1384ZMo2263a == null ? null : interfaceC1384ZMo2263a.mo2277g(), interfaceC1388b0Mo2277g.mo239j());
            c1849m.m7123K0(c1849m.mo5296a0());
            c1849m.m7174O0((InterfaceC1424t0) interfaceC1388b0Mo2277g.mo2278h().get(0));
        } else {
            c1849m = null;
        }
        c2772f.m7137T0(c1848l, c1849m, mo2282m0(), mo2281j0());
        c2772f.m7141Y0(m7138U0());
        Function0 function0 = this.f6631n;
        if (function0 != null) {
            c2772f.m7216I0(this.f6630i, function0);
        }
        c2772f.mo2238v0(mo2275e());
        c2772f.m7142Z0(abstractC0367S2, getTypeParameters(), mo2274b0(), abstractC0367S != null ? AbstractC8497h.m36704i(this, abstractC0367S, InterfaceC1548h.f5150g.m5836b()) : null, CollectionsKt.m34527m());
        return c2772f;
    }
}
