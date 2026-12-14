package p069F8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.AbstractC8016L;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.EnumC8077q;
import kotlin.reflect.InterfaceC8064d;
import kotlin.reflect.InterfaceC8071k;
import kotlin.reflect.InterfaceC8076p;
import p010A9.InterfaceC0080s;
import p010A9.InterfaceC0081t;
import p034C9.AbstractC0367S;
import p034C9.EnumC0362N0;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1410m0;
import p201Q8.C2085f;
import p359d9.C6074r;
import p359d9.InterfaceC6080x;
import p462l8.C8206k;
import p597w8.AbstractC9303a;

/* JADX INFO: renamed from: F8.W0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0683W0 implements InterfaceC8076p, InterfaceC0686Y {

    /* JADX INFO: renamed from: d */
    static final /* synthetic */ InterfaceC8071k[] f2249d = {C8010F.m34605h(new C8042x(C0683W0.class, "upperBounds", "getUpperBounds()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: a */
    private final InterfaceC1410m0 f2250a;

    /* JADX INFO: renamed from: b */
    private final AbstractC0692a1.a f2251b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0685X0 f2252c;

    /* JADX INFO: renamed from: F8.W0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2253a;

        static {
            int[] iArr = new int[EnumC0362N0.values().length];
            try {
                iArr[EnumC0362N0.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0362N0.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0362N0.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f2253a = iArr;
        }
    }

    public C0683W0(InterfaceC0685X0 interfaceC0685X0, InterfaceC1410m0 descriptor) {
        C0684X c0684xM2699e;
        Object objMo2268r0;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f2250a = descriptor;
        this.f2251b = AbstractC0692a1.m2783c(new C0681V0(this));
        if (interfaceC0685X0 == null) {
            InterfaceC1409m interfaceC1409mMo230b = mo2702h().mo230b();
            Intrinsics.checkNotNullExpressionValue(interfaceC1409mMo230b, "getContainingDeclaration(...)");
            if (interfaceC1409mMo230b instanceof InterfaceC1393e) {
                objMo2268r0 = m2699e((InterfaceC1393e) interfaceC1409mMo230b);
            } else {
                if (!(interfaceC1409mMo230b instanceof InterfaceC1387b)) {
                    throw new C0687Y0("Unknown type parameter container: " + interfaceC1409mMo230b);
                }
                InterfaceC1409m interfaceC1409mMo230b2 = ((InterfaceC1387b) interfaceC1409mMo230b).mo230b();
                Intrinsics.checkNotNullExpressionValue(interfaceC1409mMo230b2, "getContainingDeclaration(...)");
                if (interfaceC1409mMo230b2 instanceof InterfaceC1393e) {
                    c0684xM2699e = m2699e((InterfaceC1393e) interfaceC1409mMo230b2);
                } else {
                    InterfaceC0081t interfaceC0081t = interfaceC1409mMo230b instanceof InterfaceC0081t ? (InterfaceC0081t) interfaceC1409mMo230b : null;
                    if (interfaceC0081t == null) {
                        throw new C0687Y0("Non-class callable descriptor must be deserialized: " + interfaceC1409mMo230b);
                    }
                    InterfaceC8064d interfaceC8064dM39845e = AbstractC9303a.m39845e(m2698b(interfaceC0081t));
                    Intrinsics.m34620e(interfaceC8064dM39845e, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
                    c0684xM2699e = (C0684X) interfaceC8064dM39845e;
                }
                objMo2268r0 = interfaceC1409mMo230b.mo2268r0(new C0717j(c0684xM2699e), Unit.f30640a);
            }
            interfaceC0685X0 = (InterfaceC0685X0) objMo2268r0;
        }
        this.f2252c = interfaceC0685X0;
    }

    /* JADX INFO: renamed from: b */
    private final Class m2698b(InterfaceC0081t interfaceC0081t) {
        Class clsM8083e;
        InterfaceC0080s interfaceC0080sMo165Y = interfaceC0081t.mo165Y();
        C6074r c6074r = interfaceC0080sMo165Y instanceof C6074r ? (C6074r) interfaceC0080sMo165Y : null;
        InterfaceC6080x interfaceC6080xM25768g = c6074r != null ? c6074r.m25768g() : null;
        C2085f c2085f = interfaceC6080xM25768g instanceof C2085f ? (C2085f) interfaceC6080xM25768g : null;
        if (c2085f != null && (clsM8083e = c2085f.m8083e()) != null) {
            return clsM8083e;
        }
        throw new C0687Y0("Container of deserialized member is not resolved: " + interfaceC0081t);
    }

    /* JADX INFO: renamed from: e */
    private final C0684X m2699e(InterfaceC1393e interfaceC1393e) {
        Class clsM2906q = AbstractC0719j1.m2906q(interfaceC1393e);
        C0684X c0684x = (C0684X) (clsM2906q != null ? AbstractC9303a.m39845e(clsM2906q) : null);
        if (c0684x != null) {
            return c0684x;
        }
        throw new C0687Y0("Type parameter container is not resolved: " + interfaceC1393e.mo230b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final List m2700g(C0683W0 c0683w0) {
        List upperBounds = c0683w0.mo2702h().getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(upperBounds, 10));
        Iterator it = upperBounds.iterator();
        while (it.hasNext()) {
            arrayList.add(new C0679U0((AbstractC0367S) it.next(), null, 2, null));
        }
        return arrayList;
    }

    @Override // p069F8.InterfaceC0686Y
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public InterfaceC1410m0 mo2702h() {
        return this.f2250a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0683W0)) {
            return false;
        }
        C0683W0 c0683w0 = (C0683W0) obj;
        return Intrinsics.m34617b(this.f2252c, c0683w0.f2252c) && Intrinsics.m34617b(getName(), c0683w0.getName());
    }

    @Override // kotlin.reflect.InterfaceC8076p
    public String getName() {
        String strM34183b = mo2702h().getName().m34183b();
        Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
        return strM34183b;
    }

    @Override // kotlin.reflect.InterfaceC8076p
    public List getUpperBounds() {
        Object objM2786b = this.f2251b.m2786b(this, f2249d[0]);
        Intrinsics.checkNotNullExpressionValue(objM2786b, "getValue(...)");
        return (List) objM2786b;
    }

    public int hashCode() {
        return (this.f2252c.hashCode() * 31) + getName().hashCode();
    }

    @Override // kotlin.reflect.InterfaceC8076p
    /* JADX INFO: renamed from: n */
    public EnumC8077q mo2703n() {
        int i10 = a.f2253a[mo2702h().mo5205n().ordinal()];
        if (i10 == 1) {
            return EnumC8077q.INVARIANT;
        }
        if (i10 == 2) {
            return EnumC8077q.IN;
        }
        if (i10 == 3) {
            return EnumC8077q.OUT;
        }
        throw new C8206k();
    }

    public String toString() {
        return AbstractC8016L.f30730a.m34654a(this);
    }
}
