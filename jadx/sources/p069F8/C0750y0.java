package p069F8;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.reflect.InterfaceC8070j;
import kotlin.reflect.InterfaceC8071k;
import kotlin.reflect.InterfaceC8075o;
import p034C9.AbstractC0367S;
import p081G8.C0820n;
import p081G8.InterfaceC0814h;
import p141L8.InterfaceC1381W;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1424t0;
import p449k9.C7922f;
import p550s9.AbstractC9005e;
import p597w8.C9304b;

/* JADX INFO: renamed from: F8.y0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0750y0 implements InterfaceC8070j {

    /* JADX INFO: renamed from: f */
    static final /* synthetic */ InterfaceC8071k[] f2397f = {C8010F.m34605h(new C8042x(C0750y0.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;", 0)), C8010F.m34605h(new C8042x(C0750y0.class, "annotations", "getAnnotations()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: a */
    private final AbstractC0639A f2398a;

    /* JADX INFO: renamed from: b */
    private final int f2399b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC8070j.a f2400c;

    /* JADX INFO: renamed from: d */
    private final AbstractC0692a1.a f2401d;

    /* JADX INFO: renamed from: e */
    private final AbstractC0692a1.a f2402e;

    /* JADX INFO: renamed from: F8.y0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a implements Type {

        /* JADX INFO: renamed from: a */
        private final Type[] f2403a;

        /* JADX INFO: renamed from: b */
        private final int f2404b;

        public a(Type[] types) {
            Intrinsics.checkNotNullParameter(types, "types");
            this.f2403a = types;
            this.f2404b = Arrays.hashCode(types);
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && Arrays.equals(this.f2403a, ((a) obj).f2403a);
        }

        @Override // java.lang.reflect.Type
        public String getTypeName() {
            return AbstractC7967j.m34497m0(this.f2403a, ", ", "[", "]", 0, null, null, 56, null);
        }

        public int hashCode() {
            return this.f2404b;
        }

        public String toString() {
            return getTypeName();
        }
    }

    public C0750y0(AbstractC0639A callable, int i10, InterfaceC8070j.a kind, Function0 computeDescriptor) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(computeDescriptor, "computeDescriptor");
        this.f2398a = callable;
        this.f2399b = i10;
        this.f2400c = kind;
        this.f2401d = AbstractC0692a1.m2783c(computeDescriptor);
        this.f2402e = AbstractC0692a1.m2783c(new C0746w0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final Type m2977b(C0750y0 c0750y0) {
        List listI0;
        InterfaceC1381W interfaceC1381WM2982u = c0750y0.m2982u();
        if ((interfaceC1381WM2982u instanceof InterfaceC1390c0) && Intrinsics.m34617b(AbstractC0719j1.m2898i(c0750y0.f2398a.mo2664Z()), interfaceC1381WM2982u) && c0750y0.f2398a.mo2664Z().mo2280i() == InterfaceC1387b.a.FAKE_OVERRIDE) {
            InterfaceC1409m interfaceC1409mMo230b = c0750y0.f2398a.mo2664Z().mo230b();
            Intrinsics.m34620e(interfaceC1409mMo230b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            Class clsM2906q = AbstractC0719j1.m2906q((InterfaceC1393e) interfaceC1409mMo230b);
            if (clsM2906q != null) {
                return clsM2906q;
            }
            throw new C0687Y0("Cannot determine receiver Java type of inherited declaration: " + interfaceC1381WM2982u);
        }
        InterfaceC0814h interfaceC0814hMo2626R = c0750y0.f2398a.mo2626R();
        if (!(interfaceC0814hMo2626R instanceof C0820n)) {
            if (!(interfaceC0814hMo2626R instanceof C0820n.b)) {
                return (Type) interfaceC0814hMo2626R.mo3206a().get(c0750y0.getIndex());
            }
            Class[] clsArr = (Class[]) ((Collection) ((C0820n.b) interfaceC0814hMo2626R).m3252e().get(c0750y0.getIndex())).toArray(new Class[0]);
            return c0750y0.m2981o((Type[]) Arrays.copyOf(clsArr, clsArr.length));
        }
        if (c0750y0.f2398a.mo2631X()) {
            C0820n c0820n = (C0820n) interfaceC0814hMo2626R;
            IntRange intRangeM3247f = c0820n.m3247f(c0750y0.getIndex() + 1);
            int iM34695d = c0820n.m3247f(0).m34695d() + 1;
            listI0 = CollectionsKt.m34251I0(c0820n.mo3206a(), new IntRange(intRangeM3247f.m34694a() - iM34695d, intRangeM3247f.m34695d() - iM34695d));
        } else {
            C0820n c0820n2 = (C0820n) interfaceC0814hMo2626R;
            listI0 = CollectionsKt.m34251I0(c0820n2.mo3206a(), c0820n2.m3247f(c0750y0.getIndex()));
        }
        Type[] typeArr = (Type[]) listI0.toArray(new Type[0]);
        return c0750y0.m2981o((Type[]) Arrays.copyOf(typeArr, typeArr.length));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final List m2980n(C0750y0 c0750y0) {
        return AbstractC0719j1.m2894e(c0750y0.m2982u());
    }

    /* JADX INFO: renamed from: o */
    private final Type m2981o(Type... typeArr) {
        int length = typeArr.length;
        if (length != 0) {
            return length != 1 ? new a(typeArr) : (Type) AbstractC7967j.m34504t0(typeArr);
        }
        throw new C9304b("Expected at least 1 type for compound type");
    }

    /* JADX INFO: renamed from: u */
    private final InterfaceC1381W m2982u() {
        Object objM2786b = this.f2401d.m2786b(this, f2397f[0]);
        Intrinsics.checkNotNullExpressionValue(objM2786b, "getValue(...)");
        return (InterfaceC1381W) objM2786b;
    }

    @Override // kotlin.reflect.InterfaceC8070j
    /* JADX INFO: renamed from: a */
    public boolean mo2983a() {
        InterfaceC1381W interfaceC1381WM2982u = m2982u();
        return (interfaceC1381WM2982u instanceof InterfaceC1424t0) && ((InterfaceC1424t0) interfaceC1381WM2982u).mo5278g0() != null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0750y0)) {
            return false;
        }
        C0750y0 c0750y0 = (C0750y0) obj;
        return Intrinsics.m34617b(this.f2398a, c0750y0.f2398a) && getIndex() == c0750y0.getIndex();
    }

    @Override // kotlin.reflect.InterfaceC8062b
    public List getAnnotations() {
        Object objM2786b = this.f2402e.m2786b(this, f2397f[1]);
        Intrinsics.checkNotNullExpressionValue(objM2786b, "getValue(...)");
        return (List) objM2786b;
    }

    @Override // kotlin.reflect.InterfaceC8070j
    public int getIndex() {
        return this.f2399b;
    }

    @Override // kotlin.reflect.InterfaceC8070j
    public String getName() {
        InterfaceC1381W interfaceC1381WM2982u = m2982u();
        InterfaceC1424t0 interfaceC1424t0 = interfaceC1381WM2982u instanceof InterfaceC1424t0 ? (InterfaceC1424t0) interfaceC1381WM2982u : null;
        if (interfaceC1424t0 == null || interfaceC1424t0.mo230b().mo2271F()) {
            return null;
        }
        C7922f name = interfaceC1424t0.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (name.m34186h()) {
            return null;
        }
        return name.m34183b();
    }

    @Override // kotlin.reflect.InterfaceC8070j
    public InterfaceC8075o getType() {
        AbstractC0367S type = m2982u().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return new C0679U0(type, new C0748x0(this));
    }

    public int hashCode() {
        return (this.f2398a.hashCode() * 31) + Integer.hashCode(getIndex());
    }

    @Override // kotlin.reflect.InterfaceC8070j
    /* JADX INFO: renamed from: i */
    public InterfaceC8070j.a mo2984i() {
        return this.f2400c;
    }

    /* JADX INFO: renamed from: q */
    public final AbstractC0639A m2985q() {
        return this.f2398a;
    }

    @Override // kotlin.reflect.InterfaceC8070j
    /* JADX INFO: renamed from: t */
    public boolean mo2986t() {
        InterfaceC1381W interfaceC1381WM2982u = m2982u();
        InterfaceC1424t0 interfaceC1424t0 = interfaceC1381WM2982u instanceof InterfaceC1424t0 ? (InterfaceC1424t0) interfaceC1381WM2982u : null;
        if (interfaceC1424t0 != null) {
            return AbstractC9005e.m38588f(interfaceC1424t0);
        }
        return false;
    }

    public String toString() {
        return C0704e1.f2304a.m2842j(this);
    }
}
